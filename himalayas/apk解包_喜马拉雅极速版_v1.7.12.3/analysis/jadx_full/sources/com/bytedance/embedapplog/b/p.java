package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class p extends c {
    private final h aEb;
    private final Context e;

    p(Context context, h hVar) {
        super(false, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        int i;
        String packageName = this.e.getPackageName();
        if (TextUtils.isEmpty(this.aEb.uJ())) {
            jSONObject.put("package", packageName);
        } else {
            if (com.bytedance.embedapplog.util.h.f1236b) {
                com.bytedance.embedapplog.util.h.a("has zijie pkg", null);
            }
            jSONObject.put("package", this.aEb.uJ());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            PackageInfo packageInfo = this.e.getPackageManager().getPackageInfo(packageName, 0);
            int i2 = packageInfo.versionCode;
            if (!TextUtils.isEmpty(this.aEb.uH())) {
                jSONObject.put("app_version", this.aEb.uH());
            } else {
                jSONObject.put("app_version", packageInfo.versionName);
            }
            if (!TextUtils.isEmpty(this.aEb.P())) {
                jSONObject.put("app_version_minor", this.aEb.P());
            } else {
                jSONObject.put("app_version_minor", "");
            }
            if (this.aEb.H() != 0) {
                jSONObject.put("version_code", this.aEb.H());
            } else {
                jSONObject.put("version_code", i2);
            }
            if (this.aEb.I() != 0) {
                jSONObject.put("update_version_code", this.aEb.I());
            } else {
                jSONObject.put("update_version_code", i2);
            }
            if (this.aEb.J() != 0) {
                jSONObject.put("manifest_version_code", this.aEb.J());
            } else {
                jSONObject.put("manifest_version_code", i2);
            }
            if (!TextUtils.isEmpty(this.aEb.G())) {
                jSONObject.put(ConstantCucc.APP_NAME, this.aEb.G());
            }
            if (!TextUtils.isEmpty(this.aEb.L())) {
                jSONObject.put("tweaked_channel", this.aEb.L());
            }
            if (packageInfo.applicationInfo == null || (i = packageInfo.applicationInfo.labelRes) <= 0) {
                return true;
            }
            jSONObject.put(com.umeng.commonsdk.proguard.e.r, this.e.getString(i));
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            com.bytedance.embedapplog.util.h.a(e);
            return false;
        }
    }
}
