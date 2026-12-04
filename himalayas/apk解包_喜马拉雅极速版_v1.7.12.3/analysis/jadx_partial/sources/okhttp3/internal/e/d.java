package okhttp3.internal.e;

import b.v;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class d {
    static final c[] dPh = {new c(c.dPd, ""), new c(c.dPa, "GET"), new c(c.dPa, "POST"), new c(c.dPb, "/"), new c(c.dPb, "/index.html"), new c(c.dPc, "http"), new c(c.dPc, "https"), new c(c.dOZ, "200"), new c(c.dOZ, "204"), new c(c.dOZ, "206"), new c(c.dOZ, "304"), new c(c.dOZ, "400"), new c(c.dOZ, "404"), new c(c.dOZ, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
    static final Map<b.f, Integer> dPi = aEH();

    static final class a {
        private final b.e dNU;
        private final List<c> dPj;
        private final int dPk;
        private int dPl;
        c[] dPm;
        int dPn;
        int dPo;
        int dmn;

        a(int i, v vVar) {
            this(i, i, vVar);
        }

        a(int i, int i2, v vVar) {
            this.dPj = new ArrayList();
            this.dPm = new c[8];
            this.dPn = this.dPm.length - 1;
            this.dmn = 0;
            this.dPo = 0;
            this.dPk = i;
            this.dPl = i2;
            this.dNU = b.n.c(vVar);
        }

        private void aEI() {
            int i = this.dPl;
            int i2 = this.dPo;
            if (i < i2) {
                if (i == 0) {
                    aEJ();
                } else {
                    oA(i2 - i);
                }
            }
        }

        private void aEJ() {
            Arrays.fill(this.dPm, (Object) null);
            this.dPn = this.dPm.length - 1;
            this.dmn = 0;
            this.dPo = 0;
        }

        private int oA(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.dPm.length;
                while (true) {
                    length--;
                    if (length < this.dPn || i <= 0) {
                        break;
                    }
                    i -= this.dPm[length].dPg;
                    this.dPo -= this.dPm[length].dPg;
                    this.dmn--;
                    i2++;
                }
                c[] cVarArr = this.dPm;
                int i3 = this.dPn;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.dmn);
                this.dPn += i2;
            }
            return i2;
        }

        void aEK() throws IOException {
            while (!this.dNU.aFH()) {
                int i = this.dNU.readByte() & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((i & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) == 128) {
                    oB(cM(i, 127) - 1);
                } else if (i == 64) {
                    aEN();
                } else if ((i & 64) == 64) {
                    oE(cM(i, 63) - 1);
                } else if ((i & 32) == 32) {
                    this.dPl = cM(i, 31);
                    int i2 = this.dPl;
                    if (i2 < 0 || i2 > this.dPk) {
                        throw new IOException("Invalid dynamic table size update " + this.dPl);
                    }
                    aEI();
                } else if (i == 16 || i == 0) {
                    aEM();
                } else {
                    oD(cM(i, 15) - 1);
                }
            }
        }

        public List<c> aEL() {
            ArrayList arrayList = new ArrayList(this.dPj);
            this.dPj.clear();
            return arrayList;
        }

        private void oB(int i) throws IOException {
            if (oG(i)) {
                this.dPj.add(d.dPh[i]);
                return;
            }
            int iOC = oC(i - d.dPh.length);
            if (iOC >= 0) {
                c[] cVarArr = this.dPm;
                if (iOC < cVarArr.length) {
                    this.dPj.add(cVarArr[iOC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int oC(int i) {
            return this.dPn + 1 + i;
        }

        private void oD(int i) throws IOException {
            this.dPj.add(new c(oF(i), aEP()));
        }

        private void aEM() throws IOException {
            this.dPj.add(new c(d.a(aEP()), aEP()));
        }

        private void oE(int i) throws IOException {
            a(-1, new c(oF(i), aEP()));
        }

        private void aEN() throws IOException {
            a(-1, new c(d.a(aEP()), aEP()));
        }

        private b.f oF(int i) throws IOException {
            if (oG(i)) {
                return d.dPh[i].dPe;
            }
            int iOC = oC(i - d.dPh.length);
            if (iOC >= 0) {
                c[] cVarArr = this.dPm;
                if (iOC < cVarArr.length) {
                    return cVarArr[iOC].dPe;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private boolean oG(int i) {
            return i >= 0 && i <= d.dPh.length - 1;
        }

        private void a(int i, c cVar) {
            this.dPj.add(cVar);
            int i2 = cVar.dPg;
            if (i != -1) {
                i2 -= this.dPm[oC(i)].dPg;
            }
            int i3 = this.dPl;
            if (i2 > i3) {
                aEJ();
                return;
            }
            int iOA = oA((this.dPo + i2) - i3);
            if (i == -1) {
                int i4 = this.dmn + 1;
                c[] cVarArr = this.dPm;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.dPn = this.dPm.length - 1;
                    this.dPm = cVarArr2;
                }
                int i5 = this.dPn;
                this.dPn = i5 - 1;
                this.dPm[i5] = cVar;
                this.dmn++;
            } else {
                this.dPm[i + oC(i) + iOA] = cVar;
            }
            this.dPo += i2;
        }

        private int aEO() throws IOException {
            return this.dNU.readByte() & 255;
        }

        int cM(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iAEO = aEO();
                if ((iAEO & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) == 0) {
                    return i2 + (iAEO << i4);
                }
                i2 += (iAEO & 127) << i4;
                i4 += 7;
            }
        }

        b.f aEP() throws IOException {
            int iAEO = aEO();
            boolean z = (iAEO & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) == 128;
            int iCM = cM(iAEO, 127);
            if (z) {
                return b.f.F(k.aFj().decode(this.dNU.cj(iCM)));
            }
            return this.dNU.cf(iCM);
        }
    }

    private static Map<b.f, Integer> aEH() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(dPh.length);
        int i = 0;
        while (true) {
            c[] cVarArr = dPh;
            if (i < cVarArr.length) {
                if (!linkedHashMap.containsKey(cVarArr[i].dPe)) {
                    linkedHashMap.put(dPh[i].dPe, Integer.valueOf(i));
                }
                i++;
            } else {
                return Collections.unmodifiableMap(linkedHashMap);
            }
        }
    }

    static final class b {
        int dPk;
        int dPl;
        c[] dPm;
        int dPn;
        int dPo;
        private final b.c dPp;
        private final boolean dPq;
        private int dPr;
        private boolean dPs;
        int dmn;

        b(b.c cVar) {
            this(Message.MESSAGE_BASE, true, cVar);
        }

        b(int i, boolean z, b.c cVar) {
            this.dPr = Integer.MAX_VALUE;
            this.dPm = new c[8];
            this.dPn = this.dPm.length - 1;
            this.dmn = 0;
            this.dPo = 0;
            this.dPk = i;
            this.dPl = i;
            this.dPq = z;
            this.dPp = cVar;
        }

        private void aEJ() {
            Arrays.fill(this.dPm, (Object) null);
            this.dPn = this.dPm.length - 1;
            this.dmn = 0;
            this.dPo = 0;
        }

        private int oA(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.dPm.length;
                while (true) {
                    length--;
                    if (length < this.dPn || i <= 0) {
                        break;
                    }
                    i -= this.dPm[length].dPg;
                    this.dPo -= this.dPm[length].dPg;
                    this.dmn--;
                    i2++;
                }
                c[] cVarArr = this.dPm;
                int i3 = this.dPn;
                System.arraycopy(cVarArr, i3 + 1, cVarArr, i3 + 1 + i2, this.dmn);
                c[] cVarArr2 = this.dPm;
                int i4 = this.dPn;
                Arrays.fill(cVarArr2, i4 + 1, i4 + 1 + i2, (Object) null);
                this.dPn += i2;
            }
            return i2;
        }

        private void a(c cVar) {
            int i = cVar.dPg;
            int i2 = this.dPl;
            if (i > i2) {
                aEJ();
                return;
            }
            oA((this.dPo + i) - i2);
            int i3 = this.dmn + 1;
            c[] cVarArr = this.dPm;
            if (i3 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.dPn = this.dPm.length - 1;
                this.dPm = cVarArr2;
            }
            int i4 = this.dPn;
            this.dPn = i4 - 1;
            this.dPm[i4] = cVar;
            this.dmn++;
            this.dPo += i;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006c  */
        void bc(List<c> list) throws IOException {
            int length;
            int length2;
            if (this.dPs) {
                int i = this.dPr;
                if (i < this.dPl) {
                    D(i, 31, 32);
                }
                this.dPs = false;
                this.dPr = Integer.MAX_VALUE;
                D(this.dPl, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = list.get(i2);
                b.f fVarAGa = cVar.dPe.aGa();
                b.f fVar = cVar.dPf;
                Integer num = d.dPi.get(fVarAGa);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else if (okhttp3.internal.e.e(d.dPh[length - 1].dPf, fVar)) {
                        length2 = length;
                    } else if (okhttp3.internal.e.e(d.dPh[length].dPf, fVar)) {
                        length2 = length;
                        length++;
                    } else {
                        length2 = length;
                        length = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int length3 = this.dPm.length;
                    for (int i3 = this.dPn + 1; i3 < length3; i3++) {
                        if (okhttp3.internal.e.e(this.dPm[i3].dPe, fVarAGa)) {
                            if (okhttp3.internal.e.e(this.dPm[i3].dPf, fVar)) {
                                length = d.dPh.length + (i3 - this.dPn);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i3 - this.dPn) + d.dPh.length;
                            }
                        }
                    }
                }
                if (length != -1) {
                    D(length, 127, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                } else if (length2 == -1) {
                    this.dPp.oY(64);
                    b(fVarAGa);
                    b(fVar);
                    a(cVar);
                } else if (fVarAGa.f(c.dOY) && !c.dPd.equals(fVarAGa)) {
                    D(length2, 15, 0);
                    b(fVar);
                } else {
                    D(length2, 63, 64);
                    b(fVar);
                    a(cVar);
                }
            }
        }

        void D(int i, int i2, int i3) {
            if (i < i2) {
                this.dPp.oY(i | i3);
                return;
            }
            this.dPp.oY(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.dPp.oY(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.dPp.oY(i4);
        }

        void b(b.f fVar) throws IOException {
            if (this.dPq && k.aFj().c(fVar) < fVar.size()) {
                b.c cVar = new b.c();
                k.aFj().a(fVar, cVar);
                b.f fVarAEP = cVar.aEP();
                D(fVarAEP.size(), 127, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                this.dPp.e(fVarAEP);
                return;
            }
            D(fVar.size(), 127, 0);
            this.dPp.e(fVar);
        }

        void oH(int i) {
            this.dPk = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.dPl;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.dPr = Math.min(this.dPr, iMin);
            }
            this.dPs = true;
            this.dPl = iMin;
            aEI();
        }

        private void aEI() {
            int i = this.dPl;
            int i2 = this.dPo;
            if (i < i2) {
                if (i == 0) {
                    aEJ();
                } else {
                    oA(i2 - i);
                }
            }
        }
    }

    static b.f a(b.f fVar) throws IOException {
        int size = fVar.size();
        for (int i = 0; i < size; i++) {
            byte b2 = fVar.getByte(i);
            if (b2 >= 65 && b2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.aFU());
            }
        }
        return fVar;
    }
}
