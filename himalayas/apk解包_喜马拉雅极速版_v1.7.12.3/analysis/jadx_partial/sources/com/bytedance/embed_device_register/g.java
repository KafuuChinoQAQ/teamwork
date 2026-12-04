package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embedapplog.IOaidObserver;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class g {

    @Nullable
    private static IOaidObserver aDo;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1192a = g.class.getSimpleName() + "#";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Map<String, String> f1193b = null;
    private static final f aDp = new f() { // from class: com.bytedance.embed_device_register.g.1
        @Override // com.bytedance.embed_device_register.f
        public void a(Map<String, String> map) {
            Map unused = g.f1193b = map;
            g.a(new IOaidObserver.Oaid(map.get("id")));
        }
    };

    interface b<T> {
        void a(T t);
    }

    @AnyThread
    static void a(Context context, SharedPreferences sharedPreferences) {
        e.a(context, sharedPreferences);
        i.a(context, sharedPreferences);
    }

    @Nullable
    @WorkerThread
    static Map<String, String> b(Context context, SharedPreferences sharedPreferences) {
        Map<String, String> mapA;
        i.b bVarE = e(context, sharedPreferences);
        if (bVarE != null) {
            mapA = bVarE.b();
        } else {
            e.a aVarD = d(context, sharedPreferences);
            mapA = aVarD != null ? aVarD.a() : null;
        }
        com.bytedance.embed_device_register.c.a("TrackerDr", "Oaid#getOaid result=" + mapA);
        f1193b = mapA;
        return mapA;
    }

    @AnyThread
    static void a(@Nullable IOaidObserver iOaidObserver) {
        aDo = iOaidObserver;
        Map<String, String> map = f1193b;
        if (map != null) {
            a(new IOaidObserver.Oaid(map.get("id")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(@Nullable IOaidObserver.Oaid oaid) {
        IOaidObserver iOaidObserver;
        if (oaid == null || (iOaidObserver = aDo) == null) {
            return;
        }
        iOaidObserver.onOaidLoaded(oaid);
    }

    private g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    private static e.a d(Context context, SharedPreferences sharedPreferences) {
        com.bytedance.embed_device_register.c.a("TrackerDr", f1192a + "getHuaweiOaid: ");
        if (context == null || sharedPreferences == null || !e.a(context)) {
            return null;
        }
        e eVarC = e.c(context, sharedPreferences);
        e.a aVarUs = eVarC.us();
        if (aVarUs != null) {
            com.bytedance.embed_device_register.c.a("TrackerDr", f1192a + "getHuaweiOaid: return cache=" + aVarUs.b());
            return aVarUs;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        h hVar = new h();
        eVarC.a(new a(hVar, countDownLatch, aDp));
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f1192a);
        sb.append("getHuaweiOaid: return waited=");
        sb.append(hVar.f1194a != 0 ? ((e.a) hVar.f1194a).b() : null);
        com.bytedance.embed_device_register.c.a("TrackerDr", sb.toString());
        return (e.a) hVar.f1194a;
    }

    private static class a implements b<e.a> {
        private final h<e.a> aDj;
        private final CountDownLatch aDq;
        private final f aDr;

        a(h<e.a> hVar, CountDownLatch countDownLatch, f fVar) {
            this.aDj = hVar;
            this.aDq = countDownLatch;
            this.aDr = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.embed_device_register.g.b
        public void a(e.a aVar) {
            Map<String, String> mapA;
            this.aDj.f1194a = aVar;
            if (aVar != 0 && (mapA = aVar.a()) != null) {
                this.aDr.a(mapA);
            }
            this.aDq.countDown();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    private static i.b e(Context context, SharedPreferences sharedPreferences) {
        com.bytedance.embed_device_register.c.a("TrackerDr", f1192a + "getXmOaid: ");
        if (context == null || sharedPreferences == null || !i.a.a()) {
            return null;
        }
        i iVarF = i.f(context, sharedPreferences);
        i.b bVarUt = iVarF.ut();
        if (bVarUt != null) {
            com.bytedance.embed_device_register.c.a("TrackerDr", f1192a + "getXmOaid: return cache=" + bVarUt.a());
            return bVarUt;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        h hVar = new h();
        iVarF.a(new c(hVar, countDownLatch, aDp));
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f1192a);
        sb.append("getHuaweiOaid: return waited=");
        sb.append(hVar.f1194a != 0 ? ((i.b) hVar.f1194a).a() : null);
        com.bytedance.embed_device_register.c.a("TrackerDr", sb.toString());
        return (i.b) hVar.f1194a;
    }

    private static class c implements b<i.b> {
        private final h<i.b> aDj;
        private final CountDownLatch aDq;
        private final f aDr;

        c(h<i.b> hVar, CountDownLatch countDownLatch, f fVar) {
            this.aDj = hVar;
            this.aDq = countDownLatch;
            this.aDr = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.embed_device_register.g.b
        public void a(i.b bVar) {
            Map<String, String> mapB;
            this.aDj.f1194a = bVar;
            if (bVar != 0 && (mapB = bVar.b()) != null) {
                this.aDr.a(mapB);
            }
            this.aDq.countDown();
        }
    }
}
