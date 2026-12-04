package com.huawei.hms.support.log;

import android.os.Process;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2886b;
    private int c;
    private String f;
    private int g;
    private int h;
    private int i;
    private long d = 0;
    private long e = 0;
    private final StringBuilder j = new StringBuilder();

    d(int i, String str, int i2, String str2) {
        this.f2885a = null;
        this.f2886b = "HMS";
        this.c = 0;
        this.i = 0;
        this.i = i;
        this.f2885a = str;
        this.c = i2;
        if (str2 != null) {
            this.f2886b = str2;
        }
        c();
    }

    private d c() {
        this.d = System.currentTimeMillis();
        Thread threadCurrentThread = Thread.currentThread();
        this.e = threadCurrentThread.getId();
        this.g = Process.myPid();
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        int length = stackTrace.length;
        int i = this.i;
        if (length > i) {
            StackTraceElement stackTraceElement = stackTrace[i];
            this.f = stackTraceElement.getFileName();
            this.h = stackTraceElement.getLineNumber();
        }
        return this;
    }

    public <T> d a(T t) {
        this.j.append(t);
        return this;
    }

    public d a(Throwable th) {
        a('\n').a(Log.getStackTraceString(th));
        return this;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    private StringBuilder a(StringBuilder sb) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb.append('[');
        sb.append(simpleDateFormat.format(Long.valueOf(this.d)));
        String strA = a(this.c);
        sb.append(' ');
        sb.append(strA);
        sb.append('/');
        sb.append(this.f2886b);
        sb.append('/');
        sb.append(this.f2885a);
        sb.append(' ');
        sb.append(this.g);
        sb.append(':');
        sb.append(this.e);
        sb.append(' ');
        sb.append(this.f);
        sb.append(':');
        sb.append(this.h);
        sb.append(']');
        return sb;
    }

    public static String a(int i) {
        switch (i) {
            case 3:
                return "D";
            case 4:
                return "I";
            case 5:
                return "W";
            case 6:
                return "E";
            default:
                return String.valueOf(i);
        }
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        b(sb);
        return sb.toString();
    }

    private StringBuilder b(StringBuilder sb) {
        sb.append(' ');
        sb.append(this.j.toString());
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        b(sb);
        return sb.toString();
    }
}
