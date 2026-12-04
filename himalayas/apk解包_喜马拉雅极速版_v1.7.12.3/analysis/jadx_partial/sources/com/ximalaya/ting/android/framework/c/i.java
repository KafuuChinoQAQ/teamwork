package com.ximalaya.ting.android.framework.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private static final String TAG = "i";
    private HandlerThread bbF;
    private a bue;
    private int bug;
    private int buh;
    private int bui;
    private int buj;
    private int buk;
    private int bul;
    private int bum;
    private boolean bun;
    private boolean isDebug = false;

    static /* synthetic */ int a(i iVar) {
        int i = iVar.buh;
        iVar.buh = i + 1;
        return i;
    }

    static /* synthetic */ int b(i iVar) {
        int i = iVar.buj;
        iVar.buj = i + 1;
        return i;
    }

    static /* synthetic */ int c(i iVar) {
        int i = iVar.bui;
        iVar.bui = i + 1;
        return i;
    }

    static /* synthetic */ int d(i iVar) {
        int i = iVar.buk;
        iVar.buk = i + 1;
        return i;
    }

    static /* synthetic */ int e(i iVar) {
        int i = iVar.bul;
        iVar.bul = i + 1;
        return i;
    }

    static /* synthetic */ int f(i iVar) {
        int i = iVar.bug;
        iVar.bug = i + 1;
        return i;
    }

    static /* synthetic */ int g(i iVar) {
        int i = iVar.bum;
        iVar.bum = i + 1;
        return i;
    }

    public i(boolean z) {
        this.bun = z;
        if (this.isDebug) {
            init();
        }
    }

    private void init() {
        this.bbF = new HandlerThread("ImageManager-Stats", 10);
        this.bbF.start();
        this.bue = new a(this.bbF.getLooper(), this);
        if (this.bun) {
            JA();
        }
    }

    public void JA() {
        if (this.isDebug) {
            this.bun = true;
            this.bue.sendEmptyMessageDelayed(7, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }

    public void JB() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(5);
        }
    }

    public void JC() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(0);
        }
    }

    public void JD() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(2);
        }
    }

    public void JE() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(1);
        }
    }

    public void JF() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(3);
        }
    }

    public void fail() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(4);
        }
    }

    public void JG() {
        if (this.isDebug) {
            this.bue.sendEmptyMessage(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JH() {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            float f = this.bui * 100.0f;
            int i = this.bug;
            float f2 = (this.bum * 100.0f) / (i * 1.0f);
            float f3 = (this.buh * 100.0f) / (i * 1.0f);
            float f4 = (this.bul * 100.0f) / (i * 1.0f);
            float f5 = (this.buj * 100.0f) / (i * 1.0f);
            float f6 = (this.buk * 100.0f) / (i * 1.0f);
            String str = TAG;
            com.ximalaya.ting.android.xmutil.d.i(str, "\n\n======================ImageManager dumpInfo======================\n loadFailCount:" + this.bul + ",imageNoSizeCount:" + this.bum + ",deferHit:" + this.bui + ",memoryCacheHint:" + this.buj + ",fileCacheHit:" + this.buh + ",networkHint:" + this.buk + ",requestCount:" + this.bug + "\n deferPercent:" + (f / (i * 1.0f)) + "\n noSizePercent:" + f2 + "\n cacheHintPercent:" + f3 + "\n memoryHintPercent:" + f5 + "\n failedHintPercent:" + f4 + "\n networkHintPercent:" + f6 + "\n ======================ImageManager dumpInfo======================\n\n");
        }
    }

    static class a extends Handler {
        i buo;

        public a(Looper looper, i iVar) {
            super(looper);
            this.buo = iVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    i.a(this.buo);
                    break;
                case 1:
                    i.b(this.buo);
                    break;
                case 2:
                    i.c(this.buo);
                    break;
                case 3:
                    i.d(this.buo);
                    break;
                case 4:
                    i.e(this.buo);
                    break;
                case 5:
                    i.f(this.buo);
                    break;
                case 6:
                    this.buo.JH();
                    break;
                case 7:
                    this.buo.JH();
                    sendEmptyMessageDelayed(7, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                    break;
                case 8:
                    i.g(this.buo);
                    break;
            }
        }
    }

    public void release() {
        a aVar = this.bue;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.bbF;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
