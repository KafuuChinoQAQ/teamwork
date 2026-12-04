package com.ss.android.socialbase.downloader.f;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private BufferedOutputStream bgQ;
    private FileDescriptor bgR;
    private RandomAccessFile bgS;

    public f(File file) throws com.ss.android.socialbase.downloader.d.a {
        try {
            this.bgS = new RandomAccessFile(file, "rw");
            this.bgR = this.bgS.getFD();
            this.bgQ = new BufferedOutputStream(new FileOutputStream(this.bgS.getFD()));
        } catch (IOException e) {
            throw new com.ss.android.socialbase.downloader.d.a(1039, e);
        }
    }

    public void a(byte[] bArr, int i, int i2) throws IOException {
        this.bgQ.write(bArr, i, i2);
    }

    public void a() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.bgQ;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        FileDescriptor fileDescriptor = this.bgR;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    public void b() throws IOException {
        RandomAccessFile randomAccessFile = this.bgS;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.bgQ.close();
    }

    public void a(long j) throws IOException {
        this.bgS.seek(j);
    }

    public void b(long j) throws IOException {
        this.bgS.setLength(j);
    }
}
