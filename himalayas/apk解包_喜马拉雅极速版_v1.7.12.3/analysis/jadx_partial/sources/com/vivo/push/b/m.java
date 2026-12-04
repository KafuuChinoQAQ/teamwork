package com.vivo.push.b;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f4257a;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnListTagCommand";
    }

    public m() {
        super(8);
    }

    public final ArrayList<String> d() {
        return this.f4257a;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("tags_list", this.f4257a);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4257a = aVar.b("tags_list");
    }
}
