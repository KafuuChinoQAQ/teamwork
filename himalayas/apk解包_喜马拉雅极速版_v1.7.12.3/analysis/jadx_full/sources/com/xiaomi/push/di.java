package com.xiaomi.push;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class di extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dh f4589a;

    di(dh dhVar) {
        this.f4589a = dhVar;
    }

    @Override // com.xiaomi.push.al.b
    public void b() throws Throwable {
        if (dh.f259a.isEmpty()) {
            return;
        }
        try {
            if (aa.d()) {
                this.f4589a.m193a();
            } else {
                Log.w(this.f4589a.f4588b, "SDCard is unavailable.");
            }
        } catch (Exception e) {
            Log.e(this.f4589a.f4588b, "", e);
        }
    }
}
