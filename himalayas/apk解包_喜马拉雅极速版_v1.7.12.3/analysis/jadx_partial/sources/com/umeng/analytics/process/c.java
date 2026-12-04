package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f3998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f3999b = new ConcurrentHashMap<>();
    private Context c;

    private c() {
    }

    static c a(Context context) {
        if (f3998a == null) {
            synchronized (c.class) {
                if (f3998a == null) {
                    f3998a = new c();
                }
            }
        }
        c cVar = f3998a;
        cVar.c = context;
        return cVar;
    }

    synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }

    synchronized void b(String str) {
        c(str).b();
    }

    private a c(String str) {
        if (this.f3999b.get(str) == null) {
            a aVarA = a.a(this.c, str);
            this.f3999b.put(str, aVarA);
            return aVarA;
        }
        return this.f3999b.get(str);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f4000a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteOpenHelper f4001b;
        private SQLiteDatabase c;

        private a() {
        }

        static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f4001b = b.a(appContext, str);
            return aVar;
        }

        synchronized SQLiteDatabase a() {
            if (this.f4000a.incrementAndGet() == 1) {
                this.c = this.f4001b.getWritableDatabase();
            }
            return this.c;
        }

        synchronized void b() {
            try {
                if (this.f4000a.decrementAndGet() == 0) {
                    this.c.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
