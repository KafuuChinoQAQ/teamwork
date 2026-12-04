package b;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class l implements v {
    private final e dNU;
    private final Inflater dSu;
    private final m dSv;
    private int section = 0;
    private final CRC32 crc = new CRC32();

    public l(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.dSu = new Inflater(true);
        this.dNU = n.c(vVar);
        this.dSv = new m(this.dNU, this.dSu);
    }

    @Override // b.v
    public long a(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.section == 0) {
            aGm();
            this.section = 1;
        }
        if (this.section == 1) {
            long j2 = cVar.size;
            long jA = this.dSv.a(cVar, j);
            if (jA != -1) {
                b(cVar, j2, jA);
                return jA;
            }
            this.section = 2;
        }
        if (this.section == 2) {
            aGn();
            this.section = 3;
            if (!this.dNU.aFH()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    private void aGm() throws IOException {
        this.dNU.cd(10L);
        byte bCe = this.dNU.aFF().ce(3L);
        boolean z = ((bCe >> 1) & 1) == 1;
        if (z) {
            b(this.dNU.aFF(), 0L, 10L);
        }
        y("ID1ID2", 8075, this.dNU.readShort());
        this.dNU.ck(8L);
        if (((bCe >> 2) & 1) == 1) {
            this.dNU.cd(2L);
            if (z) {
                b(this.dNU.aFF(), 0L, 2L);
            }
            long jAFK = this.dNU.aFF().aFK();
            this.dNU.cd(jAFK);
            if (z) {
                b(this.dNU.aFF(), 0L, jAFK);
            }
            this.dNU.ck(jAFK);
        }
        if (((bCe >> 3) & 1) == 1) {
            long jL = this.dNU.l((byte) 0);
            if (jL == -1) {
                throw new EOFException();
            }
            if (z) {
                b(this.dNU.aFF(), 0L, jL + 1);
            }
            this.dNU.ck(jL + 1);
        }
        if (((bCe >> 4) & 1) == 1) {
            long jL2 = this.dNU.l((byte) 0);
            if (jL2 == -1) {
                throw new EOFException();
            }
            if (z) {
                b(this.dNU.aFF(), 0L, jL2 + 1);
            }
            this.dNU.ck(jL2 + 1);
        }
        if (z) {
            y("FHCRC", this.dNU.aFK(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }

    private void aGn() throws IOException {
        y("CRC", this.dNU.aFL(), (int) this.crc.getValue());
        y("ISIZE", this.dNU.aFL(), (int) this.dSu.getBytesWritten());
    }

    @Override // b.v
    public w aDS() {
        return this.dNU.aDS();
    }

    @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dSv.close();
    }

    private void b(c cVar, long j, long j2) {
        r rVar = cVar.dSl;
        while (j >= rVar.limit - rVar.pos) {
            j -= (long) (rVar.limit - rVar.pos);
            rVar = rVar.dSK;
        }
        while (j2 > 0) {
            int i = (int) (((long) rVar.pos) + j);
            int iMin = (int) Math.min(rVar.limit - i, j2);
            this.crc.update(rVar.data, i, iMin);
            j2 -= (long) iMin;
            rVar = rVar.dSK;
            j = 0;
        }
    }

    private void y(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
