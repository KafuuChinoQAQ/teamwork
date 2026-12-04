package com.vivo.push;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f4336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4337b;

    n(LocalAliasTagsManager localAliasTagsManager, List list) {
        this.f4337b = localAliasTagsManager;
        this.f4336a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f4336a;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f4337b.mSubscribeAppAliasManager.setAliasSuccess((String) this.f4336a.get(0));
    }
}
