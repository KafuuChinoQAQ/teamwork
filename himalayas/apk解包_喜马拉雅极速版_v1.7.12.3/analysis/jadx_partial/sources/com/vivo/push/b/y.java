package com.vivo.push.b;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class y extends com.vivo.push.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, String> f4274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4275b;

    public y() {
        super(2012);
    }

    public y(long j) {
        this();
        this.f4275b = j;
    }

    public final void a(HashMap<String, String> map) {
        this.f4274a = map;
    }

    @Override // com.vivo.push.y
    public final void c(com.vivo.push.a aVar) {
        aVar.a("ReporterCommand.EXTRA_PARAMS", this.f4274a);
        aVar.a("ReporterCommand.EXTRA_REPORTER_TYPE", this.f4275b);
    }

    @Override // com.vivo.push.y
    public final void d(com.vivo.push.a aVar) {
        this.f4274a = (HashMap) aVar.c("ReporterCommand.EXTRA_PARAMS");
        this.f4275b = aVar.b("ReporterCommand.EXTRA_REPORTER_TYPE", this.f4275b);
    }

    @Override // com.vivo.push.y
    public final String toString() {
        return "ReporterCommand（" + this.f4275b + ")";
    }
}
