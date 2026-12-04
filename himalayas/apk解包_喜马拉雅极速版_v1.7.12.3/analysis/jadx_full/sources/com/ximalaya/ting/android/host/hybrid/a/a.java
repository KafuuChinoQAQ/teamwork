package com.ximalaya.ting.android.host.hybrid.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.ximalaya.ting.android.host.MainApplication;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private b bMM;
    private AudioManager bMN;
    private TelephonyManager bMO;
    private TelephonyManager bMP;
    private TelephonyManager bMQ;
    private boolean bMR;
    private PhoneStateListener bMS;
    private BroadcastReceiver bMT;
    private AudioManager.OnAudioFocusChangeListener bMU;
    private Context mContext;

    public interface b {
        void PC();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.a.a$a, reason: collision with other inner class name */
    private static class C0210a {
        private static final a bMW = new a();
    }

    public static a Pw() {
        return C0210a.bMW;
    }

    public void a(b bVar) {
        this.bMM = bVar;
    }

    private a() {
        this.bMM = null;
        this.bMR = false;
        this.bMS = new PhoneStateListener() { // from class: com.ximalaya.ting.android.host.hybrid.a.a.1
            @Override // android.telephony.PhoneStateListener
            public void onCallStateChanged(int i, String str) {
                super.onCallStateChanged(i, str);
                switch (i) {
                    case 1:
                        a.this.Py();
                        break;
                    case 2:
                        a.this.Py();
                        break;
                }
            }
        };
        this.bMT = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.host.hybrid.a.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.intent.action.NEW_OUTGOING_CALL")) {
                    a.this.Py();
                    return;
                }
                switch (((TelephonyManager) context.getSystemService("phone")).getCallState()) {
                    case 1:
                        a.this.Py();
                        break;
                    case 2:
                        a.this.Py();
                        break;
                }
            }
        };
        this.bMU = new AudioManager.OnAudioFocusChangeListener() { // from class: com.ximalaya.ting.android.host.hybrid.a.a.3
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                if (a.this.bMM == null) {
                    return;
                }
                if (i == -1) {
                    if (a.this.bMR) {
                        a.this.bMR = false;
                        return;
                    }
                    a.this.bMM.PC();
                    if (a.this.bMN != null) {
                        a.this.bMN.abandonAudioFocus(a.this.bMU);
                        return;
                    }
                    return;
                }
                if (i != -2) {
                    if (i != 2 && i == 1) {
                    }
                } else {
                    a.this.bMM.PC();
                    if (a.this.bMN != null) {
                        a.this.bMN.abandonAudioFocus(a.this.bMU);
                    }
                }
            }
        };
        this.mContext = MainApplication.getMyApplicationContext();
        initListener();
    }

    private void initListener() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        this.bMN = (AudioManager) context.getSystemService("audio");
        Px();
        this.mContext.registerReceiver(this.bMT, new IntentFilter());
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
    public void Py() {
        b bVar = this.bMM;
        if (bVar != null) {
            bVar.PC();
        }
    }

    public void Pz() {
        this.bMN.requestAudioFocus(this.bMU, 3, 1);
    }

    public void PA() {
        AudioManager audioManager = this.bMN;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.bMU);
        }
    }
}
