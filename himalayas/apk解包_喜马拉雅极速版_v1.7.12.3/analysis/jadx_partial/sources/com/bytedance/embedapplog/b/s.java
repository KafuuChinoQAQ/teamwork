package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class s extends c {
    private final Context e;

    s(Context context) {
        super(true, false);
        this.e = context;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) throws JSONException {
        PackageInfo packageInfo;
        Signature signature;
        String strB = null;
        try {
            packageInfo = this.e.getPackageManager().getPackageInfo(this.e.getPackageName(), 64);
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.a(e);
            packageInfo = null;
        }
        if (packageInfo != null && packageInfo.signatures != null && packageInfo.signatures.length > 0 && (signature = packageInfo.signatures[0]) != null) {
            strB = com.bytedance.embedapplog.util.b.b(signature.toByteArray());
        }
        if (strB == null) {
            return true;
        }
        jSONObject.put("sig_hash", strB);
        return true;
    }
}
