package com.tencent.open.a;

import com.coloros.mcssdk.mode.Message;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f3533a = d.C0162d.ev("yy.MM.dd.HH");
    private File bka;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3534b = "Tracer.File";
    private int c = Integer.MAX_VALUE;
    private int d = Integer.MAX_VALUE;
    private int e = Message.MESSAGE_BASE;
    private long f = 10000;
    private int h = 10;
    private String i = ".log";
    private long j = Long.MAX_VALUE;

    public b(File file, int i, int i2, int i3, String str, long j, int i4, String str2, long j2) {
        a(file);
        b(i);
        a(i2);
        c(i3);
        a(str);
        a(j);
        d(i4);
        b(str2);
        b(j2);
    }

    public File a() {
        return ac(System.currentTimeMillis());
    }

    private File ac(long j) {
        File fileB = b();
        try {
            return new File(fileB, c(ad(j)));
        } catch (Throwable th) {
            th.printStackTrace();
            return fileB;
        }
    }

    private String ad(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return new SimpleDateFormat("yy.MM.dd.HH").format(calendar.getTime());
    }

    private String c(String str) {
        return "com.tencent.mobileqq_connectSdk." + str + ".log";
    }

    public File b() {
        File fileE = e();
        fileE.mkdirs();
        return fileE;
    }

    public String c() {
        return this.f3534b;
    }

    public void a(String str) {
        this.f3534b = str;
    }

    public void a(int i) {
        this.c = i;
    }

    public void b(int i) {
        this.d = i;
    }

    public int d() {
        return this.e;
    }

    public void c(int i) {
        this.e = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public File e() {
        return this.bka;
    }

    public void a(File file) {
        this.bka = file;
    }

    public int f() {
        return this.h;
    }

    public void d(int i) {
        this.h = i;
    }

    public void b(String str) {
        this.i = str;
    }

    public void b(long j) {
        this.j = j;
    }
}
