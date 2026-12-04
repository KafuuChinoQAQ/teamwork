package com.ximalaya.ting.android.patch.a;

import android.content.Context;
import com.ximalaya.ting.android.patch.i;
import com.ximalaya.ting.android.patch.j;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b cTm;
    public BlockingQueue<Runnable> cTn = new PriorityBlockingQueue(10, new Comparator<Runnable>() { // from class: com.ximalaya.ting.android.patch.a.b.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Runnable runnable, Runnable runnable2) {
            if ((runnable instanceof a) && (runnable2 instanceof a)) {
                return ((a) runnable).getPriority() - ((a) runnable2).getPriority();
            }
            return 0;
        }
    });
    public List<d> cTp = new CopyOnWriteArrayList();
    public Map<String, a> cTq = new ConcurrentHashMap();
    public a cTr = null;
    public c cTo = new c(this.cTn);

    public static synchronized b apR() {
        if (cTm == null) {
            synchronized (b.class) {
                if (cTm == null) {
                    cTm = new b();
                }
            }
        }
        return cTm;
    }

    private b() {
    }

    public synchronized void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.cTq.containsKey(aVar.bundleName)) {
            return;
        }
        this.cTq.put(aVar.bundleName, aVar);
        if (aVar.cTk) {
            this.cTo.h(aVar);
        } else {
            Context appContext = j.apL().getAppContext();
            if (appContext != null && i.isWifi(appContext)) {
                this.cTo.h(aVar);
            }
        }
    }

    public synchronized a lW(String str) {
        return this.cTq.get(str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b(a aVar) {
        this.cTr = aVar;
        Iterator<d> it = this.cTp.iterator();
        while (it.hasNext()) {
            it.next().b(aVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void c(a aVar) {
        this.cTr = null;
        Iterator<d> it = this.cTp.iterator();
        while (it.hasNext()) {
            it.next().c(aVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(a aVar, Exception exc) {
        this.cTr = null;
        this.cTq.remove(aVar.bundleName);
        Iterator<d> it = this.cTp.iterator();
        while (it.hasNext()) {
            it.next().a(aVar, exc);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void d(a aVar) {
        this.cTr = null;
        this.cTq.remove(aVar.bundleName);
        Iterator<d> it = this.cTp.iterator();
        while (it.hasNext()) {
            it.next().d(aVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void e(a aVar) {
        Iterator<d> it = this.cTp.iterator();
        while (it.hasNext()) {
            it.next().e(aVar);
        }
    }
}
