package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class av extends aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f4091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4092b;
    private int c;

    @Override // com.umeng.commonsdk.proguard.aw
    public boolean a() {
        return true;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public void b() throws ax {
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public void c() {
    }

    public av() {
    }

    public av(byte[] bArr) {
        a(bArr);
    }

    public av(byte[] bArr, int i, int i2) {
        c(bArr, i, i2);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i, int i2) {
        this.f4091a = bArr;
        this.f4092b = i;
        this.c = i + i2;
    }

    public void e() {
        this.f4091a = null;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public int a(byte[] bArr, int i, int i2) throws ax {
        int iH = h();
        if (i2 > iH) {
            i2 = iH;
        }
        if (i2 > 0) {
            System.arraycopy(this.f4091a, this.f4092b, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public void b(byte[] bArr, int i, int i2) throws ax {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public byte[] f() {
        return this.f4091a;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public int g() {
        return this.f4092b;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public int h() {
        return this.c - this.f4092b;
    }

    @Override // com.umeng.commonsdk.proguard.aw
    public void a(int i) {
        this.f4092b += i;
    }
}
