package com.bytedance.tea.crash.e.a;

import android.content.Context;
import com.bytedance.tea.crash.g.k;
import com.bytedance.tea.crash.h;

/* JADX INFO: loaded from: classes.dex */
class a extends c {
    a(Context context, b bVar, d dVar) {
        super(com.bytedance.tea.crash.c.ANR, context, bVar, dVar);
    }

    @Override // com.bytedance.tea.crash.e.a.c
    public com.bytedance.tea.crash.c.a a(com.bytedance.tea.crash.c.a aVar) {
        com.bytedance.tea.crash.c.a aVarA = super.a(aVar);
        com.bytedance.tea.crash.c.b bVarAv = com.bytedance.tea.crash.c.b.av(this.f2378b);
        bVarAv.a(h.vv().a());
        bVarAv.aY(h.vx().a());
        bVarAv.b(this.aGG.c());
        aVarA.a(bVarAv);
        aVarA.a("process_name", com.bytedance.tea.crash.g.a.d(this.f2378b));
        k.a(aVarA, bVarAv, this.aGq);
        return aVarA;
    }
}
