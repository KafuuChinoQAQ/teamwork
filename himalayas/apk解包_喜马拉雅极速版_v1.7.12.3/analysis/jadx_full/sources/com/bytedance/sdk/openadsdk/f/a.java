package com.bytedance.sdk.openadsdk.f;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a.d;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import com.umeng.analytics.pro.b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f2049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f2050b = Executors.newFixedThreadPool(5);

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(d dVar) {
        return dVar == null;
    }

    private a() {
    }

    public static a a() {
        if (f2049a == null) {
            synchronized (a.class) {
                if (f2049a == null) {
                    f2049a = new a();
                }
            }
        }
        return f2049a;
    }

    public void a(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar);
    }

    public void b() {
        boolean zAlist = h.b().c().alist();
        boolean zIsCanUseLocation = h.b().c().isCanUseLocation();
        boolean zIsCanUseWriteExternal = h.b().c().isCanUseWriteExternal();
        boolean zIsCanUseWifiState = h.b().c().isCanUseWifiState();
        boolean zIsCanUsePhoneState = h.b().c().isCanUsePhoneState();
        JSONObject jSONObject = new JSONObject();
        int i = 1;
        try {
            jSONObject.put("access_fine_location", zIsCanUseLocation ? 1 : 0);
            jSONObject.put("applist", zAlist ? 1 : 0);
            jSONObject.put("external_storage", zIsCanUseWriteExternal ? 1 : 0);
            jSONObject.put("wifi_state", zIsCanUseWifiState ? 1 : 0);
            if (!zIsCanUsePhoneState) {
                i = 0;
            }
            jSONObject.put("phone_state", i);
        } catch (Throwable unused) {
        }
        n.j().a(d.b().a("sdk_permission").b(jSONObject.toString()), false);
    }

    public void b(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("outer_call");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void c(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("outer_call_send");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void d(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("outer_call_no_rsp");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void e(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("load_ad_duration_no_ad");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar);
    }

    public void f(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("load_creative_error");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void g(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("load_timeout");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void h(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("express_ad_render");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, int i) {
        com.bytedance.sdk.openadsdk.core.d dVarA = com.bytedance.sdk.openadsdk.core.d.a(n.a());
        int iB = dVarA.b(str, 0);
        boolean z = (iB & 2) == 0 || (iB & 1) != i;
        if (z) {
            dVarA.a(str, i + 2);
        }
        return z;
    }

    public void i(final d dVar) {
        if (o(dVar)) {
            return;
        }
        this.f2050b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.o(dVar) || !a.this.a(dVar.e(), 1)) {
                    return;
                }
                dVar.a("reg_creative");
                n.j().a(dVar);
            }
        });
    }

    public void j(final d dVar) {
        if (o(dVar)) {
            return;
        }
        this.f2050b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.o(dVar) || !a.this.a(dVar.e(), 0)) {
                    return;
                }
                dVar.a("no_reg_creative");
                n.j().a(dVar);
            }
        });
    }

    public void k(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("load_icon_error");
        n.j().a(dVar);
    }

    public void l(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("show_backup_endcard");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar);
    }

    public void m(d dVar) {
        if (o(dVar)) {
            return;
        }
        n.j().a(dVar);
    }

    public void n(d dVar) {
        if (o(dVar)) {
            return;
        }
        dVar.a("splash_creative_check");
        dVar.c(System.currentTimeMillis() / 1000);
        n.j().a(dVar, true);
    }

    public void a(boolean z, String[] strArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("if_sd", z ? 1 : 0);
            if (strArr != null && strArr.length > 0) {
                StringBuilder sb = new StringBuilder();
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                jSONObject.put("permission", sb.toString());
            }
        } catch (Throwable unused) {
        }
        n.j().a(d.b().a("download_permission").c(System.currentTimeMillis() / 1000).b(jSONObject.toString()));
    }

    public void a(final List<c> list, final k kVar) {
        if (list == null || list.size() == 0 || kVar == null) {
            return;
        }
        this.f2050b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (!n.h().t() || w.c(n.a()) == 4) {
                    n.f().a(a.this.b(list, kVar), 1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(List<c> list, k kVar) {
        if (list == null || list.size() == 0 || kVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("log_extra", kVar.M());
            jSONObject2.put("network_type", w.c(n.a()));
            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis() / 1000);
            jSONObject2.put("cid", kVar.J());
            jSONObject2.put("platform", "Android");
            jSONObject2.put("app", h.b().e());
            jSONObject2.put("device_id", i.a(n.a()));
            com.bytedance.sdk.openadsdk.utils.c cVarA = com.bytedance.sdk.openadsdk.utils.d.a(n.a());
            JSONObject jSONObject3 = new JSONObject();
            if (cVarA != null) {
                jSONObject3.put("longitude", cVarA.f2311b);
                jSONObject3.put("latitude", cVarA.f2310a);
            }
            jSONObject2.put("location", jSONObject3);
            JSONArray jSONArray = new JSONArray();
            for (c cVar : list) {
                if (cVar != null) {
                    jSONArray.put(cVar.a());
                }
            }
            jSONObject2.put(b.s, jSONArray);
            String strA = com.bytedance.sdk.openadsdk.core.a.a(ah.i(jSONObject2.toString()), com.bytedance.sdk.openadsdk.core.b.c());
            jSONObject.put("content", strA);
            t.e("StatsLogManager", "html content:" + strA);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
