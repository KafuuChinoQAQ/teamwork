package com.xiaomi.push;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class gs extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4711a;

    gs(Context context) {
        this.f4711a = context;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        ArrayList arrayList;
        synchronized (gr.f445a) {
            arrayList = new ArrayList(gr.f447a);
            gr.f447a.clear();
        }
        gr.b(this.f4711a, arrayList);
    }
}
