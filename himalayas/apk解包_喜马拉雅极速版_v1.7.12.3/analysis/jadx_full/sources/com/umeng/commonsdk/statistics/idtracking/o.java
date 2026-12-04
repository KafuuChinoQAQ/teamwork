package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class o extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4198a = "umtt2";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f4199b;

    public o(Context context) {
        super(f4198a);
        this.f4199b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            Class<?> cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
            if (cls != null) {
                return (String) cls.getMethod("getUmtt2", Context.class).invoke(cls, this.f4199b);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
