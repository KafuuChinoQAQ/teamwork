package com.tencent.a.a.a;

import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    protected final com.tencent.a.a.a.b.a blL;
    private int blM;
    private int blN;
    private int type;

    public n(com.tencent.a.a.a.b.a aVar, int i) {
        this.type = -1;
        this.blL = aVar;
        this.type = i;
    }

    public n(l lVar, int i) {
        this(lVar.Gv(), i);
    }

    public int zW() {
        if (this.type == -1) {
            int i = this.blL.readByte() & 255;
            this.type = i & 31;
            this.blN = (i & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) >> 5;
        }
        return this.type;
    }

    public int Gw() {
        hT(28);
        this.type = -1;
        return p.b(this.blL);
    }

    public int Gx() {
        hT(29);
        this.type = -1;
        this.blM = p.b(this.blL);
        return p.b(this.blL);
    }

    public int Gy() {
        return this.blM;
    }

    public int Gz() {
        return p.b(this.blL);
    }

    public byte readByte() {
        hT(0);
        this.type = -1;
        return (byte) m.a(this.blL, this.blN);
    }

    public short readShort() {
        hT(2);
        this.type = -1;
        return (short) m.a(this.blL, this.blN);
    }

    public char readChar() {
        hT(3);
        this.type = -1;
        return (char) m.a(this.blL, this.blN, false);
    }

    public int readInt() {
        hT(4);
        this.type = -1;
        return m.a(this.blL, this.blN);
    }

    public long readLong() {
        hT(6);
        this.type = -1;
        return m.b(this.blL, this.blN);
    }

    public float readFloat() {
        hT(16);
        this.type = -1;
        return Float.intBitsToFloat(m.a(this.blL, this.blN, true));
    }

    public double readDouble() {
        hT(17);
        this.type = -1;
        return Double.longBitsToDouble(m.b(this.blL, this.blN, true));
    }

    public int GA() {
        hT(23);
        this.type = -1;
        return m.a(this.blL, this.blN, false);
    }

    public int GB() {
        hT(24);
        this.type = -1;
        return m.a(this.blL, this.blN, false);
    }

    public int GC() {
        hT(25);
        this.type = -1;
        return m.a(this.blL, this.blN, false);
    }

    public int GD() {
        hT(27);
        this.type = -1;
        return m.a(this.blL, this.blN, false);
    }

    public int GE() {
        hT(26);
        this.type = -1;
        return m.a(this.blL, this.blN, false);
    }

    public void GF() {
        hT(30);
        this.type = -1;
    }

    public boolean readBoolean() {
        hT(31);
        this.type = -1;
        return this.blN != 0;
    }

    public void skipValue() {
        int iZW = zW();
        if (iZW == 0) {
            readByte();
            return;
        }
        if (iZW != 6) {
            switch (iZW) {
                case 2:
                    readShort();
                    return;
                case 3:
                    readChar();
                    return;
                case 4:
                    readInt();
                    return;
                default:
                    switch (iZW) {
                        case 16:
                            readFloat();
                            return;
                        case 17:
                            readDouble();
                            return;
                        default:
                            int i = 0;
                            switch (iZW) {
                                case 23:
                                    GA();
                                    return;
                                case 24:
                                    GB();
                                    return;
                                case 25:
                                    GC();
                                    return;
                                case 26:
                                    GE();
                                    return;
                                case 27:
                                    GD();
                                    return;
                                case 28:
                                    int iGw = Gw();
                                    while (i < iGw) {
                                        skipValue();
                                        i++;
                                    }
                                    return;
                                case 29:
                                    int iGx = Gx();
                                    while (i < iGx) {
                                        Gz();
                                        skipValue();
                                        i++;
                                    }
                                    return;
                                case 30:
                                    GF();
                                    return;
                                case 31:
                                    readBoolean();
                                    return;
                                default:
                                    throw new j("Unexpected type: " + Integer.toHexString(this.type));
                            }
                    }
            }
        }
        readLong();
    }

    private void hT(int i) {
        if (zW() != i) {
            throw new IllegalStateException(String.format("Expected %x but was %x", Integer.valueOf(i), Integer.valueOf(zW())));
        }
    }
}
