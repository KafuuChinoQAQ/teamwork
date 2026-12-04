package com.ximalaya.ting.android.hybridview.a.b;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class k implements Comparator<Runnable> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Runnable runnable, Runnable runnable2) {
        int priority;
        int priority2;
        if (runnable == null) {
            return runnable2 == null ? 0 : -1;
        }
        if (runnable2 == null) {
            return 1;
        }
        if (!f.class.isInstance(runnable)) {
            return f.class.isInstance(runnable2) ? -1 : 0;
        }
        if (f.class.isInstance(runnable2) && (priority = ((f) runnable).ajI().getPriority()) <= (priority2 = ((f) runnable2).ajI().getPriority())) {
            return priority < priority2 ? -1 : 0;
        }
        return 1;
    }
}
