package com.cm.base.infoc.c;

import android.content.ContentValues;
import android.content.Context;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2509a;
    private ContentValues aKK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2510b;
    private Context c;

    public String a() {
        return "";
    }

    public byte xd() {
        return (byte) 1;
    }

    public b(Context context) {
        this.c = context;
    }

    public String b() {
        return com.cm.base.infoc.e.e.e(this.c);
    }

    public short xb() {
        return com.cm.base.infoc.e.e.aC(this.c);
    }

    public short xc() {
        return com.cm.base.infoc.e.e.aD(this.c);
    }

    public String e() {
        return com.cm.base.infoc.a.a();
    }

    public int f() {
        return com.cm.base.infoc.e.e.a(this.c);
    }

    public String g() {
        return this.f2509a;
    }

    public String h() {
        return com.cm.base.infoc.e.e.b(this.c);
    }

    public String i() {
        return com.cm.base.infoc.e.e.c();
    }

    public String j() {
        return com.cm.base.infoc.e.e.d();
    }

    public String l() {
        return this.c.getPackageName();
    }

    public String m() {
        return com.cm.base.infoc.e.e.b();
    }

    public short xe() {
        return (short) com.cm.base.infoc.e.e.a();
    }

    public String p() {
        return this.f2510b;
    }

    public int q() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public String r() {
        return com.cm.base.infoc.base.c.xa().g;
    }

    public void s() {
        this.aKK = null;
    }

    public ContentValues xf() {
        if (this.aKK == null) {
            this.aKK = new ContentValues();
            this.aKK.put("_cmid", a());
            this.aKK.put("_xaid", b());
            this.aKK.put("_mcc", Short.valueOf(xb()));
            this.aKK.put("_mnc", Short.valueOf(xc()));
            this.aKK.put("_version_sdk", e());
            this.aKK.put("_version_app", Integer.valueOf(f()));
            this.aKK.put("_channel", g());
            this.aKK.put("_language", h());
            this.aKK.put("_brand", i());
            this.aKK.put("_model", j());
            this.aKK.put("_timezone", k());
            this.aKK.put("_package", l());
            this.aKK.put("_osver", m());
            this.aKK.put("_os", Byte.valueOf(xd()));
            this.aKK.put("_api_level", Short.valueOf(xe()));
            this.aKK.put("_uid", p());
        }
        return this.aKK;
    }

    public String k() {
        return TimeZone.getDefault().getID();
    }
}
