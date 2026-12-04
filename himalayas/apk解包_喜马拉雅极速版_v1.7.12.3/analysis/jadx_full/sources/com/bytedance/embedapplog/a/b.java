package com.bytedance.embedapplog.a;

import android.content.Context;
import com.bytedance.embedapplog.AppLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class b extends c {
    private final com.bytedance.embedapplog.b.i aDG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1205b;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return "ac";
    }

    b(Context context, com.bytedance.embedapplog.b.i iVar) {
        super(context);
        this.aDG = iVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        return this.f1205b ? Long.MAX_VALUE : 0L;
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        return i.aDQ;
    }

    @Override // com.bytedance.embedapplog.a.c
    boolean d() {
        if (this.aDG.o() != 0) {
            JSONObject jSONObjectA = this.aDG.a();
            if (jSONObjectA != null) {
                this.f1205b = com.bytedance.embedapplog.c.a.f(com.bytedance.embedapplog.c.b.a(this.f1206a, this.aDG.a(), com.bytedance.embedapplog.c.a.uL().getActiveUri(), true, AppLog.getIAppParam()), jSONObjectA);
            } else {
                com.bytedance.embedapplog.util.h.a(null);
            }
        }
        return this.f1205b;
    }
}
