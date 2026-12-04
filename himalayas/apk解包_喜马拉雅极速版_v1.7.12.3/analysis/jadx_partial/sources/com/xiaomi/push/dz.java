package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class dz extends dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4604b;
    private boolean c;
    private boolean d;
    private boolean e;

    public dz(Context context, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(context, i);
        this.f4603a = z;
        this.f4604b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    private String b() {
        if (!this.f4603a) {
            return "off";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) this.f267a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels + Constants.ACCEPT_TIME_SEPARATOR_SP + displayMetrics.widthPixels;
        } catch (Throwable unused) {
            return "";
        }
    }

    private String c() {
        if (!this.f4604b) {
            return "off";
        }
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable unused) {
            return "";
        }
    }

    private String d() {
        if (!this.c) {
            return "off";
        }
        try {
            return String.valueOf(Build.VERSION.SDK_INT);
        } catch (Throwable unused) {
            return "";
        }
    }

    private String e() {
        if (!this.d) {
            return "off";
        }
        try {
            return Settings.Secure.getString(this.f267a.getContentResolver(), "android_id");
        } catch (Throwable unused) {
            return "";
        }
    }

    private String f() {
        if (!this.e) {
            return "off";
        }
        try {
            return ((TelephonyManager) this.f267a.getSystemService("phone")).getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 3;
    }

    @Override // com.xiaomi.push.dx
    public hi a() {
        return hi.DeviceInfoV2;
    }

    @Override // com.xiaomi.push.dx
    /* JADX INFO: renamed from: a */
    public String mo198a() {
        return b() + "|" + c() + "|" + d() + "|" + e() + "|" + f();
    }
}
