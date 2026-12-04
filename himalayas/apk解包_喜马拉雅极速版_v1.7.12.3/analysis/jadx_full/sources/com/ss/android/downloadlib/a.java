package com.ss.android.downloadlib;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.ss.android.downloadlib.a.j;
import com.ss.android.downloadlib.a.k;
import com.ss.android.downloadlib.d.h;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.ss.android.b.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3150a = "a";
    private static a bcm;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f3151b = false;
    private Set<String> bcl = new CopyOnWriteArraySet();

    private void a(JSONObject jSONObject, com.ss.android.socialbase.downloader.f.c cVar, boolean z) {
    }

    private a() {
    }

    public static synchronized a Cs() {
        if (bcm == null) {
            bcm = new a();
        }
        return bcm;
    }

    public void b(final com.ss.android.b.a.b.a aVar) {
        if (aVar == null || aVar.a() <= 0) {
            return;
        }
        final String strValueOf = String.valueOf(aVar.a());
        c.CP().a(new Runnable() { // from class: com.ss.android.downloadlib.a.1
            @Override // java.lang.Runnable
            public void run() {
                k.a().getSharedPreferences("sp_ad_download_event", 0).edit().putString(strValueOf, aVar.m().toString()).apply();
            }
        });
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar, long j) {
        try {
            ContentValues contentValues = new ContentValues();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_url", cVar.j());
            jSONObject.put(ConstantCucc.APP_NAME, cVar.i());
            jSONObject.put("cur_bytes", cVar.Q());
            jSONObject.put("total_bytes", cVar.ED());
            jSONObject.put("chunk_count", cVar.Fr());
            jSONObject.put("network_quality", cVar.EE());
            jSONObject.put("download_time", cVar.ET());
            jSONObject.put("is_using_new", 1);
            contentValues.put("extra", jSONObject.toString());
            b(String.valueOf(j), contentValues);
        } catch (Exception unused) {
        }
    }

    public static void b(String str, ContentValues contentValues) {
        if (TextUtils.isEmpty(str) || contentValues == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = k.a().getSharedPreferences("sp_ad_download_event", 0);
            String string = sharedPreferences.getString(str, "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            com.ss.android.b.a.b.a aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string));
            if (aVarA.g()) {
                a(aVarA, contentValues);
                sharedPreferences.edit().putString(str, aVarA.m().toString()).apply();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void a(com.ss.android.b.a.b.a aVar, ContentValues contentValues) throws JSONException {
        if (aVar == null || contentValues == null) {
            return;
        }
        Long asLong = contentValues.getAsLong("ext_value");
        if (asLong != null && asLong.longValue() != 0) {
            aVar.b(asLong.longValue());
        }
        Long asLong2 = contentValues.getAsLong("ad_id");
        if (asLong2 != null && asLong2.longValue() != 0) {
            aVar.a(asLong2.longValue());
        }
        String asString = contentValues.getAsString("log_extra");
        if (!TextUtils.isEmpty(asString)) {
            aVar.b(asString);
        }
        String asString2 = contentValues.getAsString("package_name");
        if (!TextUtils.isEmpty(asString2)) {
            aVar.a(asString2);
        }
        Integer asInteger = contentValues.getAsInteger("force_update");
        boolean z = asInteger != null && asInteger.intValue() == 1;
        String asString3 = contentValues.getAsString("extra");
        if (TextUtils.isEmpty(asString3)) {
            return;
        }
        if (z) {
            aVar.a(new JSONObject(asString3));
            return;
        }
        JSONObject jSONObject = new JSONObject(asString3);
        h.d(aVar.h(), jSONObject);
        aVar.a(jSONObject);
    }

    public void b(long j, String str) {
        if (j <= 0) {
            return;
        }
        String strValueOf = String.valueOf(j);
        SharedPreferences sharedPreferences = k.a().getSharedPreferences("sp_ad_download_event", 0);
        if (TextUtils.isEmpty(sharedPreferences.getString(strValueOf, ""))) {
            return;
        }
        c.CP().a(new b(strValueOf, str, sharedPreferences));
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || this.bcl.contains(str2)) {
            return;
        }
        SharedPreferences sharedPreferences = k.a().getSharedPreferences("sp_ad_download_event", 0);
        String string = sharedPreferences.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            com.ss.android.b.a.b.a aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string));
            if (aVarA != null && TextUtils.equals(aVarA.d(), str2)) {
                aVarA.b(3L);
                j.a(k.m(), "install_finish", aVarA.g(), aVarA.a(), aVarA.f(), aVarA.b(), a(aVarA, b(str, str2), 3), 2, aVarA.l());
                sharedPreferences.edit().remove(str).apply();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(long j, int i, String str, long j2, com.ss.android.socialbase.downloader.f.c cVar) {
        com.ss.android.b.a.b.a aVarA;
        try {
            String string = k.a().getSharedPreferences("sp_ad_download_event", 0).getString(String.valueOf(j), "");
            if (TextUtils.isEmpty(string) || (aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string))) == null) {
                return;
            }
            JSONObject jSONObjectA = com.ss.android.b.a.b.a.a(aVarA);
            jSONObjectA.putOpt("download_time", Long.valueOf(j2));
            jSONObjectA.putOpt("fail_status", Integer.valueOf(i));
            if (!TextUtils.isEmpty(str)) {
                jSONObjectA.putOpt("fail_msg", str);
            }
            try {
                a(jSONObjectA, cVar, true);
                j.a(k.m(), "download_failed", aVarA.g(), j, aVarA.f(), aVarA.b(), jSONObjectA, 2, aVarA.l());
                return;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
    }

    public void a(long j) {
        com.ss.android.b.a.b.a aVarA;
        try {
            String string = k.a().getSharedPreferences("sp_ad_download_event", 0).getString(String.valueOf(j), "");
            if (TextUtils.isEmpty(string) || (aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string))) == null) {
                return;
            }
            c(aVarA);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(final String str, final long j) {
        if (k.h().optInt("check_hijack", 0) == 0 || TextUtils.isEmpty(str) || j <= 0) {
            return;
        }
        c.CP().a(new Runnable() { // from class: com.ss.android.downloadlib.a.2
            @Override // java.lang.Runnable
            public void run() {
                String strA = com.ss.android.downloadlib.d.a.a(str);
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                k.a().getSharedPreferences("sp_ttdownloader_md5", 0).edit().putString(String.valueOf(j), strA).apply();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.ss.android.b.a.b.a aVar) {
        if (aVar == null) {
            return;
        }
        a(aVar.h(), com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).gV((int) aVar.k()), false);
        j.a(k.m(), "download_finish", aVar.g(), aVar.a(), aVar.f(), aVar.b(), aVar.h(), 2, aVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.b.a.b.a aVar, SharedPreferences sharedPreferences) throws Throwable {
        String str;
        com.ss.android.b.a.b.a aVarA;
        com.ss.android.downloadlib.d.g.a(f3150a, "tryListenInstallFinishEvent start", null);
        if (aVar == null || aVar.a() <= 0 || sharedPreferences == null) {
            if (aVar == null) {
                str = "model is null";
            } else {
                str = "id:" + aVar.a();
            }
            com.ss.android.downloadlib.d.g.a(f3150a, "tryListenInstallFinishEvent value: " + str + ",return ", null);
            return;
        }
        String strValueOf = String.valueOf(aVar.a());
        if (TextUtils.isEmpty(aVar.d())) {
            sharedPreferences.edit().remove(strValueOf).apply();
            com.ss.android.downloadlib.d.g.a(f3150a, "tryListenInstallFinishEvent adId: " + strValueOf + ",packageName is empty ", null);
            return;
        }
        this.bcl.add(aVar.d());
        int i = 15;
        try {
            com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent start check: ", null);
            SystemClock.sleep(20000L);
            aVarA = aVar;
            while (i > 0) {
                try {
                    try {
                        aVarA = com.ss.android.b.a.b.a.A(new JSONObject(sharedPreferences.getString(strValueOf, "")));
                        if (h.d(aVarA)) {
                            com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent isInstalledApp start adId: " + strValueOf + ", packageName:" + aVarA.d(), null);
                            j.a(k.m(), "install_finish", aVarA.g(), aVarA.a(), aVarA.f(), aVarA.b(), a(aVarA, b(strValueOf, aVarA.d()), 0), 2, aVarA.l());
                            sharedPreferences.edit().remove(strValueOf).apply();
                            com.ss.android.downloadlib.a.d.b.a(aVarA, k.a());
                            com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent isInstalledApp end ", null);
                            break;
                        }
                        i--;
                        if (i == 0) {
                            com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent while retryCount == 0 ", null);
                            break;
                        }
                        SystemClock.sleep(20000L);
                    } catch (Throwable th) {
                        th = th;
                        com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent throwable: " + th.getMessage(), null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.bcl.remove(aVarA.d());
                    throw th;
                }
            }
            com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent while end ", null);
        } catch (Throwable th3) {
            th = th3;
            aVarA = aVar;
        }
        this.bcl.remove(aVarA.d());
        com.ss.android.downloadlib.d.g.c(f3150a, "tryListenInstallFinishEvent end", null);
    }

    private int b(String str, String str2) {
        if (k.h().optInt("check_hijack", 0) == 0) {
            return 0;
        }
        String string = k.a().getSharedPreferences("sp_ttdownloader_md5", 0).getString(str, null);
        String strB = com.ss.android.downloadlib.d.a.b(str2);
        return (TextUtils.isEmpty(string) || TextUtils.isEmpty(strB) || string.equals(strB)) ? 0 : 1;
    }

    @Override // com.ss.android.b.a.a
    public void a(int i) {
        com.ss.android.downloadlib.d.g.c(f3150a, "checkEventStatus mIsListeningInstallFinish:" + this.f3151b, null);
        if (this.f3151b) {
            return;
        }
        c.CP().a(new RunnableC0125a(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.android.b.a.b.a aVar, SharedPreferences.Editor editor, String str, int i) {
        com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent start key:" + str, null);
        if (aVar == null || editor == null || TextUtils.isEmpty(str)) {
            String str2 = aVar == null ? "null == model" : str;
            com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent " + str2 + ", return", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent now:" + jCurrentTimeMillis + ", download status: " + aVar.c() + ", model timestamp:" + aVar.e() + ", adid:" + aVar.a(), null);
        switch (aVar.c()) {
            case 1:
                com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_START_DOWNLOAD start", null);
                if (jCurrentTimeMillis - aVar.e() >= 259200000) {
                    editor.remove(str);
                    com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_START_DOWNLOAD remove", null);
                }
                com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_START_DOWNLOAD end", null);
                break;
            case 2:
                com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH start", null);
                if (jCurrentTimeMillis - aVar.e() >= 604800000) {
                    editor.remove(str);
                    com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH return romve", null);
                } else {
                    String strD = aVar.d();
                    com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH packageName:" + strD, null);
                    if (TextUtils.isEmpty(strD)) {
                        editor.remove(str);
                        com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH romve", null);
                    } else if (h.d(aVar)) {
                        j.a(k.m(), "install_finish", aVar.g(), aVar.a(), aVar.f(), aVar.b(), a(aVar, b(String.valueOf(aVar.a()), aVar.d()), i), 2, aVar.l());
                        editor.remove(str);
                        com.ss.android.downloadlib.a.d.b.a(aVar, k.a());
                        com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH isInstalledApp", null);
                    }
                    com.ss.android.downloadlib.d.g.c(f3150a, "trySendAndRefreshAdEvent STATUS_DOWNLOAD_FINISH end", null);
                }
                break;
        }
    }

    private class b implements Runnable {
        private final SharedPreferences aEe;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3156b;
        private final String c;

        public b(String str, String str2, SharedPreferences sharedPreferences) {
            this.f3156b = str;
            this.c = str2;
            this.aEe = sharedPreferences;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ss.android.b.a.b.a aVarA;
            try {
                com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable start adId:" + this.f3156b, null);
                a.this.f3151b = true;
                try {
                    String string = this.aEe.getString(this.f3156b, "");
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable value:" + string + ", adId:" + this.f3156b, null);
                    if (TextUtils.isEmpty(string)) {
                        com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable value is empty", null);
                        a.this.f3151b = false;
                        return;
                    }
                    aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string));
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable next", null);
                    if (aVarA == null) {
                        com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable model == null", null);
                        a.this.f3151b = false;
                        return;
                    }
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable model getPackageName: " + aVarA.d() + ", mPackageName:" + this.c, null);
                    if (TextUtils.isEmpty(aVarA.d()) && !TextUtils.isEmpty(this.c)) {
                        aVarA.a(this.c);
                    }
                    if (aVarA.c() == 1) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - aVarA.e() < 259200000) {
                            a.this.c(aVarA);
                            aVarA.a(2);
                            aVarA.c(jCurrentTimeMillis);
                            this.aEe.edit().putString(String.valueOf(this.f3156b), aVarA.m().toString()).apply();
                            a.this.a(aVarA, this.aEe);
                        } else {
                            this.aEe.edit().remove(String.valueOf(this.f3156b)).apply();
                        }
                    }
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable model getPackageName: " + aVarA.d() + ", mPackageName:" + this.c, null);
                    a.this.f3151b = false;
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable end ", null);
                } catch (JSONException e) {
                    e.printStackTrace();
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "SendAndListenAdEventRunnable exception:" + e.getMessage(), null);
                    aVarA = null;
                }
            } catch (Throwable th) {
                a.this.f3151b = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.ss.android.downloadlib.a$a, reason: collision with other inner class name */
    private class RunnableC0125a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3155b;

        public RunnableC0125a(int i) {
            this.f3155b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable start", null);
                SharedPreferences sharedPreferences = k.a().getSharedPreferences("sp_ad_download_event", 0);
                Map<String, ?> all = sharedPreferences.getAll();
                if (all != null && !all.isEmpty()) {
                    com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable map not empty", null);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String str = (String) entry.getValue();
                        com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable value:" + str, null);
                        if (TextUtils.isEmpty(str)) {
                            com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable map return" + str, null);
                            return;
                        }
                        com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable map next", null);
                        com.ss.android.b.a.b.a aVarA = com.ss.android.b.a.b.a.A(new JSONObject(str));
                        if (aVarA != null) {
                            com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable map trySendAndRefreshAdEvent", null);
                            a.this.a(aVarA, editorEdit, entry.getKey(), this.f3155b);
                        } else {
                            editorEdit.remove(entry.getKey());
                            com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable map model == null", null);
                        }
                    }
                    editorEdit.apply();
                }
            } catch (Exception e) {
                e.printStackTrace();
                com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable exception:" + e.getMessage(), null);
            }
            com.ss.android.downloadlib.d.g.c(a.f3150a, "CheckAdEventRunnable end", null);
        }
    }

    private JSONObject a(com.ss.android.b.a.b.a aVar, int i, int i2) {
        JSONObject jSONObject = null;
        try {
            if (aVar.h() == null) {
                JSONObject jSONObject2 = new JSONObject();
                if (i2 > -1) {
                    try {
                        jSONObject2.putOpt("scene", Integer.valueOf(i2));
                    } catch (JSONException e) {
                        e = e;
                        jSONObject = jSONObject2;
                        e.printStackTrace();
                    }
                }
                jSONObject = jSONObject2;
                jSONObject.put("hijack", i);
            } else {
                JSONObject jSONObject3 = new JSONObject(aVar.h().toString());
                if (i2 > -1) {
                    try {
                        jSONObject3.putOpt("scene", Integer.valueOf(i2));
                    } catch (JSONException e2) {
                        e = e2;
                        jSONObject = jSONObject3;
                        e.printStackTrace();
                    }
                }
                jSONObject = jSONObject3;
                jSONObject.put("hijack", i);
            }
        } catch (JSONException e3) {
            e = e3;
        }
        return jSONObject;
    }

    public void a(com.ss.android.downloadlib.a.c.b bVar, String str, String str2) {
        a(new com.ss.android.b.a.a.b.a().dt(str).dA(str2).Cp(), new com.ss.android.b.a.a.c.a().bH(true).Q(bVar.a()).dF(bVar.c()).R(bVar.b()).Cq());
    }

    public void a(com.ss.android.a.a.b.b bVar, com.ss.android.a.a.b.c cVar) {
        long jA;
        JSONObject jSONObject;
        boolean zG;
        String strF;
        long jB;
        String string = k.a().getSharedPreferences("sp_ad_download_event", 0).getString(String.valueOf(cVar.b()), "");
        try {
            String strH = bVar.h();
            com.ss.android.b.a.b.a aVarA = !TextUtils.isEmpty(string) ? com.ss.android.b.a.b.a.A(new JSONObject(string)) : null;
            String strP = bVar.p();
            if (TextUtils.isEmpty(strH)) {
                strH = bVar.a();
            }
            if (TextUtils.isEmpty(strP)) {
                strP = "click_install";
            }
            if (aVarA == null) {
                JSONObject jSONObjectS = cVar.s();
                if (jSONObjectS == null) {
                    jSONObjectS = new JSONObject();
                }
                long jB2 = cVar.b();
                boolean zN = cVar.n();
                strF = cVar.o();
                jB = cVar.c();
                jSONObject = jSONObjectS;
                zG = zN;
                jA = jB2;
            } else {
                JSONObject jSONObjectH = aVarA.h();
                if (jSONObjectH == null) {
                    jSONObjectH = new JSONObject();
                }
                jA = aVarA.a();
                jSONObject = jSONObjectH;
                zG = aVarA.g();
                strF = aVarA.f();
                jB = aVarA.b();
            }
            jSONObject.put("key_extra_check_install_tag", strH);
            jSONObject.put("key_extra_check_install_label", strP);
            j.a(strH, "install_window_show", zG, jA, strF, jB, jSONObject, 1, bVar.z());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(long j, int i) {
        com.ss.android.b.a.b.a aVarA;
        try {
            String string = k.a().getSharedPreferences("sp_ad_download_event", 0).getString(String.valueOf(j), "");
            if (TextUtils.isEmpty(string) || (aVarA = com.ss.android.b.a.b.a.A(new JSONObject(string))) == null) {
                return;
            }
            JSONObject jSONObjectA = com.ss.android.b.a.b.a.a(aVarA);
            jSONObjectA.putOpt("fail_security", Integer.valueOf(i));
            j.a(k.m(), "download_failed", aVarA.g(), j, aVarA.f(), aVarA.b(), jSONObjectA, 2, aVarA.l());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
