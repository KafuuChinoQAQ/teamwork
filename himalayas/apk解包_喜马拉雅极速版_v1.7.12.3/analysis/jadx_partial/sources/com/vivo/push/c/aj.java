package com.vivo.push.c;

import com.tencent.bugly.CrashModule;

/* JADX INFO: loaded from: classes.dex */
final class aj extends com.vivo.push.v {
    aj(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.b.c cVar = (com.vivo.push.b.c) yVar;
        com.vivo.push.model.b bVarA = com.vivo.push.util.r.a(this.f4386a);
        if (bVarA == null) {
            com.vivo.push.p.a().a(cVar.h(), 1005, new Object[0]);
            return;
        }
        String strA = bVarA.a();
        if (bVarA.c()) {
            com.vivo.push.p.a().a(cVar.h(), CrashModule.MODULE_ID, new Object[0]);
            yVar = new com.vivo.push.b.e();
        } else {
            int iA = com.vivo.push.util.q.a(cVar);
            if (iA != 0) {
                com.vivo.push.p.a().a(cVar.h(), iA, new Object[0]);
                return;
            }
        }
        com.vivo.push.a.a.a(this.f4386a, strA, yVar);
    }
}
