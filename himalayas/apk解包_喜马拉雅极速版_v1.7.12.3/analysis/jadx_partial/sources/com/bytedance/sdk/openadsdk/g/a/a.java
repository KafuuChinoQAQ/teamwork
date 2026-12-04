package com.bytedance.sdk.openadsdk.g.a;

import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.b.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ximalaya.ting.android.xmlog.manager.Xlog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2071a;
    private static volatile a e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakHashMap<String, String> f2072b = new WeakHashMap<>();
    private final LruCache<String, C0069a> d = new LruCache<String, C0069a>(Xlog.MAX_LOG_FILE_DIR_SIZE) { // from class: com.bytedance.sdk.openadsdk.g.a.a.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, C0069a c0069a) {
            int length = c0069a.f2074a != null ? 0 + c0069a.f2074a.length : 0;
            return length == 0 ? super.sizeOf(str, c0069a) : length;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, String str, C0069a c0069a, C0069a c0069a2) {
            super.entryRemoved(z, str, c0069a, c0069a2);
            if (!z || c0069a == null) {
                return;
            }
            c0069a.f2074a = null;
        }
    };
    private final com.bytedance.sdk.openadsdk.b.a c = new d();

    public static a a() {
        if (e == null) {
            synchronized (a.class) {
                if (e == null) {
                    e = new a();
                }
            }
        }
        return e;
    }

    private a() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[Catch: all -> 0x0090, Throwable -> 0x0092, TryCatch #8 {all -> 0x0090, Throwable -> 0x0092, blocks: (B:25:0x0067, B:27:0x0073, B:29:0x007b, B:31:0x0081, B:32:0x0084, B:33:0x0087), top: B:70:0x0067 }] */
    public synchronized void a(String str, byte[] bArr) {
        File file;
        File file2;
        FileOutputStream fileOutputStream;
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a(bArr)) {
                try {
                    this.d.put(str, new C0069a(bArr));
                } catch (Throwable th) {
                    t.c("GifCache", "gifCache mLruCache.put error ", th);
                }
                file = new File(b(), str);
                if (file.exists() || !file.isFile() || file.length() <= 0) {
                    file2 = new File(file + ".tmp");
                    file2.delete();
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        try {
                            try {
                                file2.createNewFile();
                                fileOutputStream = new FileOutputStream(file2);
                                try {
                                    fileOutputStream.write(bArr);
                                    fileOutputStream.flush();
                                    if (file2.exists() && file2.length() > 0) {
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                        file2.renameTo(file);
                                    }
                                    this.c.a(file);
                                    fileOutputStream.close();
                                } catch (Throwable unused) {
                                    fileOutputStream2 = fileOutputStream;
                                    file2.delete();
                                    file.delete();
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.close();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (IOException unused3) {
                    }
                    return;
                }
                return;
            }
            file = new File(b(), str);
            if (file.exists()) {
            }
            file2 = new File(file + ".tmp");
            file2.delete();
            FileOutputStream fileOutputStream3 = null;
            file2.createNewFile();
            fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            if (file2.exists()) {
                if (file.exists()) {
                    file.delete();
                }
                file2.renameTo(file);
            }
            this.c.a(file);
            fileOutputStream.close();
            return;
            throw th;
        }
    }

    private boolean a(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public synchronized File a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(b(), str);
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized C0069a b(String str) {
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C0069a c0069a = this.d.get(str);
        if (c0069a != null) {
            return c0069a;
        }
        File file = new File(b(), str);
        ?? Exists = file.exists();
        try {
            if (Exists != 0) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Long.valueOf(file.length()).intValue());
                        fileInputStream.getChannel().read(byteBufferAllocate);
                        byte[] bArrArray = byteBufferAllocate.array();
                        try {
                            C0069a c0069a2 = new C0069a(bArrArray);
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                            return c0069a2;
                        } catch (Throwable unused2) {
                            if (bArrArray != null) {
                                C0069a c0069a3 = new C0069a(bArrArray);
                                this.d.put(str, c0069a3);
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused3) {
                                }
                                return c0069a3;
                            }
                            try {
                                fileInputStream.close();
                            } catch (IOException unused4) {
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        t.c("GifCache", "gifCache get error ", th);
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public synchronized String a(String str, int i, int i2, ImageView.ScaleType scaleType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("https")) {
            str = str.replaceFirst("https", "http");
        }
        String str2 = this.f2072b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String strA = j.a(str);
        this.f2072b.put(str, strA);
        return strA;
    }

    private static String b() {
        if (TextUtils.isEmpty(f2071a)) {
            File file = new File(com.bytedance.sdk.a.a.b(n.a()), "diskGif");
            file.mkdirs();
            f2071a = file.getAbsolutePath();
        }
        return f2071a;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.g.a.a$a, reason: collision with other inner class name */
    public static class C0069a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        byte[] f2074a;

        public C0069a(byte[] bArr) {
            this.f2074a = bArr;
        }
    }
}
