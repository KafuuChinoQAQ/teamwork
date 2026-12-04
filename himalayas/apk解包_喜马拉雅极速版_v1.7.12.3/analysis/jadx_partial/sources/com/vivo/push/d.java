package com.vivo.push;

/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f4314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LocalAliasTagsManager f4315b;

    d(LocalAliasTagsManager localAliasTagsManager, String str) {
        this.f4315b = localAliasTagsManager;
        this.f4314a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f4315b.mSubscribeAppAliasManager.setAlias(this.f4314a)) {
            p.a().a(LocalAliasTagsManager.DEFAULT_LOCAL_REQUEST_ID, this.f4314a);
        }
    }
}
