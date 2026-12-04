package com.ximalaya.ting.android.opensdk.player.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private AudioManager bMN;
    private TelephonyManager bMO;
    private TelephonyManager bMP;
    private TelephonyManager bMQ;
    private boolean cOj;
    private Context mContext;
    private boolean cOh = false;
    private boolean bMR = false;
    private PhoneStateListener bMS = new PhoneStateListener() { // from class: com.ximalaya.ting.android.opensdk.player.service.g.1
        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) throws Throwable {
            super.onCallStateChanged(i, str);
            switch (i) {
                case 0:
                    g.this.anv();
                    break;
                case 1:
                    g.this.Py();
                    break;
                case 2:
                    g.this.Py();
                    break;
            }
        }
    };
    private BroadcastReceiver cOi = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.player.service.g.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            String action = intent.getAction();
            if (action.equals("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_EXIT")) {
                return;
            }
            if (action.equals("android.intent.action.HEADSET_PLUG") || "android.media.AUDIO_BECOMING_NOISY".equals(action)) {
                if (intent.getIntExtra(XiaomiOAuthConstants.EXTRA_STATE_2, 0) == 1) {
                    return;
                }
                if (g.this.bMR) {
                    new Timer().schedule(new TimerTask() { // from class: com.ximalaya.ting.android.opensdk.player.service.g.2.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            g.this.bMR = false;
                        }
                    }, 3000L);
                    return;
                }
                XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
                if (xmPlayerServiceAnZ == null || !xmPlayerServiceAnZ.isPlaying()) {
                    return;
                }
                xmPlayerServiceAnZ.fs(false);
                return;
            }
            if (action.equals("android.net.conn.CONNECTIVITY_CHANGE") || action.equals("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_SWITCH_PLAY_PAUSE") || action.equals("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_NEXT")) {
                return;
            }
            action.equals("com.ximalaya.ting.android.action.ACTION_NOTIFICATION_PRE");
        }
    };
    private BroadcastReceiver bMT = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.player.service.g.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            if (intent.getAction().equals("android.intent.action.NEW_OUTGOING_CALL")) {
                g.this.Py();
                return;
            }
            switch (((TelephonyManager) context.getSystemService("phone")).getCallState()) {
                case 0:
                    g.this.anv();
                    break;
                case 1:
                    g.this.Py();
                    break;
                case 2:
                    g.this.Py();
                    break;
            }
        }
    };
    private AudioManager.OnAudioFocusChangeListener bMU = new AudioManager.OnAudioFocusChangeListener() { // from class: com.ximalaya.ting.android.opensdk.player.service.g.4
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) throws Throwable {
            com.ximalaya.ting.android.xmutil.d.log("XmPlayerAudioFocusControl : onAudioFocusChange = " + i);
            XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
            if (i == -1) {
                if (g.this.bMR) {
                    g.this.bMR = false;
                    return;
                }
                if (xmPlayerServiceAnZ != null) {
                    xmPlayerServiceAnZ.fu(true);
                    xmPlayerServiceAnZ.fs(false);
                }
                if (g.this.bMN != null) {
                    g.this.bMN.abandonAudioFocus(g.this.bMU);
                    return;
                }
                return;
            }
            if (i == -2) {
                if (xmPlayerServiceAnZ != null) {
                    if (xmPlayerServiceAnZ.isPlaying()) {
                        xmPlayerServiceAnZ.fs(false);
                        g.this.cOj = true;
                        return;
                    } else {
                        if (xmPlayerServiceAnZ.aoi() == null || xmPlayerServiceAnZ.aoi().anP() != 9) {
                            return;
                        }
                        xmPlayerServiceAnZ.fu(true);
                        g.this.cOj = true;
                        return;
                    }
                }
                return;
            }
            if (i == 2) {
                return;
            }
            if (i == 1) {
                if (xmPlayerServiceAnZ != null) {
                    xmPlayerServiceAnZ.fu(false);
                    if (g.this.cOj) {
                        xmPlayerServiceAnZ.amL();
                        g.this.cOj = false;
                    }
                    xmPlayerServiceAnZ.setVolume(1.0f, 1.0f);
                    return;
                }
                return;
            }
            if (i == -3) {
                if (xmPlayerServiceAnZ != null) {
                    xmPlayerServiceAnZ.setVolume(h.fe(g.this.mContext).anE(), h.fe(g.this.mContext).anE());
                }
            } else {
                if (i != 3 || xmPlayerServiceAnZ == null) {
                    return;
                }
                xmPlayerServiceAnZ.setVolume(h.fe(g.this.mContext).anE(), h.fe(g.this.mContext).anE());
            }
        }
    };

    public g(Context context) {
        this.mContext = context.getApplicationContext();
        initListener();
    }

    private void initListener() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        this.bMN = (AudioManager) context.getSystemService("audio");
        if (h.fe(this.mContext).anD()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.mContext.registerReceiver(this.cOi, intentFilter);
        }
        if (h.fe(this.mContext).anC()) {
            Px();
            this.mContext.registerReceiver(this.bMT, new IntentFilter());
        }
    }

    public void release() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        try {
            if (h.fe(context).anD()) {
                this.mContext.unregisterReceiver(this.cOi);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (h.fe(this.mContext).anC()) {
                this.mContext.unregisterReceiver(this.bMT);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void Px() {
        this.bMO = (TelephonyManager) this.mContext.getSystemService("phone");
        this.bMO.listen(this.bMS, 32);
        try {
            this.bMP = (TelephonyManager) this.mContext.getSystemService("phone1");
            this.bMP.listen(this.bMS, 32);
        } catch (Exception unused) {
        }
        try {
            this.bMQ = (TelephonyManager) this.mContext.getSystemService("phone2");
            this.bMQ.listen(this.bMS, 32);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void anv() {
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ != null && this.cOh) {
            xmPlayerServiceAnZ.amL();
        }
        this.cOh = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Py() throws Throwable {
        XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
        if (xmPlayerServiceAnZ == null || !xmPlayerServiceAnZ.isPlaying()) {
            return;
        }
        this.cOh = true;
        xmPlayerServiceAnZ.fs(false);
    }

    public void and() {
        if (h.fe(this.mContext).anB()) {
            try {
                this.bMN.requestAudioFocus(this.bMU, 3, 2);
                XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
                if (xmPlayerServiceAnZ != null) {
                    xmPlayerServiceAnZ.fu(false);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void anw() {
        if (h.fe(this.mContext).anB()) {
            try {
                this.bMN.requestAudioFocus(this.bMU, 3, 1);
                XmPlayerService xmPlayerServiceAnZ = XmPlayerService.anZ();
                if (xmPlayerServiceAnZ != null) {
                    xmPlayerServiceAnZ.fu(false);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void anx() {
        if (h.fe(this.mContext).anB()) {
            this.bMN.abandonAudioFocus(this.bMU);
        }
    }

    public void fn(boolean z) {
        this.cOj = !z;
    }

    public void eW(boolean z) {
        this.bMR = z;
    }
}
