package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bundle f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4238b;
    private String c;

    public a(String str, String str2, Bundle bundle) {
        this.f4238b = str;
        this.c = str2;
        this.f4237a = bundle;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public static a a(Intent intent) {
        String string;
        if (intent == null) {
            com.vivo.push.util.o.a("BundleWapper", "create error : intent is null");
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            string = extras.getString("client_pkgname");
            if (TextUtils.isEmpty(string)) {
                string = null;
            }
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            com.vivo.push.util.o.b("BundleWapper", "create warning: pkgName is null");
        }
        String packageName = intent.getPackage();
        if (TextUtils.isEmpty(packageName)) {
            packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : null;
            if (TextUtils.isEmpty(packageName)) {
                com.vivo.push.util.o.b("BundleWapper", "create warning: targetPkgName is null");
            }
        }
        return new a(string, packageName, extras);
    }

    public final void a(String str, int i) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putInt(str, i);
    }

    public final void a(String str, long j) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putLong(str, j);
    }

    public final void a(String str, String str2) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putString(str, str2);
    }

    public final void a(String str, Serializable serializable) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putSerializable(str, serializable);
    }

    public final void a(String str, boolean z) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putBoolean(str, z);
    }

    public final void a(String str, ArrayList<String> arrayList) {
        if (this.f4237a == null) {
            this.f4237a = new Bundle();
        }
        this.f4237a.putStringArrayList(str, arrayList);
    }

    public final String a(String str) {
        Bundle bundle = this.f4237a;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(str);
    }

    public final int b(String str, int i) {
        Bundle bundle = this.f4237a;
        return bundle == null ? i : bundle.getInt(str, i);
    }

    public final ArrayList<String> b(String str) {
        Bundle bundle = this.f4237a;
        if (bundle == null) {
            return null;
        }
        return bundle.getStringArrayList(str);
    }

    public final long b(String str, long j) {
        Bundle bundle = this.f4237a;
        return bundle == null ? j : bundle.getLong(str, j);
    }

    public final Serializable c(String str) {
        Bundle bundle = this.f4237a;
        if (bundle == null) {
            return null;
        }
        return bundle.getSerializable(str);
    }

    public final boolean d(String str) {
        Bundle bundle = this.f4237a;
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean(str, false);
    }

    public final String a() {
        return this.f4238b;
    }

    public final Bundle b() {
        return this.f4237a;
    }
}
