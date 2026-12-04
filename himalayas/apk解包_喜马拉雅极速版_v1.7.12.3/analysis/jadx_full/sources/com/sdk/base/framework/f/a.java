package com.sdk.base.framework.f;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f3036a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f3037b = new byte[256];
    private byte[] c = new byte[4];

    static {
        for (int i = 0; i < 255; i++) {
            f3037b[i] = -1;
        }
        for (int i2 = 0; i2 < 64; i2++) {
            f3037b[f3036a[i2]] = (byte) i2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.sdk.base.framework.f.d
    protected final void a(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i) throws IOException {
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        int i2;
        if (i < 2) {
            throw new b("BASE64Decoder: Not enough bytes for an atom.");
        }
        while (true) {
            int i3 = pushbackInputStream.read();
            byte b6 = -1;
            if (i3 == -1) {
                throw new c();
            }
            if (i3 != 10 && i3 != 13) {
                byte[] bArr = this.c;
                bArr[0] = (byte) i3;
                int i4 = i - 1;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = pushbackInputStream.read();
                    if (i6 == -1) {
                        if (i5 != 0) {
                            i4 = i5;
                            break;
                        } else {
                            i4 = -1;
                            break;
                        }
                    }
                    i5++;
                    bArr[i5] = (byte) i6;
                }
                if (i4 == -1) {
                    throw new c();
                }
                if (i > 3 && this.c[3] == 61) {
                    i = 3;
                }
                if (i > 2 && this.c[2] == 61) {
                    i = 2;
                }
                switch (i) {
                    case 2:
                        b2 = -1;
                        byte[] bArr2 = f3037b;
                        byte[] bArr3 = this.c;
                        b3 = bArr2[bArr3[1] & 255];
                        byte b7 = bArr2[bArr3[0] & 255];
                        b4 = b2;
                        b5 = b6;
                        b6 = b7;
                        break;
                    case 4:
                        b6 = f3037b[this.c[3] & 255];
                    case 3:
                        byte b8 = b6;
                        b6 = f3037b[this.c[2] & 255];
                        b2 = b8;
                        byte[] bArr4 = f3037b;
                        byte[] bArr5 = this.c;
                        b3 = bArr4[bArr5[1] & 255];
                        byte b9 = bArr4[bArr5[0] & 255];
                        b4 = b2;
                        b5 = b6;
                        b6 = b9;
                        break;
                    default:
                        b5 = -1;
                        b4 = -1;
                        b3 = -1;
                        break;
                }
                switch (i) {
                    case 2:
                        i2 = ((b6 << 2) & 252) | ((b3 >>> 4) & 3);
                        break;
                    case 3:
                        outputStream.write((byte) (((b6 << 2) & 252) | (3 & (b3 >>> 4))));
                        i2 = ((b5 >>> 2) & 15) | ((b3 << 4) & 240);
                        break;
                    case 4:
                        outputStream.write((byte) (((b6 << 2) & 252) | ((b3 >>> 4) & 3)));
                        outputStream.write((byte) (((b3 << 4) & 240) | ((b5 >>> 2) & 15)));
                        outputStream.write((byte) (((b5 << 6) & 192) | (b4 & 63)));
                        return;
                    default:
                        return;
                }
                outputStream.write((byte) i2);
                return;
            }
        }
    }
}
