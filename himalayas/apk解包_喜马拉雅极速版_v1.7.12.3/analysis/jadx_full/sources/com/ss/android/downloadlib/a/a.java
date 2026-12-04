package com.ss.android.downloadlib.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a bcq;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.ss.android.a.a.c.b> f3157b = new HashMap();
    private Map<String, com.ss.android.downloadlib.a.c.a> c;

    public static a Ct() {
        if (bcq == null) {
            synchronized (a.class) {
                if (bcq == null) {
                    bcq = new a();
                }
            }
        }
        return bcq;
    }

    private a() {
    }

    private boolean b(String str) {
        return this.f3157b.containsKey(str);
    }

    public void a(String str, com.ss.android.a.a.c.b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.b())) {
            this.f3157b.put(str, bVar);
        } else {
            this.f3157b.remove(str);
        }
    }

    private com.ss.android.a.a.c.b dN(String str) {
        com.ss.android.a.a.c.b bVar = this.f3157b.get(str);
        if (bVar != null) {
            this.f3157b.remove(str);
        }
        return bVar;
    }

    public void a(Context context, String str) {
        com.ss.android.a.a.c.b bVarDN;
        if (!b(str) || (bVarDN = dN(str)) == null) {
            return;
        }
        try {
            b(bVarDN);
            com.ss.android.downloadlib.d.h.b(context, bVarDN.b(), str);
        } catch (com.ss.android.downloadlib.a.b.a e) {
            switch (e.a()) {
                case 1:
                case 2:
                    c(bVarDN);
                    k.CG().a(context, new com.ss.android.b.a.a.c.a().Q(bVarDN.d()).R(bVarDN.e()).a(new com.ss.android.a.a.c.b(bVarDN.b(), bVarDN.a(), bVarDN.c())).dF(bVarDN.f()).Cq(), null, null, e.c());
                    break;
                default:
                    d(bVarDN);
                    break;
            }
        }
    }

    private void b(com.ss.android.a.a.c.b bVar) {
        a(bVar, "deeplink_url_app");
    }

    private void c(com.ss.android.a.a.c.b bVar) {
        a(bVar, "deeplink_open_success");
    }

    public void a(String str, long j) {
        try {
            if (this.f3157b != null && this.f3157b.size() > 0 && !b(str)) {
                for (Map.Entry<String, com.ss.android.a.a.c.b> entry : this.f3157b.entrySet()) {
                    String key = entry.getKey();
                    com.ss.android.a.a.c.b value = entry.getValue();
                    if (value != null && j == value.d()) {
                        if (TextUtils.equals(str, key)) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(str, key);
                        a(value, "deeplink_open_fail_for_packagename_no_match", jSONObject);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void d(com.ss.android.a.a.c.b bVar) {
        a(bVar, "deeplink_open_fail");
    }

    private void a(com.ss.android.a.a.c.b bVar, String str) {
        if (bVar == null) {
            return;
        }
        com.ss.android.b.a.b.a aVarU = com.ss.android.downloadlib.d.d.U(bVar.d());
        j.a("embeded_ad", str, true, bVar.d(), bVar.f(), bVar.e(), aVarU != null ? aVarU.h() : null, 2, false);
    }

    private void a(com.ss.android.a.a.c.b bVar, String str, JSONObject jSONObject) {
        if (bVar == null) {
            return;
        }
        j.a("embeded_ad", str, true, bVar.d(), bVar.f(), bVar.e(), jSONObject, 2, false);
    }

    public void a(long j, long j2, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        if (this.c == null) {
            this.c = new HashMap();
        }
        this.c.put(str3, new com.ss.android.downloadlib.a.c.a(0L, j, j2, str3, str2, str, ""));
    }

    public void a(String str) {
        if (this.c == null || TextUtils.isEmpty(str) || !this.c.containsKey(str)) {
            return;
        }
        com.ss.android.downloadlib.a.c.a aVarRemove = this.c.remove(str);
        aVarRemove.a();
        com.ss.android.downloadlib.a.a.a.Cu().a(aVarRemove);
        a(aVarRemove);
        this.c.remove(str);
    }

    private void a(com.ss.android.downloadlib.a.c.a aVar) {
        if (aVar.f3166b > 0) {
            com.ss.android.b.a.b.a aVarU = com.ss.android.downloadlib.d.d.U(aVar.f3166b);
            JSONObject jSONObjectH = aVarU != null ? aVarU.h() : new JSONObject();
            try {
                jSONObjectH.putOpt("scene", 4);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            j.a(k.m(), "install_finish", true, aVar.f3166b, aVar.f, aVar.c, jSONObjectH, 2, false);
        }
    }
}
