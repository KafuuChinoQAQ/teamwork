package com.umeng.commonsdk.proguard;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f4108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4109b = -1;

    public h(int i) {
        this.f4108a = new short[i];
    }

    public short a() {
        short[] sArr = this.f4108a;
        int i = this.f4109b;
        this.f4109b = i - 1;
        return sArr[i];
    }

    public void a(short s) {
        if (this.f4108a.length == this.f4109b + 1) {
            d();
        }
        short[] sArr = this.f4108a;
        int i = this.f4109b + 1;
        this.f4109b = i;
        sArr[i] = s;
    }

    private void d() {
        short[] sArr = this.f4108a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f4108a = sArr2;
    }

    public short b() {
        return this.f4108a[this.f4109b];
    }

    public void c() {
        this.f4109b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f4108a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f4109b) {
                sb.append(">>");
            }
            sb.append((int) this.f4108a[i]);
            if (i == this.f4109b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
