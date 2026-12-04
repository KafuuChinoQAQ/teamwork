package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IBinderPool f2213b;
    private CountDownLatch d;
    private final Object e = new Object();
    private long f = 0;
    private ServiceConnection g = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            t.c("MultiProcess", "BinderPool......onServiceDisconnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            a.this.f2213b = IBinderPool.Stub.asInterface(iBinder);
            try {
                a.this.f2213b.asBinder().linkToDeath(a.this.h, 0);
            } catch (RemoteException e) {
                t.c("MultiProcess", "onServiceConnected throws :", e);
            }
            a.this.d.countDown();
            t.b("MultiProcess", "onServiceConnected - binderService consume time ：" + (System.currentTimeMillis() - a.this.f));
        }
    };
    private IBinder.DeathRecipient h = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            t.d("MultiProcess", "binder died.");
            a.this.f2213b.asBinder().unlinkToDeath(a.this.h, 0);
            a.this.f2213b = null;
            a.this.a();
        }
    };

    private a(Context context) {
        this.f2212a = context.getApplicationContext();
        a();
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context);
                }
            }
        }
        return c;
    }

    public IBinder a(int i) {
        try {
            if (this.f2213b != null) {
                return this.f2213b.queryBinder(i);
            }
            return null;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        t.c("MultiProcess", "BinderPool......connectBinderPoolService");
        this.d = new CountDownLatch(1);
        this.f2212a.bindService(new Intent(this.f2212a, (Class<?>) BinderPoolService.class), this.g, 1);
        this.f = System.currentTimeMillis();
        try {
            this.d.await();
        } catch (InterruptedException e) {
            t.c("MultiProcess", "connectBinderPoolService throws: ", e);
        }
    }
}
