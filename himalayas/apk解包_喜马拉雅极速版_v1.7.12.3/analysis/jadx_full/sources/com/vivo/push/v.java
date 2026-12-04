package com.vivo.push;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f4386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4387b;
    private y c;

    protected abstract void a(y yVar);

    public v(y yVar) {
        this.f4387b = -1;
        this.c = yVar;
        this.f4387b = yVar.b();
        if (this.f4387b < 0) {
            throw new IllegalArgumentException("PushTask need a > 0 task id.");
        }
        this.f4386a = p.a().h();
    }

    public final int a() {
        return this.f4387b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f4386a;
        if (context != null && !(this.c instanceof com.vivo.push.b.n)) {
            com.vivo.push.util.o.a(context, "[执行指令]" + this.c);
        }
        a(this.c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        y yVar = this.c;
        sb.append(yVar == null ? "[null]" : yVar.toString());
        sb.append("}");
        return sb.toString();
    }
}
