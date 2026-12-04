package com.ss.android.downloadlib.a;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3183a;
    private static com.ss.android.a.a.a.d bdd;
    private static com.ss.android.a.a.a.b bde;
    private static com.ss.android.a.a.a.i bdf;
    private static com.ss.android.a.a.a.e bdg;
    private static com.ss.android.a.a.a.f bdh;
    private static com.ss.android.a.a.a.g bdi;
    private static com.ss.android.a.a.c.a bdj;
    private static com.ss.android.a.a.a.a bdk;
    private static com.ss.android.a.a.a.c bdl;
    private static com.ss.android.a.a.a.j bdm;
    private static com.ss.android.a.a.a.h bdn;
    private static String m;

    public static String k() {
        return "1.9.5.1";
    }

    public static void a(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            throw new IllegalArgumentException("Context is null");
        }
        f3183a = context.getApplicationContext();
    }

    public static Context a() {
        Context context = f3183a;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static void b(com.ss.android.a.a.a.d dVar) {
        bdd = dVar;
    }

    public static void b(com.ss.android.a.a.a.i iVar) {
        bdf = iVar;
    }

    public static void b(com.ss.android.a.a.a.e eVar) {
        bdg = eVar;
    }

    public static void b(com.ss.android.a.a.a.f fVar) {
        bdh = fVar;
    }

    public static void b(com.ss.android.a.a.a.g gVar) {
        bdi = gVar;
        try {
            a(gVar.a());
            if (gVar.a().optInt("hook", 0) == 1) {
                com.ss.android.downloadlib.d.a.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(com.ss.android.a.a.c.a aVar) {
        bdj = aVar;
    }

    public static void b(com.ss.android.a.a.a.a aVar) {
        bdk = aVar;
    }

    public static com.ss.android.a.a.a.d CF() {
        return bdd;
    }

    public static com.ss.android.a.a.a.b CG() {
        if (bde == null) {
            bde = new com.ss.android.a.a.a.b() { // from class: com.ss.android.downloadlib.a.k.1
                @Override // com.ss.android.a.a.a.b
                public void a(Context context, com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.a aVar, com.ss.android.a.a.b.b bVar) {
                }

                @Override // com.ss.android.a.a.a.b
                public void a(Context context, com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.a aVar, com.ss.android.a.a.b.b bVar, String str) {
                }
            };
        }
        return bde;
    }

    public static com.ss.android.a.a.a.i CH() {
        if (bdf == null) {
            bdf = new com.ss.android.downloadlib.b.a();
        }
        return bdf;
    }

    public static com.ss.android.a.a.a.e CI() {
        return bdg;
    }

    public static com.ss.android.a.a.a.f CJ() {
        if (bdh == null) {
            bdh = new com.ss.android.downloadlib.b.b();
        }
        return bdh;
    }

    public static com.ss.android.a.a.a.j CK() {
        return bdm;
    }

    public static JSONObject h() {
        if (bdi == null) {
            bdi = new com.ss.android.a.a.a.g() { // from class: com.ss.android.downloadlib.a.k.2
                @Override // com.ss.android.a.a.a.g
                public JSONObject a() {
                    return new JSONObject();
                }
            };
        }
        return bdi.a();
    }

    public static com.ss.android.a.a.c.a CL() {
        if (bdj == null) {
            bdj = new com.ss.android.a.a.c.a.C0123a().Cl();
        }
        return bdj;
    }

    public static com.ss.android.a.a.a.a CM() {
        return bdk;
    }

    public static void a(String str) {
        com.ss.android.socialbase.appdownloader.c.Da().a(str);
    }

    public static com.ss.android.a.a.a.c CN() {
        return bdl;
    }

    public static String m() {
        if (TextUtils.isEmpty(m)) {
            String strOptString = h().optString("download_completed_event_tag");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = "embeded_ad";
            }
            m = strOptString;
        }
        return m;
    }

    public static boolean n() {
        return h().optInt("is_enable_start_install_again") == 1 || o();
    }

    public static boolean o() {
        return h().optInt("is_enable_start_install_again") == 2;
    }

    public static long p() {
        long jOptLong = h().optLong("start_install_interval");
        return jOptLong == 0 ? Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : jOptLong;
    }

    public static long q() {
        long jOptLong = h().optLong("next_install_min_interval");
        if (jOptLong == 0) {
            return 10000L;
        }
        return jOptLong;
    }

    private static void a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("download_notification_config")) {
            return;
        }
        String string = jSONObject.opt("download_notification_config").toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            com.ss.android.socialbase.appdownloader.c.Da().a(jSONObject2.optLong("min_resume_failed_interval_time"));
            com.ss.android.socialbase.appdownloader.c.Da().b(jSONObject2.optLong("min_resume_uninstall_interval_time"));
            com.ss.android.socialbase.appdownloader.c.Da().a(jSONObject2.optInt("max_resume_failed_notification_show_count"));
            com.ss.android.socialbase.appdownloader.c.Da().b(jSONObject2.optInt("max_resume_uninstall_notification_show_count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static com.ss.android.a.a.a.h CO() {
        return bdn;
    }
}
