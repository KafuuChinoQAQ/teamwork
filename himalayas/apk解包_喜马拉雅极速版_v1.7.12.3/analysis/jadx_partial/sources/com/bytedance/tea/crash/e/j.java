package com.bytedance.tea.crash.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f2392a;

    public j(Context context) {
        this.f2392a = context.getSharedPreferences("npth", 0);
    }

    public void a(String str) {
        this.f2392a.edit().putString("device_id", str).apply();
    }

    public String a() {
        String strE = com.bytedance.tea.crash.h.vv().e();
        return (TextUtils.isEmpty(strE) || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(strE)) ? this.f2392a.getString("device_id", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT) : strE;
    }
}
