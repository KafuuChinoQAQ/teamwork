package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class jj extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f4819a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected OutputStream f816a;

    protected jj() {
        this.f4819a = null;
        this.f816a = null;
    }

    public jj(OutputStream outputStream) {
        this.f4819a = null;
        this.f816a = null;
        this.f816a = outputStream;
    }

    @Override // com.xiaomi.push.jm
    public int a(byte[] bArr, int i, int i2) throws jn {
        InputStream inputStream = this.f4819a;
        if (inputStream == null) {
            throw new jn(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new jn(4);
        } catch (IOException e) {
            throw new jn(0, e);
        }
    }

    @Override // com.xiaomi.push.jm
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo506a(byte[] bArr, int i, int i2) throws jn {
        OutputStream outputStream = this.f816a;
        if (outputStream == null) {
            throw new jn(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new jn(0, e);
        }
    }
}
