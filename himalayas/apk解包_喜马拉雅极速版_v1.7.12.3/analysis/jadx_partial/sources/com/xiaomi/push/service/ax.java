package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ax f4892a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f898a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f899a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f4893b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f901a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f903b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f900a = new Messenger(new ay(this, Looper.getMainLooper()));

    private ax(Context context) {
        this.f902a = false;
        this.f899a = context.getApplicationContext();
        if (a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f902a = true;
        }
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public static ax a(Context context) {
        if (f4892a == null) {
            f4892a = new ax(context);
        }
        return f4892a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private synchronized void m551a(Intent intent) {
        try {
            if (this.f903b) {
                Message messageA = a(intent);
                if (this.f901a.size() >= 50) {
                    this.f901a.remove(0);
                }
                this.f901a.add(messageA);
                return;
            }
            if (this.f4893b == null) {
                Context context = this.f899a;
                az azVar = new az(this);
                Context context2 = this.f899a;
                context.bindService(intent, azVar, 1);
                this.f903b = true;
                this.f901a.clear();
                this.f901a.add(a(intent));
            } else {
                try {
                    this.f4893b.send(a(intent));
                } catch (RemoteException unused) {
                    this.f4893b = null;
                    this.f903b = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean a() {
        if (com.xiaomi.push.ab.e) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f899a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m552a(Intent intent) {
        try {
            if (com.xiaomi.push.l.m511a() || Build.VERSION.SDK_INT < 26) {
                this.f899a.startService(intent);
                return true;
            }
            m551a(intent);
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }
}
