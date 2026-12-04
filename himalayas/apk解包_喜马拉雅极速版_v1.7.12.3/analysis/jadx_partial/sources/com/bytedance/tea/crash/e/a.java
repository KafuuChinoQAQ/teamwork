package com.bytedance.tea.crash.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2375a;
    private com.bytedance.tea.crash.d aGD;
    private Map<String, Object> c;

    public a(Context context, com.bytedance.tea.crash.d dVar) {
        this.f2375a = context;
        this.aGD = dVar;
    }

    public Map<String, Object> a() {
        Map<String, Object> mapA = this.aGD.a();
        if (mapA == null) {
            mapA = new HashMap<>(4);
        }
        if (a(mapA)) {
            try {
                PackageInfo packageInfo = this.f2375a.getPackageManager().getPackageInfo(this.f2375a.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                mapA.put("version_name", packageInfo.versionName);
                mapA.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (mapA.get("update_version_code") == null) {
                    Object obj = packageInfo.applicationInfo.metaData != null ? packageInfo.applicationInfo.metaData.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = mapA.get("version_code");
                    }
                    mapA.put("update_version_code", obj);
                }
            } catch (Throwable unused) {
                mapA.put("version_name", com.bytedance.tea.crash.g.a.e(this.f2375a));
                mapA.put("version_code", Integer.valueOf(com.bytedance.tea.crash.g.a.f(this.f2375a)));
                if (mapA.get("update_version_code") == null) {
                    mapA.put("update_version_code", mapA.get("version_code"));
                }
            }
        }
        return mapA;
    }

    public Map<String, Object> b() {
        if (this.c == null) {
            this.c = this.aGD.g();
        }
        return this.c;
    }

    public static boolean a(Map<String, Object> map) {
        return map == null || map.isEmpty() || !((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey("version_code") && map.containsKey("update_version_code"));
    }

    public com.bytedance.tea.crash.d vl() {
        return this.aGD;
    }

    public String d() {
        return com.bytedance.tea.crash.g.a.d(this.f2375a);
    }

    public String e() {
        return this.aGD.b();
    }
}
