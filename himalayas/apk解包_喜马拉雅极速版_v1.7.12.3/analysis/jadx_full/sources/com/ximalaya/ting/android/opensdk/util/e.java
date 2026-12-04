package com.ximalaya.ting.android.opensdk.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static x aXl;
    private static String cRW;
    private static String cRX;
    private static String cRY;
    private static Bitmap cRZ;
    private static okhttp3.c cSb;
    private static ExecutorService aXL = Executors.newCachedThreadPool();
    private static Map<String, Set<c>> cSa = new ConcurrentHashMap();

    public interface b {
        void p(Bitmap bitmap);
    }

    private static int mG(int i) {
        if (i == 6) {
            return 90;
        }
        if (i == 3) {
            return 180;
        }
        return i == 8 ? 270 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    public static String aJ(Context context, String str) {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                context = Environment.getExternalStorageDirectory().getPath() + "/Android/data/" + context.getPackageName() + "/files/soundtiepian";
            } else {
                context = context.getFilesDir().getPath() + "/soundtiepian";
            }
        } catch (Exception e) {
            e.printStackTrace();
            context = context.getFilesDir().getPath() + "/soundtiepian";
        }
        File file = new File((String) context);
        if (!file.exists()) {
            file.mkdirs();
        }
        return context + File.separator + str;
    }

    static class c {
        public b cSg;
        public int height;
        public int width;

        public c(b bVar, int i, int i2) {
            this.cSg = bVar;
            this.width = i;
            this.height = i2;
        }
    }

    private static String P(Track track) {
        if (track == null) {
            return "";
        }
        String coverUrlLarge = TextUtils.isEmpty(track.getCoverUrlLarge()) ? "" : track.getCoverUrlLarge();
        if (!TextUtils.isEmpty(coverUrlLarge)) {
            return coverUrlLarge;
        }
        return track.getDataId() + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String Q(Track track) {
        if (track == null) {
            return "";
        }
        if (!TextUtils.isEmpty(track.getCoverUrlLarge())) {
            return track.getCoverUrlLarge();
        }
        if (TextUtils.isEmpty(track.getCoverUrlMiddle())) {
            return !TextUtils.isEmpty(track.getCoverUrlSmall()) ? track.getCoverUrlSmall() : "";
        }
        return track.getCoverUrlMiddle();
    }

    public static void a(Context context, Track track, int i, int i2, b bVar) {
        a(context, track, P(track), i, i2, bVar, false);
    }

    private static void a(Context context, Track track, String str, int i, int i2, b bVar, boolean z) {
        if (TextUtils.isEmpty(str) || "null".equals(str)) {
            if (bVar != null) {
                bVar.p(null);
                return;
            }
            return;
        }
        if (context == null) {
            if (bVar != null) {
                bVar.p(null);
                return;
            }
            return;
        }
        synchronized (e.class) {
            if (z) {
                if (aXL == null || aXL.isShutdown()) {
                    aXL = Executors.newCachedThreadPool();
                }
                try {
                    aXL.execute(new a(context, str, i, i2, bVar, track));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return;
            }
            boolean z2 = false;
            if (!str.equals(cRW)) {
                cRW = str;
                cSa.clear();
                cRZ = null;
            } else if (cRZ != null && !cRZ.isRecycled() && bVar != null) {
                bVar.p(cRZ);
                return;
            }
            Set<c> copyOnWriteArraySet = cSa.get(str);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                z2 = true;
            }
            copyOnWriteArraySet.add(new c(bVar, i, i2));
            cSa.put(str, copyOnWriteArraySet);
            if (z2) {
                if (aXL == null || aXL.isShutdown()) {
                    aXL = Executors.newCachedThreadPool();
                }
                try {
                    aXL.execute(new a(context, str, track));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return;
            }
            return;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Bitmap bitmap, String str) {
        Set<c> set = cSa.get(str);
        if (set != null) {
            for (c cVar : set) {
                if (cVar == null || cVar.cSg == null || (bitmap != null && (bitmap == null || bitmap.isRecycled()))) {
                    if (cVar != null) {
                        a(cVar.cSg, (Bitmap) null);
                    }
                } else if (cVar.width > 0 && cVar.height > 0) {
                    a(cVar.cSg, ThumbnailUtils.extractThumbnail(bitmap, cVar.width, cVar.height));
                } else {
                    a(cVar.cSg, bitmap);
                }
            }
            cSa.remove(str);
        }
    }

    static void a(final b bVar, final Bitmap bitmap) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.opensdk.util.e.1
            @Override // java.lang.Runnable
            public void run() {
                if (bVar != null) {
                    Bitmap bitmap2 = bitmap;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        try {
                            bVar.p(bitmap);
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    }
                    bVar.p(null);
                }
            }
        });
    }

    static class a implements Runnable {
        private String cSd;
        int cSe;
        int cSf;
        b cSg;
        private Context context;
        private Track track;
        private long trackId;

        public a(Context context, String str, int i, int i2, b bVar, Track track) {
            this(context, str, track);
            this.cSe = i;
            this.cSf = i2;
            this.cSg = bVar;
        }

        public a(Context context, String str, Track track) {
            this.context = context;
            this.cSd = str;
            this.track = track;
            if (track != null) {
                this.trackId = track.getDataId();
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0058  */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a4, code lost:
        
            if ((r6.trackId + "").equals(com.ximalaya.ting.android.opensdk.util.e.cRW) != false) goto L32;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r6 = this;
                java.lang.String r0 = r6.cSd
                if (r0 == 0) goto L58
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                long r2 = r6.trackId
                r1.append(r2)
                java.lang.String r2 = ""
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L58
                com.ximalaya.ting.android.opensdk.model.track.Track r0 = r6.track
                java.lang.String r0 = com.ximalaya.ting.android.opensdk.util.e.R(r0)
                r6.cSd = r0
                java.lang.String r0 = r6.cSd
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L56
                long r0 = r6.trackId
                com.ximalaya.ting.android.opensdk.model.track.Track r0 = com.ximalaya.ting.android.opensdk.b.b.bb(r0)
                if (r0 == 0) goto L50
                com.ximalaya.ting.android.opensdk.model.track.Track r1 = r6.track
                java.lang.String r2 = r0.getCoverUrlLarge()
                r1.setCoverUrlLarge(r2)
                com.ximalaya.ting.android.opensdk.model.track.Track r1 = r6.track
                java.lang.String r2 = r0.getCoverUrlMiddle()
                r1.setCoverUrlMiddle(r2)
                com.ximalaya.ting.android.opensdk.model.track.Track r1 = r6.track
                java.lang.String r2 = r0.getCoverUrlSmall()
                r1.setCoverUrlSmall(r2)
            L50:
                java.lang.String r0 = com.ximalaya.ting.android.opensdk.util.e.R(r0)
                r6.cSd = r0
            L56:
                r0 = 1
                goto L59
            L58:
                r0 = 0
            L59:
                r1 = 0
                java.lang.String r2 = r6.cSd     // Catch: java.lang.Exception -> L6f
                boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L6f
                if (r2 != 0) goto L73
                android.content.Context r2 = r6.context     // Catch: java.lang.Exception -> L6f
                java.lang.String r3 = r6.cSd     // Catch: java.lang.Exception -> L6f
                int r4 = r6.cSe     // Catch: java.lang.Exception -> L6f
                int r5 = r6.cSf     // Catch: java.lang.Exception -> L6f
                android.graphics.Bitmap r1 = com.ximalaya.ting.android.opensdk.util.e.a(r2, r3, r4, r5)     // Catch: java.lang.Exception -> L6f
                goto L73
            L6f:
                r2 = move-exception
                r2.printStackTrace()
            L73:
                com.ximalaya.ting.android.opensdk.util.e$b r2 = r6.cSg
                if (r2 == 0) goto L7b
                com.ximalaya.ting.android.opensdk.util.e.a(r2, r1)
                return
            L7b:
                java.lang.String r2 = r6.cSd
                java.lang.String r3 = com.ximalaya.ting.android.opensdk.util.e.access$100()
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto Lb1
                if (r0 == 0) goto La7
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                long r2 = r6.trackId
                r0.append(r2)
                java.lang.String r2 = ""
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.lang.String r2 = com.ximalaya.ting.android.opensdk.util.e.access$100()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto La7
                goto Lb1
            La7:
                java.util.Map r0 = com.ximalaya.ting.android.opensdk.util.e.apB()
                java.lang.String r1 = r6.cSd
                r0.remove(r1)
                goto Lbf
            Lb1:
                com.ximalaya.ting.android.opensdk.util.e.q(r1)
                android.graphics.Bitmap r0 = com.ximalaya.ting.android.opensdk.util.e.apA()
                java.lang.String r1 = com.ximalaya.ting.android.opensdk.util.e.access$100()
                com.ximalaya.ting.android.opensdk.util.e.c(r0, r1)
            Lbf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ximalaya.ting.android.opensdk.util.e.a.run():void");
        }
    }

    static Bitmap a(Context context, String str, int i, int i2) {
        boolean zExists;
        okhttp3.d dVarABZ;
        Bitmap bitmapDecodeStream;
        if (context == null) {
            return null;
        }
        if (i2 <= 0) {
            i2 = cn(context);
        }
        if (i <= 0) {
            i = cm(context);
        }
        cRX = context.getCacheDir().getAbsolutePath() + File.separator + "picasso-cache";
        File externalFilesDir = context.getExternalFilesDir("images");
        if (externalFilesDir != null && externalFilesDir.exists()) {
            cRY = externalFilesDir.getAbsolutePath() + File.separator + "images";
        } else {
            cRY = cRX;
        }
        String str2 = cRX + File.separator + com.ximalaya.ting.android.player.n.jr(str) + ".1";
        boolean zExists2 = new File(str2).exists();
        if (zExists2) {
            zExists = zExists2;
        } else {
            String str3 = cRY + File.separator + lK(str);
            zExists = new File(str3).exists();
            if (zExists) {
                str2 = str3;
            }
        }
        if (zExists) {
            return k(str2, i, i2);
        }
        if (!com.ximalaya.ting.android.xmutil.f.fN(context)) {
            dVarABZ = okhttp3.d.dHr;
        } else {
            dVarABZ = new okhttp3.d.a().aBZ();
        }
        try {
            aa.a aVarBH = com.ximalaya.ting.android.opensdk.httputil.a.kY(aK(context, str)).bH(str);
            if (dVarABZ != null) {
                aVarBH.a(dVarABZ);
            }
            try {
                ac acVarACb = fm(context).g(aVarBH.aDB()).aCb();
                if (acVarACb != null && acVarACb.aDD() == 200) {
                    if (new File(str2).exists()) {
                        acVarACb.aDE().close();
                        return k(str2, i, i2);
                    }
                    if (acVarACb.aDE().contentLength() > 31457280) {
                        return null;
                    }
                    InputStream inputStreamByteStream = acVarACb.aDE().byteStream();
                    try {
                        bitmapDecodeStream = a(inputStreamByteStream, i, i2);
                    } catch (Exception e) {
                        e.printStackTrace();
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamByteStream);
                    }
                    okhttp3.internal.e.b(inputStreamByteStream);
                    return bitmapDecodeStream;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        } catch (com.ximalaya.ting.android.opensdk.httputil.m unused) {
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    public static int cm(Context context) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 1;
        }
        int i = resources.getDisplayMetrics().widthPixels;
        int i2 = resources.getDisplayMetrics().heightPixels;
        return i < i2 ? i : i2;
    }

    public static int cn(Context context) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 1;
        }
        int i = resources.getDisplayMetrics().widthPixels;
        int i2 = resources.getDisplayMetrics().heightPixels;
        return i > i2 ? i : i2;
    }

    public static void release() {
        cRW = null;
        cRX = null;
        cRZ = null;
        cSa.clear();
        aXl = null;
        cSb = null;
    }

    private static x fm(Context context) {
        if (aXl == null) {
            synchronized (e.class) {
                if (aXl == null) {
                    aXl = com.ximalaya.ting.android.opensdk.httputil.b.akQ().b((URL) null);
                    x.a aVarADk = aXl.aDk();
                    aVarADk.a(fn(context));
                    aXl = aVarADk.aDl();
                }
            }
        }
        return aXl;
    }

    public static void a(Context context, Config config) {
        x xVar = aXl;
        if (xVar == null) {
            return;
        }
        x.a aVarADk = xVar.aDk();
        com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(context, config, aVarADk, false);
        aXl = aVarADk.aDl();
    }

    public static okhttp3.c fn(Context context) {
        if (cSb == null) {
            synchronized (e.class) {
                if (cSb == null) {
                    File fileBh = bh(context);
                    cSb = new okhttp3.c(fileBh, u(fileBh));
                }
            }
        }
        return cSb;
    }

    public static File bh(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static long u(File file) {
        long blockCount;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCount = (((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize())) / 50;
        } catch (IllegalArgumentException unused) {
            blockCount = 5242880;
        }
        return Math.max(Math.min(blockCount, 52428800L), 5242880L);
    }

    public static String lK(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return null;
        }
        return com.ximalaya.ting.android.player.n.jr(str) + str.substring(iLastIndexOf + 1);
    }

    public static Bitmap k(String str, int i, int i2) {
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (i <= 0 && i2 <= 0) {
                bitmapDecodeFile = BitmapFactory.decodeFile(str);
            } else {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                options.inSampleSize = c(options, i, i2);
                options.inJustDecodeBounds = false;
                bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            }
            ExifInterface exifInterfaceLL = lL(str);
            return exifInterfaceLL != null ? d(bitmapDecodeFile, mG(exifInterfaceLL.getAttributeInt("Orientation", 1))) : bitmapDecodeFile;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Bitmap d(Bitmap bitmap, int i) {
        if (bitmap == null || i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        return bitmap != bitmapCreateBitmap ? bitmapCreateBitmap : bitmap;
    }

    public static int c(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            while (true) {
                if (i3 / i5 <= i2 && i4 / i5 <= i) {
                    break;
                }
                i5 *= 2;
            }
        }
        return i5;
    }

    private static ExifInterface lL(String str) {
        try {
            return new ExifInterface(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public static void I(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    I(file2);
                }
            }
            file.delete();
            return;
        }
        file.delete();
    }

    public static String aK(Context context, String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("http://")) {
            return str;
        }
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
        if (aVarAkW != null ? aVarAkW.Xe() : false) {
            return Advertis.thirdHostList.contains(Uri.parse(str).getHost()) ? str : str.replaceFirst("https", "http");
        }
        return str;
    }

    public static Bitmap a(InputStream inputStream, int i, int i2) throws IOException {
        com.ximalaya.ting.android.opensdk.httputil.util.b bVar = new com.ximalaya.ting.android.opensdk.httputil.util.b(inputStream);
        bVar.br(false);
        long jGi = bVar.gi(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean zK = k(bVar);
        bVar.J(jGi);
        if (!zK) {
            Rect rect = (Rect) null;
            BitmapFactory.decodeStream(bVar, rect, options);
            options.inSampleSize = c(options, i, i2);
            options.inJustDecodeBounds = false;
            bVar.J(jGi);
            bVar.br(true);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bVar, rect, options);
            if (bitmapDecodeStream != null) {
                return bitmapDecodeStream;
            }
            throw new IOException("Failed to decode stream.");
        }
        byte[] bArrJ = j(bVar);
        BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, options);
        options.inSampleSize = c(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, options);
    }

    public static boolean k(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[12];
        return inputStream.read(bArr, 0, 12) == 12 && "RIFF".equals(new String(bArr, 0, 4, "US-ASCII")) && "WEBP".equals(new String(bArr, 8, 4, "US-ASCII"));
    }

    public static byte[] j(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Message.MESSAGE_BASE];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
