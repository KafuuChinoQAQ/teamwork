package com.vivo.push;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f4316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4317b;

    e(LocalAliasTagsManager localAliasTagsManager, List list) {
        this.f4317b = localAliasTagsManager;
        this.f4316a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f4316a;
        if (list == null || list.size() <= 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.f4316a.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        this.f4317b.mSubscribeAppTagManager.setTagsSuccess(hashSet);
    }
}
