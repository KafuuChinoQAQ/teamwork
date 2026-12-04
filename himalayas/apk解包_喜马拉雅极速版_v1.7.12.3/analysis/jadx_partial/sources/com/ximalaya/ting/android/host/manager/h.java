package com.ximalaya.ting.android.host.manager;

import android.content.Context;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.util.t;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static String bWf = "sp_key_home_permission_request_last_ts";
    private static volatile h bWg;
    private boolean bWh = false;

    public static h Su() {
        if (bWg == null) {
            synchronized (h.class) {
                if (bWg == null) {
                    bWg = new h();
                }
            }
        }
        return bWg;
    }

    public boolean Sv() {
        boolean z = m.fr(BaseApplication.getMyApplicationContext()).getBoolean("key_privacy_policy_agreed_new_v2", false);
        if (!t.ZE()) {
            return z;
        }
        m.fr(BaseApplication.getMyApplicationContext()).j("key_privacy_policy_agreed_new_v2", true);
        return true;
    }

    public void Sw() {
        this.bWh = true;
    }

    public boolean Sx() {
        return this.bWh;
    }

    public boolean Sy() {
        if (!Sv()) {
            return false;
        }
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return true;
        }
        return System.currentTimeMillis() - m.fr(myApplicationContext).getLong(bWf, 0L) >= 172800000;
    }

    public void Sz() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return;
        }
        m.fr(myApplicationContext).j(bWf, System.currentTimeMillis());
    }
}
