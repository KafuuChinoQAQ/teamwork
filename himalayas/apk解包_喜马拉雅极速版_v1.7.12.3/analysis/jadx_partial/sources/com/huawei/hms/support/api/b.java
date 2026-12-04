package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.transport.DatagramTransport;

/* JADX INFO: loaded from: classes.dex */
class b implements DatagramTransport.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f2847a;

    b(a aVar) {
        this.f2847a = aVar;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
    public void a(int i, IMessageEntity iMessageEntity) {
        this.f2847a.a(i, iMessageEntity);
        this.f2847a.f2845a.countDown();
    }
}
