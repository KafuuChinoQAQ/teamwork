package com.cmic.sso.sdk.b.a;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f2719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2720b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONArray f2721a;

        public JSONArray a() {
            return this.f2721a;
        }

        public void a(JSONArray jSONArray) {
            this.f2721a = jSONArray;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2723b;
        private String c;
        private String d;
        private String e;

        public String a() {
            return this.e;
        }

        public void a(String str) {
            this.e = str;
        }

        public String b() {
            return this.d;
        }

        public void b(String str) {
            this.d = str;
        }

        public String c() {
            return this.f2722a;
        }

        public void c(String str) {
            this.f2722a = str;
        }

        public String d() {
            return this.f2723b;
        }

        public void d(String str) {
            this.f2723b = str;
        }

        public String e() {
            return this.c;
        }

        public void e(String str) {
            this.c = str;
        }

        public String f() {
            return com.cmic.sso.sdk.utils.i.a(this.e + this.d + this.c + this.f2723b + "@Fdiwmxy7CBDDQNUI");
        }
    }

    @Override // com.cmic.sso.sdk.b.a.h
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("sign", this.f2719a.c());
            jSONObject2.put("msgid", this.f2719a.d());
            jSONObject2.put("systemtime", this.f2719a.e());
            jSONObject2.put("appid", this.f2719a.b());
            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, this.f2719a.a());
            jSONObject.put("header", jSONObject2);
            jSONObject3.put("log", this.f2720b.a());
            jSONObject.put("body", jSONObject3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(a aVar) {
        this.f2720b = aVar;
    }

    public void a(b bVar) {
        this.f2719a = bVar;
    }
}
