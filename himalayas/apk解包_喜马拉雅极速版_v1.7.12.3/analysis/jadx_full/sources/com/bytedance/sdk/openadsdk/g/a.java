package com.bytedance.sdk.openadsdk.g;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a extends com.bytedance.sdk.a.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2070b;
    private WeakHashMap<String, String> c = new WeakHashMap<>();
    private final com.bytedance.sdk.openadsdk.b.a d = new com.bytedance.sdk.openadsdk.b.d();

    public static a a() {
        return new a();
    }

    private a() {
    }

    @Override // com.bytedance.sdk.a.b.a, com.bytedance.sdk.a.b.d.b
    public Bitmap a(String str) throws Throwable {
        Bitmap bitmapA = super.a(str);
        if (bitmapA == null) {
            File file = new File(b(), str);
            if (file.exists()) {
                FileInputStream fileInputStream = null;
                try {
                    try {
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(file);
                            try {
                                bitmapA = BitmapFactory.decodeFileDescriptor(fileInputStream2.getFD(), null, null);
                                if (bitmapA != null) {
                                    super.a(str, bitmapA);
                                }
                                fileInputStream2.close();
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return bitmapA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.graphics.Bitmap] */
    @Override // com.bytedance.sdk.a.b.a, com.bytedance.sdk.a.b.d.b
    public void a(String str, Bitmap bitmap) throws Throwable {
        if (bitmap == 0) {
            return;
        }
        super.a(str, bitmap);
        File file = new File(b(), str);
        if (file.exists() && file.isFile() && file.length() > 0) {
            return;
        }
        File file2 = new File(file + ".tmp");
        file2.delete();
        ?? r3 = 0;
        r3 = 0;
        try {
            try {
                try {
                    file2.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                        bitmap.compress(compressFormat, 100, fileOutputStream);
                        fileOutputStream.flush();
                        if (file2.exists() && file2.length() > 0) {
                            file2.renameTo(file);
                        }
                        this.d.a(file);
                        fileOutputStream.close();
                        r3 = compressFormat;
                    } catch (Throwable th) {
                        th = th;
                        r3 = fileOutputStream;
                        if (r3 != 0) {
                            try {
                                r3.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.sdk.a.b.a, com.bytedance.sdk.a.b.d.b
    public String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.c.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String strA = j.a(str);
        this.c.put(str, strA);
        return strA;
    }

    private static String b() {
        if (TextUtils.isEmpty(f2070b)) {
            File file = new File(com.bytedance.sdk.a.a.b(n.a()), "diskImage");
            file.mkdirs();
            f2070b = file.getAbsolutePath();
        }
        return f2070b;
    }
}
