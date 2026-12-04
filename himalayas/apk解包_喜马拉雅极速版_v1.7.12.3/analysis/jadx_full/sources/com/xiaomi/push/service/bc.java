package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class bc implements ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bc f4899a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f911a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f912a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f913a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f915a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, a> f914a = new ConcurrentHashMap<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f4900a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f916a;

        a(String str, long j) {
            this.f916a = str;
            this.f4900a = j;
        }

        abstract void a(bc bcVar);

        @Override // java.lang.Runnable
        public void run() {
            if (bc.f4899a != null) {
                Context context = bc.f4899a.f912a;
                if (com.xiaomi.push.as.c(context)) {
                    if (System.currentTimeMillis() - bc.f4899a.f913a.getLong(":ts-" + this.f916a, 0L) > this.f4900a || com.xiaomi.push.af.a(context)) {
                        com.xiaomi.push.r.a(bc.f4899a.f913a.edit().putLong(":ts-" + this.f916a, System.currentTimeMillis()));
                        a(bc.f4899a);
                    }
                }
            }
        }
    }

    private bc(Context context) {
        this.f912a = context.getApplicationContext();
        this.f913a = context.getSharedPreferences("sync", 0);
    }

    public static bc a(Context context) {
        if (f4899a == null) {
            synchronized (bc.class) {
                if (f4899a == null) {
                    f4899a = new bc(context);
                }
            }
        }
        return f4899a;
    }

    public String a(String str, String str2) {
        return this.f913a.getString(str + Constants.COLON_SEPARATOR + str2, "");
    }

    @Override // com.xiaomi.push.service.ae
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo560a() {
        if (this.f915a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f911a < 3600000) {
            return;
        }
        this.f911a = jCurrentTimeMillis;
        this.f915a = true;
        com.xiaomi.push.ai.a(this.f912a).a(new bd(this), (int) (Math.random() * 10.0d));
    }

    public void a(a aVar) {
        if (this.f914a.putIfAbsent(aVar.f916a, aVar) == null) {
            com.xiaomi.push.ai.a(this.f912a).a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    public void a(String str, String str2, String str3) {
        com.xiaomi.push.r.a(f4899a.f913a.edit().putString(str + Constants.COLON_SEPARATOR + str2, str3));
    }
}
