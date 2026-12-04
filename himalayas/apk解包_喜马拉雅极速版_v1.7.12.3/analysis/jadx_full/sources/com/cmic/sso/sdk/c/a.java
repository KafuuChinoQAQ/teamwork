package com.cmic.sso.sdk.c;

import com.cmic.sso.sdk.b.a.h;
import com.coloros.mcssdk.mode.CommandMessage;
import com.umeng.commonsdk.proguard.e;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CopyOnWriteArrayList<Throwable> f2734a = new CopyOnWriteArrayList<>();
    private String O;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2735b = null;
    private String c = null;
    private String d = null;
    private String e = null;
    private String f = null;
    private String g = null;
    private String h = null;
    private String i = null;
    private String j = null;
    private String k = null;
    private String l = null;
    private String m = null;
    private String n = null;
    private String o = null;
    private JSONArray p = null;
    private String q = null;
    private String r = null;
    private String s = null;
    private String t = null;
    private String u = null;
    private String v = null;
    private String w = null;
    private String x = null;
    private String y = null;
    private String z = null;
    private String A = null;
    private String B = null;
    private String C = null;
    private String D = null;
    private String E = null;
    private String F = null;
    private String G = null;
    private String H = null;
    private String I = null;
    private JSONObject J = null;
    private String K = null;
    private String L = null;
    private String M = null;
    private String N = null;

    public void A(String str) {
        this.B = str;
    }

    public void B(String str) {
        this.q = str;
    }

    public void C(String str) {
        this.u = str;
    }

    public void D(String str) {
        this.v = str;
    }

    public void E(String str) {
        this.o = str;
    }

    public void F(String str) {
        this.f2735b = str;
    }

    public void G(String str) {
        this.h = str;
    }

    public void H(String str) {
        this.s = str;
    }

    public void I(String str) {
        this.i = str;
    }

    public void J(String str) {
        this.k = str;
    }

    public void K(String str) {
        this.K = str;
    }

    public void L(String str) {
        this.e = str;
    }

    public void M(String str) {
        this.r = str;
    }

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("traceId", this.f2735b);
            jSONObject.put("requestTime", this.h);
            jSONObject.put("responseTime", this.i);
            jSONObject.put("requestType", this.k);
            jSONObject.put("loginType", this.o);
            jSONObject.put(CommandMessage.SDK_VERSION, this.e);
            jSONObject.put("networkType", this.r);
            jSONObject.put("networkClass", this.s);
            jSONObject.put("reqDevice", this.u);
            jSONObject.put("reqSystem", this.v);
            jSONObject.put("operatorType", this.q);
            jSONObject.put("simCardNum", this.B);
            jSONObject.put("exceptionStackTrace", this.p);
            jSONObject.put("appName", this.c);
            jSONObject.put("appVersion", this.d);
            jSONObject.put("wifiIPAddr", this.w);
            jSONObject.put("wifiMac", this.x);
            jSONObject.put("IPv4List", this.y);
            jSONObject.put("IPv6List", this.z);
            jSONObject.put("interfaceCode", this.m);
            jSONObject.put("interfaceType", this.l);
            jSONObject.put("interfaceElasped", this.n);
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.J);
            jSONObject.put("appid", this.K);
            jSONObject.put("imsi", this.F);
            jSONObject.put("imei", this.E);
            jSONObject.put("subimsi", this.H);
            jSONObject.put("subimei", this.G);
            jSONObject.put("brand", this.t);
            jSONObject.put("resultCode", this.I);
            jSONObject.put(e.Y, this.C);
            jSONObject.put("is_root", this.L);
            jSONObject.put("subiccid", this.D);
            jSONObject.put("deviceid", this.A);
            jSONObject.put("imsiState", this.M);
            jSONObject.put("transCode", this.N);
            jSONObject.put("elapsedTime", this.j);
            jSONObject.put("clientType", this.f);
            jSONObject.put("timeOut", this.g);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.O = str;
    }

    public void a(JSONArray jSONArray) {
        this.p = jSONArray;
    }

    public void a(JSONObject jSONObject) {
        this.J = jSONObject;
    }

    public void b(String str) {
        this.N = str;
    }

    public void c(String str) {
        this.M = str;
    }

    public void d(String str) {
        this.L = str;
    }

    public void e(String str) {
        this.I = str;
    }

    public void f(String str) {
        this.m = str;
    }

    public void g(String str) {
        this.n = str;
    }

    public void h(String str) {
        this.C = str;
    }

    public void i(String str) {
        this.G = str;
    }

    public void j(String str) {
        this.H = str;
    }

    public void k(String str) {
        this.D = str;
    }

    public void l(String str) {
        this.E = str;
    }

    public void m(String str) {
        this.F = str;
    }

    public void n(String str) {
        this.A = str;
    }

    public void o(String str) {
        this.y = str;
    }

    public void p(String str) {
        this.z = str;
    }

    public void q(String str) {
        this.t = str;
    }

    public void r(String str) {
        this.l = str;
    }

    public void t(String str) {
        this.j = str;
    }

    public void u(String str) {
        this.f = str;
    }

    public void v(String str) {
        this.g = str;
    }

    public void w(String str) {
        this.c = str;
    }

    public void x(String str) {
        this.d = str;
    }

    public void y(String str) {
        this.x = str;
    }

    public void z(String str) {
        this.w = str;
    }
}
