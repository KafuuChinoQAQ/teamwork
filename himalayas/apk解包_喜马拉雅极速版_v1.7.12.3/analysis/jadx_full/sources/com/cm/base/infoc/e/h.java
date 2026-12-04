package com.cm.base.infoc.e;

import android.content.ContentValues;
import android.os.Process;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2525a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2526b;

    public static void a(String str) {
        if (f2525a) {
            Log.d("infoc_log", str);
        }
    }

    public static void b(String str) {
        if (f2525a) {
            if (com.cm.base.infoc.a.i()) {
                throw new RuntimeException(str);
            }
            Log.e("infoc_log", str);
        }
    }

    public static void c(String str) {
        if (f2525a) {
            Log.e("infoc_log", str + "   PID:" + Process.myPid() + " TID:" + Process.myTid());
        }
    }

    public static void a(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.fillInStackTrace().printStackTrace(new PrintWriter(stringWriter));
        d(stringWriter.toString());
    }

    public static void d(String str) {
        if (!f2525a) {
            Log.e("infoc_log", str);
            return;
        }
        if (com.cm.base.infoc.a.wT() == com.cm.base.infoc.c.c.CLOSED || f2526b > 10) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("err_code", (Integer) 0);
        contentValues.put("msg", str);
        com.cm.base.infoc.c.e eVar = new com.cm.base.infoc.c.e();
        eVar.f2513a = 6;
        eVar.c = "85";
        eVar.aLj = contentValues;
        com.cm.base.infoc.base.c.xa().a(eVar);
        f2526b++;
    }
}
