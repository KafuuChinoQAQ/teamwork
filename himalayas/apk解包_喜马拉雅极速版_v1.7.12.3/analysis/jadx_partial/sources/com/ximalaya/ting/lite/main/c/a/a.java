package com.ximalaya.ting.lite.main.c.a;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.lite.main.model.a.d;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private d dwt;
    private com.ximalaya.ting.lite.main.model.a.a dwu;

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.c.a.a$a, reason: collision with other inner class name */
    private static class C0305a {
        private static final a dwv = new a();
    }

    private a() {
    }

    public static a ayj() {
        return C0305a.dwv;
    }

    public String ayk() {
        if (this.dwt == null) {
            String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "qqGroupText", "");
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            try {
                this.dwt = (d) new Gson().fromJson(string, d.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        d dVar = this.dwt;
        return (dVar == null || !dVar.canShow) ? "" : this.dwt.qqText;
    }

    public com.ximalaya.ting.lite.main.model.a.a ayl() {
        String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "coinStatusV2", "");
        if (this.dwu == null) {
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            try {
                this.dwu = (com.ximalaya.ting.lite.main.model.a.a) new Gson().fromJson(string, com.ximalaya.ting.lite.main.model.a.a.class);
            } catch (Exception unused) {
            }
        }
        return this.dwu;
    }
}
