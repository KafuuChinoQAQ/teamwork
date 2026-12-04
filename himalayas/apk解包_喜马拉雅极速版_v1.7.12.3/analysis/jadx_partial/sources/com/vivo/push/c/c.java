package com.vivo.push.c;

import com.vivo.push.cache.ClientConfigManagerImpl;

/* JADX INFO: loaded from: classes.dex */
final class c extends com.vivo.push.v {
    c(com.vivo.push.y yVar) {
        super(yVar);
    }

    @Override // com.vivo.push.v
    protected final void a(com.vivo.push.y yVar) {
        com.vivo.push.util.o.a(ClientConfigManagerImpl.getInstance(this.f4386a).isDebug());
    }
}
