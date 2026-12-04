package com.cmic.sso.sdk.b.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2708b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.f2707a);
            jSONObject.put("interfacever", "4.0");
            jSONObject.put("sdkver", this.c);
            jSONObject.put("appid", this.d);
            jSONObject.put("expandparams", this.e);
            jSONObject.put("msgid", this.f);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, this.g);
            jSONObject.put("sign", this.i);
            jSONObject.put("keyid", this.h);
            jSONObject.put("apppackage", this.j);
            jSONObject.put("appsign", this.k);
            jSONObject.put("clienttype", this.l);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.k = str;
    }

    public void b(String str) {
        this.j = str;
    }

    public void c(String str) {
        this.f2707a = str;
    }

    public void d(String str) {
        this.c = str;
    }

    public void e(String str) {
        this.d = str;
    }

    public void f(String str) {
        this.f = str;
    }

    public void g(String str) {
        this.g = str;
    }

    public void h(String str) {
        this.i = str;
    }

    public void i(String str) {
        this.h = str;
    }

    public void j(String str) {
        this.f2708b = str;
    }

    public String k(String str) {
        return s(this.f2707a + this.c + this.d + this.f + this.h + this.g + str);
    }

    public String toString() {
        return a().toString();
    }
}
