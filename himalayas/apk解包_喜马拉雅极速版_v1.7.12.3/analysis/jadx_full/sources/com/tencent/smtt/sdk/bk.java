package com.tencent.smtt.sdk;

import com.tencent.tbs.video.interfaces.IUserStateChangedListener;

/* JADX INFO: loaded from: classes.dex */
class bk implements IUserStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bj f3759a;

    bk(bj bjVar) {
        this.f3759a = bjVar;
    }

    @Override // com.tencent.tbs.video.interfaces.IUserStateChangedListener
    public void onUserStateChanged() {
        this.f3759a.f3757a.c();
    }
}
