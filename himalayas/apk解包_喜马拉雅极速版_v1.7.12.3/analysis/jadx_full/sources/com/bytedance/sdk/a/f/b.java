package com.bytedance.sdk.a.f;

import android.content.Intent;
import com.bytedance.sdk.a.d.m;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f1308a;

    public b() {
    }

    public b(m mVar) {
        super(mVar);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f1308a != null ? "User needs to (re)enter credentials." : super.getMessage();
    }
}
