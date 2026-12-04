package com.xiaomi.assemble.control;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.xiaomi.mipush.sdk.AbstractPushManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.FTOSPushHelper;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class FTOSPushManager implements AbstractPushManager {
    private static final String TAG = "FTOSPushManager";
    private Context mContext;
    private FTPSPushActionListener mFTOSPushBindListener;
    private FTPSPushActionListener mFTOSPushUnBindListener;
    private RetryWorker mRetryWorker = null;

    private FTOSPushManager(Context context) {
        this.mContext = context;
        PushClient.getInstance(context.getApplicationContext()).initialize();
        this.mFTOSPushBindListener = new FTPSPushActionListener(new WeakReference(this), "bind");
        this.mFTOSPushUnBindListener = new FTPSPushActionListener(new WeakReference(this), "unbind");
    }

    public static FTOSPushManager newInstance(Context context) {
        return new FTOSPushManager(context);
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        if (!isSupportPush(this.mContext)) {
            Log.w(TAG, "Assemble vivo push register failed. cause system not support");
        } else {
            PushClient.getInstance(this.mContext.getApplicationContext()).turnOnPush(this.mFTOSPushBindListener);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        if (!isSupportPush(this.mContext)) {
            Log.w(TAG, "Assemble vivo push unregister failed. cause system not support");
        } else {
            PushClient.getInstance(this.mContext.getApplicationContext()).turnOffPush(this.mFTOSPushUnBindListener);
        }
    }

    public static boolean isSupportPush(Context context) {
        return PushClient.getInstance(context.getApplicationContext()).isSupport();
    }

    private class FTPSPushActionListener implements IPushActionListener {
        private String action;
        private WeakReference<FTOSPushManager> mWeakPushManager;

        public FTPSPushActionListener(WeakReference<FTOSPushManager> weakReference, String str) {
            this.mWeakPushManager = weakReference;
            this.action = str;
        }

        @Override // com.vivo.push.IPushActionListener
        public void onStateChanged(int i) {
            if (i != 0) {
                if (i != 1003 && i != 1005 && i != 10000) {
                    switch (i) {
                        case 101:
                        default:
                            return;
                        case 102:
                            PushClient.getInstance(FTOSPushManager.this.mContext.getApplicationContext()).initialize();
                            break;
                    }
                }
                FTOSPushManager.this.retryRegister(this.mWeakPushManager.get().mContext);
                return;
            }
            FTOSPushManager.this.registerSuccess();
            Log.i(FTOSPushManager.TAG, "vivo push " + this.action + " success");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retryRegister(Context context) {
        if (!isSupportPush(this.mContext)) {
            Log.w(TAG, "Assemble vivo push failed. cause system not support");
        } else {
            if (FTOSPushHelper.hasNetwork(context)) {
                if (this.mRetryWorker == null) {
                    this.mRetryWorker = new RetryWorker(Constants.ASSEMBLE_PUSH_RETRY_DELAY, new Runnable() { // from class: com.xiaomi.assemble.control.FTOSPushManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FTOSPushManager.this.register();
                        }
                    });
                }
                this.mRetryWorker.retry();
                return;
            }
            FTOSPushHelper.setNeedRegister(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerSuccess() {
        stopRetry();
        String regId = PushClient.getInstance(this.mContext).getRegId();
        Log.i(TAG, "vivo push onReceiveRegId regId = " + regId);
        if (TextUtils.isEmpty(regId)) {
            return;
        }
        FTOSPushHelper.uploadToken(this.mContext, regId);
    }

    private void stopRetry() {
        RetryWorker retryWorker = this.mRetryWorker;
        if (retryWorker != null) {
            retryWorker.stopRetry();
        }
        FTOSPushHelper.setNeedRegister(false);
    }

    private static class RetryWorker {
        private int mCurrentCount;
        private Runnable mDoTryRunnable;
        private Executor mExecutor;
        private int[] mIntervals;
        private int mMaxRetryCount;
        private volatile boolean mStopFlag;

        static /* synthetic */ int access$708(RetryWorker retryWorker) {
            int i = retryWorker.mCurrentCount;
            retryWorker.mCurrentCount = i + 1;
            return i;
        }

        private RetryWorker(int[] iArr, Runnable runnable) {
            this.mCurrentCount = 0;
            this.mStopFlag = false;
            if (iArr == null || iArr.length <= 0) {
                throw new IllegalArgumentException("参数传入出错！");
            }
            this.mMaxRetryCount = iArr.length;
            this.mIntervals = iArr;
            this.mDoTryRunnable = runnable;
            this.mExecutor = Executors.newSingleThreadExecutor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void retry() {
            if (this.mCurrentCount >= this.mMaxRetryCount || this.mStopFlag) {
                return;
            }
            this.mExecutor.execute(new Runnable() { // from class: com.xiaomi.assemble.control.FTOSPushManager.RetryWorker.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.v(FTOSPushManager.TAG, "第" + RetryWorker.this.mCurrentCount + "次\u3000register");
                    if (RetryWorker.this.mCurrentCount >= RetryWorker.this.mMaxRetryCount || RetryWorker.this.mStopFlag) {
                        Log.v(FTOSPushManager.TAG, "重试未能成功，但已达到最大重试次数.");
                        return;
                    }
                    try {
                        Thread.sleep(RetryWorker.this.mIntervals[RetryWorker.this.mCurrentCount]);
                    } catch (InterruptedException unused) {
                    }
                    if (RetryWorker.this.mDoTryRunnable == null || RetryWorker.this.mStopFlag) {
                        return;
                    }
                    RetryWorker.this.mDoTryRunnable.run();
                    RetryWorker.access$708(RetryWorker.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stopRetry() {
            this.mStopFlag = true;
            this.mCurrentCount = 0;
        }

        public boolean isStop() {
            return this.mStopFlag;
        }
    }
}
