package com.tencent.a.a.b.a;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    private final short[] bmO;

    public h(short[] sArr) {
        if (sArr == null) {
            throw new NullPointerException("array == null");
        }
        this.bmO = sArr;
    }

    public boolean hasMore() {
        return GN() < this.bmO.length;
    }

    public int read() throws EOFException {
        try {
            short s = this.bmO[GN()];
            ij(1);
            return s & ISelectionInterface.HELD_NOTHING;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new EOFException();
        }
    }

    public int readInt() throws EOFException {
        return read() | (read() << 16);
    }

    public long readLong() throws EOFException {
        return ((long) read()) | (((long) read()) << 16) | (((long) read()) << 32) | (((long) read()) << 48);
    }
}
