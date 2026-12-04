package com.ximalaya.ting.android.pay.wxpay;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.j;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: loaded from: classes2.dex */
public class WeiXinPayTool {
    public static String sAppId;
    public static WeiXinPayCallBack sWeiXinPayCallBack;
    IWXAPI api;
    Activity mActivity;

    public interface WeiXinPayCallBack {
        void onPayFinish(int i, String str);
    }

    public WeiXinPayTool(final Fragment fragment, String str) {
        this.mActivity = fragment.eY();
        Activity activity = this.mActivity;
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().a(new j.b() { // from class: com.ximalaya.ting.android.pay.wxpay.WeiXinPayTool.1
                @Override // android.support.v4.app.j.b
                public void onFragmentDestroyed(j jVar, Fragment fragment2) {
                    if (fragment2 == fragment) {
                        WeiXinPayTool.sWeiXinPayCallBack = null;
                        ((FragmentActivity) WeiXinPayTool.this.mActivity).getSupportFragmentManager().a(this);
                    }
                }
            }, true);
        }
        sAppId = str;
        this.api = WXAPIFactory.createWXAPI(this.mActivity, str, false);
    }

    private void registerActivityLifeCycleListener() {
        Activity activity = this.mActivity;
        if (activity == null || activity.getApplication() == null) {
            return;
        }
        this.mActivity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ximalaya.ting.android.pay.wxpay.WeiXinPayTool.2
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity2) {
                if (activity2 == WeiXinPayTool.this.mActivity) {
                    WeiXinPayTool.this.mActivity.getApplication().unregisterActivityLifecycleCallbacks(this);
                    WeiXinPayTool.sWeiXinPayCallBack = null;
                }
            }
        });
    }

    public WeiXinPayTool(Activity activity, String str) {
        this.mActivity = activity;
        sAppId = str;
        this.api = WXAPIFactory.createWXAPI(this.mActivity, str, false);
        registerActivityLifeCycleListener();
    }

    public void startWxPay(PayReq payReq, WeiXinPayCallBack weiXinPayCallBack) {
        if (this.api.isWXAppInstalled()) {
            sWeiXinPayCallBack = weiXinPayCallBack;
            this.api.sendReq(payReq);
        } else if (weiXinPayCallBack != null) {
            weiXinPayCallBack.onPayFinish(-101, "请先安装微信app");
        }
    }

    public boolean isSupported() {
        IWXAPI iwxapi = this.api;
        return iwxapi != null && iwxapi.isWXAppInstalled() && this.api.getWXAppSupportAPI() >= 570425345;
    }
}
