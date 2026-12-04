package com.ss.android.socialbase.downloader.impls;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes.dex */
public class l {
    private static volatile com.ss.android.socialbase.downloader.downloader.n bfY;
    private static volatile com.ss.android.socialbase.downloader.downloader.n bhZ;

    public static com.ss.android.socialbase.downloader.downloader.n cA(boolean z) {
        if (z) {
            if (bhZ == null) {
                synchronized (l.class) {
                    if (bhZ == null) {
                        bhZ = (com.ss.android.socialbase.downloader.downloader.n) Proxy.newProxyInstance(l.class.getClassLoader(), new Class[]{com.ss.android.socialbase.downloader.downloader.n.class}, new a(true));
                    }
                }
            }
            return bhZ;
        }
        if (bfY == null) {
            synchronized (l.class) {
                if (bfY == null) {
                    bfY = (com.ss.android.socialbase.downloader.downloader.n) Proxy.newProxyInstance(l.class.getClassLoader(), new Class[]{com.ss.android.socialbase.downloader.downloader.n.class}, new a(false));
                }
            }
        }
        return bfY;
    }

    private static class a implements InvocationHandler {
        private volatile com.ss.android.socialbase.downloader.downloader.n bfY;

        public a(boolean z) {
            if (!z) {
                this.bfY = new p();
            } else {
                this.bfY = new o();
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if (this.bfY != null) {
                    return method.invoke(this.bfY, objArr);
                }
                return null;
            } catch (InvocationTargetException e) {
                if (e.getCause() != null) {
                    e.getCause().printStackTrace();
                }
                throw e.getCause();
            }
        }
    }
}
