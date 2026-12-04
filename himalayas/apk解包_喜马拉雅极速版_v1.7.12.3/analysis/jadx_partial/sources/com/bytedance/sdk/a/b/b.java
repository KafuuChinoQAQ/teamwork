package com.bytedance.sdk.a.b;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.a.d.o;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.a.d.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private final o aEH;
    private Context d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1245b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, C0050b> f1244a = Collections.synchronizedMap(new LinkedHashMap());

    public interface a extends c.a {
        File a(String str);

        void a(String str, File file);

        File b(String str);
    }

    public b(Context context, o oVar) {
        this.d = context;
        this.aEH = oVar;
    }

    public void a(String str, a aVar) {
        a(str, aVar, true);
    }

    public void a(String str, final a aVar, boolean z) {
        C0050b c0050b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (a(str) && (c0050b = this.f1244a.get(str)) != null) {
            c0050b.a(aVar);
            return;
        }
        final File fileA = aVar.a(str);
        if (fileA != null && aVar != null) {
            this.f1245b.post(new Runnable() { // from class: com.bytedance.sdk.a.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    aVar.a(fileA.length(), fileA.length());
                    aVar.a(p.a(fileA, (com.bytedance.sdk.a.g.b.a) null));
                }
            });
        } else {
            a(b(str, aVar, z));
        }
    }

    private void a(C0050b c0050b) {
        if (c0050b == null) {
            return;
        }
        c0050b.a();
        this.f1244a.put(c0050b.f1247a, c0050b);
    }

    private boolean a(String str) {
        return this.f1244a.containsKey(str);
    }

    private C0050b b(String str, a aVar, boolean z) {
        String absolutePath;
        File fileB = aVar != null ? aVar.b(str) : null;
        if (fileB == null) {
            absolutePath = new File(a(), new String(Base64.encode(str.getBytes(), 0))).getAbsolutePath();
        } else {
            absolutePath = fileB.getAbsolutePath();
        }
        return new C0050b(str, absolutePath, aVar, z);
    }

    private String a() {
        File file = new File(com.bytedance.sdk.a.a.b(this.d), "fileLoader");
        file.mkdirs();
        return file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.a.b.b$b, reason: collision with other inner class name */
    class C0050b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f1247a;
        c aEK;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1248b;
        List<a> c;
        boolean d;

        C0050b(String str, String str2, a aVar, boolean z) {
            this.f1247a = str;
            this.f1248b = str2;
            this.d = z;
            a(aVar);
        }

        void a(a aVar) {
            if (aVar == null) {
                return;
            }
            if (this.c == null) {
                this.c = Collections.synchronizedList(new ArrayList());
            }
            this.c.add(aVar);
        }

        void a() {
            this.aEK = new c(this.f1248b, this.f1247a, new c.a() { // from class: com.bytedance.sdk.a.b.b.b.1
                @Override // com.bytedance.sdk.a.b.c.a
                public void a(long j, long j2) {
                    if (C0050b.this.c != null) {
                        Iterator<a> it = C0050b.this.c.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().a(j, j2);
                            } catch (Throwable th) {
                                r.a(th, "file loader onDownloadProgress error", new Object[0]);
                            }
                        }
                    }
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void a(p<File> pVar) {
                    if (C0050b.this.c != null) {
                        for (a aVar : C0050b.this.c) {
                            try {
                                aVar.a(pVar);
                            } catch (Throwable th) {
                                r.a(th, "file loader onResponse error", new Object[0]);
                            }
                            try {
                                aVar.a(C0050b.this.f1247a, pVar.f1294a);
                            } catch (Throwable th2) {
                                r.a(th2, "file loader putFile error", new Object[0]);
                            }
                        }
                        C0050b.this.c.clear();
                    }
                    b.this.f1244a.remove(C0050b.this.f1247a);
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(p<File> pVar) {
                    if (C0050b.this.c != null) {
                        Iterator<a> it = C0050b.this.c.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().b(pVar);
                            } catch (Throwable th) {
                                r.a(th, "file loader onErrorResponse error", new Object[0]);
                            }
                        }
                        C0050b.this.c.clear();
                    }
                    b.this.f1244a.remove(C0050b.this.f1247a);
                }
            });
            this.aEK.setTag("FileLoader#" + this.f1247a);
            b.this.aEH.g(this.aEK);
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0050b) {
                return ((C0050b) obj).f1247a.equals(this.f1247a);
            }
            return super.equals(obj);
        }
    }
}
