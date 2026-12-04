package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ji extends iy {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4818b = 10000;
    private static int c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public static class a extends iy.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.iy.a, com.xiaomi.push.je
        public jc a(jm jmVar) {
            ji jiVar = new ji(jmVar, this.f808a, this.f4805b);
            if (this.f4804a != 0) {
                jiVar.b(this.f4804a);
            }
            return jiVar;
        }
    }

    public ji(jm jmVar, boolean z, boolean z2) {
        super(jmVar, z, z2);
    }

    @Override // com.xiaomi.push.iy, com.xiaomi.push.jc
    /* JADX INFO: renamed from: a */
    public ja mo496a() throws jd {
        byte bA = mo496a();
        int iA = mo496a();
        if (iA <= c) {
            return new ja(bA, iA);
        }
        throw new jd(3, "Thrift list size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.iy, com.xiaomi.push.jc
    /* JADX INFO: renamed from: a */
    public jb mo497a() throws jd {
        byte bA = mo496a();
        byte bA2 = mo496a();
        int iA = mo496a();
        if (iA <= f4818b) {
            return new jb(bA, bA2, iA);
        }
        throw new jd(3, "Thrift map size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.iy, com.xiaomi.push.jc
    /* JADX INFO: renamed from: a */
    public jg mo498a() throws jd {
        byte bA = mo496a();
        int iA = mo496a();
        if (iA <= d) {
            return new jg(bA, iA);
        }
        throw new jd(3, "Thrift set size " + iA + " out of range!");
    }

    @Override // com.xiaomi.push.iy, com.xiaomi.push.jc
    /* JADX INFO: renamed from: a */
    public String mo500a() throws iw {
        int iA = mo496a();
        if (iA > e) {
            throw new jd(3, "Thrift string size " + iA + " out of range!");
        }
        if (this.f4813a.b() < iA) {
            return a(iA);
        }
        try {
            String str = new String(this.f4813a.mo507a(), this.f4813a.a(), iA, "UTF-8");
            this.f4813a.a(iA);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new iw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.iy, com.xiaomi.push.jc
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo501a() throws jd, jn {
        int iA = mo496a();
        if (iA > f) {
            throw new jd(3, "Thrift binary size " + iA + " out of range!");
        }
        c(iA);
        if (this.f4813a.b() >= iA) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f4813a.mo507a(), this.f4813a.a(), iA);
            this.f4813a.a(iA);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iA];
        this.f4813a.b(bArr, 0, iA);
        return ByteBuffer.wrap(bArr);
    }
}
