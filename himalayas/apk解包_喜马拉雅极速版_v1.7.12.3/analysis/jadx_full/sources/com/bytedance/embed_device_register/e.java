package com.bytedance.embed_device_register;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_bdtracker.bt;
import com.huawei.hms.api.HuaweiApiAvailability;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1185a = e.class.getSimpleName() + "#";
    private static volatile e aDe;
    private a aDf;
    private g.b aDg;

    public static void a(Context context, SharedPreferences sharedPreferences) {
        c.a("TrackerDr", f1185a + "init: ");
        c(context, sharedPreferences);
    }

    static e c(Context context, SharedPreferences sharedPreferences) {
        if (aDe == null) {
            synchronized (e.class) {
                if (aDe == null) {
                    aDe = new e(context, sharedPreferences);
                }
            }
        }
        return aDe;
    }

    private e(final Context context, final SharedPreferences sharedPreferences) {
        if (context == null || !a(context.getApplicationContext())) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        final h hVar = new h();
        d.a("TrackerDr-query-hms", new Runnable() { // from class: com.bytedance.embed_device_register.e.1
            /* JADX WARN: Type inference failed for: r2v4, types: [T, com.bytedance.embed_device_register.e$a$a] */
            /* JADX WARN: Type inference failed for: r2v6, types: [T, com.bytedance.embed_device_register.e$a$a] */
            @Override // java.lang.Runnable
            public void run() {
                String string = sharedPreferences.getString("oaid_req_id", "");
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                    sharedPreferences.edit().putString("oaid_req_id", string).apply();
                }
                int i = sharedPreferences.getInt("oaid_query_hms_times", 0);
                ?? AO = a.C0048a.aO(sharedPreferences.getString("oaid_last_success_query_oaid", ""));
                if (AO.b()) {
                    c.a("TrackerDr", e.f1185a + "fromJson.isOaidValid()=true, oaid=" + AO.us().b());
                    h<a.C0048a> hVar2 = hVar;
                    hVar2.f1194a = AO;
                    a(hVar2);
                }
                ?? Ar = e.this.ar(applicationContext);
                Ar.aQ(string).fg(i);
                sharedPreferences.edit().putInt("oaid_query_hms_times", i + 1).apply();
                if (!TextUtils.isEmpty(((a.C0048a) Ar).f1190a)) {
                    Ar.v(System.currentTimeMillis());
                    Ar.w(e.this.b(context));
                    sharedPreferences.edit().putString("oaid_last_success_query_oaid", Ar.us().b()).apply();
                    c.a("TrackerDr", e.f1185a + "saveOaid=" + Ar.us().b());
                    hVar.f1194a = Ar;
                }
                a(hVar);
            }

            private void a(final h<a.C0048a> hVar2) {
                if (hVar2.f1194a != null) {
                    d.a("TrackerDr-update", new Runnable() { // from class: com.bytedance.embed_device_register.e.1.1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.aDf = ((a.C0048a) hVar2.f1194a).us();
                            c.a("TrackerDr", e.f1185a + "update: " + e.this.aDf.b());
                            if (e.this.aDg != null) {
                                e.this.aDg.a(e.this.aDf);
                            }
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long b(Context context) {
        int i = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(HuaweiApiAvailability.SERVICES_PACKAGE, 0);
            if (packageInfo != null) {
                i = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return i;
    }

    void a(g.b bVar) {
        this.aDg = bVar;
    }

    @Nullable
    a us() {
        return this.aDf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public a.C0048a ar(Context context) {
        final a.C0048a c0048a = new a.C0048a();
        try {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(HuaweiApiAvailability.SERVICES_PACKAGE);
            context.bindService(intent, new ServiceConnection() { // from class: com.bytedance.embed_device_register.e.2
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    c.a("TrackerDr", e.f1185a + "onServiceConnected: ");
                    bt btVarA = bt.a.a(iBinder);
                    try {
                        try {
                            String strA = btVarA.a();
                            boolean zB = btVarA.b();
                            c0048a.aP(strA).aU(zB).v(System.currentTimeMillis()).u(SystemClock.elapsedRealtime() - jElapsedRealtime);
                            c.a("TrackerDr", e.f1185a + "oaid=" + strA + " isTrackLimited=" + zB);
                        } catch (RemoteException e) {
                            e.printStackTrace();
                            c0048a.aR(Log.getStackTraceString(e));
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    c.a("TrackerDr", e.f1185a + "onServiceDisconnected: ");
                }
            }, 1);
            countDownLatch.await();
        } catch (Throwable th) {
            th.printStackTrace();
            c0048a.aR(Log.getStackTraceString(th));
        }
        return new a.C0048a(c0048a);
    }

    static boolean a(Context context) {
        return d.a(context, HuaweiApiAvailability.SERVICES_PACKAGE);
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f1188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1189b;
        final boolean c;
        final long d;
        final long e;
        private final List<String> f;
        private final int g;
        private final long h;

        a(String str, String str2, boolean z, long j, long j2, List<String> list, int i, long j3) {
            this.f1188a = str;
            this.f1189b = str2;
            this.c = z;
            this.d = j;
            this.e = j2;
            this.f = Collections.unmodifiableList(new ArrayList(list));
            this.g = i;
            this.h = j3;
        }

        Map<String, String> a() {
            HashMap map = new HashMap();
            d.a(map, "id", this.f1188a);
            d.a(map, "is_track_limited", String.valueOf(this.c));
            d.a(map, "take_ms", String.valueOf(this.d));
            d.a(map, "req_id", this.f1189b);
            d.a(map, "hw_id_version_code", String.valueOf(this.h));
            return map;
        }

        String b() {
            return new JSONObject(a()).toString();
        }

        /* JADX INFO: renamed from: com.bytedance.embed_device_register.e$a$a, reason: collision with other inner class name */
        static class C0048a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f1190a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f1191b;
            private boolean c;
            private long d;
            private long e;
            private List<String> f;
            private int g;
            private long h;

            C0048a() {
                this.f = new CopyOnWriteArrayList();
            }

            C0048a(C0048a c0048a) {
                this.f = new CopyOnWriteArrayList();
                this.f1190a = c0048a.f1190a;
                this.f1191b = c0048a.f1191b;
                this.c = c0048a.c;
                this.d = c0048a.d;
                this.e = c0048a.e;
                this.f = new CopyOnWriteArrayList(c0048a.f);
                this.g = c0048a.g;
                this.h = c0048a.h;
            }

            @NonNull
            static C0048a aO(String str) {
                C0048a c0048a = new C0048a();
                if (TextUtils.isEmpty(str)) {
                    return c0048a;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("id");
                    String strOptString2 = jSONObject.optString("is_track_limited");
                    String strOptString3 = jSONObject.optString("take_ms");
                    String strOptString4 = jSONObject.optString("time");
                    return new C0048a().aP(strOptString).aU(Boolean.valueOf(strOptString2).booleanValue()).u(d.c(strOptString3, -1L)).v(d.c(strOptString4, -1L)).aQ(jSONObject.optString("req_id")).fg(d.a(jSONObject.optString("query_times"), -1)).w(d.c(jSONObject.optString("hw_id_version_code"), -1L));
                } catch (JSONException e) {
                    e.printStackTrace();
                    return c0048a;
                }
            }

            C0048a aP(String str) {
                this.f1190a = str;
                return this;
            }

            C0048a aQ(String str) {
                this.f1191b = str;
                return this;
            }

            C0048a aU(boolean z) {
                this.c = z;
                return this;
            }

            C0048a u(long j) {
                this.d = j;
                return this;
            }

            C0048a v(long j) {
                this.e = j;
                return this;
            }

            C0048a aR(String str) {
                this.f.add(str);
                return this;
            }

            C0048a fg(int i) {
                this.g = i;
                return this;
            }

            C0048a w(long j) {
                this.h = j;
                return this;
            }

            a us() {
                return new a(this.f1190a, this.f1191b, this.c, this.d, this.e, this.f, this.g, this.h);
            }

            boolean b() {
                return !TextUtils.isEmpty(this.f1190a);
            }
        }
    }
}
