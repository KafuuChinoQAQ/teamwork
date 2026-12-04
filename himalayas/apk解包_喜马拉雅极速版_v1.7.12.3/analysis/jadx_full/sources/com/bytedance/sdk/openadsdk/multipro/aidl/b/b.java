package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.utils.h;

/* JADX INFO: loaded from: classes.dex */
public class b extends ICommonPermissionListener.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f2231a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h.a f2232b;

    public b(h.a aVar) {
        this.f2232b = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
    public void onGranted() throws RemoteException {
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f2232b != null) {
                    b.this.f2232b.a();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ICommonPermissionListener
    public void onDenied(final String str) throws RemoteException {
        a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.b.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f2232b != null) {
                    b.this.f2232b.a(str);
                }
            }
        });
    }

    private void a(Runnable runnable) {
        if (this.f2231a == null) {
            this.f2231a = new Handler(Looper.getMainLooper());
        }
        this.f2231a.post(runnable);
    }
}
