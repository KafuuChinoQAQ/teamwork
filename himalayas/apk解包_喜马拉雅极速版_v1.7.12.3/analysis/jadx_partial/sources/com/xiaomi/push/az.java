package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class az implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4515a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.data.a f157a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.clientreport.processor.d f158a;

    public az(Context context, com.xiaomi.clientreport.data.a aVar, com.xiaomi.clientreport.processor.d dVar) {
        this.f4515a = context;
        this.f157a = aVar;
        this.f158a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.clientreport.processor.d dVar = this.f158a;
        if (dVar != null) {
            dVar.mo22a(this.f157a);
        }
    }
}
