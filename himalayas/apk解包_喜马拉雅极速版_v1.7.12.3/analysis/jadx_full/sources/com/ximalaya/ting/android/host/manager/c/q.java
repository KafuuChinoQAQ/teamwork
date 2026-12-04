package com.ximalaya.ting.android.host.manager.c;

import com.ximalaya.ting.android.framework.BaseApplication;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    private static volatile q bXR;
    private boolean bXS = false;

    public static q Tf() {
        if (bXR == null) {
            synchronized (q.class) {
                if (bXR == null) {
                    bXR = new q();
                }
            }
        }
        return bXR;
    }

    public void Tg() {
        if (isOpen()) {
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext());
            this.bXS = aVarES.isPlaying();
            com.ximalaya.ting.android.host.c.e.log("激励视频，addPlayStart");
            if (this.bXS) {
                aVarES.pause();
            }
        }
    }

    public void Th() {
        if (isOpen()) {
            com.ximalaya.ting.android.host.c.e.log("激励视频，adPlayFinish");
            com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext());
            if (!this.bXS || aVarES.isPlaying()) {
                return;
            }
            aVarES.play();
        }
    }

    boolean isOpen() {
        return com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ximalaya_lite", "ad_playcontrol", true);
    }
}
