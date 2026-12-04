package com.bytedance.sdk.openadsdk.core.h;

import android.os.Environment;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.utils.al;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.bytedance.sdk.openadsdk.utils.v;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f1720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1721b;
    private Executor c = Executors.newFixedThreadPool(2);
    private Map<k, C0060a> d = Collections.synchronizedMap(new HashMap());
    private Map<String, JSONObject> e = Collections.synchronizedMap(new HashMap());
    private AtomicBoolean f = new AtomicBoolean(false);
    private Set<String> g = Collections.synchronizedSet(new HashSet());

    public static a a() {
        if (f1720a == null) {
            synchronized (a.class) {
                if (f1720a == null) {
                    f1720a = new a();
                }
            }
        }
        return f1720a;
    }

    private a() {
    }

    public boolean a(k kVar) {
        if (!this.f.get() || kVar == null || kVar.w() == null || kVar.w().i() == null) {
            return false;
        }
        try {
            String strA = j.a(kVar.w().i());
            if (this.e.get(strA) == null) {
                return false;
            }
            return c(new File(c(), strA));
        } catch (Throwable unused) {
            return false;
        }
    }

    public void b() {
        if (this.f.get()) {
            return;
        }
        this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.a.1
            @Override // java.lang.Runnable
            public void run() {
                File[] fileArrListFiles;
                try {
                    String strC = a.this.c();
                    if (!TextUtils.isEmpty(strC)) {
                        File file = new File(strC);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles) {
                                try {
                                    a.this.a(new File(file2, "tt_open_ad_sdk_check_res.dat"), true);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                a.this.f.set(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(File file, boolean z) {
        byte[] bArrD;
        if (file == null) {
            return null;
        }
        try {
            if (!file.exists() || !file.isFile() || !file.canRead() || (bArrD = com.bytedance.sdk.openadsdk.utils.k.d(file)) == null || bArrD.length <= 0) {
                return null;
            }
            String strB = com.bytedance.sdk.openadsdk.core.a.b(new String(bArrD), com.bytedance.sdk.openadsdk.core.b.d());
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strB);
            if (z && jSONObject.length() > 0) {
                this.e.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public WebResourceResponse a(String str, String str2, String str3) {
        try {
            if (!this.f.get() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                return null;
            }
            try {
                if (str3.startsWith("http") && str3.contains("?")) {
                    str3 = str3.split("\\?")[0];
                    if (str3.endsWith("/")) {
                        str3 = str3.substring(0, str3.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
            String strA = v.a(n.a(), str3);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            String strA2 = j.a(str);
            if (TextUtils.isEmpty(strA2)) {
                return null;
            }
            File file = new File(c(), strA2);
            if (c(file)) {
                String strA3 = a(str2);
                if (TextUtils.isEmpty(strA3)) {
                    return null;
                }
                String strReplace = str3.replace(strA3, "");
                if (TextUtils.isEmpty(strReplace)) {
                    return null;
                }
                File file2 = new File(file, strReplace);
                if (a(strA2, strReplace, file2)) {
                    return new WebResourceResponse(strA, "utf-8", new FileInputStream(file2));
                }
            }
        } catch (Throwable th) {
            t.c("PlayableCache", "playable intercept error: ", th);
        }
        return null;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit != null && strArrSplit.length == 2) {
            if (strArrSplit[0] != null && strArrSplit[0].endsWith("/")) {
                str = str.substring(0, strArrSplit.length - 1);
            }
            if (strArrSplit[0] != null && strArrSplit[0].endsWith("index.html")) {
                str = strArrSplit[0];
            }
        }
        return str.replace("index.html", "");
    }

    private boolean a(String str, String str2, File file) {
        JSONObject jSONObject;
        String strOptString;
        return (file == null || !file.exists() || (jSONObject = this.e.get(str)) == null || (strOptString = jSONObject.optString(str2)) == null || !strOptString.equalsIgnoreCase(j.a(file))) ? false : true;
    }

    public void b(final k kVar) {
        if (kVar == null || kVar.w() == null || TextUtils.isEmpty(kVar.w().i())) {
            b.a(n.a(), kVar, -701, (String) null);
            return;
        }
        final String strI = kVar.w().i();
        if (this.g.contains(strI)) {
            return;
        }
        this.d.put(kVar, new C0060a().a(System.currentTimeMillis()));
        b.a(n.a(), kVar);
        final String strA = j.a(strI);
        final File file = new File(c(), strA);
        if (c(file)) {
            b.a(n.a(), kVar, -702, (String) null);
            b(file);
            this.d.remove(kVar);
        } else {
            try {
                com.bytedance.sdk.openadsdk.utils.k.c(file);
            } catch (Throwable unused) {
            }
            this.g.add(strI);
            e.a(n.a()).a(strI, new com.bytedance.sdk.a.b.b.a() { // from class: com.bytedance.sdk.openadsdk.core.h.a.2
                @Override // com.bytedance.sdk.a.b.b.a
                public File a(String str) {
                    return null;
                }

                @Override // com.bytedance.sdk.a.b.c.a
                public void a(long j, long j2) {
                }

                @Override // com.bytedance.sdk.a.b.b.a
                public void a(String str, File file2) {
                }

                @Override // com.bytedance.sdk.a.b.b.a
                public File b(String str) {
                    return new File(a.this.d(), strA + ".zip");
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void a(final p<File> pVar) {
                    a.this.g.remove(strI);
                    final C0060a c0060a = (C0060a) a.this.d.remove(kVar);
                    if (c0060a != null) {
                        c0060a.b(System.currentTimeMillis());
                    }
                    if (pVar != null && pVar.f1294a != null) {
                        a.this.c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.h.a.2.1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                long j;
                                long jB;
                                try {
                                    if (c0060a != null) {
                                        c0060a.c(System.currentTimeMillis());
                                    }
                                    al.a(((File) pVar.f1294a).getAbsolutePath(), a.this.c());
                                    if (c0060a != null) {
                                        c0060a.d(System.currentTimeMillis());
                                    }
                                    if (c0060a != null) {
                                        long jA = c0060a.a();
                                        jB = c0060a.b();
                                        j = jA;
                                    } else {
                                        j = 0;
                                        jB = 0;
                                    }
                                    b.a(n.a(), kVar, j, jB);
                                    a.this.a(file);
                                    try {
                                        a.this.a(new File(file, "tt_open_ad_sdk_check_res.dat"), true);
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable th) {
                                    t.c("PlayableCache", "unzip error: ", th);
                                    b.a(n.a(), kVar, -704, th.getMessage());
                                }
                                try {
                                    ((File) pVar.f1294a).delete();
                                } catch (Throwable unused3) {
                                }
                            }
                        });
                        return;
                    }
                    int iIntValue = -700;
                    if (pVar != null && pVar.h != 0) {
                        iIntValue = Long.valueOf(pVar.h).intValue();
                    }
                    b.a(n.a(), kVar, iIntValue, (String) null);
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(p<File> pVar) {
                    a.this.g.remove(strI);
                    a.this.d.remove(kVar);
                    int iIntValue = -700;
                    String message = null;
                    if (pVar != null) {
                        if (pVar.h != 0) {
                            iIntValue = Long.valueOf(pVar.h).intValue();
                        } else if (pVar.aFR != null && pVar.aFR.aFZ != null && pVar.aFR.aFZ.f1290a != 0) {
                            iIntValue = pVar.aFR.aFZ.f1290a;
                        }
                        if (pVar.aFR != null) {
                            message = pVar.aFR.getMessage();
                        }
                    }
                    b.a(n.a(), kVar, iIntValue, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        b(file);
        try {
            h.b().p().a(file);
        } catch (Throwable unused) {
        }
    }

    private void b(File file) {
        try {
            if (file.exists()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (file.setLastModified(jCurrentTimeMillis)) {
                    return;
                }
                file.renameTo(file);
                if (file.lastModified() < jCurrentTimeMillis) {
                    t.d("PlayableCache", "Last modified date " + new Date(file.lastModified()) + " is not set for file " + file.getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
        }
    }

    private boolean c(File file) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return false;
        }
        return Arrays.asList(list).contains("index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        File file = new File(d(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        File externalCacheDir;
        if (TextUtils.isEmpty(this.f1721b)) {
            try {
                if (("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && n.a().getExternalCacheDir() != null) {
                    externalCacheDir = n.a().getExternalCacheDir();
                } else {
                    externalCacheDir = n.a().getCacheDir();
                }
                File file = new File(externalCacheDir, "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f1721b = file.getAbsolutePath();
            } catch (Throwable th) {
                t.e("PlayableCache", "init root path error: " + th);
            }
        }
        return this.f1721b;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.h.a$a, reason: collision with other inner class name */
    private static class C0060a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1728b;
        long c;
        long d;

        private C0060a() {
        }

        public long a() {
            return this.f1728b - this.f1727a;
        }

        public long b() {
            return this.d - this.c;
        }

        public C0060a a(long j) {
            this.f1727a = j;
            return this;
        }

        public C0060a b(long j) {
            this.f1728b = j;
            return this;
        }

        public C0060a c(long j) {
            this.c = j;
            return this;
        }

        public C0060a d(long j) {
            this.d = j;
            return this;
        }
    }
}
