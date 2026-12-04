package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class n extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4196a = "umtt3";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4197b;

    public n(Context context) {
        super(f4196a);
        this.f4197b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt3", Context.class).invoke(cls, this.f4197b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
