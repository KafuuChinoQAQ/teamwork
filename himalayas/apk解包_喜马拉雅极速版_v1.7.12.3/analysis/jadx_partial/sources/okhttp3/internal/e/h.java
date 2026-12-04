package okhttp3.internal.e;

import b.v;
import b.w;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class h implements Closeable {
    static final Logger logger = Logger.getLogger(e.class.getName());
    private final b.e dNU;
    private final boolean dPF;
    private final a dQm;
    final d.a dQn;

    interface b {
        void a(int i, int i2, List<c> list) throws IOException;

        void a(int i, okhttp3.internal.e.b bVar, b.f fVar);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, b.e eVar, int i2) throws IOException;

        void a(boolean z, m mVar);

        void aEU();

        void c(int i, int i2, int i3, boolean z);

        void c(boolean z, int i, int i2);

        void d(int i, okhttp3.internal.e.b bVar);

        void r(int i, long j);
    }

    h(b.e eVar, boolean z) {
        this.dNU = eVar;
        this.dPF = z;
        this.dQm = new a(this.dNU);
        this.dQn = new d.a(Message.MESSAGE_BASE, this.dQm);
    }

    public void a(b bVar) throws IOException {
        if (this.dPF) {
            if (!a(true, bVar)) {
                throw e.l("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        b.f fVarCf = this.dNU.cf(e.dPt.size());
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(okhttp3.internal.e.format("<< CONNECTION %s", fVarCf.aFZ()));
        }
        if (!e.dPt.equals(fVarCf)) {
            throw e.l("Expected a connection header but was %s", fVarCf.aFU());
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.dNU.cd(9L);
            int iC = c(this.dNU);
            if (iC < 0 || iC > 16384) {
                throw e.l("FRAME_SIZE_ERROR: %s", Integer.valueOf(iC));
            }
            byte b2 = (byte) (this.dNU.readByte() & 255);
            if (z && b2 != 4) {
                throw e.l("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
            }
            byte b3 = (byte) (this.dNU.readByte() & 255);
            int i = this.dNU.readInt() & Integer.MAX_VALUE;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, i, iC, b2, b3));
            }
            switch (b2) {
                case 0:
                    b(bVar, iC, b3, i);
                    return true;
                case 1:
                    a(bVar, iC, b3, i);
                    return true;
                case 2:
                    c(bVar, iC, b3, i);
                    return true;
                case 3:
                    d(bVar, iC, b3, i);
                    return true;
                case 4:
                    e(bVar, iC, b3, i);
                    return true;
                case 5:
                    f(bVar, iC, b3, i);
                    return true;
                case 6:
                    g(bVar, iC, b3, i);
                    return true;
                case 7:
                    h(bVar, iC, b3, i);
                    return true;
                case 8:
                    i(bVar, iC, b3, i);
                    return true;
                default:
                    this.dNU.ck(iC);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.l("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.dNU.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar, i2);
            i -= 5;
        }
        bVar.a(z, i2, -1, a(a(i, b2, s), s, b2, i2));
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.dQm;
        aVar.left = i;
        aVar.length = i;
        aVar.dQq = s;
        aVar.dQo = b2;
        aVar.dQp = i2;
        this.dQn.aEK();
        return this.dQn.aEL();
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.l("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw e.l("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.dNU.readByte() & 255) : (short) 0;
        bVar.a(z, i2, this.dNU, a(i, b2, s));
        this.dNU.ck(s);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw e.l("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.l("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar, i2);
    }

    private void a(b bVar, int i) throws IOException {
        int i2 = this.dNU.readInt();
        bVar.c(i, i2 & Integer.MAX_VALUE, (this.dNU.readByte() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw e.l("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw e.l("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i3 = this.dNU.readInt();
        okhttp3.internal.e.b bVarOz = okhttp3.internal.e.b.oz(i3);
        if (bVarOz == null) {
            throw e.l("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
        }
        bVar.d(i2, bVarOz);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw e.l("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw e.l("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.aEU();
            return;
        }
        if (i % 6 != 0) {
            throw e.l("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        m mVar = new m();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int i4 = this.dNU.readShort() & ISelectionInterface.HELD_NOTHING;
            int i5 = this.dNU.readInt();
            switch (i4) {
                case 2:
                    if (i5 != 0 && i5 != 1) {
                        throw e.l("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                    }
                    break;
                    break;
                case 3:
                    i4 = 4;
                    break;
                case 4:
                    i4 = 7;
                    if (i5 < 0) {
                        throw e.l("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                    break;
                    break;
                case 5:
                    if (i5 < 16384 || i5 > 16777215) {
                        throw e.l("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i5));
                    }
                    break;
                    break;
            }
            mVar.cN(i4, i5);
        }
        bVar.a(false, mVar);
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw e.l("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.dNU.readByte() & 255) : (short) 0;
        bVar.a(i2, this.dNU.readInt() & Integer.MAX_VALUE, a(a(i - 4, b2, s), s, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw e.l("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.l("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.c((b2 & 1) != 0, this.dNU.readInt(), this.dNU.readInt());
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw e.l("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw e.l("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i3 = this.dNU.readInt();
        int i4 = this.dNU.readInt();
        int i5 = i - 8;
        okhttp3.internal.e.b bVarOz = okhttp3.internal.e.b.oz(i4);
        if (bVarOz == null) {
            throw e.l("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
        }
        b.f fVarCf = b.f.dSn;
        if (i5 > 0) {
            fVarCf = this.dNU.cf(i5);
        }
        bVar.a(i3, bVarOz, fVarCf);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw e.l("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long j = ((long) this.dNU.readInt()) & 2147483647L;
        if (j == 0) {
            throw e.l("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.r(i2, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dNU.close();
    }

    static final class a implements v {
        private final b.e dNU;
        byte dQo;
        int dQp;
        short dQq;
        int left;
        int length;

        @Override // b.v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        a(b.e eVar) {
            this.dNU = eVar;
        }

        @Override // b.v
        public long a(b.c cVar, long j) throws IOException {
            while (true) {
                int i = this.left;
                if (i == 0) {
                    this.dNU.ck(this.dQq);
                    this.dQq = (short) 0;
                    if ((this.dQo & 4) != 0) {
                        return -1L;
                    }
                    aEV();
                } else {
                    long jA = this.dNU.a(cVar, Math.min(j, i));
                    if (jA == -1) {
                        return -1L;
                    }
                    this.left = (int) (((long) this.left) - jA);
                    return jA;
                }
            }
        }

        @Override // b.v
        public w aDS() {
            return this.dNU.aDS();
        }

        private void aEV() throws IOException {
            int i = this.dQp;
            int iC = h.c(this.dNU);
            this.left = iC;
            this.length = iC;
            byte b2 = (byte) (this.dNU.readByte() & 255);
            this.dQo = (byte) (this.dNU.readByte() & 255);
            if (h.logger.isLoggable(Level.FINE)) {
                h.logger.fine(e.a(true, this.dQp, this.length, b2, this.dQo));
            }
            this.dQp = this.dNU.readInt() & Integer.MAX_VALUE;
            if (b2 != 9) {
                throw e.l("%s != TYPE_CONTINUATION", Byte.valueOf(b2));
            }
            if (this.dQp != i) {
                throw e.l("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    static int c(b.e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw e.l("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
