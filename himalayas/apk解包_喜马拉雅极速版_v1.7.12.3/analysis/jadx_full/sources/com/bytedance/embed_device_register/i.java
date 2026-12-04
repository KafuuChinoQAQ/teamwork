package com.bytedance.embed_device_register;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1195a = i.class.getSimpleName() + "#";
    private static volatile i aDs;
    private g.b aDg;
    private b aDt;

    public static void a(Context context, SharedPreferences sharedPreferences) {
        c.a("TrackerDr", f1195a + "init: ");
        f(context, sharedPreferences);
    }

    static i f(Context context, SharedPreferences sharedPreferences) {
        if (aDs == null) {
            synchronized (i.class) {
                if (aDs == null) {
                    aDs = new i(context, sharedPreferences);
                }
            }
        }
        return aDs;
    }

    private i(Context context, final SharedPreferences sharedPreferences) {
        if (context == null || !a.a()) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        final h hVar = new h();
        d.a(new Runnable() { // from class: com.bytedance.embed_device_register.i.1
            /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.embed_device_register.i$b] */
            /* JADX WARN: Type inference failed for: r1v5, types: [T, com.bytedance.embed_device_register.i$b] */
            @Override // java.lang.Runnable
            public void run() {
                String str;
                String string = sharedPreferences.getString("oaid_xiaomi_reqId", "");
                if (TextUtils.isEmpty(string)) {
                    String string2 = UUID.randomUUID().toString();
                    sharedPreferences.edit().putString("oaid_xiaomi_reqId", string2).apply();
                    str = string2;
                } else {
                    str = string;
                }
                int i = sharedPreferences.getInt("oaid_xiaomi_queryXiaomiTimes", 0);
                ?? AS = b.aS(sharedPreferences.getString("oaid_xiaomi_lastSuccessQueryOaid", ""));
                if (AS != 0 && AS.c()) {
                    c.a("TrackerDr", i.f1195a + "fromJson.isOaidValid()=true, oaid=" + AS.a());
                    h<b> hVar2 = hVar;
                    hVar2.f1194a = AS;
                    a(hVar2);
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                a aVar = new a(applicationContext);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                sharedPreferences.edit().putInt("oaid_xiaomi_queryXiaomiTimes", i + 1).apply();
                if (!TextUtils.isEmpty(aVar.f1198b)) {
                    ?? bVar = new b(aVar.f1197a, aVar.f1198b, aVar.c, aVar.d, str, System.currentTimeMillis(), jElapsedRealtime2);
                    sharedPreferences.edit().putString("oaid_xiaomi_lastSuccessQueryOaid", bVar.a()).apply();
                    c.a("TrackerDr", i.f1195a + "saveOaid=" + bVar.a());
                    hVar.f1194a = bVar;
                }
                a(hVar);
            }

            private void a(final h<b> hVar2) {
                if (hVar2.f1194a != null) {
                    d.a(new Runnable() { // from class: com.bytedance.embed_device_register.i.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            i.this.aDt = (b) hVar2.f1194a;
                            c.a("TrackerDr", i.f1195a + "update: " + i.this.aDt.a());
                            if (i.this.aDg != null) {
                                i.this.aDg.a(i.this.aDt);
                            }
                        }
                    });
                }
            }
        });
    }

    void a(g.b bVar) {
        this.aDg = bVar;
    }

    @Nullable
    b ut() {
        return this.aDt;
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f1199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1200b;
        final String c;
        final String d;
        final String e;
        final long f;
        private final long g;

        b(String str, String str2, String str3, String str4, String str5, long j, long j2) {
            this.f1199a = str;
            this.f1200b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = j;
            this.g = j2;
        }

        @Nullable
        static b aS(@Nullable String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new b(jSONObject.optString("udid", ""), jSONObject.optString("oaid", ""), jSONObject.optString("vaid", ""), jSONObject.optString("aaid", ""), jSONObject.optString("req_id", ""), jSONObject.optLong("last_success_query_oaid_time", -1L), jSONObject.optLong("take_ms", -1L));
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        @NonNull
        String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("udid", this.f1199a);
                jSONObject.put("oaid", this.f1200b);
                jSONObject.put("vaid", this.c);
                jSONObject.put("aaid", this.d);
                jSONObject.put("req_id", this.e);
                jSONObject.put("last_success_query_oaid_time", this.f);
                jSONObject.put("take_ms", this.g);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject.toString();
        }

        Map<String, String> b() {
            HashMap map = new HashMap();
            d.a(map, "id", this.f1200b);
            d.a(map, "udid", this.f1199a);
            d.a(map, "take_ms", String.valueOf(this.g));
            d.a(map, "req_id", this.e);
            return map;
        }

        boolean c() {
            return !TextUtils.isEmpty(this.f1200b);
        }
    }

    @SuppressLint({"PrivateApi"})
    static final class a {
        private static Class<?> aDw;
        private static Method aDx;
        private static Method aDy;
        private static Method aDz;
        private static Object e;
        private static Method i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f1197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1198b;
        final String c;
        final String d;

        static {
            try {
                aDw = Class.forName("com.android.id.impl.IdProviderImpl");
                e = aDw.newInstance();
                aDx = aDw.getMethod("getUDID", Context.class);
                aDy = aDw.getMethod("getOAID", Context.class);
                i = aDw.getMethod("getVAID", Context.class);
                aDz = aDw.getMethod("getAAID", Context.class);
                c.a("TrackerDr", i.f1195a + "oaid=" + aDy + " udid=" + aDx);
            } catch (Exception e2) {
                c.b(i.f1195a + "IdentifierManager", "reflect exception!", e2);
            }
        }

        a(Context context) {
            this.f1197a = a(context, aDx);
            this.f1198b = a(context, aDy);
            this.c = a(context, i);
            this.d = a(context, aDz);
        }

        static boolean a() {
            return (aDw == null || e == null) ? false : true;
        }

        private static String a(Context context, Method method) {
            Object obj = e;
            if (obj == null || method == null) {
                return null;
            }
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    return (String) objInvoke;
                }
                return null;
            } catch (Exception e2) {
                c.b(i.f1195a + "IdentifierManager", "invoke exception!", e2);
                return null;
            }
        }
    }
}
