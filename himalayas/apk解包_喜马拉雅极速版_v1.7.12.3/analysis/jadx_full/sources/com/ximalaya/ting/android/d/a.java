package com.ximalaya.ting.android.d;

import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.e;
import okhttp3.f;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static long cXT;
    private static AtomicBoolean cXU = new AtomicBoolean(false);
    private static long start;

    public static void sync() {
        if (cXU.get()) {
            return;
        }
        cXU.set(true);
        x.a aVar = new x.a();
        aVar.b(15000L, TimeUnit.MILLISECONDS);
        e eVarG = aVar.aDl().g(new aa.a().aDz().ox("http://mermaid.ximalaya.com/config/ts/v1/currTime").aDB());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        eVarG.a(new f() { // from class: com.ximalaya.ting.android.d.a.1
            @Override // okhttp3.f
            public void a(e eVar, IOException iOException) {
                a.cXU.set(false);
            }

            @Override // okhttp3.f
            public void a(e eVar, ac acVar) throws IOException {
                long j = (a.start = SystemClock.elapsedRealtime() - jElapsedRealtime) / 2;
                try {
                    long j2 = new JSONObject(acVar.aDE().string()).getLong("data");
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long unused = a.cXT = j2 + j + (jElapsedRealtime2 - a.start);
                    long unused2 = a.start = jElapsedRealtime2;
                } catch (Exception unused3) {
                    a.cXU.set(false);
                }
            }
        });
    }

    public static long currentTimeMillis() {
        long j = cXT;
        if (j > 0 && start > 0) {
            long jElapsedRealtime = j + (SystemClock.elapsedRealtime() - start);
            return Math.abs(jElapsedRealtime - System.currentTimeMillis()) < 120000 ? System.currentTimeMillis() : jElapsedRealtime;
        }
        return System.currentTimeMillis();
    }
}
