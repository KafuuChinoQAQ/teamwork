package com.ximalaya.ting.android.framework.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static Bitmap.CompressFormat bvX = Bitmap.CompressFormat.JPEG;
    private static Bitmap.CompressFormat bvY = Bitmap.CompressFormat.PNG;
    public static int bvZ = 70;

    public interface a {
        void a(Uri uri, boolean z);
    }

    public interface b {
        void a(Map<String, Uri> map, boolean z);
    }

    public static byte[] n(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        try {
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean b(Bitmap bitmap, String str, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str), Message.MESSAGE_BASE);
            if (bitmap != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        if (str2.contains(".png")) {
                            boolean zCompress = bitmap.compress(bvY, bvZ, bufferedOutputStream);
                            bufferedOutputStream.close();
                            return zCompress;
                        }
                        boolean zCompress2 = bitmap.compress(bvX, bvZ, bufferedOutputStream);
                        bufferedOutputStream.close();
                        return zCompress2;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            }
            bufferedOutputStream.close();
            return false;
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.android.framework.g.c$1] */
    public static void a(final Uri uri, final boolean z, final a aVar) {
        if (uri == null) {
            return;
        }
        new Thread() { // from class: com.ximalaya.ting.android.framework.g.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                File file;
                Bitmap bitmapCreateBitmap;
                String strFx;
                if (uri.isAbsolute()) {
                    String strN = j.n(uri);
                    file = strN != null ? new File(strN) : null;
                } else {
                    file = new File(uri.toString());
                }
                if (file == null || !file.exists()) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(null, false);
                        return;
                    }
                    return;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                boolean z2 = true;
                options.inSampleSize = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                int i = options.outHeight * options.outWidth * 4;
                if (i > 4800000) {
                    options.inSampleSize = (int) Math.sqrt(((i / 4) / 1000) / 1000);
                }
                options.inJustDecodeBounds = false;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                int iFK = z.fK(file.getAbsolutePath());
                if (iFK != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(iFK);
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                    } catch (OutOfMemoryError unused) {
                        bitmapCreateBitmap = null;
                    }
                } else {
                    bitmapCreateBitmap = null;
                }
                try {
                    try {
                        if (!z) {
                            strFx = c.fx(file.getAbsolutePath());
                            if (bitmapCreateBitmap != null) {
                                bitmapDecodeFile = bitmapCreateBitmap;
                            }
                            c.b(bitmapDecodeFile, strFx, strFx);
                        } else {
                            if (bitmapCreateBitmap != null) {
                                bitmapDecodeFile = bitmapCreateBitmap;
                            }
                            c.b(bitmapDecodeFile, file.getAbsolutePath(), file.getAbsolutePath());
                            strFx = null;
                            z2 = false;
                        }
                        if (aVar != null) {
                            aVar.a(z ? uri : Uri.fromFile(new File(strFx)), z2);
                        }
                    } catch (FileNotFoundException e) {
                        com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "找不到指定文件", e);
                        if (aVar != null) {
                            aVar.a(null, false);
                        }
                    }
                } catch (IOException e2) {
                    com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "写入文件发生错误", e2);
                    if (aVar != null) {
                        aVar.a(null, false);
                    }
                }
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.android.framework.g.c$2] */
    public static void a(final List<String> list, final boolean z, final b bVar) {
        new Thread("compressImages") { // from class: com.ximalaya.ting.android.framework.g.c.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Bitmap bitmapCreateBitmap;
                String strFx;
                Uri uriFromFile;
                Process.setThreadPriority(10);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean z2 = false;
                for (String str : list) {
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 1;
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                            int i = options.outHeight * options.outWidth * 4;
                            if (i > 2097152) {
                                options.inSampleSize = (int) Math.sqrt(((i / 2) / 1000) / 1000);
                            }
                            options.inJustDecodeBounds = false;
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                            int iFK = z.fK(file.getAbsolutePath());
                            if (iFK != 0) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(iFK);
                                try {
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                                } catch (OutOfMemoryError unused) {
                                    bitmapCreateBitmap = null;
                                }
                            } else {
                                bitmapCreateBitmap = null;
                            }
                            try {
                                if (!z) {
                                    strFx = c.fx(file.getAbsolutePath());
                                    if (bitmapCreateBitmap != null) {
                                        bitmapDecodeFile = bitmapCreateBitmap;
                                    }
                                    c.b(bitmapDecodeFile, strFx, strFx);
                                    z2 = true;
                                } else {
                                    if (bitmapCreateBitmap != null) {
                                        bitmapDecodeFile = bitmapCreateBitmap;
                                    }
                                    c.b(bitmapDecodeFile, file.getAbsolutePath(), file.getAbsolutePath());
                                    strFx = null;
                                }
                                if (z) {
                                    uriFromFile = Uri.fromFile(new File(str));
                                } else {
                                    uriFromFile = Uri.fromFile(new File(strFx));
                                }
                                linkedHashMap.put(str, uriFromFile);
                            } catch (FileNotFoundException e) {
                                com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "找不到指定文件", e);
                            } catch (IOException e2) {
                                com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "写入文件发生错误", e2);
                            }
                        }
                    }
                }
                bVar.a(linkedHashMap, z2);
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fx(String str) throws IOException {
        int iLastIndexOf = str.lastIndexOf(".");
        int iLastIndexOf2 = str.lastIndexOf(File.separator);
        if (iLastIndexOf < iLastIndexOf2) {
            StringBuilder sb = new StringBuilder(100);
            sb.append(str);
            sb.append("_copy");
            String string = sb.toString();
            File file = new File(string);
            return (file.exists() || file.createNewFile()) ? string : str;
        }
        String strSubstring = str.substring(iLastIndexOf2, iLastIndexOf);
        String strSubstring2 = str.substring(iLastIndexOf, str.length());
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(str.substring(0, iLastIndexOf));
        sb2.append("_copy");
        sb2.append(strSubstring2);
        String string2 = sb2.toString();
        File file2 = new File(string2);
        try {
            return (file2.exists() || file2.createNewFile()) ? string2 : str;
        } catch (IOException e) {
            e.printStackTrace();
            com.ximalaya.ting.android.routeservice.service.d.a aVar = (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class);
            String strJL = aVar != null ? aVar.JL() : "";
            if (TextUtils.isEmpty(strJL)) {
                throw e;
            }
            StringBuilder sb3 = new StringBuilder(100);
            sb3.append(strJL);
            sb3.append(strSubstring);
            sb3.append(strSubstring2);
            String string3 = sb3.toString();
            File file3 = new File(string3);
            if (file3.exists() || file3.createNewFile()) {
                return string3;
            }
        }
    }

    public static byte[] l(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        try {
            Bitmap bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(BitmapFactory.decodeByteArray(bArr, 0, bArr.length), 150, 150, 2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapExtractThumbnail.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
            bArr = byteArrayOutputStream.toByteArray();
            com.ximalaya.ting.android.xmutil.d.log("压缩后图片大小bitmap.compress：" + (bArr.length / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
            byteArrayOutputStream.close();
            return bArr;
        } catch (Exception unused) {
            return bArr;
        }
    }

    public static Bitmap a(Bitmap bitmap, double d) {
        if (bitmap == null || d == 0.0d) {
            return null;
        }
        double byteCount = bitmap.getByteCount() / WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        if (byteCount <= d) {
            return bitmap;
        }
        Double.isNaN(byteCount);
        Matrix matrix = new Matrix();
        float fSqrt = (float) Math.sqrt(d / byteCount);
        matrix.postScale(fSqrt, fSqrt);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.ximalaya.ting.android.framework.g.c$3] */
    public static void a(final List<String> list, final boolean z, final long j, final b bVar) {
        new Thread("compressImages") { // from class: com.ximalaya.ting.android.framework.g.c.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws Throwable {
                Bitmap bitmapCreateBitmap;
                Bitmap bitmapCreateBitmap2;
                Uri uriFromFile;
                Process.setThreadPriority(10);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean z2 = false;
                for (String str : list) {
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 1;
                            int iFK = z.fK(file.getAbsolutePath());
                            long length = file.length();
                            long j2 = j;
                            String strFx = null;
                            if (length < j2) {
                                if (iFK != 0) {
                                    options.inSampleSize = 1;
                                    options.inJustDecodeBounds = false;
                                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(iFK);
                                    try {
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                        bitmapCreateBitmap = null;
                                    }
                                    try {
                                        if (!z) {
                                            strFx = c.fx(file.getAbsolutePath());
                                            if (bitmapCreateBitmap == null) {
                                                bitmapCreateBitmap = bitmapDecodeFile;
                                            }
                                            c.b(bitmapCreateBitmap, strFx, strFx);
                                            z2 = true;
                                        } else {
                                            if (bitmapCreateBitmap == null) {
                                                bitmapCreateBitmap = bitmapDecodeFile;
                                            }
                                            c.b(bitmapCreateBitmap, file.getAbsolutePath(), file.getAbsolutePath());
                                        }
                                        linkedHashMap.put(str, z ? Uri.fromFile(file) : Uri.fromFile(new File(strFx)));
                                    } catch (FileNotFoundException e) {
                                        com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "找不到指定文件", e);
                                        linkedHashMap.put(str, Uri.fromFile(file));
                                    } catch (IOException e2) {
                                        com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "写入文件发生错误", e2);
                                        linkedHashMap.put(str, Uri.fromFile(file));
                                    } catch (Exception e3) {
                                        com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", e3.getMessage(), e3);
                                        linkedHashMap.put(str, Uri.fromFile(file));
                                    }
                                }
                                linkedHashMap.put(str, Uri.fromFile(file));
                            } else {
                                double d = length;
                                double d2 = j2;
                                Double.isNaN(d);
                                Double.isNaN(d2);
                                options.inSampleSize = (int) Math.ceil(Math.sqrt(d / d2));
                                options.inJustDecodeBounds = false;
                                Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                if (iFK != 0) {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(iFK);
                                    try {
                                        bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeFile2, 0, 0, bitmapDecodeFile2.getWidth(), bitmapDecodeFile2.getHeight(), matrix2, true);
                                    } catch (OutOfMemoryError e4) {
                                        e4.printStackTrace();
                                        bitmapCreateBitmap2 = null;
                                    }
                                } else {
                                    bitmapCreateBitmap2 = null;
                                }
                                try {
                                    if (!z) {
                                        strFx = c.fx(file.getAbsolutePath());
                                        if (bitmapCreateBitmap2 == null) {
                                            bitmapCreateBitmap2 = bitmapDecodeFile2;
                                        }
                                        c.b(bitmapCreateBitmap2, strFx, strFx);
                                        z2 = true;
                                    } else {
                                        if (bitmapCreateBitmap2 == null) {
                                            bitmapCreateBitmap2 = bitmapDecodeFile2;
                                        }
                                        c.b(bitmapCreateBitmap2, file.getAbsolutePath(), file.getAbsolutePath());
                                    }
                                    if (z) {
                                        uriFromFile = Uri.fromFile(new File(str));
                                    } else {
                                        uriFromFile = Uri.fromFile(new File(strFx));
                                    }
                                    linkedHashMap.put(str, uriFromFile);
                                } catch (FileNotFoundException e5) {
                                    com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "找不到指定文件", e5);
                                } catch (IOException e6) {
                                    com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "写入文件发生错误", e6);
                                }
                            }
                        }
                    }
                }
                bVar.a(linkedHashMap, z2);
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.ximalaya.ting.android.framework.g.c$4] */
    public static void a(final List<String> list, final boolean z, final int i, final int i2, final b bVar) {
        new Thread("compressImages") { // from class: com.ximalaya.ting.android.framework.g.c.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Bitmap bitmapCreateBitmap;
                Uri uriFromFile;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean z2 = false;
                for (String str : list) {
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        if (file.exists()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 1;
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                            int i3 = options.outHeight * options.outWidth * 4;
                            if (i3 > 3145728) {
                                options.inSampleSize = (int) Math.sqrt(i3 / 3145728);
                            }
                            options.inJustDecodeBounds = false;
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                            int iFK = z.fK(file.getAbsolutePath());
                            Matrix matrix = new Matrix();
                            if (iFK != 0) {
                                matrix.postRotate(iFK);
                            }
                            float f = i / 100.0f;
                            matrix.postScale(f, f);
                            String strFx = null;
                            try {
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                            } catch (OutOfMemoryError unused) {
                                bitmapCreateBitmap = null;
                            }
                            try {
                                if (!z) {
                                    strFx = c.fx(file.getAbsolutePath());
                                    if (bitmapCreateBitmap != null) {
                                        bitmapDecodeFile = bitmapCreateBitmap;
                                    }
                                    c.a(bitmapDecodeFile, strFx, strFx, i2);
                                    z2 = true;
                                } else {
                                    if (bitmapCreateBitmap != null) {
                                        bitmapDecodeFile = bitmapCreateBitmap;
                                    }
                                    c.a(bitmapDecodeFile, file.getAbsolutePath(), file.getAbsolutePath(), i2);
                                }
                                if (z) {
                                    uriFromFile = Uri.fromFile(new File(str));
                                } else {
                                    uriFromFile = Uri.fromFile(new File(strFx));
                                }
                                linkedHashMap.put(str, uriFromFile);
                            } catch (FileNotFoundException e) {
                                com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "找不到指定文件", e);
                            } catch (IOException e2) {
                                com.ximalaya.ting.android.xmutil.d.e("ImageManager2.compressImage", "写入文件发生错误", e2);
                            }
                        }
                    }
                }
                bVar.a(linkedHashMap, z2);
            }
        }.start();
    }

    public static boolean a(Bitmap bitmap, String str, String str2, int i) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str), Message.MESSAGE_BASE);
            if (bitmap != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        if (str2.contains(".png")) {
                            boolean zCompress = bitmap.compress(bvY, i, bufferedOutputStream);
                            bufferedOutputStream.close();
                            return zCompress;
                        }
                        boolean zCompress2 = bitmap.compress(bvX, i, bufferedOutputStream);
                        bufferedOutputStream.close();
                        return zCompress2;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            }
            bufferedOutputStream.close();
            return false;
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
    }
}
