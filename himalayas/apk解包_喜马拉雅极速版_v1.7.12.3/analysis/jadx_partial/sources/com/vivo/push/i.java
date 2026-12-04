package com.vivo.push;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrayList f4323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4324b;

    i(LocalAliasTagsManager localAliasTagsManager, ArrayList arrayList) {
        this.f4324b = localAliasTagsManager;
        this.f4323a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f4323a.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        if (this.f4324b.mSubscribeAppTagManager.delTags(hashSet)) {
            p.a().b(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, this.f4323a);
        }
    }
}
