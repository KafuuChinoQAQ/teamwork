package com.bytedance.sdk.a.d;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ximalaya.ting.android.xmlog.manager.Xlog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class i implements com.bytedance.sdk.a.g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f1276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1277b;
    private final File c;
    private final int d;

    public i(File file, int i) {
        this.f1276a = new LinkedHashMap(16, 0.75f, true);
        this.f1277b = 0L;
        this.c = file;
        this.d = i;
    }

    public i(File file) {
        this(file, Xlog.MAX_LOG_FILE_DIR_SIZE);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.a.g.b
    public synchronized com.bytedance.sdk.a.g.b.a aV(String str) {
        b bVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = this.f1276a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileC = c(str);
        try {
            try {
                try {
                    b bVar2 = new b(new BufferedInputStream(l(fileC)), fileC.length());
                    try {
                        a aVarC = a.c(bVar2);
                        if (TextUtils.equals(str, aVarC.f1279b)) {
                            com.bytedance.sdk.a.g.b.a aVarD = aVar.d(a(bVar2, bVar2.a()));
                            bVar2.close();
                            try {
                                bVar2.close();
                            } catch (Throwable unused) {
                            }
                            return aVarD;
                        }
                        r.g("%s: key=%s, found=%s", fileC.getAbsolutePath(), str, aVarC.f1279b);
                        e(str);
                        bVar2.close();
                        try {
                            bVar2.close();
                        } catch (Throwable unused2) {
                        }
                        return null;
                    } catch (Throwable th) {
                        bVar2.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            bVar.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r.g("%s: %s", fileC.getAbsolutePath(), th.toString());
                b(str);
                if (0 != 0) {
                    try {
                        bVar.close();
                    } catch (Throwable unused4) {
                    }
                }
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            r.g("%s: %s", fileC.getAbsolutePath(), th.toString());
            b(str);
            if (0 != 0) {
                bVar.close();
            }
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.a.g.b
    public synchronized void a() {
        try {
            if (!this.c.exists()) {
                if (!this.c.mkdirs()) {
                    r.h("Unable to create cache dir %s", this.c.getAbsolutePath());
                }
                return;
            }
            File[] fileArrListFiles = this.c.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    long length = file.length();
                    b bVar = new b(new BufferedInputStream(l(file)), length);
                    try {
                        a aVarC = a.c(bVar);
                        aVarC.f1278a = length;
                        a(aVarC.f1279b, aVarC);
                    } catch (Throwable unused) {
                    }
                    bVar.close();
                } catch (Throwable unused2) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.a.g.b
    public synchronized void a(String str, com.bytedance.sdk.a.g.b.a aVar) {
        BufferedOutputStream bufferedOutputStream;
        if (this.f1277b + ((long) aVar.f1310b.length) > this.d && aVar.f1310b.length > this.d * 0.9f) {
            return;
        }
        File fileC = c(str);
        try {
            bufferedOutputStream = new BufferedOutputStream(m(fileC));
            try {
                a aVar2 = new a(str, aVar);
                if (!aVar2.b(bufferedOutputStream)) {
                    bufferedOutputStream.close();
                    r.g("Failed to write header for %s", fileC.getAbsolutePath());
                    throw new IOException();
                }
                bufferedOutputStream.write(aVar.f1310b);
                aVar2.f1278a = fileC.length();
                a(str, aVar2);
                b();
                try {
                    bufferedOutputStream.close();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                th = th;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedOutputStream = null;
        }
    }

    public synchronized void b(String str) {
        boolean zDelete = c(str).delete();
        e(str);
        if (!zDelete) {
            r.g("Could not delete cache entry for key=%s, filename=%s", str, d(str));
        }
    }

    private String d(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    public File c(String str) {
        return new File(this.c, d(str));
    }

    private void b() {
        if (this.f1277b < this.d) {
            return;
        }
        if (r.f1295a) {
            r.f("Pruning old cache entries.", new Object[0]);
        }
        long j = this.f1277b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.f1276a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (c(value.f1279b).delete()) {
                this.f1277b -= value.f1278a;
            } else {
                r.g("Could not delete cache entry for key=%s, filename=%s", value.f1279b, d(value.f1279b));
            }
            it.remove();
            i++;
            if (this.f1277b < this.d * 0.9f) {
                break;
            }
        }
        if (r.f1295a) {
            r.f("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.f1277b - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void a(String str, a aVar) {
        if (!this.f1276a.containsKey(str)) {
            this.f1277b += aVar.f1278a;
        } else {
            this.f1277b += aVar.f1278a - this.f1276a.get(str).f1278a;
        }
        this.f1276a.put(str, aVar);
    }

    private void e(String str) {
        a aVarRemove = this.f1276a.remove(str);
        if (aVarRemove != null) {
            this.f1277b -= aVarRemove.f1278a;
        }
    }

    static byte[] a(b bVar, long j) throws Throwable {
        long jA = bVar.a();
        if (j >= 0 && j <= jA) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jA);
    }

    InputStream l(File file) throws Throwable {
        return new FileInputStream(file);
    }

    OutputStream m(File file) throws Throwable {
        return new FileOutputStream(file);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1279b;
        final String c;
        final long d;
        final long e;
        final long f;
        final long g;
        final List<com.bytedance.sdk.a.d.a> h;

        private a(String str, String str2, long j, long j2, long j3, long j4, List<com.bytedance.sdk.a.d.a> list) {
            this.f1279b = str;
            this.c = "".equals(str2) ? null : str2;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = list;
        }

        a(String str, com.bytedance.sdk.a.g.b.a aVar) {
            this(str, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, b(aVar));
        }

        private static List<com.bytedance.sdk.a.d.a> b(com.bytedance.sdk.a.g.b.a aVar) {
            if (aVar.i != null) {
                return aVar.i;
            }
            return com.bytedance.sdk.a.e.c.g(aVar.h);
        }

        static a c(b bVar) throws Throwable {
            if (i.e(bVar) != 538247942) {
                throw new IOException();
            }
            return new a(i.a(bVar), i.a(bVar), i.f(bVar), i.f(bVar), i.f(bVar), i.f(bVar), i.b(bVar));
        }

        com.bytedance.sdk.a.g.b.a d(byte[] bArr) {
            com.bytedance.sdk.a.g.b.a aVar = new com.bytedance.sdk.a.g.b.a();
            aVar.f1310b = bArr;
            aVar.c = this.c;
            aVar.d = this.d;
            aVar.e = this.e;
            aVar.f = this.f;
            aVar.g = this.g;
            aVar.h = com.bytedance.sdk.a.e.c.t(this.h);
            aVar.i = Collections.unmodifiableList(this.h);
            return aVar;
        }

        boolean b(OutputStream outputStream) {
            try {
                i.b(outputStream, 538247942);
                i.a(outputStream, this.f1279b);
                i.a(outputStream, this.c == null ? "" : this.c);
                i.a(outputStream, this.d);
                i.a(outputStream, this.e);
                i.a(outputStream, this.f);
                i.a(outputStream, this.g);
                i.a(this.h, outputStream);
                outputStream.flush();
                return true;
            } catch (Throwable th) {
                r.g("%s", th.toString());
                return false;
            }
        }
    }

    static class b extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f1280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1281b;

        b(InputStream inputStream, long j) {
            super(inputStream);
            this.f1280a = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.f1281b++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.f1281b += (long) i3;
            }
            return i3;
        }

        long a() {
            return this.f1280a - this.f1281b;
        }
    }

    private static int d(InputStream inputStream) throws Throwable {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static void b(OutputStream outputStream, int i) throws Throwable {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static int e(InputStream inputStream) throws Throwable {
        return (d(inputStream) << 24) | (d(inputStream) << 0) | 0 | (d(inputStream) << 8) | (d(inputStream) << 16);
    }

    static void a(OutputStream outputStream, long j) throws Throwable {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static long f(InputStream inputStream) throws Throwable {
        return ((((long) d(inputStream)) & 255) << 0) | 0 | ((((long) d(inputStream)) & 255) << 8) | ((((long) d(inputStream)) & 255) << 16) | ((((long) d(inputStream)) & 255) << 24) | ((((long) d(inputStream)) & 255) << 32) | ((((long) d(inputStream)) & 255) << 40) | ((((long) d(inputStream)) & 255) << 48) | ((255 & ((long) d(inputStream))) << 56);
    }

    static void a(OutputStream outputStream, String str) throws Throwable {
        byte[] bytes = str.getBytes("UTF-8");
        a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String a(b bVar) throws Throwable {
        return new String(a(bVar, f(bVar)), "UTF-8");
    }

    static void a(List<com.bytedance.sdk.a.d.a> list, OutputStream outputStream) throws Throwable {
        if (list != null) {
            b(outputStream, list.size());
            for (com.bytedance.sdk.a.d.a aVar : list) {
                a(outputStream, aVar.getName());
                a(outputStream, aVar.getValue());
            }
            return;
        }
        b(outputStream, 0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static List<com.bytedance.sdk.a.d.a> b(b bVar) throws Throwable {
        int iE = e(bVar);
        if (iE < 0) {
            throw new IOException("readHeaderList size=" + iE);
        }
        List<com.bytedance.sdk.a.d.a> listEmptyList = iE == 0 ? Collections.emptyList() : new ArrayList<>();
        for (int i = 0; i < iE; i++) {
            listEmptyList.add(new com.bytedance.sdk.a.d.a(a(bVar).intern(), a(bVar).intern()));
        }
        return listEmptyList;
    }
}
