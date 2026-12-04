package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4391b;

    protected abstract void c(a aVar);

    public boolean c() {
        return false;
    }

    protected abstract void d(a aVar);

    public y(int i) {
        this.f4390a = -1;
        if (i < 0) {
            throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
        }
        this.f4390a = i;
    }

    public final String a() {
        return this.f4391b;
    }

    public final void a(String str) {
        this.f4391b = str;
    }

    public final int b() {
        return this.f4390a;
    }

    public final void a(Intent intent) {
        a aVarA = a.a(intent);
        if (aVarA == null) {
            com.vivo.push.util.o.b("PushCommand", "bundleWapper is null");
            return;
        }
        a(aVarA);
        Bundle bundleB = aVarA.b();
        if (bundleB != null) {
            intent.putExtras(bundleB);
        }
    }

    public final void a(a aVar) {
        String strA = z.a(this.f4390a);
        if (strA == null) {
            strA = "";
        }
        aVar.a("method", strA);
        e(aVar);
    }

    public final void b(Intent intent) {
        a aVarA = a.a(intent);
        if (aVarA == null) {
            com.vivo.push.util.o.b("PushCommand", "bundleWapper is null");
            return;
        }
        aVarA.a("method", this.f4390a);
        e(aVarA);
        Bundle bundleB = aVarA.b();
        if (bundleB != null) {
            intent.putExtras(bundleB);
        }
    }

    private final void e(a aVar) {
        aVar.a(CommandMessage.COMMAND, this.f4390a);
        aVar.a("client_pkgname", this.f4391b);
        c(aVar);
    }

    public final void b(a aVar) {
        String strA = aVar.a();
        if (!TextUtils.isEmpty(strA)) {
            this.f4391b = strA;
        } else {
            this.f4391b = aVar.a("client_pkgname");
        }
        d(aVar);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
