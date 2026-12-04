package com.alipay.sdk.b;

import android.content.Context;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class d implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f1150a;
    final /* synthetic */ c aBH;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HashMap f1151b;

    d(c cVar, Context context, HashMap map) {
        this.aBH = cVar;
        this.f1150a = context;
        this.f1151b = map;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String call() throws Exception {
        return this.aBH.d(this.f1150a, this.f1151b);
    }
}
