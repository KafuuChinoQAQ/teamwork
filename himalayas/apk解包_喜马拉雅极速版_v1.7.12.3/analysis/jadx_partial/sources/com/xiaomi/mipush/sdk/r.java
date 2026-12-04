package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.ek;
import com.xiaomi.push.hl;

/* JADX INFO: loaded from: classes.dex */
final class r extends com.xiaomi.push.service.ag.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4464a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(int i, String str, Context context) {
        super(i, str);
        this.f4464a = context;
    }

    @Override // com.xiaomi.push.service.ag.a
    protected void a() {
        ek.a(this.f4464a).a(com.xiaomi.push.service.ag.a(this.f4464a).a(hl.AwakeInfoUploadWaySwitch.a(), 0));
    }
}
