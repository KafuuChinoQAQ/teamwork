package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f4447a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f80a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f81a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f82a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, a> f83a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f84a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f85a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4449b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f86a = true;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f87b = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4448a = 1;

        public a(Context context) {
            this.f84a = context;
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f85a = jSONObject.getString(com.ximalaya.ting.android.hybridview.e.a.a.cIc);
                aVar.f4449b = jSONObject.getString("appToken");
                aVar.c = jSONObject.getString("regId");
                aVar.d = jSONObject.getString("regSec");
                aVar.f = jSONObject.getString("devId");
                aVar.e = jSONObject.getString("vName");
                aVar.f86a = jSONObject.getBoolean("valid");
                aVar.f87b = jSONObject.getBoolean("paused");
                aVar.f4448a = jSONObject.getInt("envType");
                aVar.g = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        private String a() {
            Context context = this.f84a;
            return com.xiaomi.push.g.m322a(context, context.getPackageName());
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, aVar.f85a);
                jSONObject.put("appToken", aVar.f4449b);
                jSONObject.put("regId", aVar.c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("devId", aVar.f);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f86a);
                jSONObject.put("paused", aVar.f87b);
                jSONObject.put("envType", aVar.f4448a);
                jSONObject.put("regResource", aVar.g);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m67a() {
            d.a(this.f84a).edit().clear().commit();
            this.f85a = null;
            this.f4449b = null;
            this.c = null;
            this.d = null;
            this.f = null;
            this.e = null;
            this.f86a = false;
            this.f87b = false;
            this.h = null;
            this.f4448a = 1;
        }

        public void a(int i) {
            this.f4448a = i;
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.l(this.f84a);
            this.e = a();
            this.f86a = true;
        }

        public void a(String str, String str2, String str3) {
            this.f85a = str;
            this.f4449b = str2;
            this.g = str3;
            SharedPreferences.Editor editorEdit = d.a(this.f84a).edit();
            editorEdit.putString(com.ximalaya.ting.android.hybridview.e.a.a.cIc, this.f85a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        public void a(boolean z) {
            this.f87b = z;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m68a() {
            return m69a(this.f85a, this.f4449b);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m69a(String str, String str2) {
            return TextUtils.equals(this.f85a, str) && TextUtils.equals(this.f4449b, str2) && !TextUtils.isEmpty(this.c) && !TextUtils.isEmpty(this.d) && (TextUtils.equals(this.f, com.xiaomi.push.i.l(this.f84a)) || TextUtils.equals(this.f, com.xiaomi.push.i.k(this.f84a)));
        }

        public void b() {
            this.f86a = false;
            d.a(this.f84a).edit().putBoolean("valid", this.f86a).commit();
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.l(this.f84a);
            this.e = a();
            this.f86a = true;
            this.h = str3;
            SharedPreferences.Editor editorEdit = d.a(this.f84a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f);
            editorEdit.putString("vName", a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        public void c(String str, String str2, String str3) {
            this.f85a = str;
            this.f4449b = str2;
            this.g = str3;
        }
    }

    private d(Context context) {
        this.f80a = context;
        c();
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static d m55a(Context context) {
        if (f4447a == null) {
            synchronized (d.class) {
                if (f4447a == null) {
                    f4447a = new d(context);
                }
            }
        }
        return f4447a;
    }

    private void c() {
        this.f81a = new a(this.f80a);
        this.f83a = new HashMap();
        SharedPreferences sharedPreferencesA = a(this.f80a);
        this.f81a.f85a = sharedPreferencesA.getString(com.ximalaya.ting.android.hybridview.e.a.a.cIc, null);
        this.f81a.f4449b = sharedPreferencesA.getString("appToken", null);
        this.f81a.c = sharedPreferencesA.getString("regId", null);
        this.f81a.d = sharedPreferencesA.getString("regSec", null);
        this.f81a.f = sharedPreferencesA.getString("devId", null);
        if (!TextUtils.isEmpty(this.f81a.f) && this.f81a.f.startsWith("a-")) {
            this.f81a.f = com.xiaomi.push.i.l(this.f80a);
            sharedPreferencesA.edit().putString("devId", this.f81a.f).commit();
        }
        this.f81a.e = sharedPreferencesA.getString("vName", null);
        this.f81a.f86a = sharedPreferencesA.getBoolean("valid", true);
        this.f81a.f87b = sharedPreferencesA.getBoolean("paused", false);
        this.f81a.f4448a = sharedPreferencesA.getInt("envType", 1);
        this.f81a.g = sharedPreferencesA.getString("regResource", null);
        this.f81a.h = sharedPreferencesA.getString("appRegion", null);
    }

    public int a() {
        return this.f81a.f4448a;
    }

    public a a(String str) {
        if (this.f83a.containsKey(str)) {
            return this.f83a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences sharedPreferencesA = a(this.f80a);
        if (!sharedPreferencesA.contains(str2)) {
            return null;
        }
        a aVarA = a.a(this.f80a, sharedPreferencesA.getString(str2, ""));
        this.f83a.put(str2, aVarA);
        return aVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m56a() {
        return this.f81a.f85a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m57a() {
        this.f81a.m67a();
    }

    public void a(int i) {
        this.f81a.a(i);
        a(this.f80a).edit().putInt("envType", i).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m58a(String str) {
        SharedPreferences.Editor editorEdit = a(this.f80a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f81a.e = str;
    }

    public void a(String str, a aVar) {
        this.f83a.put(str, aVar);
        a(this.f80a).edit().putString("hybrid_app_info_" + str, a.a(aVar)).commit();
    }

    public void a(String str, String str2, String str3) {
        this.f81a.a(str, str2, str3);
    }

    public void a(boolean z) {
        this.f81a.a(z);
        a(this.f80a).edit().putBoolean("paused", z).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m59a() {
        Context context = this.f80a;
        return !TextUtils.equals(com.xiaomi.push.g.m322a(context, context.getPackageName()), this.f81a.e);
    }

    public boolean a(String str, String str2) {
        return this.f81a.m69a(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m60a(String str, String str2, String str3) {
        a aVarA = a(str3);
        return aVarA != null && TextUtils.equals(str, aVarA.f85a) && TextUtils.equals(str2, aVarA.f4449b);
    }

    public String b() {
        return this.f81a.f4449b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m61b() {
        this.f81a.b();
    }

    public void b(String str) {
        this.f83a.remove(str);
        a(this.f80a).edit().remove("hybrid_app_info_" + str).commit();
    }

    public void b(String str, String str2, String str3) {
        this.f81a.b(str, str2, str3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m62b() {
        if (this.f81a.m68a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("Don't send message before initialization succeeded!");
        return false;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m63c() {
        return this.f81a.c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m64c() {
        return this.f81a.m68a();
    }

    public String d() {
        return this.f81a.d;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m65d() {
        return this.f81a.f87b;
    }

    public String e() {
        return this.f81a.g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m66e() {
        return !this.f81a.f86a;
    }

    public String f() {
        return this.f81a.h;
    }
}
