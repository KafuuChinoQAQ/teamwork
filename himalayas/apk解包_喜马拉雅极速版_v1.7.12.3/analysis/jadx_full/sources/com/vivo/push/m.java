package com.vivo.push;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f4330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4331b;

    m(LocalAliasTagsManager localAliasTagsManager, List list) {
        this.f4331b = localAliasTagsManager;
        this.f4330a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f4330a;
        if (list == null || list.size() <= 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = this.f4330a.iterator();
        while (it.hasNext()) {
            hashSet.add((String) it.next());
        }
        this.f4331b.mSubscribeAppTagManager.delTagsSuccess(hashSet);
    }
}
