package com.bytedance.embedapplog.a;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.embedapplog.AppLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class h extends c {
    private static final long[] aDQ = {60000};
    private final com.bytedance.embedapplog.b.i aDF;
    private final com.bytedance.embedapplog.d.b aDR;
    private long e;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return false;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return com.umeng.commonsdk.proguard.e.ao;
    }

    h(Context context, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.d.b bVar) {
        super(context);
        this.aDR = bVar;
        this.aDF = iVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        return this.e + 60000;
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        return aDQ;
    }

    @Override // com.bytedance.embedapplog.a.c
    public boolean d() {
        Bundle bundleC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVarUw = e.uw();
        if (kVarUw != null && (bundleC = kVarUw.c(jCurrentTimeMillis, 50000L)) != null) {
            AppLog.onEventV3("play_session", bundleC);
            AppLog.flush();
        }
        if (this.aDF.o() == 0) {
            return false;
        }
        JSONObject jSONObjectB = this.aDF.b();
        if (jSONObjectB != null) {
            boolean zQ = this.aDR.q(jSONObjectB);
            this.e = System.currentTimeMillis();
            return zQ;
        }
        com.bytedance.embedapplog.util.h.a(null);
        return false;
    }
}
