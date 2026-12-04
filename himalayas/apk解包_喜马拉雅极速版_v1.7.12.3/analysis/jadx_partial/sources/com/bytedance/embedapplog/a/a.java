package com.bytedance.embedapplog.a;

import android.app.Application;
import com.bytedance.embedapplog.AppLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class a extends c {
    private final com.bytedance.embedapplog.b.h aDE;
    private final com.bytedance.embedapplog.b.i aDF;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1204b;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return "ab";
    }

    a(Application application, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.b.h hVar) {
        super(application);
        this.aDF = iVar;
        this.aDE = hVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        long jUC = this.aDE.uC();
        if (jUC < 600000) {
            jUC = 600000;
        }
        return this.f1204b + jUC;
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        return i.aDS;
    }

    @Override // com.bytedance.embedapplog.a.c
    boolean d() throws Throwable {
        JSONObject jSONObjectA = this.aDF.a();
        if (this.aDF.o() == 0 || jSONObjectA == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", this.aDF.a());
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("_gen_time", jCurrentTimeMillis);
        JSONObject jSONObjectH = com.bytedance.embedapplog.c.a.h(com.bytedance.embedapplog.c.b.a(this.f1206a, this.aDF.a(), com.bytedance.embedapplog.c.a.uL().getABConfigUri(), true, AppLog.getIAppParam()), jSONObject);
        if (jSONObjectH == null) {
            return false;
        }
        AppLog.getDataObserver().onRemoteAbConfigGet(!com.bytedance.embedapplog.util.i.b(AppLog.getAbConfig(), jSONObjectH), jSONObjectH);
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("getAbConfig " + jSONObjectH, null);
        }
        this.aDF.a(jSONObjectH);
        this.f1204b = jCurrentTimeMillis;
        return true;
    }
}
