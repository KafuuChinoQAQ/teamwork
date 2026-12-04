package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
final class w extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f4962a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f4962a = runnable;
    }

    @Override // com.xiaomi.push.v
    protected void a(Context context) {
        Runnable runnable = this.f4962a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
