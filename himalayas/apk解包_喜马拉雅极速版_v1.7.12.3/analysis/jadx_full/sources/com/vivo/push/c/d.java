package com.vivo.push.c;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class d extends aa {
    d(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.j jVar = (com.vivo.push.b.j) yVar;
        String strE = jVar.e();
        com.vivo.push.p.a().a(jVar.g(), jVar.h(), strE);
        if (TextUtils.isEmpty(jVar.g()) && !TextUtils.isEmpty(strE)) {
            com.vivo.push.p.a().a(strE);
        }
        com.vivo.push.w.b(new e(this, strE, jVar));
    }
}
