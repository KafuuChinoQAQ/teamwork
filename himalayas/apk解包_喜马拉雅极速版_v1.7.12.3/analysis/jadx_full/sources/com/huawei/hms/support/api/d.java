package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.transport.DatagramTransport;

/* JADX INFO: loaded from: classes.dex */
class d implements DatagramTransport.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a.HandlerC0115a f2856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ResultCallback f2857b;
    final /* synthetic */ a c;

    d(a aVar, a.HandlerC0115a handlerC0115a, ResultCallback resultCallback) {
        this.c = aVar;
        this.f2856a = handlerC0115a;
        this.f2857b = resultCallback;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport.a
    public void a(int i, IMessageEntity iMessageEntity) {
        this.c.a(i, iMessageEntity);
        this.f2856a.a(this.f2857b, this.c.f2846b);
    }
}
