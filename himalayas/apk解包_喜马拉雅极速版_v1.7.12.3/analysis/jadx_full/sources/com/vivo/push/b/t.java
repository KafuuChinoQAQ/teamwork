package com.vivo.push.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f4267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f4268b;

    @Override // com.vivo.push.b.s, com.vivo.push.y
    public final String toString() {
        return "OnSetTagsCommand";
    }

    public t(int i) {
        super(i);
        this.f4267a = null;
        this.f4268b = null;
    }

    public final ArrayList<String> d() {
        return this.f4267a;
    }

    public final List<String> e() {
        return this.f4268b;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("content", this.f4267a);
        aVar.a("error_msg", this.f4268b);
    }

    @Override // com.vivo.push.b.s, com.vivo.push.y
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f4267a = aVar.b("content");
        this.f4268b = aVar.b("error_msg");
    }
}
