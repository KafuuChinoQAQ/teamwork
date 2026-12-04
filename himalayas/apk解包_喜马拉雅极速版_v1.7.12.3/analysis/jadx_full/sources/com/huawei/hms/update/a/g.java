package com.huawei.hms.update.a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f2902b;
    private long c;
    private int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(f fVar, File file, int i, int i2) {
        super(file, i);
        this.f2902b = fVar;
        this.f2901a = i2;
        this.c = 0L;
        this.d = this.f2902b.e.b();
    }

    @Override // com.huawei.hms.update.a.h, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        super.write(bArr, i, i2);
        this.d += i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.c) > 1000) {
            this.c = jCurrentTimeMillis;
            a(this.d);
        }
        int i3 = this.d;
        if (i3 == this.f2901a) {
            a(i3);
        }
    }

    private void a(int i) {
        this.f2902b.e.a(this.f2902b.a(), i);
        this.f2902b.a(2100, i, this.f2901a);
    }
}
