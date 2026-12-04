package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class ai extends k implements Cloneable {
    private static ArrayList<String> c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3446a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f3447b = null;

    @Override // com.tencent.bugly.proguard.k
    public final void a(StringBuilder sb, int i) {
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(j jVar) {
        jVar.a(this.f3446a, 0);
        ArrayList<String> arrayList = this.f3447b;
        if (arrayList != null) {
            jVar.a((Collection) arrayList, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.k
    public final void a(i iVar) {
        this.f3446a = iVar.b(0, true);
        if (c == null) {
            c = new ArrayList<>();
            c.add("");
        }
        this.f3447b = (ArrayList) iVar.a(c, 1, false);
    }
}
