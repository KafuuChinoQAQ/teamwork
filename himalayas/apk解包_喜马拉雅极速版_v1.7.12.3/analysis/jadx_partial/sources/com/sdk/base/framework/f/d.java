package com.sdk.base.framework.f;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final void a(InputStream inputStream, OutputStream outputStream) {
        int i;
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream);
        while (true) {
            int i2 = 0;
            while (true) {
                i = i2 + 4;
                if (i >= 72) {
                    break;
                }
                try {
                    a(pushbackInputStream, outputStream, 4);
                    i2 = i;
                } catch (c unused) {
                    return;
                }
            }
            if (i == 72) {
                a(pushbackInputStream, outputStream, 4);
            } else {
                a(pushbackInputStream, outputStream, 72 - i2);
            }
        }
    }

    protected void a(PushbackInputStream pushbackInputStream, OutputStream outputStream, int i) throws c {
        throw new c();
    }
}
