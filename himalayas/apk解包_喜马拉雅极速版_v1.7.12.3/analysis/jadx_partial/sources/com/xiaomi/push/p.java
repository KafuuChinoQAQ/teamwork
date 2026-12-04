package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f4829a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f821a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f822a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, Map<String, String>> f823a = new HashMap();

    private p(Context context) {
        this.f821a = context;
    }

    public static p a(Context context) {
        if (f4829a == null) {
            synchronized (p.class) {
                if (f4829a == null) {
                    f4829a = new p(context);
                }
            }
        }
        return f4829a;
    }

    private synchronized String a(String str, String str2) {
        if (this.f823a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            Map<String, String> map = this.f823a.get(str);
            if (map == null) {
                return "";
            }
            return map.get(str2);
        } catch (Throwable unused) {
            return "";
        }
    }

    private synchronized void b(String str, String str2, String str3) {
        if (this.f823a == null) {
            this.f823a = new HashMap();
        }
        Map<String, String> map = this.f823a.get(str);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(str2, str3);
        this.f823a.put(str, map);
    }

    public synchronized String a(String str, String str2, String str3) {
        String strA = a(str, str2);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return this.f821a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m514a(String str, String str2, String str3) {
        b(str, str2, str3);
        this.f822a.post(new q(this, str, str2, str3));
    }
}
