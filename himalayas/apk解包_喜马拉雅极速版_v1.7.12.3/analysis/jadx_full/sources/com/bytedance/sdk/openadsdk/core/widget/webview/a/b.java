package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.os.Environment;
import com.bytedance.sdk.a.b.i;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static File f1945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f1946b;
    private AtomicBoolean d = new AtomicBoolean(true);
    private AtomicBoolean e = new AtomicBoolean(false);
    private boolean f = false;
    private AtomicInteger g = new AtomicInteger(0);
    private AtomicLong h = new AtomicLong();
    private final ExecutorService c = Executors.newCachedThreadPool();

    public static b a() {
        if (f1946b == null) {
            synchronized (b.class) {
                if (f1946b == null) {
                    f1946b = new b();
                }
            }
        }
        return f1946b;
    }

    private b() {
        f();
    }

    private void f() {
        this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                f.a();
                b.this.d.set(false);
                b.this.g();
                b.this.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() throws Throwable {
        t.b("TemplateManager", "check template usable1");
        o oVarB = f.b();
        if (oVarB == null || !oVarB.e()) {
            t.b("TemplateManager", "check template usable2");
            return;
        }
        boolean z = true;
        for (o.a aVar : oVarB.d()) {
            String strA = aVar.a();
            File file = new File(e(), j.a(strA));
            String strA2 = j.a(file);
            if (!file.exists() || !file.isFile() || aVar.b() == null || !aVar.b().equals(strA2)) {
                z = false;
                t.b("TemplateManager", "check template usable3: " + strA + Constants.ACCEPT_TIME_SEPARATOR_SP + file.getAbsolutePath());
                break;
            }
        }
        if (!z) {
            f.d();
        }
        t.b("TemplateManager", "check template usable4: " + z);
        this.f = z;
    }

    public boolean b() {
        return this.f;
    }

    public o c() {
        return f.b();
    }

    public void d() {
        a(false);
    }

    public void a(final boolean z) {
        if (this.d.get()) {
            t.b("TemplateManager", "loadTemplate error1");
        } else {
            this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    p pVar;
                    try {
                        if (!b.this.e.get()) {
                            b.this.e.set(true);
                            o oVarA = n.f().a();
                            o oVarB = f.b();
                            if (oVarA != null && oVarA.e()) {
                                if (!f.b(oVarA.b())) {
                                    b.this.e.set(false);
                                    b.this.h.set(System.currentTimeMillis());
                                    t.b("TemplateManager", "loadTemplate error4");
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                if (oVarB == null || oVarB.d().isEmpty()) {
                                    arrayList2.addAll(oVarA.d());
                                    t.b("TemplateManager", "loadTemplate update1");
                                } else if (oVarA.d().isEmpty()) {
                                    arrayList.addAll(oVarB.d());
                                    t.b("TemplateManager", "loadTemplate update2");
                                } else {
                                    for (o.a aVar : oVarA.d()) {
                                        if (!oVarB.d().contains(aVar)) {
                                            arrayList2.add(aVar);
                                        } else {
                                            o.a aVarA = f.a(aVar.a());
                                            if (aVarA != null && aVar.b() != null && !aVar.b().equals(aVarA.b())) {
                                                arrayList2.add(aVar);
                                            }
                                        }
                                    }
                                    for (o.a aVar2 : oVarB.d()) {
                                        if (!oVarA.d().contains(aVar2)) {
                                            arrayList.add(aVar2);
                                        }
                                    }
                                    t.b("TemplateManager", "loadTemplate update3");
                                }
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    String strA = ((o.a) it.next()).a();
                                    File file = new File(b.e(), j.a(strA));
                                    File file2 = new File(file + ".tmp");
                                    if (file.exists()) {
                                        try {
                                            file.delete();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    if (file2.exists()) {
                                        try {
                                            file2.delete();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    i iVarUU = i.uU();
                                    new com.bytedance.sdk.a.b.c(file.getAbsolutePath(), strA, iVarUU).build(com.bytedance.sdk.openadsdk.g.e.a(n.a()).c());
                                    try {
                                        pVar = iVarUU.get();
                                    } catch (Throwable unused3) {
                                        pVar = null;
                                    }
                                    if (pVar == null || !pVar.a()) {
                                        b.this.e.set(false);
                                        b.this.a(arrayList2);
                                        t.b("TemplateManager", "loadTemplate error5");
                                        return;
                                    }
                                }
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    File file3 = new File(b.e(), j.a(((o.a) it2.next()).a()));
                                    File file4 = new File(file3 + ".tmp");
                                    if (file3.exists()) {
                                        try {
                                            file3.delete();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    if (file4.exists()) {
                                        file4.delete();
                                    }
                                }
                                f.a(oVarA);
                                f.c();
                                t.b("TemplateManager", "loadTemplate update success: " + oVarA.b());
                                b.this.g();
                                b.this.e.set(false);
                                b.this.h.set(System.currentTimeMillis());
                                b.this.h();
                                return;
                            }
                            b.this.e.set(false);
                            t.b("TemplateManager", "loadTemplate error3");
                            return;
                        }
                        if (z) {
                            b.this.g.getAndIncrement();
                        }
                        t.b("TemplateManager", "loadTemplate error2: " + z);
                    } catch (Throwable th) {
                        t.a("TemplateManager", "loadTemplate error: ", th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.g.getAndSet(0) <= 0 || System.currentTimeMillis() - this.h.get() <= 600000) {
            return;
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<o.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<o.a> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(e(), j.a(it.next().a()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public static File e() {
        File externalCacheDir;
        if (f1945a == null) {
            try {
                if (("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && n.a().getExternalCacheDir() != null) {
                    externalCacheDir = n.a().getExternalCacheDir();
                } else {
                    externalCacheDir = n.a().getCacheDir();
                }
                File file = new File(new File(externalCacheDir, "tt_tmpl_pkg"), "template");
                file.mkdirs();
                f1945a = file;
            } catch (Throwable th) {
                t.c("TemplateManager", "getTemplateDir error", th);
            }
        }
        return f1945a;
    }
}
