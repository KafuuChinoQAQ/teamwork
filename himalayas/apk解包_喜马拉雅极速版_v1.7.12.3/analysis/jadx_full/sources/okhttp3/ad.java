package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ad implements Closeable {
    @Nullable
    public abstract v Jy();

    public abstract b.e Jz();

    public abstract long contentLength();

    public final InputStream byteStream() {
        return Jz().aFI();
    }

    public final byte[] aDM() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        b.e eVarJz = Jz();
        try {
            byte[] bArrAFQ = eVarJz.aFQ();
            okhttp3.internal.e.b(eVarJz);
            if (jContentLength == -1 || jContentLength == bArrAFQ.length) {
                return bArrAFQ;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + bArrAFQ.length + ") disagree");
        } catch (Throwable th) {
            okhttp3.internal.e.b(eVarJz);
            throw th;
        }
    }

    public final String string() throws IOException {
        b.e eVarJz = Jz();
        try {
            return eVarJz.b(okhttp3.internal.e.a(eVarJz, charset()));
        } finally {
            okhttp3.internal.e.b(eVarJz);
        }
    }

    private Charset charset() {
        v vVarJy = Jy();
        return vVarJy != null ? vVarJy.a(okhttp3.internal.e.UTF_8) : okhttp3.internal.e.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        okhttp3.internal.e.b(Jz());
    }

    public static ad b(@Nullable v vVar, byte[] bArr) {
        return a(vVar, bArr.length, new b.c().E(bArr));
    }

    public static ad a(@Nullable final v vVar, final long j, final b.e eVar) {
        if (eVar == null) {
            throw new NullPointerException("source == null");
        }
        return new ad() { // from class: okhttp3.ad.1
            @Override // okhttp3.ad
            @Nullable
            public v Jy() {
                return vVar;
            }

            @Override // okhttp3.ad
            public long contentLength() {
                return j;
            }

            @Override // okhttp3.ad
            public b.e Jz() {
                return eVar;
            }
        };
    }
}
