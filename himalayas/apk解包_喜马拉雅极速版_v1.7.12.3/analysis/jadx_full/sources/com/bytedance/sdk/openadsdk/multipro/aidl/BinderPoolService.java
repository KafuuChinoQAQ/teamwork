package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.c;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.f;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: loaded from: classes.dex */
public class BinderPoolService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Binder f2211a = new a();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        t.b("MultiProcess", "BinderPoolService has been created ! ");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        t.b("MultiProcess", "BinderPoolService onBind ! ");
        return this.f2211a;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        t.b("MultiProcess", "BinderPoolService is destroy ! ");
    }

    public static class a extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            t.c("MultiProcess", "queryBinder...........binderCode=" + i);
            switch (i) {
                case 0:
                    return f.a();
                case 1:
                    return e.a();
                case 2:
                    return c.a();
                case 3:
                    return b.a();
                case 4:
                    return d.a();
                default:
                    return null;
            }
        }
    }
}
