package com.bytedance.sdk.openadsdk.core.i;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile f f1744b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1745a = Executors.newSingleThreadExecutor();

    public static f a() {
        if (f1744b == null) {
            synchronized (i.class) {
                if (f1744b == null) {
                    f1744b = new f();
                }
            }
        }
        return f1744b;
    }

    private f() {
    }

    public void b() {
        Executor executor = this.f1745a;
        if (executor != null) {
            executor.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (d()) {
            return;
        }
        try {
            wait(1000L);
        } catch (Exception unused) {
        }
        List<g> listL = n.h().L();
        if (listL != null) {
            for (int i = 0; i < listL.size(); i++) {
                g gVar = listL.get(i);
                if (gVar != null) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (gVar.f1747b != null && gVar.c != null && jCurrentTimeMillis - com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_push_time", gVar.c, 0L) > gVar.d * 1000) {
                            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_push_time", gVar.c, Long.valueOf(jCurrentTimeMillis));
                            Intent intent = new Intent();
                            intent.setAction(gVar.f1746a);
                            intent.setPackage(gVar.c);
                            n.a().startService(intent);
                            a(gVar, 1);
                        }
                    } catch (Throwable unused2) {
                        a(gVar, 0);
                    }
                }
            }
        }
    }

    public void a(g gVar, int i) {
        com.bytedance.sdk.openadsdk.f.a.d dVar = new com.bytedance.sdk.openadsdk.f.a.d();
        dVar.b(b(gVar, i));
        dVar.a("wk_status");
        dVar.e("2.8.0.2");
        dVar.c(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.f.a.a().m(dVar);
    }

    private String b(g gVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wk_status", i);
            jSONObject.put(Constants.APP_ID, com.bytedance.sdk.openadsdk.core.h.b().d());
            jSONObject.put("package_name", ah.d());
            jSONObject.put("geo", c());
            jSONObject.put("ad_sdk_version", "2.8.0.2");
            jSONObject.put(com.umeng.commonsdk.proguard.e.w, 1);
            jSONObject.put(com.umeng.commonsdk.proguard.e.x, Build.VERSION.RELEASE + "");
            jSONObject.put("ip", com.bytedance.sdk.openadsdk.utils.i.a(true));
            jSONObject.put("ua", ah.a());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("ad_package_name", gVar.c);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.ACTION, gVar.f1746a);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.cHJ, gVar.f1747b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private JSONObject c() {
        com.bytedance.sdk.openadsdk.utils.c cVarA = com.bytedance.sdk.openadsdk.utils.d.a(n.a());
        if (cVarA == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("latitude", cVarA.f2310a);
            jSONObject.put("longitude", cVarA.f2311b);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean d() {
        return TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.h.b().d());
    }
}
