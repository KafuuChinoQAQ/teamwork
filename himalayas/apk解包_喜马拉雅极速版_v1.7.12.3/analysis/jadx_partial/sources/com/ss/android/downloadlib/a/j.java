package com.ss.android.downloadlib.a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {
    static boolean a(int i) {
        return i == 0 || i == 1;
    }

    static boolean b(int i) {
        return i == 2 || i == 1;
    }

    static boolean c(int i) {
        return i == 2;
    }

    static boolean a(com.ss.android.a.a.b.c cVar) {
        return cVar.n() && (cVar instanceof com.ss.android.b.a.a.c) && cVar.t() == 1;
    }

    static boolean e(com.ss.android.a.a.b.c cVar) {
        return cVar != null && cVar.t() == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.ss.android.a.a.c.d$a] */
    static void a(String str, long j, com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.b bVar) {
        ?? S;
        String str2 = null;
        try {
            S = cVar.s();
            try {
                if (S == 0) {
                    JSONObject jSONObject = new JSONObject();
                    str2 = "click_type";
                    jSONObject.putOpt("click_type", Long.valueOf(j));
                    S = jSONObject;
                } else {
                    JSONObject jSONObject2 = new JSONObject(cVar.s().toString());
                    str2 = "click_type";
                    jSONObject2.putOpt("click_type", Long.valueOf(j));
                    S = jSONObject2;
                }
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
            }
        } catch (JSONException e2) {
            e = e2;
            S = str2;
        }
        com.ss.android.a.a.c.d dVarCn = new com.ss.android.a.a.c.d.a().dk(!TextUtils.isEmpty(bVar.d()) ? bVar.d() : bVar.b()).dl(str).by(cVar.n()).O(cVar.b()).dm(cVar.o()).P(cVar.c()).w(S).aV(bVar.Ce()).y(cVar.Ch()).gt(1).bx(bVar.z()).Cn();
        if (bVar.z()) {
            k.CF().a(dVarCn);
        } else {
            k.CF().b(dVarCn);
        }
    }

    static void a(String str, String str2, Object obj, boolean z, com.ss.android.a.a.b.c cVar) {
        if (k.CF() == null) {
            return;
        }
        com.ss.android.a.a.c.d dVarCn = new com.ss.android.a.a.c.d.a().dk(str).dl(str2).by(cVar.n()).O(cVar.b()).dm(cVar.o()).P(cVar.c()).w(cVar.s()).gt(1).aV(obj).bx(z).Cn();
        if (z) {
            k.CF().a(dVarCn);
        } else {
            k.CF().b(dVarCn);
        }
    }

    public static void a(String str, String str2, boolean z, long j, String str3, long j2, int i, boolean z2) {
        if (k.CF() == null) {
            return;
        }
        com.ss.android.a.a.c.d dVarCn = new com.ss.android.a.a.c.d.a().dk(str).dl(str2).by(z).O(j).dm(str3).P(j2).gt(i).bx(z2).Cn();
        if (z2) {
            k.CF().a(dVarCn);
        } else {
            k.CF().b(dVarCn);
        }
    }

    public static void a(String str, String str2, boolean z, long j, String str3, long j2, JSONObject jSONObject, int i, boolean z2) {
        if (k.CF() == null) {
            return;
        }
        com.ss.android.a.a.c.d dVarCn = new com.ss.android.a.a.c.d.a().dk(str).dl(str2).by(z).O(j).dm(str3).P(j2).w(jSONObject).gt(i).bx(z2).Cn();
        if (z2) {
            k.CF().a(dVarCn);
        } else {
            k.CF().b(dVarCn);
        }
    }

    static void a(com.ss.android.a.a.b.c cVar, com.ss.android.a.a.b.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, cVar.a()).putOpt("ad_id", Long.valueOf(cVar.b())).putOpt("ext_value", Long.valueOf(cVar.c()));
            JSONObject jSONObjectS = cVar.s();
            if (jSONObjectS != null) {
                Iterator<String> itKeys = jSONObjectS.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectS.get(next));
                }
            }
            a("wap_stat", "app_download", (bVar == null || bVar.v() != 0) ? "browser" : bVar.b(), jSONObject, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(String str, String str2, String str3, JSONObject jSONObject, boolean z) {
        if (k.CF() == null) {
            return;
        }
        com.ss.android.a.a.c.d dVarCn = new com.ss.android.a.a.c.d.a().dj(str).dk(str2).dl(str3).P(0L).w(jSONObject).bx(z).Cn();
        if (z) {
            k.CF().a(dVarCn);
        } else {
            k.CF().b(dVarCn);
        }
    }

    private static void a(Context context, JSONObject jSONObject) {
        if (context == null || jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("label");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_json");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            a("wap_stat", "app_download", strOptString, jSONObjectOptJSONObject, false);
        } catch (Exception unused) {
        }
    }

    public static int a(boolean z, boolean z2, JSONObject jSONObject, com.ss.android.socialbase.appdownloader.e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.c()) || eVar.b() == null) {
            return 0;
        }
        a(eVar.b(), jSONObject);
        int iA = com.ss.android.socialbase.appdownloader.c.Da().a(eVar);
        if (z) {
            k.CH().a(eVar.b(), z2 ? "已开始下载，可在\"我的\"里查看管理" : "已开始下载", null, 0);
        }
        return iA;
    }

    public static long m(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return 0L;
        }
        try {
            String strY = cVar.y();
            if (!TextUtils.isEmpty(strY)) {
                return com.ss.android.downloadlib.d.h.d(new JSONObject(strY), "extra");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0L;
    }
}
