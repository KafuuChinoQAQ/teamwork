package com.ximalaya.ting.android.hybridview.a.b;

import android.os.Handler;
import android.os.Looper;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.component.DebugComponent;
import com.ximalaya.ting.android.hybridview.component.PresetComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g extends ThreadPoolExecutor implements com.ximalaya.ting.android.hybridview.a.d.a {
    private f cGq;
    private HashMap<String, List<com.ximalaya.ting.android.hybridview.a.d.a>> cGr;
    private Handler handler;

    private static class a {
        private static final g cGz = new g();
    }

    public static g ajJ() {
        return a.cGz;
    }

    private g() {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, new k()));
        this.cGr = new HashMap<>();
        this.handler = new Handler(Looper.getMainLooper());
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        if (runnable instanceof f) {
            this.cGq = (f) runnable;
        } else {
            this.cGq = null;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        this.cGq = null;
        super.afterExecute(runnable, th);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        RunnableFuture<T> runnableFutureNewTaskFor = super.newTaskFor(callable);
        return d.class.isInstance(callable) ? new f(runnableFutureNewTaskFor, (d) callable) : runnableFutureNewTaskFor;
    }

    public void a(Component component, com.ximalaya.ting.android.hybridview.a.d.a aVar, boolean z) {
        if (component == null) {
            return;
        }
        a(component, aVar);
        f fVar = this.cGq;
        if (fVar == null || !component.equals(fVar.ajI().ajG())) {
            submit(new d(component, this, z ? 2 : 1));
            f fVar2 = this.cGq;
            if (!z || fVar2 == null || component.equals(fVar2.ajI().ajG())) {
                return;
            }
            fVar2.cancel(true);
            submit(fVar2.ajI());
        }
    }

    public void a(DebugComponent debugComponent) {
        if (debugComponent == null) {
            return;
        }
        submit(new h(debugComponent, null, 1));
    }

    public void a(PresetComponent presetComponent, com.ximalaya.ting.android.hybridview.a.d.a aVar, boolean z) {
        if (presetComponent == null) {
            return;
        }
        a(presetComponent, aVar);
        f fVar = this.cGq;
        if (fVar == null || !presetComponent.equals(fVar.ajI().ajG())) {
            submit(new e(presetComponent, this, z ? 2 : 1));
            f fVar2 = this.cGq;
            if (!z || fVar2 == null || presetComponent.equals(fVar2.ajI().ajG())) {
                return;
            }
            fVar2.cancel(true);
            submit(fVar2.ajI());
        }
    }

    public void ax(List<Component> list) {
        Iterator<Component> it = list.iterator();
        while (it.hasNext()) {
            a(it.next(), (com.ximalaya.ting.android.hybridview.a.d.a) null, false);
        }
    }

    public void a(Component component, com.ximalaya.ting.android.hybridview.a.d.a aVar) {
        if (component == null || aVar == null) {
            return;
        }
        String id = component.getID();
        List<com.ximalaya.ting.android.hybridview.a.d.a> arrayList = this.cGr.get(id);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.cGr.put(id, arrayList);
        }
        arrayList.add(aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.a.d.a
    public void b(final String str, final int i, final long j, final long j2) {
        com.ximalaya.ting.android.hybridview.h.h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.a.b.g.1
            @Override // java.lang.Runnable
            public void run() {
                List list = (List) g.this.cGr.get(str);
                if (list == null || list.size() <= 0) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((com.ximalaya.ting.android.hybridview.a.d.a) it.next()).b(str, i, j, j2);
                }
            }
        }, this.handler);
    }

    @Override // com.ximalaya.ting.android.hybridview.a.d.a
    public void a(final String str, final boolean z, final l lVar) {
        com.ximalaya.ting.android.hybridview.h.h.a(new Runnable() { // from class: com.ximalaya.ting.android.hybridview.a.b.g.2
            @Override // java.lang.Runnable
            public void run() {
                List list = (List) g.this.cGr.remove(str);
                if (list == null || list.size() <= 0) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((com.ximalaya.ting.android.hybridview.a.d.a) it.next()).a(str, z, lVar);
                }
            }
        }, this.handler);
    }
}
