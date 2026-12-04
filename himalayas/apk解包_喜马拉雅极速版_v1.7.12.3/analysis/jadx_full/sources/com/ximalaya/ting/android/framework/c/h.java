package com.ximalaya.ting.android.framework.c;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.animation.AlphaAnimation;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.coloros.mcssdk.mode.Message;
import com.d.a.ad;
import com.d.a.u;
import com.d.a.y;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.v;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static final int btn = com.ximalaya.ting.android.framework.c.g.framework_image_manager_target;
    public static String bto = "";
    private static volatile h btp;
    private u aZc;
    private Context btq;
    private k btr;
    private com.d.a.d bts;
    private okhttp3.c btt;
    private Map<ImageView, com.ximalaya.ting.android.framework.c.d> btu;
    private com.ximalaya.ting.android.framework.c.i btv;
    private Method btw;
    private List<ad> btx;
    private okhttp3.internal.a.f internalCache;
    com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a bty = new com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a() { // from class: com.ximalaya.ting.android.framework.c.h.7
        @Override // com.ximalaya.ting.android.routeservice.service.b.a.InterfaceC0287a
        public void a(boolean z, Config config) {
            h hVar = h.this;
            hVar.cb(hVar.btq);
        }
    };
    private final ConcurrentHashMap<String, WeakReference<g>> btz = new ConcurrentHashMap<>();
    private final Handler be = new Handler(Looper.getMainLooper());

    public interface a {
        void e(String str, Bitmap bitmap);
    }

    public interface b {
        void m(int i, String str);
    }

    public interface c {
        void f(String str, Bitmap bitmap);
    }

    public static class e {
        public int bbn;
        public int bbo;
        public int btR;
        public boolean btS = false;
        public boolean btT = true;
    }

    private interface g {
        void n(int i, String str);
    }

    public interface j {
        String Cb();

        Bitmap m(Bitmap bitmap);
    }

    File bh(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    long u(File file) {
        long blockCount;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCount = (((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize())) / 50;
        } catch (IllegalArgumentException unused) {
            blockCount = 5242880;
        }
        return Math.max(Math.min(blockCount, 104857600L), 5242880L);
    }

    private class d implements InvocationHandler {
        private okhttp3.internal.a.f btQ;

        d(okhttp3.internal.a.f fVar) {
            this.btQ = fVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Exception {
            if ("get".equals(method.getName())) {
                try {
                    aa aaVar = (aa) objArr[0];
                    com.ximalaya.ting.android.xmutil.d.i("diskcache get", "" + b(aaVar));
                    objArr[0] = aaVar.aDx().ox(b(aaVar)).aDB();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return method.invoke(this.btQ, objArr);
            }
            if ("put".equals(method.getName())) {
                try {
                    ac acVar = (ac) objArr[0];
                    objArr[0] = acVar.aDF().i(acVar.aCa().aDx().ox(b(acVar.aCa())).aDB()).aDL();
                    com.ximalaya.ting.android.xmutil.d.i("diskcache put", "" + b(acVar.aCa()));
                    return method.invoke(this.btQ, objArr);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    throw e2;
                }
            }
            if ("remove".equals(method.getName())) {
                aa aaVar2 = (aa) objArr[0];
                objArr[0] = aaVar2.aDx().ox(b(aaVar2)).aDB();
                return method.invoke(this.btQ, objArr);
            }
            if (com.ximalaya.ting.lite.main.model.album.h.ALBUM_INFO_TYPE_UPDATE.equals(method.getName())) {
                ac acVar2 = (ac) objArr[0];
                objArr[0] = acVar2.aDF().i(acVar2.aCa().aDx().ox(b(acVar2.aCa())).aDB()).aDL();
                ac acVar3 = (ac) objArr[0];
                objArr[0] = acVar3.aDF().i(acVar3.aCa().aDx().ox(b(acVar3.aCa())).aDB()).aDL();
                return method.invoke(this.btQ, objArr);
            }
            return method.invoke(this.btQ, objArr);
        }

        private String b(aa aaVar) {
            String string = aaVar.aBA().toString();
            String strCl = com.sina.util.dnscache.g.cl(string);
            String strOv = aaVar.ov("Host");
            return (TextUtils.isEmpty(strOv) || TextUtils.isEmpty(strCl)) ? string : string.replaceFirst(strCl, strOv);
        }
    }

    private x Ju() {
        File fileBh = bh(this.btq);
        okhttp3.c cVar = this.btt;
        if (cVar != null) {
            try {
                cVar.flush();
                this.btt.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.btt = new okhttp3.c(fileBh, u(fileBh));
        try {
            Field declaredField = this.btt.getClass().getDeclaredField("internalCache");
            declaredField.setAccessible(true);
            okhttp3.internal.a.f fVar = (okhttp3.internal.a.f) declaredField.get(this.btt);
            d dVar = new d(fVar);
            declaredField.set(this.btt, (okhttp3.internal.a.f) Proxy.newProxyInstance(dVar.getClass().getClassLoader(), fVar.getClass().getInterfaces(), dVar));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        x.a aVarA = com.ximalaya.ting.android.opensdk.httputil.b.akQ().b((URL) null).aDk().a(this.btt);
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(this.btq, aVarAkW != null ? aVarAkW.WF() : null, aVarA, false);
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < aVarA.aDh().size(); i2++) {
            okhttp3.u uVar = aVarA.aDh().get(i2);
            if (uVar != null && (uVar instanceof com.ximalaya.ting.android.opensdk.httputil.d)) {
                z = true;
            }
            if (uVar != null && (uVar instanceof f)) {
                z2 = true;
            }
        }
        if (!z) {
            aVarA.aDh().add(new com.ximalaya.ting.android.opensdk.httputil.d(this.btq));
        }
        if (!z2) {
            aVarA.d(new f());
        }
        x xVarADl = aVarA.aDl();
        if (!new File(bto).exists()) {
            new File(bto).mkdirs();
        }
        return xVarADl;
    }

    public static h bZ(Context context) {
        if (btp == null) {
            synchronized (h.class) {
                if (btp == null) {
                    btp = new h(context);
                }
            }
        }
        return btp;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void release() {
        if (btp != null) {
            btp.btq = null;
            if (btp.aZc != null) {
                btp.aZc.shutdown();
                btp.aZc = null;
            }
            if (btp.btr != null) {
                btp.btr.shutdown();
                btp.btr = null;
            }
            com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
            if (aVarAkW != null) {
                aVarAkW.a(btp.bty);
            }
            Map<ImageView, com.ximalaya.ting.android.framework.c.d> map = btp.btu;
            if (map != null) {
                Iterator<Map.Entry<ImageView, com.ximalaya.ting.android.framework.c.d>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    com.ximalaya.ting.android.framework.c.d value = it.next().getValue();
                    if (value != null) {
                        value.cancel();
                    }
                }
                map.clear();
            }
            if (btp.btv != null) {
                btp.btv.release();
            }
            btp = null;
        }
    }

    public static void Jv() {
        File[] fileArrListFiles;
        File file = new File(bto);
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            file2.delete();
        }
    }

    public static boolean j(ImageView imageView) {
        Object tag;
        return imageView != null && (tag = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_image)) != null && (tag instanceof Boolean) && ((Boolean) tag).booleanValue();
    }

    private void ca(Context context) {
        com.ximalaya.ting.android.routeservice.service.d.a aVar;
        if (context != null) {
            this.btq = context.getApplicationContext();
        } else {
            this.btq = BaseApplication.mAppInstance;
        }
        if (this.btq == null || (aVar = (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class)) == null) {
            return;
        }
        aVar.a(new com.ximalaya.ting.android.routeservice.service.d.a.InterfaceC0288a() { // from class: com.ximalaya.ting.android.framework.c.h.1
            @Override // com.ximalaya.ting.android.routeservice.service.d.a.InterfaceC0288a
            public void onSuccess(String str) {
                h.bto = str;
                if (new File(h.bto).exists()) {
                    return;
                }
                new File(h.bto).mkdirs();
            }
        });
    }

    public void cb(Context context) {
        ca(context);
        x xVarJu = Ju();
        k kVar = this.btr;
        if (kVar != null) {
            kVar.a(xVarJu);
        }
    }

    private h(Context context) {
        ca(context);
        this.btr = null;
        this.btr = new k(this.btq, Ju());
        this.bts = new com.d.a.m(bi(this.btq)) { // from class: com.ximalaya.ting.android.framework.c.h.2
            @Override // com.d.a.m, com.d.a.d
            public void d(String str, Bitmap bitmap) {
                int byteCount = bitmap.getByteCount();
                int iCm = ((com.ximalaya.ting.android.framework.g.b.cm(h.this.btq) * com.ximalaya.ting.android.framework.g.b.cn(h.this.btq)) * 4) / 3;
                if (byteCount > iCm) {
                    com.ximalaya.ting.android.xmutil.d.log("不加入内存缓存的图片 key:" + str + " bitmapSize:" + (byteCount / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) + " maxCacheSizeOfOneImage:" + (iCm / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
                    return;
                }
                com.ximalaya.ting.android.xmutil.d.log("加入内存缓存的图片 key:" + str + " bitmapSize:" + (byteCount / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) + " maxCacheSizeOfOneImage:" + (iCm / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
                super.d(str, bitmap);
            }
        };
        this.aZc = new u.a(this.btq).a(this.bts).a(this.btr).a(new u.c() { // from class: com.ximalaya.ting.android.framework.c.h.3
            @Override // com.d.a.u.c
            public void a(u uVar, Uri uri, Exception exc) {
                com.ximalaya.ting.android.xmutil.d.i("ImageManager2", "Load image " + uri.toString() + " fail, reason: " + exc.toString());
            }
        }).BD();
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null) {
            aVarAkW.a(this.bty);
        }
        this.btu = new WeakHashMap();
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            this.btv = new com.ximalaya.ting.android.framework.c.i(true);
        }
    }

    static int bi(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 10485760;
        }
        return (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * com.xiaomi.clientreport.data.Config.DEFAULT_MAX_FILE_LENGTH) / 7);
    }

    public InputStream eY(String str) {
        okhttp3.ad adVarADE;
        ac acVarA = a(new aa.a().ox(str).aDB());
        if (acVarA == null || (adVarADE = acVarA.aDE()) == null) {
            return null;
        }
        return adVarADE.byteStream();
    }

    private ac a(aa aaVar) {
        try {
            if (this.btw == null || this.internalCache == null) {
                Field declaredField = this.btt.getClass().getDeclaredField("internalCache");
                declaredField.setAccessible(true);
                this.internalCache = (okhttp3.internal.a.f) declaredField.get(this.btt);
                this.btw = this.internalCache.getClass().getDeclaredMethod("get", aa.class);
                this.btw.setAccessible(true);
            }
            return (ac) this.btw.invoke(this.internalCache, aaVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean eZ(String str) {
        try {
            aa aaVarADB = new aa.a().ox(str).aDB();
            Method declaredMethod = this.btt.getClass().getDeclaredMethod("get", aa.class);
            declaredMethod.setAccessible(true);
            return ((ac) declaredMethod.invoke(this.btt, aaVarADB)) != null;
        } catch (ClassCastException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (IllegalArgumentException e4) {
            e4.printStackTrace();
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
        }
    }

    public void put(String str, Bitmap bitmap) {
        com.d.a.d dVar;
        if (str == null || bitmap == null || (dVar = this.bts) == null) {
            return;
        }
        dVar.d(str, bitmap);
    }

    public String fa(String str) {
        if (this.btq == null) {
            this.btq = BaseApplication.getMyApplicationContext();
        }
        return (this.btq.getCacheDir() + File.separator + "picasso-cache") + File.separator + b.f.pa(str).aFW().aFZ() + ".1";
    }

    public Bitmap fb(String str) throws Exception {
        aa.a aVarD = com.ximalaya.ting.android.opensdk.httputil.a.d(str, null);
        aVarD.bz("user-agent", com.ximalaya.ting.android.framework.g.u.cD(this.btq));
        byte[] bArrADM = com.ximalaya.ting.android.opensdk.httputil.b.akQ().d(aVarD.aDB()).aDE().aDM();
        return BitmapFactory.decodeByteArray(bArrADM, 0, bArrADM.length);
    }

    public void fc(String str) {
        a(str, (a) null);
    }

    public void a(String str, a aVar) {
        a(str, (e) null, aVar);
    }

    public void a(String str, a aVar, boolean z) {
        a(str, (e) null, aVar, z);
    }

    public void a(String str, e eVar, a aVar) {
        a(str, eVar, aVar, true);
    }

    public void a(String str, e eVar, a aVar, boolean z) {
        a(str, eVar, z, aVar, (c) null);
    }

    public void a(final String str, e eVar, final boolean z, final a aVar, final c cVar) {
        Bitmap bitmapCU;
        if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.e(str, null);
            }
            if (cVar != null) {
                cVar.f(str, null);
                return;
            }
            return;
        }
        if (this.bts != null && !fh(str) && (bitmapCU = this.bts.cU(str)) != null) {
            if (aVar != null) {
                aVar.e(str, bitmapCU);
                return;
            }
            return;
        }
        if (!fh(str)) {
            File fileFd = fd(str);
            if (fileFd != null && fileFd.exists()) {
                if (aVar != null) {
                    com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.h.4
                        @Override // java.lang.Runnable
                        public void run() {
                            final Bitmap bitmapFg = h.this.fg(str);
                            h.this.put(str, bitmapFg);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.h.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    aVar.e(str, bitmapFg);
                                    if (cVar != null) {
                                        cVar.f(str, bitmapFg);
                                    }
                                }
                            });
                        }
                    });
                }
                com.ximalaya.ting.android.xmutil.d.i("ImageManager2", "download, got from downloaded, url : " + str);
                return;
            }
        } else {
            String strFa = fa(str);
            if (!TextUtils.isEmpty(strFa) && new File(strFa).exists() && aVar != null) {
                aVar.e(strFa, BitmapFactory.decodeFile(strFa));
                return;
            }
        }
        final y yVarCV = this.aZc.cV(str);
        if (eVar != null) {
            if (eVar.bbn > 0 && eVar.bbo > 0) {
                yVarCV.bg(eVar.bbn, eVar.bbo);
            }
            if (eVar.btS && eVar.btR > 0) {
                yVarCV.gq(eVar.btR);
            }
        }
        yVarCV.b(u.e.HIGH);
        yVarCV.aT("ImageManager2");
        final ad adVar = new ad() { // from class: com.ximalaya.ting.android.framework.c.h.5
            @Override // com.d.a.ad
            public void E(Drawable drawable) {
            }

            @Override // com.d.a.ad
            public void b(final Bitmap bitmap, u.d dVar) {
                h.this.put(str, bitmap);
                if (aVar != null) {
                    if (h.fh(str)) {
                        String strFa2 = h.this.fa(str);
                        a aVar2 = aVar;
                        if (TextUtils.isEmpty(strFa2)) {
                            strFa2 = str;
                        }
                        aVar2.e(strFa2, bitmap);
                    } else {
                        aVar.e(str, bitmap);
                    }
                }
                if (z && bitmap != null && !TextUtils.isEmpty(h.bto) && !TextUtils.isEmpty(str) && !h.fh(str)) {
                    com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.h.5.1
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            File fileFd2 = h.this.fd(str);
                            String str2 = fileFd2.getAbsolutePath() + "temp";
                            try {
                                h.this.a(bitmap, str2, str, cVar);
                                File file = new File(str2);
                                if (file.exists()) {
                                    file.renameTo(fileFd2);
                                }
                            } catch (IOException e2) {
                                e2.printStackTrace();
                                com.ximalaya.ting.android.framework.g.k.fB(str2);
                            }
                        }
                    });
                }
                if (h.this.btx != null) {
                    h.this.btx.remove(this);
                }
            }

            @Override // com.d.a.ad
            public void D(Drawable drawable) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(str, null);
                }
                c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.f(str, null);
                }
                if (h.this.btx != null) {
                    h.this.btx.remove(this);
                }
            }
        };
        if (this.btx == null) {
            this.btx = new Vector();
        }
        this.btx.add(adVar);
        if (aVar instanceof b) {
            a(str, (b) aVar);
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            yVarCV.b(adVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.h.6
                @Override // java.lang.Runnable
                public void run() {
                    yVarCV.b(adVar);
                }
            });
        }
    }

    public File fd(String str) {
        if (str == null) {
            return null;
        }
        return new File(bto, com.ximalaya.ting.android.player.n.jr(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fe(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            try {
                file.delete();
            } catch (Exception e2) {
                com.ximalaya.ting.android.xmutil.d.e(e2);
            }
        }
    }

    public void ff(String str) {
        File fileFd = fd(str);
        if (fileFd == null || !fileFd.exists()) {
            return;
        }
        fileFd.delete();
    }

    public Bitmap fg(String str) {
        Bitmap bitmapCU;
        if (str == null) {
            return null;
        }
        com.d.a.d dVar = this.bts;
        if (dVar != null && (bitmapCU = dVar.cU(str)) != null) {
            return bitmapCU;
        }
        File fileFd = fd(str);
        if (fileFd == null || !fileFd.exists()) {
            return null;
        }
        Bitmap bitmapK = com.ximalaya.ting.android.opensdk.util.e.k(fileFd.getPath(), com.ximalaya.ting.android.framework.g.b.cm(this.btq), com.ximalaya.ting.android.framework.g.b.cn(this.btq));
        com.d.a.d dVar2 = this.bts;
        if (dVar2 != null && bitmapK != null) {
            dVar2.d(str, bitmapK);
        }
        return bitmapK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap, String str, String str2, c cVar) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str), Message.MESSAGE_BASE);
            try {
                int i2 = Build.VERSION.SDK_INT >= 11 ? 100 : 70;
                if (str2.endsWith(".png") || str2.endsWith(".PNG")) {
                    bitmap.compress(Bitmap.CompressFormat.PNG, i2, bufferedOutputStream);
                } else {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, i2, bufferedOutputStream);
                }
                com.ximalaya.ting.android.xmutil.d.i("ImageManager2", "write to downloaded, url : " + str2);
                bufferedOutputStream.close();
                if (cVar != null) {
                    cVar.f(str2, bitmap);
                }
            } catch (Throwable th) {
                th = th;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
    }

    public void a(ImageView imageView, String str, int i2) {
        a(imageView, str, i2, true);
    }

    public void a(ImageView imageView, String str, int i2, int i3) {
        a(null, imageView, str, i2, i3, 0, 0, null, null, true, false);
    }

    public void a(ImageView imageView, String str, int i2, boolean z) {
        a(null, imageView, str, i2, 0, 0, 0, null, null, z);
    }

    public void a(BaseFragment baseFragment, ImageView imageView, String str, int i2) {
        a(baseFragment, imageView, str, i2, 0, imageView.getWidth(), imageView.getHeight(), null, null, true);
    }

    public void a(ImageView imageView, String str, int i2, a aVar) {
        a(null, imageView, str, i2, 0, imageView.getWidth(), imageView.getHeight(), aVar, null, true);
    }

    public void a(BaseFragment baseFragment, ImageView imageView, String str, int i2, int i3, a aVar) {
        a(baseFragment, imageView, str, i2, i3, imageView.getWidth(), imageView.getHeight(), aVar, null, true);
    }

    public void a(ImageView imageView, String str, int i2, int i3, int i4) {
        a(null, imageView, str, i2, 0, i3, i4, null, null, true);
    }

    public void a(ImageView imageView, String str, int i2, int i3, int i4, a aVar) {
        a(null, imageView, str, i2, 0, i3, i4, aVar, null, true);
    }

    public void a(Object obj, ImageView imageView, String str, int i2, int i3, int i4, int i5, a aVar, j jVar, boolean z) {
        a(obj, imageView, str, i2, i3, i4, i5, aVar, jVar, z, false);
    }

    public static void a(Bitmap bitmap, ImageView imageView) {
        if (bitmap == null || imageView == null) {
            return;
        }
        int byteCount = bitmap.getByteCount();
        if (byteCount <= 104857600) {
            a(imageView, bitmap);
            return;
        }
        float f2 = 1.048576E8f / byteCount;
        int width = (int) (bitmap.getWidth() * f2);
        int height = (int) (bitmap.getHeight() * f2);
        int iKx = com.ximalaya.ting.android.framework.g.i.Kx();
        if (iKx != 0 && (width > iKx || height > iKx)) {
            if (height >= width) {
                width = (width * iKx) / height;
                height = iKx;
            } else {
                height = (height * iKx) / width;
                width = iKx;
            }
        }
        a(imageView, Bitmap.createScaledBitmap(bitmap, width, height, false));
    }

    private static void a(ImageView imageView, Bitmap bitmap) {
        Object tag = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_img_show_with_fade);
        if (tag != null && (tag instanceof u.d) && tag == u.d.NETWORK) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(2000L);
            alphaAnimation.setInterpolator(new DecelerateInterpolator());
            imageView.startAnimation(alphaAnimation);
        }
        imageView.setImageBitmap(bitmap);
    }

    private int[] a(ImageView imageView, float f2, float f3, boolean z) {
        int[] iArr = new int[2];
        if (imageView != null) {
            iArr[0] = imageView.getWidth();
            iArr[1] = imageView.getHeight();
            if (iArr[0] <= 0 && iArr[1] <= 0) {
                iArr[0] = imageView.getMeasuredWidth();
                iArr[1] = imageView.getMeasuredHeight();
            }
            if (iArr[0] <= 0 && iArr[1] <= 0 && imageView.getLayoutParams() != null) {
                int i2 = imageView.getLayoutParams().width;
                int i3 = imageView.getLayoutParams().height;
                if (i2 > 0 && i3 > 0) {
                    iArr[0] = i2;
                    iArr[1] = i3;
                }
            }
            if (iArr[0] <= 0 && f2 > 0.0f) {
                if (f2 > 1.0f) {
                    f2 = 1.0f / f2;
                }
                iArr[0] = (int) (com.ximalaya.ting.android.framework.g.b.cm(imageView.getContext()) * f2);
            }
            if (iArr[1] <= 0 && f2 > 0.0f && z) {
                iArr[1] = iArr[0];
            } else if (iArr[1] <= 0 && !z && f3 > 0.0f) {
                if (f3 > 1.0f) {
                    f3 = 1.0f / f3;
                }
                iArr[1] = (int) (com.ximalaya.ting.android.framework.g.b.cn(imageView.getContext()) * f3);
            }
        }
        return iArr;
    }

    public static boolean fh(String str) {
        return !TextUtils.isEmpty(str) && (str.indexOf(".gif") > 0 || str.indexOf(".webp") > 0);
    }

    public void At() {
        com.d.a.d dVar = this.bts;
        if (dVar != null) {
            dVar.clear();
        }
    }

    public void jn(int i2) {
        At();
    }

    public void a(ImageView imageView, com.ximalaya.ting.android.framework.c.d dVar) {
        com.ximalaya.ting.android.framework.c.d dVarRemove;
        Map<ImageView, com.ximalaya.ting.android.framework.c.d> map = this.btu;
        if (map == null) {
            return;
        }
        if (map.containsKey(imageView) && (dVarRemove = this.btu.remove(imageView)) != null) {
            dVarRemove.cancel();
        }
        this.btu.put(imageView, dVar);
    }

    public void k(ImageView imageView) {
        com.ximalaya.ting.android.framework.c.d dVarRemove;
        Map<ImageView, com.ximalaya.ting.android.framework.c.d> map = this.btu;
        if (map == null || !map.containsKey(imageView) || (dVarRemove = this.btu.remove(imageView)) == null) {
            return;
        }
        dVarRemove.cancel();
    }

    public void a(ImageView imageView, com.ximalaya.ting.android.framework.c.j jVar) {
        if (jVar == null || imageView == null) {
            return;
        }
        a(jVar.tag, imageView, jVar.url, jVar.resId, jVar.bup, imageView.getWidth(), imageView.getHeight(), jVar.JI(), jVar.JJ(), jVar.btT, true);
    }

    public void a(Object obj, final ImageView imageView, final String str, int i2, int i3, int i4, int i5, final a aVar, j jVar, final boolean z, boolean z2) {
        String string;
        int i6 = i4;
        int i7 = i5;
        if (imageView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (i2 != -1) {
                try {
                    imageView.setImageDrawable(this.btq.getResources().getDrawable(i2));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    o.O("dl-error-module", "class:imagemanager;method:displayImage807;context= errorinfo:" + e2.toString());
                }
            }
            com.ximalaya.ting.android.framework.c.i iVar = this.btv;
            if (iVar != null) {
                iVar.fail();
                return;
            }
            return;
        }
        com.ximalaya.ting.android.framework.c.i iVar2 = this.btv;
        if (iVar2 != null) {
            iVar2.JB();
        }
        if (fh(str) && z) {
            final String strFa = fa(str);
            if (fe(strFa)) {
                com.ximalaya.ting.android.framework.c.i iVar3 = this.btv;
                if (iVar3 != null) {
                    iVar3.JC();
                }
                a(BitmapFactory.decodeFile(strFa), imageView);
                android.support.rastermill.b.a(strFa, new android.support.rastermill.b.a() { // from class: com.ximalaya.ting.android.framework.c.h.8
                    @Override // android.support.rastermill.b.a
                    public void l(android.support.rastermill.a aVar2) {
                        if (aVar2 == null) {
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strFa);
                            h.a(bitmapDecodeFile, imageView);
                            a aVar3 = aVar;
                            if (aVar3 != null) {
                                aVar3.e(str, bitmapDecodeFile);
                            }
                            h.this.delete(strFa);
                            return;
                        }
                        imageView.setImageDrawable(aVar2);
                        a aVar4 = aVar;
                        if (aVar4 != null) {
                            aVar4.e(str, aVar2.el());
                        }
                        aVar2.start();
                    }
                });
                return;
            }
        } else {
            File fileFd = fd(str);
            if (fileFd != null && fileFd.exists()) {
                if (fileFd.length() > 0) {
                    Bitmap bitmapFg = fg(str);
                    com.ximalaya.ting.android.framework.c.i iVar4 = this.btv;
                    if (iVar4 != null) {
                        iVar4.JC();
                    }
                    a(bitmapFg, imageView);
                    if (aVar != null) {
                        aVar.e(str, bitmapFg);
                        return;
                    }
                    return;
                }
                fileFd.delete();
            }
        }
        try {
            File file = new File(str);
            string = file.exists() ? Uri.fromFile(file).toString() : str;
        } catch (Exception e3) {
            com.ximalaya.ting.android.xmutil.d.e(e3);
            string = str;
        }
        if (this.aZc == null) {
            com.ximalaya.ting.android.framework.c.i iVar5 = this.btv;
            if (iVar5 != null) {
                iVar5.fail();
            }
            if (aVar != null) {
                aVar.e(null, null);
                return;
            }
            return;
        }
        ImageView.ScaleType scaleType = imageView.getScaleType();
        if ((i6 == 0 || i7 == 0) && !z2) {
            com.ximalaya.ting.android.framework.c.i iVar6 = this.btv;
            if (iVar6 != null) {
                iVar6.JG();
            }
            int[] iArrA = a(imageView, -1.0f, -1.0f, false);
            if (iArrA[0] > 0 && iArrA[1] > 0) {
                i6 = iArrA[0];
                i7 = iArrA[1];
            } else {
                com.ximalaya.ting.android.xmutil.d.i("ImageManager2", "defer image to defer:" + str);
                com.ximalaya.ting.android.framework.c.i iVar7 = this.btv;
                if (iVar7 != null) {
                    iVar7.JD();
                }
                if (this.btu != null) {
                    a(imageView, new com.ximalaya.ting.android.framework.c.d(this, imageView, new com.ximalaya.ting.android.framework.c.j(obj, str, i2, z, i3, aVar, jVar)));
                    return;
                }
            }
        } else if (z2) {
            com.ximalaya.ting.android.xmutil.d.i("ImageManager2", "defer image from defer:" + str + ",width:" + i6 + ",height:" + i7);
            k(imageView);
        }
        y yVarCV = this.aZc.cV(string);
        if (i6 > 0 && i7 > 0) {
            yVarCV.bg(i6, i7);
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                yVarCV.BQ();
            } else if (scaleType != ImageView.ScaleType.FIT_XY) {
                yVarCV.BR();
            }
        } else if (i6 > 0 || i7 > 0) {
            yVarCV.bg(i6, i7);
        } else {
            int iCm = com.ximalaya.ting.android.framework.g.b.cm(this.btq);
            if (iCm <= 10) {
                iCm = 0;
            }
            yVarCV.bg(iCm * 2, 0);
        }
        yVarCV.BS();
        final boolean z3 = (!((imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_img_load_istran) == null || !(imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_img_load_istran) instanceof Boolean)) ? true : ((Boolean) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_img_load_istran)).booleanValue()) || (imageView instanceof RoundImageView) || i2 == -1) ? false : true;
        if (i2 != -1 && i2 != 0) {
            yVarCV.gq(i2);
        }
        if (i3 != -1 && i3 != 0) {
            yVarCV.gr(i3);
        }
        yVarCV.aT("ImageManager2");
        if (j(imageView)) {
            int iIntValue = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_lightness) == null ? com.ximalaya.ting.android.framework.g.d.bwi : ((Integer) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_lightness)).intValue();
            int iIntValue2 = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_radius) == null ? com.ximalaya.ting.android.framework.g.d.bwj : ((Integer) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_radius)).intValue();
            boolean zBooleanValue = imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_mask) != null ? ((Boolean) imageView.getTag(com.ximalaya.ting.android.framework.c.g.framework_blur_mask)).booleanValue() : false;
            com.ximalaya.ting.android.framework.c.b bVar = new com.ximalaya.ting.android.framework.c.b(zBooleanValue, iIntValue, iIntValue2, string + "/blur" + iIntValue + iIntValue2 + zBooleanValue);
            bVar.a(jVar);
            yVarCV.b(bVar);
        } else if (jVar != null) {
            yVarCV.b(new l(string, jVar));
        }
        final String str2 = string;
        ad adVar = new ad() { // from class: com.ximalaya.ting.android.framework.c.h.9
            @Override // com.d.a.ad
            public void b(final Bitmap bitmap, u.d dVar) {
                h.this.fi(str);
                if (dVar == u.d.MEMORY) {
                    if (h.this.btv != null) {
                        h.this.btv.JE();
                    }
                } else if (dVar == u.d.NETWORK) {
                    if (h.this.btv != null) {
                        h.this.btv.JF();
                    }
                } else if (h.this.btv != null) {
                    h.this.btv.JC();
                }
                if (imageView.getTag(h.btn) != this) {
                    return;
                }
                if (z3) {
                    imageView.setTag(com.ximalaya.ting.android.framework.c.g.framework_img_show_with_fade, dVar);
                }
                if (z && h.fh(str)) {
                    String strSubstring = str.startsWith("file://") ? str.substring(7) : str;
                    if (TextUtils.isEmpty(strSubstring) || !new File(strSubstring).exists()) {
                        strSubstring = h.this.fa(str);
                    }
                    android.support.rastermill.b.a aVar2 = new android.support.rastermill.b.a() { // from class: com.ximalaya.ting.android.framework.c.h.9.1
                        @Override // android.support.rastermill.b.a
                        public void l(android.support.rastermill.a aVar3) {
                            if (aVar3 != null) {
                                imageView.setImageDrawable(aVar3);
                            } else {
                                h.a(bitmap, imageView);
                            }
                        }
                    };
                    if (h.this.fe(strSubstring)) {
                        try {
                            android.support.rastermill.b.a(strSubstring, aVar2);
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    } else {
                        try {
                            InputStream inputStreamEY = h.this.eY(str);
                            if (inputStreamEY != null) {
                                android.support.rastermill.b.a(inputStreamEY, aVar2);
                            }
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    h.a(bitmap, imageView);
                } else {
                    h.a(bitmap, imageView);
                }
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.e(str2, bitmap);
                }
            }

            @Override // com.d.a.ad
            public void D(Drawable drawable) {
                if (h.this.btv != null) {
                    h.this.btv.fail();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(str2, null);
                }
                h.this.fi(str);
            }

            @Override // com.d.a.ad
            public void E(Drawable drawable) {
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
        };
        imageView.setTag(btn, adVar);
        if (aVar instanceof b) {
            a(str, (b) aVar);
        }
        yVarCV.b(adVar);
    }

    private void a(String str, b bVar) {
        this.btz.put(str, new WeakReference<>(new C0190h(bVar, this.be)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi(String str) {
        this.btz.remove(str);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.c.h$h, reason: collision with other inner class name */
    private static class C0190h implements g {
        private WeakReference<b> btU;
        private int btV;
        private Handler mHandler;

        private C0190h(b bVar, Handler handler) {
            this.btU = new WeakReference<>(bVar);
            this.mHandler = handler;
        }

        private b Jx() {
            WeakReference<b> weakReference = this.btU;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // com.ximalaya.ting.android.framework.c.h.g
        public void n(final int i, final String str) {
            if (this.btV == i || Jx() == null) {
                return;
            }
            this.btV = i;
            final b bVarJx = Jx();
            this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.c.h.h.1
                @Override // java.lang.Runnable
                public void run() {
                    bVarJx.m(i, str);
                }
            });
        }
    }

    private static class i extends okhttp3.ad {
        private final okhttp3.ad btZ;
        private final g bua;
        private b.e bub;
        private String url;

        private i(okhttp3.ad adVar, String str, g gVar) {
            this.btZ = adVar;
            this.bua = gVar;
            this.url = str;
            com.ximalaya.ting.android.xmutil.d.i("xm_log", "当前图片是：：" + str);
        }

        @Override // okhttp3.ad
        public v Jy() {
            com.ximalaya.ting.android.xmutil.d.i("xm_log", "contentType是" + this.btZ.Jy());
            return this.btZ.Jy();
        }

        @Override // okhttp3.ad
        public long contentLength() {
            com.ximalaya.ting.android.xmutil.d.i("xm_log", "contentLength" + this.btZ.contentLength());
            return this.btZ.contentLength();
        }

        @Override // okhttp3.ad
        public b.e Jz() {
            if (this.bub == null) {
                this.bub = b.n.c(a(this.btZ.Jz()));
            }
            return this.bub;
        }

        private b.v a(b.v vVar) {
            return new b.i(vVar) { // from class: com.ximalaya.ting.android.framework.c.h.i.1
                long buc = 0;

                @Override // b.i, b.v
                public long a(b.c cVar, long j) throws IOException {
                    long jA = super.a(cVar, j);
                    this.buc += jA != -1 ? jA : 0L;
                    if (i.this.bua != null) {
                        i.this.bua.n((int) ((this.buc * 100) / i.this.btZ.contentLength()), i.this.url);
                    }
                    return jA;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g fj(String str) {
        WeakReference<g> weakReference = this.btz.get(str);
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        if (weakReference == null) {
            return null;
        }
        fi(str);
        return null;
    }

    private class f implements okhttp3.u {
        private f() {
        }

        @Override // okhttp3.u
        public ac a(okhttp3.u.a aVar) throws IOException {
            ac acVarH = aVar.h(aVar.aCa());
            String string = acVarH.aCa().aBA().aCz().toString();
            return acVarH.aDF().a(new i(acVarH.aDE(), string, h.this.fj(string))).aDL();
        }
    }
}
