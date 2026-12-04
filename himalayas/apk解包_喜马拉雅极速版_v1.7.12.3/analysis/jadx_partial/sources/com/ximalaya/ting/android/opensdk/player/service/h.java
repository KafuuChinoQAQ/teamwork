package com.ximalaya.ting.android.opensdk.player.service;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static h cOm;
    private Context cKH;
    private boolean cOp = false;
    private boolean cOq = false;
    private boolean cOr = false;
    private float csO = 0.0f;
    private SharedPreferences mPreferences;
    private static byte[] cfI = new byte[0];
    private static boolean cOn = false;
    private static boolean cOo = true;

    private h(Context context) {
        this.cKH = context.getApplicationContext();
        init();
    }

    public static h fe(Context context) {
        if (cOm == null) {
            synchronized (cfI) {
                if (cOm == null) {
                    cOm = new h(context);
                }
            }
        }
        return cOm;
    }

    private void init() {
        this.mPreferences = this.cKH.getSharedPreferences("xmplayer_config", 0);
    }

    public boolean any() {
        return this.mPreferences.getBoolean("KEY_BREAKPOINT_RESUME", true);
    }

    public void fh(boolean z) {
        b(this.mPreferences.edit().putBoolean("KEY_BREAKPOINT_RESUME", z));
    }

    public boolean anz() {
        return this.mPreferences.getBoolean("KEY_USE_TRACK_HIGH_BITRATE", false);
    }

    protected boolean anA() {
        return this.mPreferences.getBoolean("KEY_USE_SYSTEM_PLAYER", false);
    }

    public boolean anB() {
        if (!this.cOp) {
            this.cOp = this.mPreferences.getBoolean("KEY_SDK_HANDLE_AUDIO_FOCUS", true);
        }
        return this.cOp;
    }

    public boolean anC() {
        if (!this.cOr) {
            this.cOr = this.mPreferences.getBoolean("KEY_SDK_HANDLE_PHONECOME_AUDIO_FOCUS", true);
        }
        return this.cOq;
    }

    public boolean anD() {
        if (!this.cOr) {
            this.cOr = this.mPreferences.getBoolean("KEY_SDK_HANDLE_HEADSET_PLUG_AUDIO_FOCUS", true);
        }
        return this.cOr;
    }

    public float anE() {
        float f = this.csO;
        if (f != 0.0f) {
            return f;
        }
        this.csO = this.mPreferences.getFloat("KEY_SDK_RECEVICE_AUDIO_FOCUS_TYPE_DUCK_VOLUME", 0.5f);
        return this.csO;
    }

    public boolean anF() {
        return this.mPreferences.getBoolean("OPENSDK_KEY_MEDIA_SESSION_BG_VIEW_SHOW", true);
    }

    public void fo(boolean z) {
        b(this.mPreferences.edit().putBoolean("OPENSDK_KEY_MEDIA_SESSION_BG_VIEW_SHOW", z));
    }

    @TargetApi(9)
    private void b(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT >= 9) {
            editor.apply();
        } else {
            editor.commit();
        }
    }
}
