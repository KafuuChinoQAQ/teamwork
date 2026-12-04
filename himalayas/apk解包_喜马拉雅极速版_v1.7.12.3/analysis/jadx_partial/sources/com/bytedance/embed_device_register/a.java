package com.bytedance.embed_device_register;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f1179a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1180b = "";

    static String a(SharedPreferences sharedPreferences) {
        if (f1179a.compareAndSet(false, true)) {
            f1180b = sharedPreferences.getString("cdid", "");
            if (TextUtils.isEmpty(f1180b)) {
                f1180b = UUID.randomUUID().toString();
                sharedPreferences.edit().putString("cdid", f1180b).apply();
            }
        }
        return f1180b;
    }
}
