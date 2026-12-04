package com.bytedance.sdk.openadsdk.core.g;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1709a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f1710b = new HashSet(1);
    private Looper c = Looper.getMainLooper();

    public abstract void a();

    public abstract void a(String str);

    public synchronized boolean b(String str) {
        Log.d(f1709a, "Permission not found: " + str);
        return true;
    }

    protected final synchronized boolean a(String str, int i) {
        try {
            if (i == 0) {
                return a(str, c.GRANTED);
            }
            return a(str, c.DENIED);
        } catch (Throwable th) {
            throw th;
        }
    }

    protected final synchronized boolean a(final String str, c cVar) {
        this.f1710b.remove(str);
        switch (cVar) {
            case GRANTED:
                if (this.f1710b.isEmpty()) {
                    new Handler(this.c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.1
                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.a();
                        }
                    });
                    return true;
                }
                break;
            case DENIED:
                new Handler(this.c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.2
                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.a(str);
                    }
                });
                return true;
            case NOT_FOUND:
                if (b(str)) {
                    if (this.f1710b.isEmpty()) {
                        new Handler(this.c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.3
                            @Override // java.lang.Runnable
                            public void run() {
                                e.this.a();
                            }
                        });
                        return true;
                    }
                } else {
                    new Handler(this.c).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.e.4
                        @Override // java.lang.Runnable
                        public void run() {
                            e.this.a(str);
                        }
                    });
                    return true;
                }
        }
        return false;
    }

    protected final synchronized void a(String[] strArr) {
        Collections.addAll(this.f1710b, strArr);
    }
}
