package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4322b;

    h(LocalAliasTagsManager localAliasTagsManager, String str) {
        this.f4322b = localAliasTagsManager;
        this.f4321a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4322b.mSubscribeAppAliasManager.delAlias(this.f4321a)) {
            p.a().b(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, this.f4321a);
        }
    }
}
