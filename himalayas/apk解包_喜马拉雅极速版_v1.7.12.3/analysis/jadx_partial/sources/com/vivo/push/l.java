package com.vivo.push;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f4328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4329b;

    l(LocalAliasTagsManager localAliasTagsManager, List list) {
        this.f4329b = localAliasTagsManager;
        this.f4328a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f4328a;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f4329b.mSubscribeAppAliasManager.delAliasSuccess((String) this.f4328a.get(0));
    }
}
