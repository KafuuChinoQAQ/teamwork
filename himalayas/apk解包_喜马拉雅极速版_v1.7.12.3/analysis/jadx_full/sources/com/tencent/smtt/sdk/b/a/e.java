package com.tencent.smtt.sdk.b.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsListener;
import java.io.BufferedInputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ResolveInfo f3740b;
    private Drawable c;
    private String d;
    private String e;
    private int f;

    e(Context context, ResolveInfo resolveInfo) {
        this.f = 0;
        this.f3739a = context.getApplicationContext();
        this.f3740b = resolveInfo;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    e(Context context, Drawable drawable, String str, String str2) {
        this.f = 0;
        this.f3739a = context.getApplicationContext();
        this.f3740b = null;
        this.c = drawable;
        this.d = str;
        this.e = str2;
    }

    public static Drawable a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return i.a("application_icon");
            } catch (Throwable th) {
                Log.e("error", "getApkIcon Error:" + Log.getStackTraceString(th));
                return null;
            }
        }
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (applicationInfo == null) {
                return null;
            }
            Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
            TypedValue typedValue = new TypedValue();
            resourcesForApplication.getValue(applicationInfo.icon, typedValue, true);
            try {
                return Drawable.createFromResourceStream(resourcesForApplication, typedValue, new BufferedInputStream(resourcesForApplication.getAssets().openNonAssetFd(typedValue.assetCookie, typedValue.string.toString()).createInputStream()), null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception e) {
            Log.e("sdk", "e = " + e);
            return null;
        }
    }

    public Drawable a(Map<String, Drawable> map) {
        Drawable drawableA = a(this.f3739a, c());
        if (drawableA != null) {
            return drawableA;
        }
        ResolveInfo resolveInfo = this.f3740b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f3739a.getPackageManager()) : this.c;
    }

    public String a() {
        ResolveInfo resolveInfo = this.f3740b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f3739a.getPackageManager()).toString() : this.d;
    }

    public void a(ResolveInfo resolveInfo) {
        this.f3740b = resolveInfo;
    }

    public ResolveInfo b() {
        return this.f3740b;
    }

    public String c() {
        ResolveInfo resolveInfo = this.f3740b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.e;
        return str == null ? "" : str;
    }
}
