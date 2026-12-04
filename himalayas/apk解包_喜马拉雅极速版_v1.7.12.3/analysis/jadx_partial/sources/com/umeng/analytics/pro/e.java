package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteOpenHelper f3938b;
    private static Context d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f3939a;
    private SQLiteDatabase c;

    private e() {
        this.f3939a = new AtomicInteger();
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final e f3940a = new e();

        private a() {
        }
    }

    public static e a(Context context) {
        if (d == null && context != null) {
            d = context.getApplicationContext();
            f3938b = d.a(d);
        }
        return a.f3940a;
    }

    public synchronized SQLiteDatabase a() {
        if (this.f3939a.incrementAndGet() == 1) {
            this.c = f3938b.getWritableDatabase();
        }
        return this.c;
    }

    public synchronized void b() {
        try {
            if (this.f3939a.decrementAndGet() == 0) {
                this.c.close();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
