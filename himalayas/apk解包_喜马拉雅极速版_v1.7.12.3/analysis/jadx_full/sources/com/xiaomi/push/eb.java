package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class eb extends dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f4605a;

    public eb(Context context, int i) {
        super(context, i);
        this.f4605a = context.getSharedPreferences("mipush_extra", 0);
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 9;
    }

    @Override // com.xiaomi.push.dx
    public hi a() {
        return hi.TopApp;
    }

    @Override // com.xiaomi.push.dx
    /* JADX INFO: renamed from: a */
    public String mo198a() {
        return null;
    }
}
