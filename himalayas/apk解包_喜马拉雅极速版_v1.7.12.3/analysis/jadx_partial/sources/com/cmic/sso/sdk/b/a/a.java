package com.cmic.sso.sdk.b.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2706b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;

    public String a(String str, String str2) {
        return s(this.f2705a + this.f2706b + this.d + this.h + str2 + this.m + this.o + this.e + this.f + str);
    }

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.f2705a);
            jSONObject.put("sdkver", this.f2706b);
            jSONObject.put("sourceid", this.c);
            jSONObject.put("appid", this.d);
            jSONObject.put("msgid", this.e);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, this.f);
            jSONObject.put("btid", this.g);
            jSONObject.put("authtype", this.h);
            jSONObject.put("phonescrip", this.i);
            jSONObject.put("account", this.j);
            jSONObject.put("getScrip", this.r);
            jSONObject.put("passwd", this.k);
            jSONObject.put("capaids", this.q);
            jSONObject.put("enccnonce", this.l);
            jSONObject.put("clienttype", this.m);
            jSONObject.put("imsi", this.n);
            jSONObject.put("imei", this.o);
            jSONObject.put("interfacever", this.s);
            jSONObject.put("randomNum", this.t);
            jSONObject.put("sign", this.p);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.s = str;
    }

    public void b(String str) {
        this.t = str;
    }

    public void c(String str) {
        this.r = str;
    }

    public void d(String str) {
        this.f2705a = str;
    }

    public void e(String str) {
        this.f2706b = str;
    }

    public void f(String str) {
        this.d = str;
    }

    public void g(String str) {
        this.e = str;
    }

    public void h(String str) {
        this.f = str;
    }

    public void i(String str) {
        this.g = str;
    }

    public void j(String str) {
        this.h = str;
    }

    public void k(String str) {
        this.j = str;
    }

    public void l(String str) {
        this.k = str;
    }

    public void m(String str) {
        this.l = str;
    }

    public void n(String str) {
        this.m = str;
    }

    public void o(String str) {
        this.n = str;
    }

    public void p(String str) {
        this.o = str;
    }

    public void q(String str) {
        this.q = str;
    }

    public void r(String str) {
        this.p = str;
    }
}
