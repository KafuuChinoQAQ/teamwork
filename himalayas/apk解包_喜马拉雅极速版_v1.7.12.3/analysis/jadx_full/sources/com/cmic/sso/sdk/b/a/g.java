package com.cmic.sso.sdk.b.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2725b;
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

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authPageOut", this.f2725b);
            jSONObject.put("authPageIn", this.f2724a);
            jSONObject.put("auth2SMS", this.e);
            jSONObject.put("SMSIn", this.c);
            jSONObject.put("SMSOut", this.d);
            jSONObject.put("SMSClick", this.f);
            jSONObject.put("authPageReturn", this.g);
            jSONObject.put("authClickSuccess", this.i);
            jSONObject.put("timeOnAuthPage", this.j);
            jSONObject.put("authClickFailed", this.h);
            jSONObject.put("getSMSCodeFailed", this.k);
            jSONObject.put("getSMSCodeSuccess", this.l);
            jSONObject.put("SMSVerifyFailed", this.m);
            jSONObject.put("SMSVerifySuccess", this.n);
            jSONObject.put("timeOnSMSPage", this.o);
            jSONObject.put("authPrivacyState", this.p);
            jSONObject.put("SMSPageOut", this.r);
            jSONObject.put("SMSPageReturn", this.q);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.r = str;
    }

    public void b(String str) {
        this.q = str;
    }

    public void c(String str) {
        this.p = str;
    }

    public void d(String str) {
        this.h = str;
    }

    public void e(String str) {
        this.i = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(String str) {
        this.k = str;
    }

    public void h(String str) {
        this.l = str;
    }

    public void i(String str) {
        this.m = str;
    }

    public void j(String str) {
        this.n = str;
    }

    public void k(String str) {
        this.o = str;
    }

    public void l(String str) {
        this.g = str;
    }

    public void m(String str) {
        this.c = str;
    }

    public void n(String str) {
        this.e = str;
    }

    public void o(String str) {
        this.f2724a = str;
    }

    public void p(String str) {
        this.f2725b = str;
    }
}
