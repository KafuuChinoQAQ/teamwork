package com.bytedance.embedapplog.b;

import android.content.Context;
import android.telephony.TelephonyManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class u extends c {
    private final h aEb;
    private final Context e;

    u(Context context, h hVar) {
        super(true, false);
        this.e = context;
        this.aEb = hVar;
    }

    @Override // com.bytedance.embedapplog.b.c
    protected boolean q(JSONObject jSONObject) {
        TelephonyManager telephonyManager = (TelephonyManager) this.e.getSystemService("phone");
        if (telephonyManager == null) {
            return false;
        }
        try {
            i.a(jSONObject, com.umeng.commonsdk.proguard.e.O, telephonyManager.getNetworkOperatorName());
            i.a(jSONObject, "mcc_mnc", telephonyManager.getNetworkOperator());
            i.a(jSONObject, "udid", this.aEb.S() ? com.bytedance.embedapplog.util.e.a(telephonyManager) : this.aEb.uI());
            return true;
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.a(e);
            return false;
        }
    }
}
