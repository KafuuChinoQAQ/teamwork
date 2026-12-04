package com.tencent.a.a.a;

import com.coloros.mcssdk.mode.Message;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public int bmn;
    public int bmo;
    public int bmp;
    public int bmq;
    public int bmr;
    public int bms;
    public final a blU = new a(0, true);
    public final a blV = new a(1, true);
    public final a blW = new a(2, true);
    public final a blX = new a(3, true);
    public final a blY = new a(4, true);
    public final a blZ = new a(5, true);
    public final a bma = new a(6, true);
    public final a bmb = new a(Message.MESSAGE_BASE, true);
    public final a bmc = new a(4097, true);
    public final a bmd = new a(4098, true);
    public final a bme = new a(4099, true);
    public final a bmf = new a(8192, false);
    public final a bmg = new a(com.umeng.analytics.pro.k.a.n, true);
    public final a bmh = new a(com.umeng.analytics.pro.k.a.o, false);
    public final a bmi = new a(com.umeng.analytics.pro.k.a.p, false);
    public final a bmj = new a(com.umeng.analytics.pro.k.a.q, false);
    public final a bmk = new a(com.umeng.analytics.pro.k.a.r, false);
    public final a bml = new a(com.umeng.analytics.pro.k.a.s, true);
    public final a[] bmm = {this.blU, this.blV, this.blW, this.blX, this.blY, this.blZ, this.bma, this.bmb, this.bmc, this.bmd, this.bme, this.bmf, this.bmg, this.bmh, this.bmi, this.bmj, this.bmk, this.bml};
    public byte[] blI = new byte[20];

    public void c(i iVar) throws IOException {
        a(iVar.a(this.blU));
        b(iVar.hK(this.bmb.bmv));
        GG();
    }

    private void a(i.e eVar) throws UnsupportedEncodingException {
        byte[] bArrHY = eVar.hY(8);
        if (k.j(bArrHY) != 13) {
            throw new j("Unexpected magic: " + Arrays.toString(bArrHY));
        }
        this.bmn = eVar.readInt();
        this.blI = eVar.hY(20);
        this.bmo = eVar.readInt();
        int i = eVar.readInt();
        if (i != 112) {
            throw new j("Unexpected header: 0x" + Integer.toHexString(i));
        }
        int i2 = eVar.readInt();
        if (i2 != 305419896) {
            throw new j("Unexpected endian tag: 0x" + Integer.toHexString(i2));
        }
        this.bmp = eVar.readInt();
        this.bmq = eVar.readInt();
        this.bmb.bmv = eVar.readInt();
        if (this.bmb.bmv == 0) {
            throw new j("Cannot merge dex files that do not contain a map");
        }
        this.blV.size = eVar.readInt();
        this.blV.bmv = eVar.readInt();
        this.blW.size = eVar.readInt();
        this.blW.bmv = eVar.readInt();
        this.blX.size = eVar.readInt();
        this.blX.bmv = eVar.readInt();
        this.blY.size = eVar.readInt();
        this.blY.bmv = eVar.readInt();
        this.blZ.size = eVar.readInt();
        this.blZ.bmv = eVar.readInt();
        this.bma.size = eVar.readInt();
        this.bma.bmv = eVar.readInt();
        this.bmr = eVar.readInt();
        this.bms = eVar.readInt();
    }

    private void b(i.e eVar) throws IOException {
        int i = eVar.readInt();
        a aVar = null;
        int i2 = 0;
        while (i2 < i) {
            short s = eVar.readShort();
            eVar.readShort();
            a aVarE = e(s);
            int i3 = eVar.readInt();
            int i4 = eVar.readInt();
            if ((aVarE.size != 0 && aVarE.size != i3) || (aVarE.bmv != -1 && aVarE.bmv != i4)) {
                throw new j("Unexpected map value for 0x" + Integer.toHexString(s));
            }
            aVarE.size = i3;
            aVarE.bmv = i4;
            if (aVar != null && aVar.bmv > aVarE.bmv) {
                throw new j("Map is unsorted at " + aVar + ", " + aVarE);
            }
            i2++;
            aVar = aVarE;
        }
        this.blU.bmv = 0;
        Arrays.sort(this.bmm);
        int i5 = 1;
        while (true) {
            a[] aVarArr = this.bmm;
            if (i5 >= aVarArr.length) {
                return;
            }
            if (aVarArr[i5].bmv == -1) {
                a[] aVarArr2 = this.bmm;
                aVarArr2[i5].bmv = aVarArr2[i5 - 1].bmv;
            }
            i5++;
        }
    }

    public void GG() {
        int i = this.bmo;
        for (int length = this.bmm.length - 1; length >= 0; length--) {
            a aVar = this.bmm[length];
            if (aVar.bmv != -1) {
                if (aVar.bmv > i) {
                    throw new j("Map is unsorted at " + aVar);
                }
                aVar.bmw = i - aVar.bmv;
                i = aVar.bmv;
            }
        }
        this.bms = this.blU.bmw + this.blV.bmw + this.blW.bmw + this.blX.bmw + this.blY.bmw + this.blZ.bmw + this.bma.bmw;
        this.bmr = this.bmo - this.bms;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private a e(short s) {
        for (a aVar : this.bmm) {
            if (aVar.bmt == s) {
                return aVar;
            }
        }
        throw new IllegalArgumentException("No such map item: " + ((int) s));
    }

    public void c(i.e eVar) throws IOException {
        eVar.write(k.hS(13).getBytes("UTF-8"));
        eVar.writeInt(this.bmn);
        eVar.write(this.blI);
        eVar.writeInt(this.bmo);
        eVar.writeInt(112);
        eVar.writeInt(305419896);
        eVar.writeInt(this.bmp);
        eVar.writeInt(this.bmq);
        eVar.writeInt(this.bmb.bmv);
        eVar.writeInt(this.blV.size);
        eVar.writeInt(this.blV.exists() ? this.blV.bmv : 0);
        eVar.writeInt(this.blW.size);
        eVar.writeInt(this.blW.exists() ? this.blW.bmv : 0);
        eVar.writeInt(this.blX.size);
        eVar.writeInt(this.blX.exists() ? this.blX.bmv : 0);
        eVar.writeInt(this.blY.size);
        eVar.writeInt(this.blY.exists() ? this.blY.bmv : 0);
        eVar.writeInt(this.blZ.size);
        eVar.writeInt(this.blZ.exists() ? this.blZ.bmv : 0);
        eVar.writeInt(this.bma.size);
        eVar.writeInt(this.bma.exists() ? this.bma.bmv : 0);
        eVar.writeInt(this.bmr);
        eVar.writeInt(this.bms);
    }

    public void d(i.e eVar) throws IOException {
        int i = 0;
        for (a aVar : this.bmm) {
            if (aVar.exists()) {
                i++;
            }
        }
        eVar.writeInt(i);
        for (a aVar2 : this.bmm) {
            if (aVar2.exists()) {
                eVar.writeShort(aVar2.bmt);
                eVar.writeShort((short) 0);
                eVar.writeInt(aVar2.size);
                eVar.writeInt(aVar2.bmv);
            }
        }
    }

    public static class a implements Comparable<a> {
        public final short bmt;
        public boolean bmu;
        public int bmv;
        public int bmw;
        public int size;

        public a(int i, boolean z) {
            this.size = 0;
            this.bmv = -1;
            this.bmw = 0;
            this.bmt = (short) i;
            this.bmu = z;
            if (i == 0) {
                this.bmv = 0;
                this.size = 1;
                this.bmw = 112;
            } else if (i == 4096) {
                this.size = 1;
            }
        }

        public boolean exists() {
            return this.size > 0;
        }

        private int hV(int i) {
            switch (i) {
                case 0:
                    return 0;
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                    return 6;
                default:
                    switch (i) {
                        case Message.MESSAGE_BASE /* 4096 */:
                            return 17;
                        case 4097:
                            return 8;
                        case 4098:
                            return 11;
                        case 4099:
                            return 10;
                        default:
                            switch (i) {
                                case 8192:
                                    return 15;
                                case com.umeng.analytics.pro.k.a.n /* 8193 */:
                                    return 14;
                                case com.umeng.analytics.pro.k.a.o /* 8194 */:
                                    return 7;
                                case com.umeng.analytics.pro.k.a.p /* 8195 */:
                                    return 13;
                                case com.umeng.analytics.pro.k.a.q /* 8196 */:
                                    return 9;
                                case com.umeng.analytics.pro.k.a.r /* 8197 */:
                                    return 16;
                                case com.umeng.analytics.pro.k.a.s /* 8198 */:
                                    return 12;
                                default:
                                    throw new IllegalArgumentException("unknown section type: " + i);
                            }
                    }
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int i = this.bmv;
            int i2 = aVar.bmv;
            if (i != i2) {
                return i < i2 ? -1 : 1;
            }
            int iHV = hV(this.bmt);
            int iHV2 = hV(aVar.bmt);
            if (iHV != iHV2) {
                return iHV < iHV2 ? -1 : 1;
            }
            return 0;
        }

        public String toString() {
            return String.format("Section[type=%#x,off=%#x,size=%#x]", Short.valueOf(this.bmt), Integer.valueOf(this.bmv), Integer.valueOf(this.size));
        }

        /* JADX INFO: renamed from: com.tencent.a.a.a.v$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0157a<T> implements Comparable<T> {
            public int bmv;

            public AbstractC0157a(int i) {
                this.bmv = i;
            }

            public int hashCode() {
                return super.hashCode();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public boolean equals(Object obj) {
                return compareTo(obj) == 0;
            }
        }
    }
}
