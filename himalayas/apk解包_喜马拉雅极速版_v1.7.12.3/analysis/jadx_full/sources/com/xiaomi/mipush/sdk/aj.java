package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.eu;

/* JADX INFO: loaded from: classes.dex */
final class aj extends com.xiaomi.push.service.ag.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4423a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aj(int i, String str, Context context) {
        super(i, str);
        this.f4423a = context;
    }

    @Override // com.xiaomi.push.service.ag.a
    protected void a() {
        eu.m283a(this.f4423a);
    }
}
