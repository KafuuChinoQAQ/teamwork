package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static as f4885a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f892a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f893a;

    private as(Context context) {
        this.f893a = context.getApplicationContext();
    }

    public static as a(Context context) {
        if (f4885a == null) {
            f4885a = new as(context);
        }
        return f4885a;
    }

    @SuppressLint({"NewApi"})
    public int a() {
        int i = this.f892a;
        if (i != 0) {
            return i;
        }
        this.f892a = Build.VERSION.SDK_INT >= 17 ? Settings.Global.getInt(this.f893a.getContentResolver(), "device_provisioned", 0) : Settings.Secure.getInt(this.f893a.getContentResolver(), "device_provisioned", 0);
        return this.f892a;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Uri m546a() {
        return Build.VERSION.SDK_INT >= 17 ? Settings.Global.getUriFor("device_provisioned") : Settings.Secure.getUriFor("device_provisioned");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m547a() {
        return com.xiaomi.push.ab.f134a.contains("xmsf") || com.xiaomi.push.ab.f134a.contains("xiaomi") || com.xiaomi.push.ab.f134a.contains("miui");
    }
}
