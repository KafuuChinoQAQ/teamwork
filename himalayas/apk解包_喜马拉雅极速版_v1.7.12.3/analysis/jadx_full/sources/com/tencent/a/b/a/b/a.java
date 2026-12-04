package com.tencent.a.b.a.b;

import com.tencent.a.a.a.b.c;
import com.tencent.a.a.a.b.d;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final byte[] bnS = {68, 88, 68, 73, 70, 70};
    private final com.tencent.a.a.a.a.a bnT;
    private short bnU;
    private int bnV;
    private int bnW;
    private int bnX;
    private int bnY;
    private int bnZ;
    private int boa;
    private int bob;
    private int boc;
    private int bod;
    private int boe;
    private int bof;
    private int bog;
    private int boh;
    private int boi;
    private int boj;
    private int bok;
    private int bol;
    private int bom;
    private int bon;
    private byte[] boo;

    public a(InputStream inputStream) throws IOException {
        this.bnT = new com.tencent.a.a.a.a.a(ByteBuffer.wrap(d.m(inputStream)));
        init();
    }

    private void init() {
        byte[] bArrHY = this.bnT.hY(bnS.length);
        if (c.d(bArrHY, bnS) != 0) {
            throw new IllegalStateException("bad dex patch file magic: " + Arrays.toString(bArrHY));
        }
        this.bnU = this.bnT.readShort();
        if (c.b(this.bnU, (short) 2) != 0) {
            throw new IllegalStateException("bad dex patch file version: " + ((int) this.bnU) + ", expected: 2");
        }
        this.bnV = this.bnT.readInt();
        this.bnW = this.bnT.readInt();
        this.bnX = this.bnT.readInt();
        this.bnY = this.bnT.readInt();
        this.bnZ = this.bnT.readInt();
        this.boa = this.bnT.readInt();
        this.bob = this.bnT.readInt();
        this.boc = this.bnT.readInt();
        this.bod = this.bnT.readInt();
        this.boe = this.bnT.readInt();
        this.bof = this.bnT.readInt();
        this.bog = this.bnT.readInt();
        this.boh = this.bnT.readInt();
        this.boi = this.bnT.readInt();
        this.boj = this.bnT.readInt();
        this.bok = this.bnT.readInt();
        this.bol = this.bnT.readInt();
        this.bom = this.bnT.readInt();
        this.bon = this.bnT.readInt();
        this.boo = this.bnT.hY(20);
        this.bnT.hW(this.bnW);
    }

    public byte[] GS() {
        return this.boo;
    }

    public int GT() {
        return this.bnV;
    }

    public int GU() {
        return this.bnX;
    }

    public int GV() {
        return this.bnY;
    }

    public int GW() {
        return this.bnZ;
    }

    public int GX() {
        return this.boa;
    }

    public int GY() {
        return this.bob;
    }

    public int GZ() {
        return this.boc;
    }

    public int Ha() {
        return this.bod;
    }

    public int Hb() {
        return this.boe;
    }

    public int Hc() {
        return this.bof;
    }

    public int Hd() {
        return this.bog;
    }

    public int He() {
        return this.boh;
    }

    public int Hf() {
        return this.boi;
    }

    public int Hg() {
        return this.boj;
    }

    public int Hh() {
        return this.bok;
    }

    public int Hi() {
        return this.bol;
    }

    public int Hj() {
        return this.bom;
    }

    public int Hk() {
        return this.bon;
    }

    public com.tencent.a.a.a.a.a Hl() {
        return this.bnT;
    }
}
