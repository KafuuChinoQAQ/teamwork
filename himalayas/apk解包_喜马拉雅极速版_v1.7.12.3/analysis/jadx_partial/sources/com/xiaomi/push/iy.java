package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class iy extends jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jh f4802a = new jh();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f803a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected boolean f804a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f4803b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f806b;
    protected boolean c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private byte[] f807c;
    private byte[] d;
    private byte[] e;
    private byte[] f;
    private byte[] g;
    private byte[] h;

    public static class a implements je {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f4804a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected boolean f808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f4805b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f808a = false;
            this.f4805b = true;
            this.f808a = z;
            this.f4805b = z2;
            this.f4804a = i;
        }

        @Override // com.xiaomi.push.je
        public jc a(jm jmVar) {
            iy iyVar = new iy(jmVar, this.f808a, this.f4805b);
            int i = this.f4804a;
            if (i != 0) {
                iyVar.b(i);
            }
            return iyVar;
        }
    }

    public iy(jm jmVar, boolean z, boolean z2) {
        super(jmVar);
        this.f804a = false;
        this.f4803b = true;
        this.c = false;
        this.f805a = new byte[1];
        this.f806b = new byte[2];
        this.f807c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f804a = z;
        this.f4803b = z2;
    }

    private int a(byte[] bArr, int i, int i2) throws iw {
        c(i2);
        return this.f4813a.b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.jc
    public byte a() throws iw {
        if (this.f4813a.b() < 1) {
            a(this.e, 0, 1);
            return this.e[0];
        }
        byte b2 = this.f4813a.mo507a()[this.f4813a.a()];
        this.f4813a.a(1);
        return b2;
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public double mo492a() {
        return Double.longBitsToDouble(mo494a());
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int mo493a() throws iw {
        byte[] bArrMo507a = this.g;
        int iA = 0;
        if (this.f4813a.b() >= 4) {
            bArrMo507a = this.f4813a.mo507a();
            iA = this.f4813a.a();
            this.f4813a.a(4);
        } else {
            a(this.g, 0, 4);
        }
        return (bArrMo507a[iA + 3] & 255) | ((bArrMo507a[iA] & 255) << 24) | ((bArrMo507a[iA + 1] & 255) << 16) | ((bArrMo507a[iA + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long mo494a() throws iw {
        byte[] bArrMo507a = this.h;
        int iA = 0;
        if (this.f4813a.b() >= 8) {
            bArrMo507a = this.f4813a.mo507a();
            iA = this.f4813a.a();
            this.f4813a.a(8);
        } else {
            a(this.h, 0, 8);
        }
        return ((long) (bArrMo507a[iA + 7] & 255)) | (((long) (bArrMo507a[iA] & 255)) << 56) | (((long) (bArrMo507a[iA + 1] & 255)) << 48) | (((long) (bArrMo507a[iA + 2] & 255)) << 40) | (((long) (bArrMo507a[iA + 3] & 255)) << 32) | (((long) (bArrMo507a[iA + 4] & 255)) << 24) | (((long) (bArrMo507a[iA + 5] & 255)) << 16) | (((long) (bArrMo507a[iA + 6] & 255)) << 8);
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public iz mo495a() throws iw {
        byte bA = a();
        return new iz("", bA, bA == 0 ? (short) 0 : mo502a());
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ja mo496a() {
        return new ja(a(), mo493a());
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jb mo497a() {
        return new jb(a(), a(), mo493a());
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jg mo498a() {
        return new jg(a(), mo493a());
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public jh mo499a() {
        return f4802a;
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo500a() throws iw {
        int iMo493a = mo493a();
        if (this.f4813a.b() < iMo493a) {
            return a(iMo493a);
        }
        try {
            String str = new String(this.f4813a.mo507a(), this.f4813a.a(), iMo493a, "UTF-8");
            this.f4813a.a(iMo493a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new iw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    public String a(int i) throws iw {
        try {
            c(i);
            byte[] bArr = new byte[i];
            this.f4813a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new iw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo501a() throws iw {
        int iMo493a = mo493a();
        c(iMo493a);
        if (this.f4813a.b() >= iMo493a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f4813a.mo507a(), this.f4813a.a(), iMo493a);
            this.f4813a.a(iMo493a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo493a];
        this.f4813a.b(bArr, 0, iMo493a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short mo502a() throws iw {
        byte[] bArrMo507a = this.f;
        int iA = 0;
        if (this.f4813a.b() >= 2) {
            bArrMo507a = this.f4813a.mo507a();
            iA = this.f4813a.a();
            this.f4813a.a(2);
        } else {
            a(this.f, 0, 2);
        }
        return (short) ((bArrMo507a[iA + 1] & 255) | ((bArrMo507a[iA] & 255) << 8));
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo503a() {
    }

    @Override // com.xiaomi.push.jc
    public void a(byte b2) {
        this.f805a[0] = b2;
        this.f4813a.mo506a(this.f805a, 0, 1);
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo504a(int i) {
        byte[] bArr = this.f807c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.f4813a.mo506a(this.f807c, 0, 4);
    }

    @Override // com.xiaomi.push.jc
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.f4813a.mo506a(this.d, 0, 8);
    }

    @Override // com.xiaomi.push.jc
    public void a(iz izVar) {
        a(izVar.f4806a);
        a(izVar.f810a);
    }

    @Override // com.xiaomi.push.jc
    public void a(ja jaVar) {
        a(jaVar.f4810a);
        mo504a(jaVar.f813a);
    }

    @Override // com.xiaomi.push.jc
    public void a(jb jbVar) {
        a(jbVar.f4811a);
        a(jbVar.f4812b);
        mo504a(jbVar.f814a);
    }

    @Override // com.xiaomi.push.jc
    public void a(jh jhVar) {
    }

    @Override // com.xiaomi.push.jc
    public void a(String str) throws iw {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo504a(bytes.length);
            this.f4813a.mo506a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new iw("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.jc
    public void a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo504a(iLimit);
        this.f4813a.mo506a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.jc
    public void a(short s) {
        byte[] bArr = this.f806b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.f4813a.mo506a(this.f806b, 0, 2);
    }

    @Override // com.xiaomi.push.jc
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.jc
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo505a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.jc
    public void b() {
    }

    public void b(int i) {
        this.f803a = i;
        this.c = true;
    }

    @Override // com.xiaomi.push.jc
    public void c() {
        a((byte) 0);
    }

    protected void c(int i) throws iw {
        if (i < 0) {
            throw new iw("Negative length: " + i);
        }
        if (this.c) {
            this.f803a -= i;
            if (this.f803a >= 0) {
                return;
            }
            throw new iw("Message length exceeded: " + i);
        }
    }

    @Override // com.xiaomi.push.jc
    public void d() {
    }

    @Override // com.xiaomi.push.jc
    public void e() {
    }

    @Override // com.xiaomi.push.jc
    public void f() {
    }

    @Override // com.xiaomi.push.jc
    public void g() {
    }

    @Override // com.xiaomi.push.jc
    public void h() {
    }

    @Override // com.xiaomi.push.jc
    public void i() {
    }

    @Override // com.xiaomi.push.jc
    public void j() {
    }
}
