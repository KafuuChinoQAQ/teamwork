package com.xiaomi.push;

import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4547a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final OutputStream f196a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4548b;

    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(OutputStream outputStream, byte[] bArr) {
        this.f196a = outputStream;
        this.f197a = bArr;
        this.f4548b = 0;
        this.f4547a = bArr.length;
    }

    private c(byte[] bArr, int i, int i2) {
        this.f196a = null;
        this.f197a = bArr;
        this.f4548b = i;
        this.f4547a = i + i2;
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    public static int a(long j) {
        return c(j);
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int a(e eVar) {
        int iB = eVar.b();
        return d(iB) + iB;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(boolean z) {
        return 1;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, Message.MESSAGE_BASE);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public static int b(int i) {
        return d(i);
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    public static int b(int i, long j) {
        return c(i) + b(j);
    }

    public static int b(long j) {
        return c(j);
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    private void c() throws IOException {
        OutputStream outputStream = this.f196a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f197a, 0, this.f4548b);
        this.f4548b = 0;
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public int a() {
        if (this.f196a == null) {
            return this.f4547a - this.f4548b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m142a() throws IOException {
        if (this.f196a != null) {
            c();
        }
    }

    public void a(byte b2) throws IOException {
        if (this.f4548b == this.f4547a) {
            c();
        }
        byte[] bArr = this.f197a;
        int i = this.f4548b;
        this.f4548b = i + 1;
        bArr[i] = b2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m143a(int i) throws IOException {
        if (i >= 0) {
            m162d(i);
        } else {
            m161c(i);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m144a(int i, int i2) throws IOException {
        c(i, 0);
        m143a(i2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m145a(int i, long j) throws IOException {
        c(i, 0);
        m150a(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m146a(int i, com.xiaomi.push.a aVar) throws IOException {
        c(i, 2);
        m151a(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m147a(int i, e eVar) throws IOException {
        c(i, 2);
        m152a(eVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m148a(int i, String str) throws IOException {
        c(i, 2);
        m153a(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m149a(int i, boolean z) throws IOException {
        c(i, 0);
        m154a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m150a(long j) throws IOException {
        m161c(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m151a(com.xiaomi.push.a aVar) throws IOException {
        byte[] bArrM92a = aVar.m92a();
        m162d(bArrM92a.length);
        a(bArrM92a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m152a(e eVar) throws IOException {
        m162d(eVar.a());
        eVar.a(this);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m153a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m162d(bytes.length);
        a(bytes);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m154a(boolean z) throws IOException {
        m160c(z ? 1 : 0);
    }

    public void a(byte[] bArr) throws IOException {
        m155a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m155a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f4547a;
        int i4 = this.f4548b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f197a, i4, i2);
            this.f4548b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f197a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f4548b = this.f4547a;
        c();
        if (i7 > this.f4547a) {
            this.f196a.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.f197a, 0, i7);
            this.f4548b = i7;
        }
    }

    public void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m156b(int i) throws IOException {
        m162d(i);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m157b(int i, int i2) throws IOException {
        c(i, 0);
        m156b(i2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m158b(int i, long j) throws IOException {
        c(i, 0);
        m159b(j);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m159b(long j) throws IOException {
        m161c(j);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m160c(int i) throws IOException {
        a((byte) i);
    }

    public void c(int i, int i2) throws IOException {
        m162d(f.a(i, i2));
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m161c(long j) throws IOException {
        while (((-128) & j) != 0) {
            m160c((((int) j) & 127) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            j >>>= 7;
        }
        m160c((int) j);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m162d(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m160c((i & 127) | TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            i >>>= 7;
        }
        m160c(i);
    }
}
