package com.bytedance.embedapplog.a;

import android.content.Context;
import com.bytedance.embedapplog.AppLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class i extends c {
    static final long[] aDQ = {60000, 60000, 60000, 120000, 120000, 120000, 180000, 180000};
    static final long[] aDS = {180000, 180000, 360000, 360000, 540000, 540000};
    private static final long[] aDT = {10000, 10000, 20000, 20000, 60000, 6000, 180000, 180000, 540000, 540000};
    private com.bytedance.embedapplog.b.i aDU;
    private k aDV;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return "r";
    }

    i(Context context, com.bytedance.embedapplog.b.i iVar, k kVar) {
        super(context);
        this.aDU = iVar;
        this.aDV = kVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        return this.aDU.p() + ((long) (this.aDV.c() ? 21600000 : 43200000));
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        switch (this.aDU.o()) {
            case 0:
                return aDT;
            case 1:
                return aDS;
            case 2:
                return aDQ;
            default:
                com.bytedance.embedapplog.util.h.a(null);
                return aDS;
        }
    }

    @Override // com.bytedance.embedapplog.a.c
    boolean d() throws Throwable {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectA = this.aDU.a();
        if (jSONObjectA != null) {
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("header", jSONObjectA);
            jSONObject.put("_gen_time", System.currentTimeMillis());
            JSONObject jSONObjectE = com.bytedance.embedapplog.c.a.e(com.bytedance.embedapplog.c.b.a(this.f1206a, this.aDU.a(), com.bytedance.embedapplog.c.a.uL().getRegisterUri(), true, AppLog.getIAppParam()), jSONObject);
            if (jSONObjectE == null) {
                return false;
            }
            return this.aDU.a(jSONObjectE, jSONObjectE.optString("device_id", ""), jSONObjectE.optString("install_id", ""), jSONObjectE.optString("ssid", ""));
        }
        com.bytedance.embedapplog.util.h.a(null);
        return false;
    }
}
