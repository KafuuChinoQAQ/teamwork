package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class iu extends ByteArrayOutputStream {
    public iu() {
    }

    public iu(int i) {
        super(i);
    }

    public int a() {
        return this.count;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m491a() {
        return this.buf;
    }
}
