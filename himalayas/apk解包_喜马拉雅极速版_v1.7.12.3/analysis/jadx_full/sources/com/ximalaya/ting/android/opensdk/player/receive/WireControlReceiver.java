package com.ximalaya.ting.android.opensdk.player.receive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.KeyEvent;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class WireControlReceiver extends BroadcastReceiver {
    private static final String TAG = "WireControlReceiver";
    private static int cNx;
    private static Handler cNy = new Handler();
    private static int cNz = 0;
    private static int cNA = 0;
    private static int cNB = 0;
    static Runnable cNC = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.1
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            int unused = WireControlReceiver.cNz = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                if (xmPlayerServiceAnZ.isPlaying()) {
                    xmPlayerServiceAnZ.fs(true);
                } else {
                    xmPlayerServiceAnZ.amL();
                }
            }
        }
    };
    static Runnable cND = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.2
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            int unused = WireControlReceiver.cNz = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                xmPlayerServiceAnZ.amK();
            }
        }
    };
    static Runnable cNE = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.3
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            int unused = WireControlReceiver.cNA = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                xmPlayerServiceAnZ.amK();
            }
        }
    };
    static Runnable cNF = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.4
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            int unused = WireControlReceiver.cNB = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                xmPlayerServiceAnZ.amJ();
            }
        }
    };
    static Runnable cNG = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.5
        @Override // java.lang.Runnable
        public void run() {
            int unused = WireControlReceiver.cNA = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                xmPlayerServiceAnZ.seekTo(xmPlayerServiceAnZ.amP() + 15000);
            }
        }
    };
    static Runnable cNH = new Runnable() { // from class: com.ximalaya.ting.android.opensdk.player.receive.WireControlReceiver.6
        @Override // java.lang.Runnable
        public void run() {
            int unused = WireControlReceiver.cNB = 0;
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (xmPlayerServiceAnZ != null) {
                xmPlayerServiceAnZ.seekTo(xmPlayerServiceAnZ.amP() - 15000);
            }
        }
    };

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x015a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0163  */
    /* JADX WARN: Code duplicated, block: B:52:0x0190  */
    /* JADX WARN: Code duplicated, block: B:53:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x019a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a4  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0163, please report this as an issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        int i;
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null) {
            return;
        }
        if (keyEvent.getRepeatCount() > 0) {
            cNx = keyEvent.getRepeatCount();
        }
        if (!(keyEvent.getAction() == 1)) {
            d.logToSd("WireControlReceiver  0  " + keyEvent + "   " + cNx);
            if (keyEvent.getKeyCode() == 87) {
                if (cNx > 0) {
                    o(true, true);
                    return;
                }
                return;
            } else {
                if (keyEvent.getKeyCode() != 88 || cNx <= 0) {
                    return;
                }
                o(false, true);
                return;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 79) {
            switch (keyCode) {
                case 85:
                    cNz++;
                    d.logToSd("WireControlReceiver  3  == " + cNz);
                    cNy.removeCallbacks(cNC);
                    cNy.removeCallbacks(cND);
                    i = cNz;
                    if (i == 1) {
                        cNy.postDelayed(cNC, 600L);
                    } else if (i == 2) {
                        cNy.postDelayed(cND, 400L);
                    } else {
                        cNz = 0;
                        xmPlayerServiceAnZ.amJ();
                    }
                    break;
                case 86:
                    d.logToSd("WireControlReceiver  1");
                    xmPlayerServiceAnZ.fs(true);
                    break;
                case 87:
                    d.logToSd("WireControlReceiver  4  " + cNx);
                    if (cNx > 0) {
                        o(true, false);
                    } else {
                        cNA++;
                        d.logToSd("WireControlReceiver  5  " + cNA);
                        if (cNA >= 2) {
                            cNy.removeCallbacks(cNE);
                            cNy.removeCallbacks(cNG);
                            cNy.postDelayed(cNG, 600L);
                        } else {
                            cNy.removeCallbacks(cNE);
                            cNy.postDelayed(cNE, 600L);
                        }
                    }
                    break;
                case 88:
                    d.logToSd("WireControlReceiver  6  " + cNx);
                    if (cNx > 0) {
                        o(false, false);
                    } else {
                        cNB++;
                        d.logToSd("WireControlReceiver  7  " + cNB);
                        if (cNB >= 2) {
                            cNy.removeCallbacks(cNF);
                            cNy.removeCallbacks(cNH);
                            cNy.postDelayed(cNH, 600L);
                        } else {
                            cNy.removeCallbacks(cNF);
                            cNy.postDelayed(cNF, 600L);
                        }
                    }
                    break;
                default:
                    switch (keyCode) {
                        case TbsListener.ErrorCode.PV_UPLOAD_ERROR /* 126 */:
                            d.logToSd("WireControlReceiver  2");
                            xmPlayerServiceAnZ.amL();
                            break;
                        case 127:
                            d.logToSd("WireControlReceiver  1");
                            xmPlayerServiceAnZ.fs(true);
                            break;
                    }
                    break;
            }
        } else {
            cNz++;
            d.logToSd("WireControlReceiver  3  == " + cNz);
            cNy.removeCallbacks(cNC);
            cNy.removeCallbacks(cND);
            i = cNz;
            if (i == 1) {
                cNy.postDelayed(cNC, 600L);
            } else if (i == 2) {
                cNy.postDelayed(cND, 400L);
            } else {
                cNz = 0;
                xmPlayerServiceAnZ.amJ();
            }
        }
        try {
            if (isOrderedBroadcast()) {
                abortBroadcast();
            }
        } catch (Exception unused) {
        }
    }

    private void o(boolean z, boolean z2) {
        int duration;
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null || (duration = xmPlayerServiceAnZ.getDuration()) <= 0) {
            return;
        }
        int iAmP = ((int) ((((cNx * duration) * 1.0f) / 100.0f) * (z ? 1 : -1))) + xmPlayerServiceAnZ.amP();
        if (iAmP > duration) {
            iAmP = duration;
        }
        if (z2) {
            xmPlayerServiceAnZ.cs(iAmP, duration);
        } else {
            xmPlayerServiceAnZ.seekTo(iAmP);
            cNx = 0;
        }
    }
}
