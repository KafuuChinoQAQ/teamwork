package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.ed;
import com.xiaomi.push.ee;
import com.xiaomi.push.gp;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ba f4897a = new ba();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f906a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.al.b f907a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ed.a f908a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f909a = new ArrayList();

    public static abstract class a {
        public void a(ed.a aVar) {
        }

        public void a(ee.b bVar) {
        }
    }

    private ba() {
    }

    public static ba a() {
        return f4897a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m553a() {
        if (f906a == null) {
            SharedPreferences sharedPreferences = com.xiaomi.push.t.m588a().getSharedPreferences("XMPushServiceConfig", 0);
            f906a = sharedPreferences.getString("DeviceUUID", null);
            if (f906a == null) {
                f906a = com.xiaomi.push.i.a(com.xiaomi.push.t.m588a(), false);
                if (f906a != null) {
                    sharedPreferences.edit().putString("DeviceUUID", f906a).commit();
                }
            }
        }
        return f906a;
    }

    private void b() throws Throwable {
        if (this.f908a == null) {
            d();
        }
    }

    private void c() {
        if (this.f907a != null) {
            return;
        }
        this.f907a = new bb(this);
        gp.a(this.f907a);
    }

    private void d() throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(com.xiaomi.push.t.m588a().openFileInput("XMCloudCfg"));
                try {
                    this.f908a = ed.a.b(com.xiaomi.push.b.a(bufferedInputStream2));
                    bufferedInputStream2.close();
                    com.xiaomi.push.y.a(bufferedInputStream2);
                } catch (Exception e) {
                    e = e;
                    bufferedInputStream = bufferedInputStream2;
                    com.xiaomi.channel.commonutils.logger.b.m17a("load config failure: " + e.getMessage());
                    com.xiaomi.push.y.a(bufferedInputStream);
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    com.xiaomi.push.y.a(bufferedInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (this.f908a == null) {
                this.f908a = new ed.a();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f908a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.t.m588a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c cVarA = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f908a.a(cVarA);
                cVarA.m142a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("save config failure: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    int m556a() throws Throwable {
        b();
        ed.a aVar = this.f908a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ed.a m557a() throws Throwable {
        b();
        return this.f908a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m558a() {
        this.f909a.clear();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    void a(ee.b bVar) {
        a[] aVarArr;
        if (bVar.m226d() && bVar.d() > m556a()) {
            c();
        }
        synchronized (this) {
            aVarArr = (a[]) this.f909a.toArray(new a[this.f909a.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    public synchronized void a(a aVar) {
        this.f909a.add(aVar);
    }
}
