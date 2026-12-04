package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class l extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4192a = "umtt4";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4193b;

    public l(Context context) {
        super(f4192a);
        this.f4193b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt4", Context.class).invoke(cls, this.f4193b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
