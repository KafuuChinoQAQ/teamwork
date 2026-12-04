package com.cmcm.cmgame.activity;

import android.text.TextUtils;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private static j aNA;
    private h aNy;

    public static j xK() {
        if (aNA == null) {
            synchronized (j.class) {
                if (aNA == null) {
                    aNA = new j();
                }
            }
        }
        return aNA;
    }

    private j() {
    }

    public void b() {
        String strE = com.cmcm.cmgame.gamedata.c.e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        if (this.aNy == null) {
            this.aNy = new h(strE);
        }
        this.aNy.a();
    }

    public boolean c(ViewGroup viewGroup, String str, String str2) {
        h hVar = this.aNy;
        if (hVar != null) {
            return hVar != null && hVar.b(viewGroup, str, str2);
        }
        String strE = com.cmcm.cmgame.gamedata.c.e();
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        this.aNy = new h(strE);
        this.aNy.a(viewGroup, str, str2);
        return true;
    }

    public void c() {
        h hVar = this.aNy;
        if (hVar != null) {
            hVar.b();
        }
    }
}
