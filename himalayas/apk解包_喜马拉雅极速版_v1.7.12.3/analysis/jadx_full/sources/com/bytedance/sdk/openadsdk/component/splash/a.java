package com.bytedance.sdk.openadsdk.component.splash;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.l;
import com.bytedance.sdk.openadsdk.core.e.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ak;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.lite.main.model.album.h;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.WeakHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class a implements ak.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Integer f1575a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Integer f1576b = 2;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile a c;
    private Context d;
    private c g;
    private d h;
    private final ak e = new ak(Looper.getMainLooper(), this);
    private final WeakHashMap<Integer, b> f = new WeakHashMap<>();
    private final ScheduledExecutorService i = Executors.newSingleThreadScheduledExecutor();
    private long j = 0;
    private long k = 0;
    private AtomicBoolean l = new AtomicBoolean(false);

    interface b {
        void a();

        void a(n nVar);
    }

    private a(Context context) {
        if (context != null) {
            this.d = context.getApplicationContext();
        }
    }

    static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context);
                }
            }
        }
        return c;
    }

    private Context f() {
        Context context = this.d;
        return context != null ? context : com.bytedance.sdk.openadsdk.core.n.a();
    }

    void a(n nVar) {
        if (nVar == null) {
            return;
        }
        File fileA = com.bytedance.sdk.openadsdk.component.splash.c.a(f(), com.bytedance.sdk.openadsdk.multipro.b.b() ? "splash_ad_cache/" : "/splash_ad_cache/", "tt_splash_image_cache");
        if (fileA == null) {
            return;
        }
        a(nVar.a().P());
        a(nVar, fileA);
    }

    void b(n nVar) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "has_video_ad_cache", (Boolean) true);
        } else {
            f().getSharedPreferences("tt_splash", 0).edit().putBoolean("has_video_ad_cache", true).apply();
        }
    }

    private void a(n nVar, File file) {
        d dVar = this.h;
        if (dVar == null) {
            this.h = new d(nVar, file);
        } else {
            dVar.a(nVar);
            this.h.a(file);
        }
        this.i.execute(this.h);
    }

    private void a(long j) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "expiration", Long.valueOf(j));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", h.ALBUM_INFO_TYPE_UPDATE, Long.valueOf(System.currentTimeMillis() / 1000));
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "has_ad_cache", (Boolean) true);
            return;
        }
        f().getSharedPreferences("tt_splash", 0).edit().putLong("expiration", j).putLong(h.ALBUM_INFO_TYPE_UPDATE, System.currentTimeMillis() / 1000).putBoolean("has_ad_cache", true).apply();
    }

    void a(b bVar) {
        this.f.put(f1576b, bVar);
        this.i.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.1
            @Override // java.lang.Runnable
            public void run() {
                k kVar;
                Message messageObtainMessage = a.this.e.obtainMessage();
                messageObtainMessage.what = 2;
                try {
                    com.bytedance.sdk.openadsdk.core.e.a aVarG = a.this.g();
                    n nVar = new n(aVarG, null, null);
                    if (aVarG != null && aVarG.c() != null && !aVarG.c().isEmpty() && (kVar = aVarG.c().get(0)) != null) {
                        nVar.a(kVar);
                    }
                    messageObtainMessage.obj = nVar;
                } catch (Throwable th) {
                    a.this.e.sendMessage(messageObtainMessage);
                    throw th;
                }
                a.this.e.sendMessage(messageObtainMessage);
            }
        });
    }

    void b(b bVar) {
        File fileA = com.bytedance.sdk.openadsdk.component.splash.c.a(f(), com.bytedance.sdk.openadsdk.multipro.b.b() ? "splash_ad_cache/" : "/splash_ad_cache/", "tt_splash_image_cache");
        if (fileA == null || !fileA.exists() || !fileA.isFile() || fileA.length() <= 0) {
            bVar.a();
        } else {
            this.f.put(f1575a, bVar);
            this.i.execute(b(fileA));
        }
    }

    private Runnable b(File file) {
        c cVar = this.g;
        if (cVar == null) {
            this.g = new c(file);
        } else {
            cVar.a(file);
        }
        return this.g;
    }

    boolean a() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "has_ad_cache", false);
        }
        return f().getSharedPreferences("tt_splash", 0).getBoolean("has_ad_cache", false);
    }

    boolean b() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "has_video_ad_cache", false);
        }
        return f().getSharedPreferences("tt_splash", 0).getBoolean("has_video_ad_cache", false);
    }

    C0058a c() {
        C0058a c0058a = new C0058a();
        boolean z = true;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            long jA = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", "expiration", 0L);
            long jA2 = com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash", h.ALBUM_INFO_TYPE_UPDATE, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jCurrentTimeMillis >= jA2 && jCurrentTimeMillis < jA) {
                z = false;
            }
            c0058a.f1582a = z;
            c0058a.f1583b = jA2;
            c0058a.c = jA;
            c0058a.d = jCurrentTimeMillis;
            return c0058a;
        }
        SharedPreferences sharedPreferences = f().getSharedPreferences("tt_splash", 0);
        long j = sharedPreferences.getLong("expiration", 0L);
        long j2 = sharedPreferences.getLong(h.ALBUM_INFO_TYPE_UPDATE, 0L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis2 >= j2 && jCurrentTimeMillis2 < j) {
            z = false;
        }
        c0058a.f1582a = z;
        c0058a.f1583b = j2;
        c0058a.c = j;
        c0058a.d = jCurrentTimeMillis2;
        return c0058a;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.splash.a$a, reason: collision with other inner class name */
    static class C0058a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f1582a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1583b = 0;
        long c = 0;
        long d = 0;

        C0058a() {
        }
    }

    public String a(String str, boolean z) {
        if (z) {
            return "splash_video_cache_" + str + "/";
        }
        return "/splash_video_cache_" + str + "/";
    }

    public void a(File file) {
        try {
            com.bytedance.sdk.openadsdk.core.h.b().o().a(file);
        } catch (IOException e) {
            t.e("SplashAdCacheManager", "trimFileCache IOException:" + e.toString());
        }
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
            str2 = j.a(str);
        }
        File fileA = com.bytedance.sdk.openadsdk.component.splash.c.a(this.d, a(String.valueOf(str3), com.bytedance.sdk.openadsdk.multipro.b.b()), str2);
        if (fileA != null && fileA.exists() && fileA.isFile()) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ak.a
    public void a(Message message) {
        if (message.what == 1) {
            b bVarRemove = this.f.remove(f1575a);
            if (bVarRemove != null) {
                if (message.obj != null && (message.obj instanceof n)) {
                    bVarRemove.a((n) message.obj);
                    t.b("SplashAdCacheManager", "缓存反序列化成功");
                } else {
                    bVarRemove.a();
                    t.b("SplashAdCacheManager", "缓存反序列化失败");
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("OnLoadCacheCallback is null: ");
            sb.append(bVarRemove == null);
            t.b("SplashAdCacheManager", sb.toString());
            this.e.removeCallbacksAndMessages(null);
            return;
        }
        if (message.what == 2) {
            b bVarRemove2 = this.f.remove(f1576b);
            if (bVarRemove2 != null) {
                if (message.obj != null && (message.obj instanceof n)) {
                    bVarRemove2.a((n) message.obj);
                    t.b("SplashAdCacheManager", "视频物料缓存反序列化成功");
                } else {
                    bVarRemove2.a();
                    t.b("SplashAdCacheManager", "视频物料缓存反序列化失败");
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("OnLoadCacheCallback is null: ");
            sb2.append(bVarRemove2 == null);
            t.b("SplashAdCacheManager", sb2.toString());
            this.e.removeCallbacksAndMessages(null);
        }
    }

    public boolean a(AdSlot adSlot, boolean z) {
        C0058a c0058aC = a(this.d).c();
        if (z && c0058aC.f1582a) {
            try {
                long j = c0058aC.d - c0058aC.f1583b;
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("available_type", 0);
                jSONObject.putOpt("creative_timeout_duration", Long.valueOf(j / 3600));
                com.bytedance.sdk.openadsdk.f.a.a().n(com.bytedance.sdk.openadsdk.f.a.d.b().a(4).c(adSlot.getCodeId()).b(jSONObject.toString()));
            } catch (Throwable unused) {
            }
        }
        return c0058aC.f1582a;
    }

    void d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_splash");
        } else {
            f().getSharedPreferences("tt_materialMeta", 0).edit().clear().apply();
            f().getSharedPreferences("tt_splash", 0).edit().clear().apply();
        }
    }

    void e() {
        File externalCacheDir;
        File[] fileArrListFiles;
        try {
            d();
        } catch (Throwable unused) {
        }
        try {
            if (("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && f().getExternalCacheDir() != null) {
                externalCacheDir = f().getExternalCacheDir();
            } else {
                externalCacheDir = f().getCacheDir();
            }
            if (externalCacheDir == null || !externalCacheDir.exists() || !externalCacheDir.isDirectory() || (fileArrListFiles = externalCacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.2
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains("splash_ad_cache") || name.contains("splash_video_cache");
                }
            })) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.openadsdk.utils.k.c(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f1585b;

        public c(File file) {
            this.f1585b = file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(File file) {
            this.f1585b = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar;
            byte[] bArrB;
            Message messageObtainMessage = a.this.e.obtainMessage();
            messageObtainMessage.what = 1;
            try {
                com.bytedance.sdk.openadsdk.core.e.a aVarG = a.this.g();
                n nVar = new n(aVarG, null, null);
                if (aVarG != null && aVarG.c() != null && !aVarG.c().isEmpty() && (kVar = aVarG.c().get(0)) != null && kVar.W() && (bArrB = b(this.f1585b)) != null && bArrB.length != 0) {
                    nVar.a(kVar);
                    nVar.a(bArrB);
                }
                messageObtainMessage.obj = nVar;
            } catch (Throwable th) {
                a.this.e.sendMessage(messageObtainMessage);
                throw th;
            }
            a.this.e.sendMessage(messageObtainMessage);
            try {
                a.this.d();
            } catch (Throwable unused) {
            }
        }

        private byte[] b(File file) throws Throwable {
            FileInputStream fileInputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    while (true) {
                        try {
                            int i = fileInputStream.read(bArr, 0, bArr.length);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } catch (Exception unused) {
                            byteArrayOutputStream.close();
                            if (fileInputStream != null) {
                            }
                            return byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                byteArrayOutputStream.close();
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                            } catch (IOException unused2) {
                            }
                            throw th;
                        }
                    }
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                } catch (IOException unused3) {
                }
            } catch (Exception unused4) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            fileInputStream.close();
            return byteArrayOutputStream.toByteArray();
        }
    }

    private static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private n f1586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f1587b;

        public d(n nVar, File file) {
            this.f1586a = nVar;
            this.f1587b = file;
        }

        public void a(n nVar) {
            this.f1586a = nVar;
        }

        public void a(File file) {
            this.f1587b = file;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            a();
            b();
        }

        private void a() throws Throwable {
            BufferedOutputStream bufferedOutputStream = null;
            try {
                if (this.f1586a != null && this.f1586a.b() != null) {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(this.f1587b));
                    try {
                        bufferedOutputStream2.write(this.f1586a.b());
                        bufferedOutputStream2.flush();
                        bufferedOutputStream = bufferedOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                }
                if (bufferedOutputStream == null) {
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                bufferedOutputStream.close();
            } catch (Throwable unused2) {
            }
        }

        private void b() {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("tt_materialMeta", "materialMeta", this.f1586a.c().d());
            } else {
                com.bytedance.sdk.openadsdk.core.n.a().getSharedPreferences("tt_materialMeta", 0).edit().putString("materialMeta", this.f1586a.c().d()).apply();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.e.a g() {
        String string;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            string = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_materialMeta", "materialMeta", (String) null);
        } else {
            string = f().getSharedPreferences("tt_materialMeta", 0).getString("materialMeta", null);
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                p.a aVarA = p.a.a(new JSONObject(string));
                if (aVarA != null && aVarA.h != null) {
                    return aVarA.h;
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private void b(AdSlot adSlot, l lVar) {
        if (this.l.getAndSet(true)) {
            t.b("splashLoad", "已在预加载开屏广告....不再发出");
            return;
        }
        if ((com.bytedance.sdk.openadsdk.core.n.h().i(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f) && lVar != null) {
            lVar.e = 2;
        }
        com.bytedance.sdk.openadsdk.core.n.f().a(adSlot, lVar, 4, new o.b() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.3
            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(int i, String str) {
                t.b("splashLoad", "广告物料预加载失败...." + str + i);
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(i);
                t.b("SplashAdCacheManager", sb.toString());
                a.this.l.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.o.b
            public void a(final com.bytedance.sdk.openadsdk.core.e.a aVar) {
                if (!com.bytedance.sdk.openadsdk.component.splash.c.b(aVar)) {
                    a.this.l.set(false);
                    return;
                }
                t.b("splashLoad", "广告物料预加载成功....");
                final k kVar = aVar.c().get(0);
                if (kVar.W()) {
                    final boolean z = kVar.w() != null;
                    com.bytedance.sdk.openadsdk.core.e.j jVarA = kVar.A();
                    if (jVarA == null) {
                        jVarA = kVar.C().get(0);
                    }
                    String strA = jVarA.a();
                    int iB = jVarA.b();
                    a.this.j = System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.component.splash.c.a(kVar, z ? 2 : 0);
                    a.this.k = SystemClock.elapsedRealtime();
                    com.bytedance.sdk.openadsdk.utils.n.a(a.this.d, strA, iB, new com.bytedance.sdk.openadsdk.utils.n.a() { // from class: com.bytedance.sdk.openadsdk.component.splash.a.3.1
                        @Override // com.bytedance.sdk.openadsdk.utils.n.a
                        public void a(byte[] bArr) {
                            com.bytedance.sdk.openadsdk.component.splash.c.a(aVar);
                            com.bytedance.sdk.openadsdk.component.splash.c.a(kVar);
                            if (!z) {
                                com.bytedance.sdk.openadsdk.c.d.a(kVar, "splash_ad", "download_creative_duration", System.currentTimeMillis() - a.this.j);
                            }
                            a.this.j = 0L;
                            t.b("SplashAdCacheManager", "图片数据加载的广告缓存到本地");
                            t.b("splashLoad", "预加载成功，广告缓存到本地----10");
                            a.a(a.this.d).a(new n(aVar, kVar, bArr));
                            if (z) {
                                com.bytedance.sdk.openadsdk.component.splash.c.a(a.this.k, false, true, kVar, 0L, null);
                            }
                            a.this.l.set(false);
                        }

                        @Override // com.bytedance.sdk.openadsdk.utils.n.a
                        public void a() {
                            com.bytedance.sdk.openadsdk.component.splash.c.a(aVar);
                            t.b("SplashAdCacheManager", "图片数据加载失败");
                            t.b("splashLoad", "图片数据预加载失败....");
                            if (z) {
                                com.bytedance.sdk.openadsdk.component.splash.c.a(a.this.k, false, false, kVar, -7L, null);
                            }
                            a.this.l.set(false);
                        }
                    });
                }
            }
        });
    }

    public void a(AdSlot adSlot, l lVar) {
        if (!com.bytedance.sdk.openadsdk.core.n.h().r() || adSlot == null) {
            return;
        }
        l lVar2 = lVar == null ? new l() : lVar.a();
        lVar2.f = System.currentTimeMillis();
        b(adSlot, lVar2);
    }
}
