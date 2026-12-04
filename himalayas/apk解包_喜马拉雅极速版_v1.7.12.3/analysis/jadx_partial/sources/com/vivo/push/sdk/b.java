package com.vivo.push.sdk;

import com.vivo.push.util.o;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Method f4353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f4354b;
    final /* synthetic */ Object[] c;
    final /* synthetic */ a d;

    b(a aVar, Method method, Object obj, Object[] objArr) {
        this.d = aVar;
        this.f4353a = method;
        this.f4354b = obj;
        this.c = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f4353a.invoke(this.f4354b, this.c);
        } catch (Exception e) {
            o.b("CommandWorker", "reflect e: ", e);
        }
    }
}
