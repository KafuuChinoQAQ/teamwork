package com.cmic.sso.sdk.b.a;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f2715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2716b;
    private String c;

    public static class a {
        private String D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2717a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2718b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";
        private String g = "";
        private String h = "";
        private String i = "";
        private String j = "";
        private String k = "";
        private String l = "";
        private String m = "";
        private String n = "";
        private String o = "";
        private String p = "";
        private String q = "";
        private String r = "";
        private String s = "";
        private String t = "";
        private String u = "";
        private String v = "";
        private String w = "";
        private String x = "";
        private String y = "";
        private String z = "";
        private String A = "";
        private String B = "";
        private String C = "";

        private String x(String str) {
            return str == null ? "" : str;
        }

        public void a(String str) {
            this.B = str;
        }

        public void b(String str) {
            this.C = str;
        }

        public void c(String str) {
            this.x = x(str);
        }

        public void d(String str) {
            this.y = x(str);
        }

        public void e(String str) {
            this.f2717a = x(str);
        }

        public void f(String str) {
            this.f2718b = x(str);
        }

        public void g(String str) {
            this.c = x(str);
        }

        public void h(String str) {
            this.d = x(str);
        }

        public void i(String str) {
            this.e = x(str);
        }

        public void j(String str) {
            this.f = x(str);
        }

        public void k(String str) {
            this.g = x(str);
        }

        public void l(String str) {
            this.h = x(str);
        }

        public void m(String str) {
            this.i = x(str);
        }

        public void n(String str) {
            String strX = x(str);
            try {
                this.j = URLEncoder.encode(strX, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                this.j = strX;
            }
        }

        public void o(String str) {
            String strX = x(str);
            try {
                this.k = URLEncoder.encode(strX, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                this.k = strX;
            }
        }

        public void p(String str) {
            this.l = x(str);
        }

        public void q(String str) {
            this.m = x(str);
        }

        public void r(String str) {
            this.o = x(str);
        }

        public void s(String str) {
            this.p = x(str);
        }

        public void t(String str) {
            this.z = x(str);
        }

        public String toString() {
            return this.f2717a + "&" + this.f2718b + "&" + this.c + "&" + this.d + "&" + this.e + "&" + this.f + "&" + this.g + "&" + this.h + "&" + this.i + "&" + this.j + "&" + this.k + "&" + this.l + "&" + this.m + "&7.0&" + this.n + "&" + this.o + "&" + this.p + "&" + this.q + "&" + this.r + "&" + this.s + "&" + this.t + "&" + this.u + "&" + this.v + "&" + this.w + "&" + this.x + "&" + this.y + "&" + this.z + "&" + this.A + "&" + this.D + "&&" + this.B + "&" + this.C;
        }

        public void u(String str) {
            this.A = x(str);
        }

        public void v(String str) {
            this.D = x(str);
        }

        public String w(String str) {
            return com.cmic.sso.sdk.utils.i.a(this.f2718b + this.c + this.d + this.e + this.f + this.g + this.h + this.i + this.j + this.k + this.l + this.m + this.o + this.p + str + this.q + this.r + this.s + this.t + this.u + this.v + this.w + this.x + this.y + this.z + this.A + this.B + this.C);
        }
    }

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("encrypted", this.c);
            jSONObject.put("reqdata", com.cmic.sso.sdk.utils.a.a(this.f2716b, this.f2715a.toString()));
            com.cmic.sso.sdk.utils.g.a("GETpre", this.f2715a.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(a aVar) {
        this.f2715a = aVar;
    }

    public void a(String str) {
        this.f2716b = str;
    }

    public a b() {
        return this.f2715a;
    }

    public void b(String str) {
        this.c = str;
    }
}
