package com.ximalaya.ting.android.hybridview.component.a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static final byte[] cGO = new byte[0];

    public static void b(InputStream inputStream, OutputStream outputStream) throws IOException {
        a(inputStream, outputStream, 8192);
    }

    public static void a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    public static void a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        if (bArr == null) {
            b(inputStream, outputStream);
            return;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static byte[] n(InputStream inputStream) throws IOException {
        return d(inputStream, inputStream.available());
    }

    public static byte[] d(InputStream inputStream, int i) throws IOException {
        a aVar = new a(Math.max(0, i));
        b(inputStream, aVar);
        return aVar.toByteArray();
    }

    public static String o(InputStream inputStream) throws IOException {
        return a(inputStream, inputStream.available(), "UTF-8");
    }

    public static String a(InputStream inputStream, int i, String str) throws IOException {
        a aVar = new a(Math.max(0, i));
        if (i <= 0) {
            i = 8192;
        }
        a(inputStream, aVar, i);
        return new String(aVar.akf(), 0, aVar.size(), str);
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public synchronized byte[] toByteArray() {
            if (this.count == this.buf.length) {
                return this.buf;
            }
            return super.toByteArray();
        }

        public byte[] akf() {
            return this.buf;
        }
    }
}
