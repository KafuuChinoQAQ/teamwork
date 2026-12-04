package com.ximalaya.ting.httpclient;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    private static class a {
        static final i dcJ = new i() { // from class: com.ximalaya.ting.httpclient.k.a.1
            ExecutorService dcg = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue());
            WeakHashMap<Object, ArrayList<Future>> dcK = new WeakHashMap<>();

            @Override // com.ximalaya.ting.httpclient.i
            public void a(j jVar) {
                synchronized (jVar.dbW.tag) {
                    if (jVar.dbW.isCanceled()) {
                        return;
                    }
                    Future<?> futureSubmit = this.dcg.submit(jVar);
                    ArrayList<Future> arrayList = this.dcK.get(jVar.dbW.tag);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.dcK.put(jVar.dbW.tag, arrayList);
                    }
                    arrayList.add(futureSubmit);
                }
            }

            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            public void bz(Object obj) {
                synchronized (obj) {
                    ArrayList<Future> arrayList = this.dcK.get(obj);
                    if (arrayList != null) {
                        Iterator<Future> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().cancel(true);
                        }
                    }
                    this.dcK.remove(obj);
                }
            }

            @Override // com.ximalaya.ting.httpclient.i
            public void b(j jVar) {
                bz(jVar.dbW.tag);
            }
        };
    }

    private static class b {
        static final i dcJ = new i() { // from class: com.ximalaya.ting.httpclient.k.b.1
            Handler handler = new Handler(Looper.getMainLooper());

            @Override // com.ximalaya.ting.httpclient.i
            public void a(j jVar) {
                synchronized (jVar.dbW.tag) {
                    if (jVar.dbW.isCanceled()) {
                        return;
                    }
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        jVar.run();
                        return;
                    }
                    Message messageObtain = Message.obtain(this.handler, jVar);
                    messageObtain.obj = jVar.dbW.tag;
                    this.handler.sendMessage(messageObtain);
                }
            }

            @Override // com.ximalaya.ting.httpclient.i
            public void b(j jVar) {
                synchronized (jVar.dbW.tag) {
                    this.handler.removeCallbacks(jVar);
                }
            }
        };
    }

    public static i atz() {
        return b.dcJ;
    }

    public static i atA() {
        return a.dcJ;
    }
}
