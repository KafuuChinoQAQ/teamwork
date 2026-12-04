package com.bytedance.tea.crash;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f2396a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2397b = false;
    private static boolean c = false;
    private static boolean d = false;

    public static synchronized void a(Context context, d dVar, boolean z, boolean z2) {
        a(context, dVar, z, false, z2);
    }

    public static synchronized void a(Context context, d dVar, boolean z, boolean z2, boolean z3) {
        a(context, dVar, z, z, z2, z3);
    }

    public static synchronized void a(Context context, d dVar, boolean z, boolean z2, boolean z3, boolean z4) {
        if (f2396a) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("context must be not null.");
        }
        if (dVar == null) {
            throw new IllegalArgumentException("params must be not null.");
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (com.bytedance.tea.crash.g.a.c(context)) {
            return;
        }
        h.a(context, dVar);
        com.bytedance.tea.crash.e.a.e.a(context);
        com.bytedance.tea.crash.b.a.vi().a(context);
        com.bytedance.tea.crash.upload.d.a(context);
        if (z || z2) {
            com.bytedance.tea.crash.d.a aVarVk = com.bytedance.tea.crash.d.a.vk();
            if (z) {
                aVarVk.a(new com.bytedance.tea.crash.d.c(context));
            }
            f2397b = true;
        }
        d = z3;
        if (z4) {
            com.bytedance.tea.crash.a.f.au(context).a();
        }
        f2396a = true;
        c = z4;
    }

    public static void a(f fVar) {
        h.vw().a(fVar);
    }
}
