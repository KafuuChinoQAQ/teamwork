package com.bytedance.sdk.openadsdk.h;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f2182a;

    h(File file, String str) throws a {
        try {
            this.f2182a = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e) {
            throw new a(e);
        }
    }

    void a(long j) throws a {
        try {
            this.f2182a.seek(j);
        } catch (IOException e) {
            throw new a(e);
        }
    }

    void a(byte[] bArr, int i, int i2) throws a {
        try {
            this.f2182a.write(bArr, i, i2);
        } catch (IOException e) {
            throw new a(e);
        }
    }

    int a(byte[] bArr) throws a {
        try {
            return this.f2182a.read(bArr);
        } catch (IOException e) {
            throw new a(e);
        }
    }

    void a() {
        com.bytedance.sdk.openadsdk.h.g.d.a(this.f2182a);
    }

    static class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }
}
