package com.bytedance.tea.crash.d;

import android.content.Context;
import com.bytedance.tea.crash.e.a.e;
import com.bytedance.tea.crash.g.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2374a;

    @Override // com.bytedance.tea.crash.d.b
    public boolean a(Throwable th) {
        return true;
    }

    @Override // com.bytedance.tea.crash.d.b
    public void a(long j, Thread thread, Throwable th) throws Throwable {
        com.bytedance.tea.crash.c.a aVarA = com.bytedance.tea.crash.c.a.a(j, this.f2374a, thread, th);
        d.a(this.f2374a, com.bytedance.tea.crash.c.JAVA.a(), Thread.currentThread().getName());
        com.bytedance.tea.crash.upload.a.vA().p(e.vo().a(com.bytedance.tea.crash.c.JAVA, aVarA).a());
    }

    public c(Context context) {
        this.f2374a = context;
    }
}
