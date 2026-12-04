package com.bytedance.embedapplog.b;

import android.annotation.SuppressLint;
import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class d extends c {
    d() {
        super(true, false);
    }

    @Override // com.bytedance.embedapplog.b.c
    @SuppressLint({"MissingPermission"})
    protected boolean q(JSONObject jSONObject) throws JSONException {
        jSONObject.put(com.umeng.commonsdk.proguard.e.w, "Android");
        jSONObject.put(com.umeng.commonsdk.proguard.e.x, Build.VERSION.RELEASE);
        jSONObject.put("os_api", Build.VERSION.SDK_INT);
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put(com.umeng.commonsdk.proguard.e.E, Build.BRAND);
        jSONObject.put(com.umeng.commonsdk.proguard.e.G, Build.MANUFACTURER);
        jSONObject.put("cpu_abi", Build.CPU_ABI);
        jSONObject.put("build_serial", Build.SERIAL);
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        jSONObject.put("build_serial", Build.getSerial());
        return true;
    }
}
