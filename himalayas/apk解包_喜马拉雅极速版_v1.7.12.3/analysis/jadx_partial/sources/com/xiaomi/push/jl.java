package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public final class jl extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4821a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4822b;

    @Override // com.xiaomi.push.jm
    public int a() {
        return this.f4821a;
    }

    @Override // com.xiaomi.push.jm
    public int a(byte[] bArr, int i, int i2) {
        int iB = b();
        if (i2 > iB) {
            i2 = iB;
        }
        if (i2 > 0) {
            System.arraycopy(this.f818a, this.f4821a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }

    @Override // com.xiaomi.push.jm
    public void a(int i) {
        this.f4821a += i;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public void mo506a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo507a() {
        return this.f818a;
    }

    @Override // com.xiaomi.push.jm
    public int b() {
        return this.f4822b - this.f4821a;
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f818a = bArr;
        this.f4821a = i;
        this.f4822b = i + i2;
    }
}
