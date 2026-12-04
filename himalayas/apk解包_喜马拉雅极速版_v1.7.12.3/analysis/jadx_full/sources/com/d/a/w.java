package com.d.a;

import android.net.NetworkInfo;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class w extends ThreadPoolExecutor {
    w() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ah.d());
    }

    void e(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            go(3);
            return;
        }
        int type = networkInfo.getType();
        if (type != 6 && type != 9) {
            switch (type) {
                case 0:
                    int subtype = networkInfo.getSubtype();
                    switch (subtype) {
                        case 1:
                        case 2:
                            go(1);
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            break;
                        default:
                            switch (subtype) {
                                case 12:
                                    break;
                                case 13:
                                case 14:
                                case 15:
                                    go(3);
                                    break;
                                default:
                                    go(3);
                                    break;
                            }
                            break;
                    }
                    go(2);
                    break;
                case 1:
                    break;
                default:
                    go(3);
                    break;
            }
        }
        go(4);
    }

    private void go(int i) {
        setCorePoolSize(i);
        setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }

    private static final class a extends FutureTask<c> implements Comparable<a> {
        private final c bbi;

        public a(c cVar) {
            super(cVar, null);
            this.bbi = cVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            u.e eVarBq = this.bbi.Bq();
            u.e eVarBq2 = aVar.bbi.Bq();
            return eVarBq == eVarBq2 ? this.bbi.aZr - aVar.bbi.aZr : eVarBq2.ordinal() - eVarBq.ordinal();
        }
    }
}
