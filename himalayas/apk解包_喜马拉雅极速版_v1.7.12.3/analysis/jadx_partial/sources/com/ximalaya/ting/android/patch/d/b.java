package com.ximalaya.ting.android.patch.d;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static final boolean b(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i + i3, i2 - i3);
            if (i4 < 0) {
                System.err.println("readFromStream(): returning prematurely. Read " + i3 + " bytes");
                return false;
            }
            i3 += i4;
        }
        return true;
    }
}
