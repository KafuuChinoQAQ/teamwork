package com.alipay.sdk.b;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.i.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static a aBE;
    private int r = 3500;
    private String s = "https://h5.m.taobao.com/mlapp/olist.html";
    private int t = 10;
    private boolean u = true;
    private boolean v = true;
    public boolean q = false;
    private List<C0043a> aBD = null;

    public int a() {
        int i = this.r;
        if (i < 1000 || i > 20000) {
            com.alipay.sdk.i.d.b("", "DynamicConfig::getJumpTimeout(default) >3500");
            return 3500;
        }
        com.alipay.sdk.i.d.b("", "DynamicConfig::getJumpTimeout >" + this.r);
        return this.r;
    }

    public boolean b() {
        return this.u;
    }

    public boolean c() {
        return this.v;
    }

    public String d() {
        return this.s;
    }

    public int e() {
        return this.t;
    }

    public List<C0043a> f() {
        return this.aBD;
    }

    public static a ud() {
        if (aBE == null) {
            aBE = new a();
            aBE.h();
        }
        return aBE;
    }

    private void h() {
        a(k.b(com.alipay.sdk.g.b.uh().b(), "alipay_cashier_dynamic_config", null));
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.r = jSONObject.optInt("timeout", 3500);
            this.s = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
            this.t = jSONObject.optInt("configQueryInterval", 10);
            this.aBD = C0043a.d(jSONObject.optJSONArray("launchAppSwitch"));
            this.u = jSONObject.optBoolean("scheme_pay_2", true);
            this.v = jSONObject.optBoolean("intercept_batch", true);
        } catch (Throwable th) {
            com.alipay.sdk.i.d.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timeout", a());
            jSONObject.put("tbreturl", d());
            jSONObject.put("configQueryInterval", e());
            jSONObject.put("launchAppSwitch", C0043a.s(f()));
            jSONObject.put("scheme_pay_2", b());
            jSONObject.put("intercept_batch", c());
            k.a(com.alipay.sdk.g.b.uh().b(), "alipay_cashier_dynamic_config", jSONObject.toString());
        } catch (Exception e) {
            com.alipay.sdk.i.d.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("st_sdk_config");
            if (jSONObjectOptJSONObject != null) {
                this.r = jSONObjectOptJSONObject.optInt("timeout", 3500);
                this.s = jSONObjectOptJSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
                this.t = jSONObjectOptJSONObject.optInt("configQueryInterval", 10);
                this.aBD = C0043a.d(jSONObjectOptJSONObject.optJSONArray("launchAppSwitch"));
                this.u = jSONObjectOptJSONObject.optBoolean("scheme_pay_2", true);
                this.v = jSONObjectOptJSONObject.optBoolean("intercept_batch", true);
            } else {
                com.alipay.sdk.i.d.d("msp", "config is null");
            }
        } catch (Throwable th) {
            com.alipay.sdk.i.d.a(th);
        }
    }

    public void a(Context context) {
        new Thread(new b(this, context)).start();
    }

    /* JADX INFO: renamed from: com.alipay.sdk.b.a$a, reason: collision with other inner class name */
    public static final class C0043a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1148b;
        public final String c;

        public C0043a(String str, int i, String str2) {
            this.f1147a = str;
            this.f1148b = i;
            this.c = str2;
        }

        public static C0043a n(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new C0043a(jSONObject.optString(com.umeng.analytics.pro.b.ad), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public static List<C0043a> d(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C0043a c0043aN = n(jSONArray.optJSONObject(i));
                if (c0043aN != null) {
                    arrayList.add(c0043aN);
                }
            }
            return arrayList;
        }

        public static JSONObject a(C0043a c0043a) {
            if (c0043a == null) {
                return null;
            }
            try {
                return new JSONObject().put(com.umeng.analytics.pro.b.ad, c0043a.f1147a).put("v", c0043a.f1148b).put("pk", c0043a.c);
            } catch (JSONException e) {
                com.alipay.sdk.i.d.a(e);
                return null;
            }
        }

        public static JSONArray s(List<C0043a> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<C0043a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(a(it.next()));
            }
            return jSONArray;
        }

        public String toString() {
            return String.valueOf(a(this));
        }
    }
}
