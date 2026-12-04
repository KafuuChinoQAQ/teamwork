package com.ximalaya.ting.android.opensdk.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;

/* JADX INFO: loaded from: classes2.dex */
public class OnPlayErrorRetryUtilForPlayProcess {
    private static NetworkBroadcastReceiver cSy;
    private static com.ximalaya.ting.android.xmutil.f.a ckS;
    public static long clt;
    private static final a cSx = new a();
    public static boolean clr = false;

    public static void register(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            if (cSy == null) {
                cSy = new NetworkBroadcastReceiver();
            }
            context.registerReceiver(cSy, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void unregister(Context context) {
        try {
            context.unregisterReceiver(cSy);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class NetworkBroadcastReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            com.ximalaya.ting.android.xmutil.f.a aVarFM = com.ximalaya.ting.android.xmutil.f.fM(context);
            if (OnPlayErrorRetryUtilForPlayProcess.ckS == aVarFM) {
                return;
            }
            com.ximalaya.ting.android.xmutil.f.a unused = OnPlayErrorRetryUtilForPlayProcess.ckS = aVarFM;
            if (TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") && com.ximalaya.ting.android.xmutil.f.fN(context) && OnPlayErrorRetryUtilForPlayProcess.clr && System.currentTimeMillis() - OnPlayErrorRetryUtilForPlayProcess.clt < 90000 && XmPlayerService.anZ() != null) {
                XmPlayerService.anZ().amL();
            }
        }
    }

    public static boolean d(XmPlayerException xmPlayerException) throws Throwable {
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null) {
            return false;
        }
        if (xmPlayerException != null) {
            cSx.e(xmPlayerException);
            if (xmPlayerException.anV() == 726) {
                return false;
            }
            if (xmPlayerException.anV() == 612 && !cSx.apI()) {
                return false;
            }
        }
        PlayableModel playableModelAop = xmPlayerServiceAnZ.aop();
        if (playableModelAop == null) {
            return false;
        }
        cSx.bm(playableModelAop.getDataId());
        if (com.ximalaya.ting.android.xmutil.f.fN(xmPlayerServiceAnZ)) {
            if (!cSx.apH()) {
                return false;
            }
            com.ximalaya.ting.android.xmutil.d.logToSd("TingLocalMediaService retryCountForErrorCode No_Play_Url " + cSx.cSz + "   " + cSx.cSC);
            xmPlayerServiceAnZ.amL();
            return true;
        }
        clr = true;
        clt = System.currentTimeMillis();
        return false;
    }

    public static void Ze() {
        clr = false;
        clt = 0L;
        cSx.apJ();
    }

    static class a {
        long cSA;
        long cSB;
        int cSC;
        int cSz;
        int errorCode;

        a() {
        }

        boolean apH() {
            boolean z = this.errorCode == 612;
            return (z && this.cSz < 1) || (!z && this.cSC < 1);
        }

        void bm(long j) {
            if (this.cSB != j) {
                this.cSB = j;
                this.cSC = 0;
            } else {
                this.cSC++;
            }
        }

        boolean apI() {
            if (this.cSz > 1) {
                if (System.currentTimeMillis() - this.cSA < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                    return false;
                }
                this.cSz = 0;
                this.cSA = 0L;
            }
            return true;
        }

        void e(XmPlayerException xmPlayerException) {
            if (this.errorCode != xmPlayerException.anV()) {
                this.errorCode = xmPlayerException.anV();
                this.cSz = 0;
                this.cSA = 0L;
            } else {
                this.cSz++;
                if (this.cSA == 0) {
                    this.cSA = System.currentTimeMillis();
                }
            }
        }

        void apJ() {
            this.errorCode = 0;
            this.cSz = 0;
            this.cSA = 0L;
            this.cSB = 0L;
            this.cSC = 0;
        }
    }
}
