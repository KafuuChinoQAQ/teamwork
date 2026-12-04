package com.vivo.push.util;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4372a = "(" + Process.myPid() + ")";

    @Override // com.vivo.push.util.n
    public final int a(String str, String str2) {
        return Log.e("VivoPush." + str, f4372a + str2);
    }

    @Override // com.vivo.push.util.n
    public final int a(String str, String str2, Throwable th) {
        return Log.e("VivoPush." + str, f4372a + str2, th);
    }

    @Override // com.vivo.push.util.n
    public final int b(String str, String str2) {
        return Log.w("VivoPush." + str, f4372a + str2);
    }

    @Override // com.vivo.push.util.n
    public final int c(String str, String str2) {
        return Log.d("VivoPush." + str, f4372a + str2);
    }

    @Override // com.vivo.push.util.n
    public final int d(String str, String str2) {
        if (!o.a()) {
            return -1;
        }
        return Log.i("VivoPush." + str, f4372a + str2);
    }

    @Override // com.vivo.push.util.n
    public final int b(String str, String str2, Throwable th) {
        if (!o.a()) {
            return -1;
        }
        return Log.i("VivoPush." + str, f4372a + str2, th);
    }

    @Override // com.vivo.push.util.n
    public final int e(String str, String str2) {
        if (!o.a()) {
            return -1;
        }
        return Log.v("VivoPush." + str, f4372a + str2);
    }

    @Override // com.vivo.push.util.n
    public final String a(Throwable th) {
        return Log.getStackTraceString(th);
    }

    @Override // com.vivo.push.util.n
    public final void a(Context context, String str) {
        if (o.a()) {
            a(context, str, 0);
        }
    }

    @Override // com.vivo.push.util.n
    public final void b(Context context, String str) {
        if (o.a()) {
            a(context, str, 1);
        }
    }

    @Override // com.vivo.push.util.n
    public final void c(Context context, String str) {
        if (o.a()) {
            a(context, str, 2);
        }
    }

    private void a(Context context, String str, int i) {
        com.vivo.push.b.n nVar = new com.vivo.push.b.n();
        nVar.b(str);
        nVar.a(i);
        if (i > 0) {
            d("LogController", str);
        }
        if (y.a(context)) {
            nVar.a(true);
            Iterator<String> it = r.c(context).iterator();
            while (it.hasNext()) {
                a(context, nVar, it.next());
            }
            return;
        }
        nVar.a(false);
        a(context, nVar, context.getPackageName());
    }

    private static void a(Context context, com.vivo.push.b.n nVar, String str) {
        if (str.contains("test") || str.equals(r.b(context)) || "com.vivo.hybrid".equals(str)) {
            com.vivo.push.a.a.a(context, nVar, str);
        }
    }
}
