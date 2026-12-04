package com.vivo.push.c;

/* JADX INFO: loaded from: classes.dex */
final class g extends aa {
    g(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.util.o.d("OnClearCacheTask", "delete push info " + this.f4386a.getPackageName());
        com.vivo.push.util.x.b(this.f4386a).a();
    }
}
