package com.bytedance.sdk.openadsdk.component.splash;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.w;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static void a(k kVar, int i) {
        int i2;
        switch (w.c(n.a())) {
            case 2:
                i2 = 2;
                break;
            case 3:
                i2 = 3;
                break;
            case 4:
                i2 = 1;
                break;
            case 5:
                i2 = 4;
                break;
            default:
                i2 = 0;
                break;
        }
        HashMap map = new HashMap();
        map.put("splash_show_type", Integer.valueOf(i));
        map.put("network_status", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.c.d.h(n.a(), kVar, "splash_ad", "network_type", map);
    }

    public static void a(AdSlot adSlot, boolean z, long j, long j2) {
        int i = z ? 2 : 1;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("available_type", Integer.valueOf(i));
            jSONObject.putOpt("creative_check_duration", Long.valueOf(j2));
            com.bytedance.sdk.openadsdk.f.a.a().n(com.bytedance.sdk.openadsdk.f.a.d.b().a(4).c(adSlot.getCodeId()).b(Long.valueOf(j).intValue()).b(jSONObject.toString()));
        } catch (Throwable unused) {
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.f.a.d dVar, String str) {
        com.bytedance.sdk.openadsdk.f.a.a().f(dVar.b(-7).g(g.a(-7)).i(str));
    }

    public static void a(long j, boolean z, boolean z2, k kVar, long j2, p pVar) {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (z) {
            str = z2 ? "load_video_success" : "load_video_error";
        } else {
            str = z2 ? "download_video_image_success" : "download_video_image_fail";
        }
        String message = (z2 || pVar == null || pVar.aFR == null) ? null : pVar.aFR.getMessage();
        if (z) {
            Map<String, Object> mapA = ah.a(z2, kVar, jElapsedRealtime, j2, message);
            mapA.put("splash_show_type", 1);
            com.bytedance.sdk.openadsdk.c.d.m(n.a(), kVar, "splash_ad", str, mapA);
        } else {
            Map<String, Object> mapB = ah.b(z2, kVar, jElapsedRealtime, j2, message);
            mapB.put("splash_show_type", 2);
            com.bytedance.sdk.openadsdk.c.d.l(n.a(), kVar, "splash_ad", str, mapB);
        }
    }

    public static void a(final com.bytedance.sdk.openadsdk.core.e.a aVar) {
        if (b(aVar)) {
            final k kVar = aVar.c().get(0);
            int iD = ah.d(kVar.M());
            r rVarW = kVar.w();
            if (rVarW != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strG = rVarW.g();
                if (strG == null) {
                    a(jElapsedRealtime, true, false, kVar, -1L, null);
                    return;
                }
                a(kVar, 1);
                String strJ = rVarW.j();
                if (TextUtils.isEmpty(strJ)) {
                    strJ = j.a(strG);
                }
                final String str = strJ;
                final File fileA = a(n.a(), a.a(n.a()).a(String.valueOf(iD), com.bytedance.sdk.openadsdk.multipro.b.b()), str);
                if (n.h().e(String.valueOf(iD)) && !w.d(n.a())) {
                    if (str == null || !fileA.exists()) {
                        return;
                    }
                    t.b("preLoadVideo", "非wifi环境，已缓存相同url的视频文件也是可以播放的");
                    a.a(n.a()).b(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                    return;
                }
                com.bytedance.sdk.openadsdk.g.e.a(n.a()).a(strG, new com.bytedance.sdk.a.b.b.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.c.1
                    @Override // com.bytedance.sdk.a.b.c.a
                    public void a(long j, long j2) {
                    }

                    @Override // com.bytedance.sdk.a.b.b.a
                    public File a(String str2) {
                        try {
                            File parentFile = fileA.getParentFile();
                            if (parentFile == null || !parentFile.exists()) {
                                return null;
                            }
                            return h.b().o().a(str, parentFile);
                        } catch (IOException e) {
                            t.e("SplashUtils", "datastoreGet throw IOException : " + e.toString());
                            return null;
                        }
                    }

                    @Override // com.bytedance.sdk.a.b.b.a
                    public void a(String str2, File file) {
                        if (file != null) {
                            a.a(n.a()).a(file);
                        }
                    }

                    @Override // com.bytedance.sdk.a.b.b.a
                    public File b(String str2) {
                        return fileA;
                    }

                    @Override // com.bytedance.sdk.a.d.p.a
                    public void a(p<File> pVar) {
                        if (pVar != null && pVar.f1294a != null) {
                            a.a(n.a()).b(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                            a.a(n.a()).a(new com.bytedance.sdk.openadsdk.core.e.n(aVar, kVar, null));
                            c.a(jElapsedRealtime, true, true, kVar, 0L, pVar);
                            return;
                        }
                        c.a(jElapsedRealtime, true, false, kVar, pVar == null ? -3L : pVar.h, pVar);
                    }

                    @Override // com.bytedance.sdk.a.d.p.a
                    public void b(p<File> pVar) {
                        c.a(jElapsedRealtime, true, false, kVar, pVar == null ? -2L : pVar.h, pVar);
                    }
                });
            }
        }
    }

    public static void a(k kVar) {
        if (kVar == null || kVar.u() == null) {
            return;
        }
        if (kVar.W() && kVar.C() != null && !kVar.C().isEmpty()) {
            for (com.bytedance.sdk.openadsdk.core.e.j jVar : kVar.C()) {
                if (!TextUtils.isEmpty(jVar.a())) {
                    com.bytedance.sdk.openadsdk.g.e.a(n.a()).f().a(jVar.a(), com.bytedance.sdk.openadsdk.g.a.b.a(), jVar.b(), jVar.c());
                }
            }
        }
        com.bytedance.sdk.openadsdk.core.e.j jVarZ = kVar.z();
        if (jVarZ == null || TextUtils.isEmpty(jVarZ.a())) {
            return;
        }
        com.bytedance.sdk.openadsdk.g.e.a(n.a()).f().a(jVarZ.a(), com.bytedance.sdk.openadsdk.g.a.b.a(), jVarZ.b(), jVarZ.c());
    }

    public static boolean a(com.bytedance.sdk.openadsdk.core.e.n nVar) {
        return (nVar == null || nVar.a() == null) ? false : true;
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.e.n nVar) {
        return (nVar.a() == null || !nVar.a().W() || nVar.b() == null || nVar.b().length == 0) ? false : true;
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.e.a aVar) {
        return (aVar == null || aVar.c() == null || aVar.c().isEmpty() || aVar.c().get(0) == null) ? false : true;
    }

    public static void a(Context context) {
        try {
            a.a(context).d();
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context) {
        try {
            a.a(context).e();
        } catch (Throwable unused) {
        }
    }

    public static File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
