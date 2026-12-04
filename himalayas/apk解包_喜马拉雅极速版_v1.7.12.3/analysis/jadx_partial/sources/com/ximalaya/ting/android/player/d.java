package com.ximalaya.ting.android.player;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private int bmr;
    public ByteBuffer cTH;
    private boolean cUf;
    public boolean cUg;
    public int errorCode;
    private int index = -1;

    public d() throws Throwable {
        m.f("dl_mp3", "======================BufferItem Constructor()");
        this.cUf = false;
        this.bmr = 0;
        this.cUg = false;
    }

    public void i(ByteBuffer byteBuffer) throws Throwable {
        if (byteBuffer.hasArray()) {
            this.cTH = ByteBuffer.wrap(byteBuffer.array());
            this.bmr = byteBuffer.array().length;
            m.f("dl_mp3", "======================BufferItem setBuffer0(" + this.bmr + ")");
        }
    }

    public void s(byte[] bArr) throws Throwable {
        if (bArr != null) {
            this.cTH = ByteBuffer.wrap(bArr);
            this.bmr = bArr.length;
            m.f("dl_mp3", "======================BufferItem setBuffer1(" + this.bmr + ")");
        }
    }

    public ByteBuffer getBuffer() {
        if (this.cTH.hasArray()) {
            return ByteBuffer.wrap(this.cTH.array());
        }
        return ByteBuffer.allocate(0);
    }

    public boolean aqm() {
        return this.cUf;
    }

    public int getDataSize() {
        return this.bmr;
    }

    public void aqn() {
        this.cUf = true;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }
}
