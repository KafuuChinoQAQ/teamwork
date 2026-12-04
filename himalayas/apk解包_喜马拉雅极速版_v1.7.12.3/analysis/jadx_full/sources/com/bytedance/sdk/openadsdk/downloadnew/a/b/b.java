package com.bytedance.sdk.openadsdk.downloadnew.a.b;

import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.ss.android.a.a.b.f;
import com.ss.android.b.a.a.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static int a(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 0;
        }
    }

    private static int b(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 1;
        }
    }

    public static f.a a(String str, String str2) {
        f.a aVarDa = new f.a().cZ(str).bs(true).bt(h.b().j()).bv(!h.b().j()).da(d.f2043a);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            aVarDa.bu(true);
        }
        return aVarDa;
    }

    public static c.a a(String str, k kVar, JSONObject jSONObject) {
        if (kVar == null || kVar.K() == null) {
            return new c.a();
        }
        com.bytedance.sdk.openadsdk.core.e.b bVarK = kVar.K();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("open_ad_sdk_download_extra", a.a().a(str).b(jSONObject).a(kVar).b());
        } catch (Exception unused) {
        }
        c.a aVarDM = new c.a().Q(Long.valueOf(kVar.J()).longValue()).dI(bVarK.b()).dH(kVar.z() == null ? null : kVar.z().a()).dK(bVarK.c()).bJ(h.b().j()).bM(!h.b().j()).dG(bVarK.d()).dF(kVar.M()).y(jSONObject2).dM(d.f2043a);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            aVarDM.bL(true);
        }
        if (kVar.L() != null) {
            com.ss.android.a.a.c.b bVar = new com.ss.android.a.a.c.b();
            bVar.a(Long.valueOf(kVar.J()).longValue());
            bVar.d(kVar.M());
            bVar.b(kVar.L().a());
            bVar.c(kVar.G());
            if (kVar.L().c() != 2 || kVar.N() == 5 || kVar.N() == 15) {
                if (kVar.L().c() == 1) {
                    bVar.a(kVar.L().b());
                } else {
                    bVar.a(kVar.B());
                }
            }
            aVarDM.a(bVar);
        }
        return aVarDM;
    }

    public static com.ss.android.b.a.a.a.C0124a a(k kVar) {
        return new com.ss.android.b.a.a.a.C0124a().gu(b(kVar == null ? 1 : kVar.s())).gv(a(kVar == null ? 0 : kVar.t())).bz(true).bB(kVar != null && kVar.r()).bA(false).aW(kVar);
    }

    public static com.ss.android.b.a.a.b.a a(k kVar, String str) {
        return new com.ss.android.b.a.a.b.a().bD(true).bF(true).bE(true).bG(false).dq(str).dx("click_start").ds(str).dz("click_continue").dr(str).dy("click_pause").dE("download_failed").dw(str).dD("download_failed").dt(str).dA("click_install").du(str).dB("click_open").dv(str).dC("open_url_app").dp(str).dn(str).m3do(str);
    }
}
