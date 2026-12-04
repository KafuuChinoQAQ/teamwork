package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class p extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4200a = "umtt0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4201b;

    public p(Context context) {
        super(f4200a);
        this.f4201b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt0", Context.class).invoke(cls, this.f4201b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
