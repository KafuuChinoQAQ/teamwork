package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* JADX INFO: loaded from: classes.dex */
public class j implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final char[] f3850a = {127, 'E', 'L', 'F', 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final char[] f3851b = new char[16];
    boolean c;
    AbstractC0166j[] d;
    l[] e;
    byte[] f;
    private final com.tencent.smtt.utils.c g;
    private final a h;
    private final k[] i;
    private byte[] j;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        short f3852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        short f3853b;
        int c;
        int d;
        short e;
        short f;
        short g;
        short h;
        short i;
        short j;

        abstract long a();

        abstract long b();
    }

    static class b extends a {
        int k;
        int l;
        int m;

        b() {
        }

        @Override // com.tencent.smtt.utils.j.a
        long a() {
            return this.m;
        }

        @Override // com.tencent.smtt.utils.j.a
        long b() {
            return this.l;
        }
    }

    static class c extends AbstractC0166j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3855b;
        int c;
        int d;
        int e;
        int f;

        c() {
        }
    }

    static class d extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3857b;
        int c;
        int d;
        int e;
        int f;

        d() {
        }

        @Override // com.tencent.smtt.utils.j.k
        public int a() {
            return this.d;
        }

        @Override // com.tencent.smtt.utils.j.k
        public long b() {
            return this.c;
        }
    }

    static class e extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3859b;

        e() {
        }
    }

    static class f extends a {
        long k;
        long l;
        long m;

        f() {
        }

        @Override // com.tencent.smtt.utils.j.a
        long a() {
            return this.m;
        }

        @Override // com.tencent.smtt.utils.j.a
        long b() {
            return this.l;
        }
    }

    static class g extends AbstractC0166j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f3861b;
        long c;
        long d;
        long e;
        long f;

        g() {
        }
    }

    static class h extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f3863b;
        long c;
        long d;
        long e;
        long f;

        h() {
        }

        @Override // com.tencent.smtt.utils.j.k
        public int a() {
            return (int) this.d;
        }

        @Override // com.tencent.smtt.utils.j.k
        public long b() {
            return this.c;
        }
    }

    static class i extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f3865b;

        i() {
        }
    }

    /* JADX INFO: renamed from: com.tencent.smtt.utils.j$j, reason: collision with other inner class name */
    static abstract class AbstractC0166j {
        int g;
        int h;

        AbstractC0166j() {
        }
    }

    public static abstract class k {
        int g;
        int h;
        int i;
        int j;

        public abstract int a();

        public abstract long b();
    }

    static abstract class l {
        int c;
        char d;
        char e;
        short f;

        l() {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public j(File file) throws IOException {
        a aVar;
        com.tencent.smtt.utils.c cVar = new com.tencent.smtt.utils.c(file);
        this.g = cVar;
        cVar.a(this.f3851b);
        if (!a()) {
            throw new UnknownFormatConversionException("Invalid elf magic: " + file);
        }
        cVar.a(e());
        boolean zD = d();
        if (zD) {
            f fVar = new f();
            fVar.f3852a = cVar.a();
            fVar.f3853b = cVar.a();
            fVar.c = cVar.b();
            fVar.k = cVar.c();
            fVar.l = cVar.c();
            fVar.m = cVar.c();
            aVar = fVar;
        } else {
            b bVar = new b();
            bVar.f3852a = cVar.a();
            bVar.f3853b = cVar.a();
            bVar.c = cVar.b();
            bVar.k = cVar.b();
            bVar.l = cVar.b();
            bVar.m = cVar.b();
            aVar = bVar;
        }
        this.h = aVar;
        a aVar2 = this.h;
        aVar2.d = cVar.b();
        aVar2.e = cVar.a();
        aVar2.f = cVar.a();
        aVar2.g = cVar.a();
        aVar2.h = cVar.a();
        aVar2.i = cVar.a();
        aVar2.j = cVar.a();
        this.i = new k[aVar2.i];
        for (int i2 = 0; i2 < aVar2.i; i2++) {
            cVar.a(aVar2.a() + ((long) (aVar2.h * i2)));
            if (zD) {
                h hVar = new h();
                hVar.g = cVar.b();
                hVar.h = cVar.b();
                hVar.f3862a = cVar.c();
                hVar.f3863b = cVar.c();
                hVar.c = cVar.c();
                hVar.d = cVar.c();
                hVar.i = cVar.b();
                hVar.j = cVar.b();
                hVar.e = cVar.c();
                hVar.f = cVar.c();
                this.i[i2] = hVar;
            } else {
                d dVar = new d();
                dVar.g = cVar.b();
                dVar.h = cVar.b();
                dVar.f3856a = cVar.b();
                dVar.f3857b = cVar.b();
                dVar.c = cVar.b();
                dVar.d = cVar.b();
                dVar.i = cVar.b();
                dVar.j = cVar.b();
                dVar.e = cVar.b();
                dVar.f = cVar.b();
                this.i[i2] = dVar;
            }
        }
        if (aVar2.j > -1) {
            short s = aVar2.j;
            k[] kVarArr = this.i;
            if (s < kVarArr.length) {
                k kVar = kVarArr[aVar2.j];
                if (kVar.h != 3) {
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar2.j));
                }
                this.j = new byte[kVar.a()];
                cVar.a(kVar.b());
                cVar.a(this.j);
                if (this.c) {
                    f();
                    return;
                }
                return;
            }
        }
        throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar2.j));
    }

    public static boolean a(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            long j = randomAccessFile.readInt();
            randomAccessFile.close();
            return j == 2135247942;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean b(File file) {
        String str;
        StringBuilder sb;
        String str2;
        if (!g() || !a(file)) {
            return true;
        }
        try {
            new j(file);
            return true;
        } catch (IOException e2) {
            Log.e("ELF", "checkElfFile IOException: " + e2);
            return false;
        } catch (UnknownFormatConversionException e3) {
            e = e3;
            str = "ELF";
            sb = new StringBuilder();
            str2 = "checkElfFile UnknownFormatConversionException: ";
            sb.append(str2);
            sb.append(e);
            Log.e(str, sb.toString());
            return true;
        } catch (Throwable th) {
            e = th;
            str = "ELF";
            sb = new StringBuilder();
            str2 = "checkElfFile Throwable: ";
            sb.append(str2);
            sb.append(e);
            Log.e(str, sb.toString());
            return true;
        }
    }

    private void f() throws IOException {
        a aVar = this.h;
        com.tencent.smtt.utils.c cVar = this.g;
        boolean zD = d();
        k kVarA = a(".dynsym");
        if (kVarA != null) {
            cVar.a(kVarA.b());
            int iA = kVarA.a() / (zD ? 24 : 16);
            this.e = new l[iA];
            char[] cArr = new char[1];
            for (int i2 = 0; i2 < iA; i2++) {
                if (zD) {
                    i iVar = new i();
                    iVar.c = cVar.b();
                    cVar.a(cArr);
                    iVar.d = cArr[0];
                    cVar.a(cArr);
                    iVar.e = cArr[0];
                    iVar.f3864a = cVar.c();
                    iVar.f3865b = cVar.c();
                    iVar.f = cVar.a();
                    this.e[i2] = iVar;
                } else {
                    e eVar = new e();
                    eVar.c = cVar.b();
                    eVar.f3858a = cVar.b();
                    eVar.f3859b = cVar.b();
                    cVar.a(cArr);
                    eVar.d = cArr[0];
                    cVar.a(cArr);
                    eVar.e = cArr[0];
                    eVar.f = cVar.a();
                    this.e[i2] = eVar;
                }
            }
            k kVar = this.i[kVarA.i];
            cVar.a(kVar.b());
            this.f = new byte[kVar.a()];
            cVar.a(this.f);
        }
        this.d = new AbstractC0166j[aVar.g];
        for (int i3 = 0; i3 < aVar.g; i3++) {
            cVar.a(aVar.b() + ((long) (aVar.f * i3)));
            if (zD) {
                g gVar = new g();
                gVar.g = cVar.b();
                gVar.h = cVar.b();
                gVar.f3860a = cVar.c();
                gVar.f3861b = cVar.c();
                gVar.c = cVar.c();
                gVar.d = cVar.c();
                gVar.e = cVar.c();
                gVar.f = cVar.c();
                this.d[i3] = gVar;
            } else {
                c cVar2 = new c();
                cVar2.g = cVar.b();
                cVar2.h = cVar.b();
                cVar2.f3854a = cVar.b();
                cVar2.f3855b = cVar.b();
                cVar2.c = cVar.b();
                cVar2.d = cVar.b();
                cVar2.e = cVar.b();
                cVar2.f = cVar.b();
                this.d[i3] = cVar2;
            }
        }
    }

    private static boolean g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    public final k a(String str) {
        for (k kVar : this.i) {
            if (str.equals(a(kVar.g))) {
                return kVar;
            }
        }
        return null;
    }

    public final String a(int i2) {
        if (i2 == 0) {
            return "SHN_UNDEF";
        }
        int i3 = i2;
        while (true) {
            byte[] bArr = this.j;
            if (bArr[i3] == 0) {
                return new String(bArr, i2, i3 - i2);
            }
            i3++;
        }
    }

    final boolean a() {
        return this.f3851b[0] == f3850a[0];
    }

    final char b() {
        return this.f3851b[4];
    }

    final char c() {
        return this.f3851b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.g.close();
    }

    public final boolean d() {
        return b() == 2;
    }

    public final boolean e() {
        return c() == 1;
    }
}
