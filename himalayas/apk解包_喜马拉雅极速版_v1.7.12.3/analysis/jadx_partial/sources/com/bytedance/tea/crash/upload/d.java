package com.bytedance.tea.crash.upload;

import android.content.Context;
import com.bytedance.tea.crash.g.i;
import com.bytedance.tea.crash.g.j;
import com.bytedance.tea.crash.h;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2407a;

    private d(Context context) {
        this.f2407a = context;
    }

    public static void a(Context context, int i) {
        try {
            if (!h.vv().d().equals(context.getPackageName())) {
                return;
            }
        } catch (Exception unused) {
        }
        com.bytedance.tea.crash.e.h.b().postDelayed(new d(context), i);
    }

    public static void a(Context context) {
        a(context, 0);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                new com.bytedance.tea.crash.e.d(this.f2407a).a(i.b(this.f2407a));
            } catch (Throwable th) {
                j.h(th);
            }
        } finally {
            com.bytedance.tea.crash.f.c.a(com.bytedance.tea.crash.e.h.b(), this.f2407a).a();
        }
    }
}
