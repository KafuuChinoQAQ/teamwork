package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.transport.DatagramTransport;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class c implements DatagramTransport.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicBoolean f2848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f2849b;

    c(a aVar, AtomicBoolean atomicBoolean) {
        this.f2849b = aVar;
        this.f2848a = atomicBoolean;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
    public void a(int i, IMessageEntity iMessageEntity) {
        if (!this.f2848a.get()) {
            this.f2849b.a(i, iMessageEntity);
        }
        this.f2849b.f2845a.countDown();
    }
}
