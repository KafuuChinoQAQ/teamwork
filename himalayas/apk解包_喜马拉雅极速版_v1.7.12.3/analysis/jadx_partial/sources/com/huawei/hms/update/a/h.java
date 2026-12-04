package com.huawei.hms.update.a;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class h extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f2903a;

    public h(File file, int i) throws IOException {
        try {
            this.f2903a = new RandomAccessFile(file, "rwd");
            this.f2903a.setLength(i);
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e2) {
            com.huawei.hms.c.c.a(this.f2903a);
            throw e2;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2903a.close();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f2903a.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    public void a(long j) throws IOException {
        this.f2903a.seek(j);
    }
}
