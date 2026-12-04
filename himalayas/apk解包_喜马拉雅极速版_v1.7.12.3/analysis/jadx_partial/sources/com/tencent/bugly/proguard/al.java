package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class al extends k implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<ak> f3452b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<ak> f3453a = null;

    @Override // com.tencent.bugly.proguard.k
    public final void a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(j jVar) {
        jVar.a((Collection) this.f3453a, 0);
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(i iVar) {
        if (f3452b == null) {
            f3452b = new ArrayList<>();
            f3452b.add(new ak());
        }
        this.f3453a = (ArrayList) iVar.a(f3452b, 0, true);
    }
}
