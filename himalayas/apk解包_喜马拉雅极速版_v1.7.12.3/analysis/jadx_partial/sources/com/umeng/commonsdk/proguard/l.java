package com.umeng.commonsdk.proguard;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class l extends ByteArrayOutputStream {
    public l(int i) {
        super(i);
    }

    public l() {
    }

    public byte[] a() {
        return this.buf;
    }

    public int b() {
        return this.count;
    }
}
