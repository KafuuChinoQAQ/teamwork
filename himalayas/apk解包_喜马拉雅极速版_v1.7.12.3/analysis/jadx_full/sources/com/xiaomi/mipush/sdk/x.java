package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.push.hl;

/* JADX INFO: loaded from: classes.dex */
class x implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f4468a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f100a = {"com.xiaomi.channel.commonutils", "com.xiaomi.common.logger", "com.xiaomi.measite.smack", "com.xiaomi.metoknlp", "com.xiaomi.mipush.sdk", "com.xiaomi.network", "com.xiaomi.push", "com.xiaomi.slim", "com.xiaomi.smack", "com.xiaomi.stats", "com.xiaomi.tinyData", "com.xiaomi.xmpush.thrift", "com.xiaomi.clientreport"};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f101a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f102a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread.UncaughtExceptionHandler f103a;

    public x(Context context) {
        this(context, Thread.getDefaultUncaughtExceptionHandler());
    }

    public x(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f101a = context;
        this.f103a = uncaughtExceptionHandler;
    }

    private String a(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(3, stackTrace.length); i++) {
            sb.append(stackTrace[i].toString() + "\r\n");
        }
        String string = sb.toString();
        return TextUtils.isEmpty(string) ? "" : com.xiaomi.push.ay.a(string);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m80a() {
        com.xiaomi.push.ai.a(this.f101a).a(new y(this));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m82a(Throwable th) {
        String strB = b(th);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        String strA = a(th);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        u.a(this.f101a).a(strB, strA);
        if (m83a()) {
            m80a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m83a() {
        this.f102a = this.f101a.getSharedPreferences("mipush_extra", 4);
        if (com.xiaomi.push.as.e(this.f101a)) {
            if (com.xiaomi.push.service.ag.a(this.f101a).a(hl.Crash4GUploadSwitch.a(), true)) {
                return ((float) Math.abs((System.currentTimeMillis() / 1000) - this.f102a.getLong("last_crash_upload_time_stamp", 0L))) >= ((float) Math.max(3600, com.xiaomi.push.service.ag.a(this.f101a).a(hl.Crash4GUploadFrequency.a(), 3600))) * 0.9f;
            }
            return false;
        }
        if (com.xiaomi.push.as.d(this.f101a)) {
            return Math.abs((System.currentTimeMillis() / 1000) - this.f102a.getLong("last_crash_upload_time_stamp", 0L)) >= ((long) Math.max(60, com.xiaomi.push.service.ag.a(this.f101a).a(hl.CrashWIFIUploadFrequency.a(), 1800)));
        }
        return true;
    }

    private boolean a(boolean z, String str) {
        for (String str2 : f100a) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return z;
    }

    private String b(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder(th.toString());
        sb.append("\r\n");
        boolean zA = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            String string = stackTraceElement.toString();
            zA = a(zA, string);
            sb.append(string);
            sb.append("\r\n");
        }
        return zA ? sb.toString() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f102a = this.f101a.getSharedPreferences("mipush_extra", 4);
        SharedPreferences.Editor editorEdit = this.f102a.edit();
        editorEdit.putLong("last_crash_upload_time_stamp", System.currentTimeMillis() / 1000);
        com.xiaomi.push.r.a(editorEdit);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m82a(th);
        synchronized (f4468a) {
            try {
                f4468a.wait(3000L);
            } catch (InterruptedException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f103a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(1);
        }
    }
}
