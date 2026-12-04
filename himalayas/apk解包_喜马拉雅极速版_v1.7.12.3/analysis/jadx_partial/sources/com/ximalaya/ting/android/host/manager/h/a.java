package com.ximalaya.ting.android.host.manager.h;

import android.content.Context;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.c.e;
import com.ximalaya.ting.android.host.model.v.d;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static volatile a caH;
    private d caI;
    private boolean caJ = false;

    public static a Vj() {
        if (caH == null) {
            synchronized (a.class) {
                if (caH == null) {
                    caH = new a();
                }
            }
        }
        return caH;
    }

    public void ef(boolean z) {
        this.caJ = z;
    }

    public boolean Vk() {
        return this.caJ;
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.caI == null) {
            this.caI = new d();
        }
        this.caI.ageRange = dVar.ageRange;
        this.caI.gender = dVar.gender;
    }

    public boolean Vl() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        if (m.fr(myApplicationContext).getBoolean("has_user_interest", false)) {
            e.log("画像策略===:已经有画像了");
            return false;
        }
        long j = m.fr(myApplicationContext).getLong("last_interest_card_time_in_home", 0L);
        if (j == 0) {
            e.log("画像策略===:发起画像接口请求");
            return true;
        }
        boolean z = System.currentTimeMillis() - j >= 604800000;
        if (z) {
            e.log("画像策略===:距离上次时间超过7天，可以发起请求");
        } else {
            e.log("画像策略===:距离上次时间没有超过7天，不用发起请求");
        }
        return z;
    }

    public void Vm() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return;
        }
        e.log("画像策略===:保存本次画像弹出时间");
        m.fr(myApplicationContext).j("last_interest_card_time_in_home", System.currentTimeMillis());
    }

    public void Vn() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return;
        }
        e.log("画像策略===:保存用户之前已经存在画像");
        m.fr(myApplicationContext).j("has_user_interest", true);
    }

    public d Vo() {
        return this.caI;
    }
}
