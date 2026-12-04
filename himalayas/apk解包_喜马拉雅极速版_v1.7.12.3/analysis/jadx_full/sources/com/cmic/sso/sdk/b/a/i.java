package com.cmic.sso.sdk.b.a;

import com.cmic.sso.sdk.utils.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2726a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2727b = "";
    private String c = "";
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private String h = "";
    private String i = "";
    private String j = "";
    private String k;
    private String l;

    public String a(String str, String str2, n nVar) {
        return nVar.a((this.f2726a + this.f2727b + this.d + this.e + this.c + this.h + str2 + str).getBytes());
    }

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.f2726a);
            jSONObject.put("sdkver", this.f2727b);
            jSONObject.put("appid", this.c);
            jSONObject.put("msgid", this.d);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, this.e);
            jSONObject.put("sourceid", this.f);
            jSONObject.put("msgtype", this.g);
            jSONObject.put("phonenumber", this.h);
            jSONObject.put("enccnonce", this.i);
            jSONObject.put("interfacever", this.l);
            jSONObject.put("sign", this.j);
            jSONObject.put("expandparams", this.k);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.l = str;
    }

    public void b(String str) {
        this.f2726a = str;
    }

    public void c(String str) {
        this.f2727b = str;
    }

    public void d(String str) {
        this.c = str;
    }

    public void e(String str) {
        this.d = str;
    }

    public void f(String str) {
        this.e = str;
    }

    public void g(String str) {
        this.g = str;
    }

    public void h(String str) {
        this.h = str;
    }

    public void i(String str) {
        this.i = str;
    }

    public void j(String str) {
        this.j = str;
    }
}
