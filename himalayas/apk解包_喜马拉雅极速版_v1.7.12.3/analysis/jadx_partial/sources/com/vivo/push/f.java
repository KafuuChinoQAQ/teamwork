package com.vivo.push;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrayList f4318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4319b;

    f(LocalAliasTagsManager localAliasTagsManager, ArrayList arrayList) {
        this.f4319b = localAliasTagsManager;
        this.f4318a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f4318a.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        if (this.f4319b.mSubscribeAppTagManager.setTags(hashSet)) {
            p.a().a(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, this.f4318a);
        }
    }
}
