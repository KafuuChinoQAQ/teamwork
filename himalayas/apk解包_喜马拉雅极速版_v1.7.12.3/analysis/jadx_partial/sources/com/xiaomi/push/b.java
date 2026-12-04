package com.xiaomi.push;

import com.coloros.mcssdk.mode.Message;
import java.io.InputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4516a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final InputStream f159a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4517b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    private b(InputStream inputStream) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f160a = new byte[Message.MESSAGE_BASE];
        this.f4516a = 0;
        this.c = 0;
        this.f159a = inputStream;
    }

    private b(byte[] bArr, int i, int i2) {
        this.f = Integer.MAX_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f160a = bArr;
        this.f4516a = i2 + i;
        this.c = i;
        this.f159a = null;
    }

    public static b a(InputStream inputStream) {
        return new b(inputStream);
    }

    public static b a(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }

    private boolean a(boolean z) throws d {
        int i = this.c;
        int i2 = this.f4516a;
        if (i < i2) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i3 = this.e;
        if (i3 + i2 == this.f) {
            if (z) {
                throw d.a();
            }
            return false;
        }
        this.e = i3 + i2;
        this.c = 0;
        InputStream inputStream = this.f159a;
        this.f4516a = inputStream == null ? -1 : inputStream.read(this.f160a);
        int i4 = this.f4516a;
        if (i4 == 0 || i4 < -1) {
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f4516a + "\nThe InputStream implementation is buggy.");
        }
        if (i4 == -1) {
            this.f4516a = 0;
            if (z) {
                throw d.a();
            }
            return false;
        }
        b();
        int i5 = this.e + this.f4516a + this.f4517b;
        if (i5 > this.i || i5 < 0) {
            throw d.h();
        }
        return true;
    }

    private void b() {
        this.f4516a += this.f4517b;
        int i = this.e;
        int i2 = this.f4516a;
        int i3 = i + i2;
        int i4 = this.f;
        if (i3 <= i4) {
            this.f4517b = 0;
        } else {
            this.f4517b = i3 - i4;
            this.f4516a = i2 - this.f4517b;
        }
    }

    public byte a() throws d {
        if (this.c == this.f4516a) {
            a(true);
        }
        byte[] bArr = this.f160a;
        int i = this.c;
        this.c = i + 1;
        return bArr[i];
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m113a() throws d {
        if (m124b()) {
            this.d = 0;
            return 0;
        }
        this.d = d();
        int i = this.d;
        if (i != 0) {
            return i;
        }
        throw d.d();
    }

    public int a(int i) throws d {
        if (i < 0) {
            throw d.b();
        }
        int i2 = i + this.e + this.c;
        int i3 = this.f;
        if (i2 > i3) {
            throw d.a();
        }
        this.f = i2;
        b();
        return i3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m114a() {
        return m125c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m115a() throws d {
        int iD = d();
        int i = this.f4516a;
        int i2 = this.c;
        if (iD > i - i2 || iD <= 0) {
            return a.a(m121a(iD));
        }
        a aVarA = a.a(this.f160a, i2, iD);
        this.c += iD;
        return aVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m116a() throws d {
        int iD = d();
        int i = this.f4516a;
        int i2 = this.c;
        if (iD > i - i2 || iD <= 0) {
            return new String(m121a(iD), "UTF-8");
        }
        String str = new String(this.f160a, i2, iD, "UTF-8");
        this.c += iD;
        return str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m117a() throws d {
        int iM113a;
        do {
            iM113a = m113a();
            if (iM113a == 0) {
                return;
            }
        } while (m120a(iM113a));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m118a(int i) throws d {
        if (this.d != i) {
            throw d.e();
        }
    }

    public void a(e eVar) throws d {
        int iD = d();
        if (this.g >= this.h) {
            throw d.g();
        }
        int iA = a(iD);
        this.g++;
        eVar.a(this);
        m118a(0);
        this.g--;
        b(iA);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m119a() {
        return d() != 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m120a(int i) throws d {
        switch (f.a(i)) {
            case 0:
                m122b();
                return true;
            case 1:
                m126d();
                return true;
            case 2:
                c(d());
                return true;
            case 3:
                m117a();
                m118a(f.a(f.b(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                e();
                return true;
            default:
                throw d.f();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m121a(int i) throws d {
        if (i < 0) {
            throw d.b();
        }
        int i2 = this.e;
        int i3 = this.c;
        int i4 = i2 + i3 + i;
        int i5 = this.f;
        if (i4 > i5) {
            c((i5 - i2) - i3);
            throw d.a();
        }
        int i6 = this.f4516a;
        if (i <= i6 - i3) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.f160a, i3, bArr, 0, i);
            this.c += i;
            return bArr;
        }
        if (i >= 4096) {
            this.e = i2 + i6;
            this.c = 0;
            this.f4516a = 0;
            int length = i6 - i3;
            int length2 = i - length;
            Vector vector = new Vector();
            while (length2 > 0) {
                byte[] bArr2 = new byte[Math.min(length2, Message.MESSAGE_BASE)];
                int i7 = 0;
                while (i7 < bArr2.length) {
                    InputStream inputStream = this.f159a;
                    int i8 = inputStream == null ? -1 : inputStream.read(bArr2, i7, bArr2.length - i7);
                    if (i8 == -1) {
                        throw d.a();
                    }
                    this.e += i8;
                    i7 += i8;
                }
                length2 -= bArr2.length;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i];
            System.arraycopy(this.f160a, i3, bArr3, 0, length);
            for (int i9 = 0; i9 < vector.size(); i9++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i9);
                System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
                length += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i];
        int i10 = i6 - i3;
        System.arraycopy(this.f160a, i3, bArr5, 0, i10);
        this.c = this.f4516a;
        while (true) {
            a(true);
            int i11 = i - i10;
            int i12 = this.f4516a;
            if (i11 <= i12) {
                System.arraycopy(this.f160a, 0, bArr5, i10, i11);
                this.c = i11;
                return bArr5;
            }
            System.arraycopy(this.f160a, 0, bArr5, i10, i12);
            int i13 = this.f4516a;
            i10 += i13;
            this.c = i13;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public int m122b() {
        return d();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public long m123b() {
        return m125c();
    }

    public void b(int i) {
        this.f = i;
        b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m124b() {
        return this.c == this.f4516a && !a(false);
    }

    public int c() {
        return d();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public long m125c() throws d {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bA = a();
            j |= ((long) (bA & 127)) << i;
            if ((bA & 128) == 0) {
                return j;
            }
        }
        throw d.c();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void c(int i) throws d {
        if (i < 0) {
            throw d.b();
        }
        int i2 = this.e;
        int i3 = this.c;
        int i4 = i2 + i3 + i;
        int i5 = this.f;
        if (i4 > i5) {
            c((i5 - i2) - i3);
            throw d.a();
        }
        int i6 = this.f4516a;
        if (i <= i6 - i3) {
            this.c = i3 + i;
            return;
        }
        int i7 = i6 - i3;
        this.e = i2 + i6;
        this.c = 0;
        this.f4516a = 0;
        while (i7 < i) {
            InputStream inputStream = this.f159a;
            int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
            if (iSkip <= 0) {
                throw d.a();
            }
            i7 += iSkip;
            this.e += iSkip;
        }
    }

    public int d() throws d {
        int i;
        byte bA = a();
        if (bA >= 0) {
            return bA;
        }
        int i2 = bA & 127;
        byte bA2 = a();
        if (bA2 >= 0) {
            i = bA2 << 7;
        } else {
            i2 |= (bA2 & 127) << 7;
            byte bA3 = a();
            if (bA3 >= 0) {
                i = bA3 << com.umeng.commonsdk.proguard.ap.l;
            } else {
                i2 |= (bA3 & 127) << 14;
                byte bA4 = a();
                if (bA4 < 0) {
                    int i3 = i2 | ((bA4 & 127) << 21);
                    byte bA5 = a();
                    int i4 = i3 | (bA5 << 28);
                    if (bA5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (a() >= 0) {
                            return i4;
                        }
                    }
                    throw d.c();
                }
                i = bA4 << 21;
            }
        }
        return i2 | i;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public long m126d() throws d {
        byte bA = a();
        return ((((long) a()) & 255) << 8) | (((long) bA) & 255) | ((((long) a()) & 255) << 16) | ((((long) a()) & 255) << 24) | ((((long) a()) & 255) << 32) | ((((long) a()) & 255) << 40) | ((((long) a()) & 255) << 48) | ((((long) a()) & 255) << 56);
    }

    public int e() throws d {
        return (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16) | ((a() & 255) << 24);
    }
}
