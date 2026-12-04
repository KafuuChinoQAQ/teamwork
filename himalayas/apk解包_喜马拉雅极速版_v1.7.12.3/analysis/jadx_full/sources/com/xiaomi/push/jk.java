package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class jk extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4820a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private iu f817a;

    public jk(int i) {
        this.f817a = new iu(i);
    }

    @Override // com.xiaomi.push.jm
    public int a(byte[] bArr, int i, int i2) {
        byte[] bArrM491a = this.f817a.m491a();
        if (i2 > this.f817a.a() - this.f4820a) {
            i2 = this.f817a.a() - this.f4820a;
        }
        if (i2 > 0) {
            System.arraycopy(bArrM491a, this.f4820a, bArr, i, i2);
            this.f4820a += i2;
        }
        return i2;
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a */
    public void mo506a(byte[] bArr, int i, int i2) {
        this.f817a.write(bArr, i, i2);
    }

    public int a_() {
        return this.f817a.size();
    }
}
