package com.huawei.hms.api.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.transport.DatagramTransport;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.huawei.hms.core.aidl.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends IMessageEntity> f2825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DatagramTransport.a f2826b;

    public f(Class<? extends IMessageEntity> cls, DatagramTransport.a aVar) {
        this.f2825a = cls;
        this.f2826b = aVar;
    }

    @Override // com.huawei.hms.core.aidl.d
    public void a(com.huawei.hms.core.aidl.b bVar) throws RemoteException {
        if (bVar == null || TextUtils.isEmpty(bVar.f2840a)) {
            com.huawei.hms.support.log.a.d("IPCCallback", "In call, URI cannot be empty.");
            throw new RemoteException();
        }
        com.huawei.hms.core.aidl.f fVarA = com.huawei.hms.core.aidl.a.a(bVar.c());
        ResponseHeader responseHeader = new ResponseHeader();
        fVarA.a(bVar.f2841b, responseHeader);
        IMessageEntity iMessageEntityA = null;
        if (bVar.b() > 0 && (iMessageEntityA = a()) != null) {
            fVarA.a(bVar.a(), iMessageEntityA);
        }
        this.f2826b.a(responseHeader.getStatusCode(), iMessageEntityA);
    }

    protected IMessageEntity a() {
        Class<? extends IMessageEntity> cls = this.f2825a;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            com.huawei.hms.support.log.a.d("IPCCallback", "In newResponseInstance, instancing exception." + e.getMessage());
            return null;
        }
    }
}
