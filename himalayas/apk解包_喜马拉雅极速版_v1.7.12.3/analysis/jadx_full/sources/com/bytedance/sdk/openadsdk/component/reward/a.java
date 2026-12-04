package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile a f1506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1507b;
    private final h c;
    private Map<k, Long> d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.a$a, reason: collision with other inner class name */
    interface InterfaceC0055a<T> {
        void a(boolean z, T t);
    }

    public void a(String str) {
        this.c.d(str);
    }

    public void a() {
        File externalCacheDir;
        File[] fileArrListFiles;
        File file;
        File[] fileArrListFiles2;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(this.f1507b.getDataDir(), "shared_prefs");
            } else {
                file = new File(this.f1507b.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    try {
                        String strReplace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.f1507b.deleteSharedPreferences(strReplace);
                        } else {
                            this.f1507b.getSharedPreferences(strReplace, 0).edit().clear().apply();
                            com.bytedance.sdk.openadsdk.utils.k.c(file2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            if (("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && this.f1507b.getExternalCacheDir() != null) {
                externalCacheDir = this.f1507b.getExternalCacheDir();
            } else {
                externalCacheDir = this.f1507b.getCacheDir();
            }
            if (externalCacheDir == null || !externalCacheDir.exists() || !externalCacheDir.isDirectory() || (fileArrListFiles = externalCacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.openadsdk.utils.k.c(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void a(AdSlot adSlot, k kVar) {
        a(adSlot);
        if (kVar != null) {
            try {
                this.c.a(adSlot.getCodeId(), kVar.aa().toString());
            } catch (Throwable unused) {
            }
        }
    }

    public AdSlot b(String str) {
        return this.c.e(str);
    }

    public void a(AdSlot adSlot) {
        this.c.a(adSlot);
    }

    public void b(AdSlot adSlot) {
        this.c.b(adSlot);
    }

    public AdSlot b() {
        return this.c.a();
    }

    public static a a(Context context) {
        if (f1506a == null) {
            synchronized (a.class) {
                if (f1506a == null) {
                    f1506a = new a(context);
                }
            }
        }
        return f1506a;
    }

    private a(Context context) {
        this.f1507b = context == null ? n.a() : context.getApplicationContext();
        this.c = new h(this.f1507b, "sp_full_screen_video");
    }

    public String a(k kVar) {
        if (kVar == null || kVar.w() == null || TextUtils.isEmpty(kVar.w().g())) {
            return null;
        }
        return a(kVar.w().g(), kVar.w().j(), String.valueOf(ah.d(kVar.M())));
    }

    public String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.utils.j.a(str);
        }
        File fileA = a(this.f1507b, a(String.valueOf(str3), com.bytedance.sdk.openadsdk.multipro.b.b()), str2);
        if (fileA != null && fileA.exists() && fileA.isFile()) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public k c(String str) {
        k kVarA;
        long jB = this.c.b(str);
        boolean zC = this.c.c(str);
        if (!(System.currentTimeMillis() - jB < 10800000) || zC) {
            return null;
        }
        try {
            String strA = this.c.a(str);
            if (TextUtils.isEmpty(strA) || (kVarA = com.bytedance.sdk.openadsdk.core.c.a(new JSONObject(strA))) == null || kVarA.w() == null) {
                return null;
            }
            r rVarW = kVarA.w();
            if (TextUtils.isEmpty(a(rVarW.g(), rVarW.j(), str))) {
                return null;
            }
            return kVarA;
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(String str, boolean z) {
        if (z) {
            return "full_screen_video_cache_" + str + "/";
        }
        return "/full_screen_video_cache_" + str + "/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, k kVar, long j, p pVar) {
        Long lRemove = this.d.remove(kVar);
        long jElapsedRealtime = lRemove == null ? 0L : SystemClock.elapsedRealtime() - lRemove.longValue();
        com.bytedance.sdk.openadsdk.c.d.m(this.f1507b, kVar, "fullscreen_interstitial_ad", z ? "load_video_success" : "load_video_error", ah.a(z, kVar, jElapsedRealtime, j, (z || pVar == null || pVar.aFR == null) ? null : pVar.aFR.getMessage()));
    }

    public void a(final k kVar, final InterfaceC0055a<Object> interfaceC0055a) {
        this.d.put(kVar, Long.valueOf(SystemClock.elapsedRealtime()));
        if (kVar == null || kVar.w() == null || TextUtils.isEmpty(kVar.w().g())) {
            if (interfaceC0055a != null) {
                interfaceC0055a.a(false, null);
            }
            a(false, kVar, -1L, null);
            return;
        }
        String strG = kVar.w().g();
        String strJ = kVar.w().j();
        if (TextUtils.isEmpty(strJ)) {
            strJ = com.bytedance.sdk.openadsdk.utils.j.a(strG);
        }
        final String str = strJ;
        int iD = ah.d(kVar.M());
        String strA = a(String.valueOf(iD), com.bytedance.sdk.openadsdk.multipro.b.b());
        t.e("FullScreenVideoCache", "ritId:" + iD + ",cacheDirPath=" + strA);
        final File fileA = a(this.f1507b, strA, str);
        com.bytedance.sdk.openadsdk.g.e.a(this.f1507b).a(strG, new com.bytedance.sdk.a.b.b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.3
            @Override // com.bytedance.sdk.a.b.c.a
            public void a(long j, long j2) {
            }

            @Override // com.bytedance.sdk.a.b.b.a
            public File a(String str2) {
                try {
                    File parentFile = fileA.getParentFile();
                    if (parentFile == null || !parentFile.exists()) {
                        return null;
                    }
                    return com.bytedance.sdk.openadsdk.core.h.b().o().a(str, parentFile);
                } catch (IOException e) {
                    t.e("FullScreenVideoCache", "datastoreGet throw IOException : " + e.toString());
                    return null;
                }
            }

            @Override // com.bytedance.sdk.a.b.b.a
            public void a(String str2, File file) {
                if (file != null) {
                    a.this.a(file);
                }
            }

            @Override // com.bytedance.sdk.a.b.b.a
            public File b(String str2) {
                return fileA;
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void a(p<File> pVar) {
                if (pVar != null && pVar.f1294a != null) {
                    InterfaceC0055a interfaceC0055a2 = interfaceC0055a;
                    if (interfaceC0055a2 != null) {
                        interfaceC0055a2.a(true, null);
                    }
                    a.this.a(true, kVar, 0L, pVar);
                    return;
                }
                InterfaceC0055a interfaceC0055a3 = interfaceC0055a;
                if (interfaceC0055a3 != null) {
                    interfaceC0055a3.a(false, null);
                }
                a.this.a(false, kVar, pVar == null ? -3L : pVar.h, pVar);
            }

            @Override // com.bytedance.sdk.a.d.p.a
            public void b(p<File> pVar) {
                InterfaceC0055a interfaceC0055a2 = interfaceC0055a;
                if (interfaceC0055a2 != null) {
                    interfaceC0055a2.a(false, null);
                }
                a.this.a(false, kVar, pVar == null ? -2L : pVar.h, pVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        try {
            com.bytedance.sdk.openadsdk.core.h.b().o().a(file);
        } catch (IOException e) {
            t.e("FullScreenVideoCache", "trimFileCache IOException:" + e.toString());
        }
    }

    private File a(Context context, String str, String str2) {
        return com.bytedance.sdk.openadsdk.utils.k.a(context, com.bytedance.sdk.openadsdk.multipro.b.b(), str, str2);
    }
}
