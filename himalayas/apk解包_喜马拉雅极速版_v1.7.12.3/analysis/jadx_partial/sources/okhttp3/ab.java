package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class ab {
    @Nullable
    public abstract v Jy();

    public abstract void a(b.d dVar) throws IOException;

    public long contentLength() throws IOException {
        return -1L;
    }

    public static ab a(@Nullable v vVar, String str) {
        Charset charset = okhttp3.internal.e.UTF_8;
        if (vVar != null && (charset = vVar.charset()) == null) {
            charset = okhttp3.internal.e.UTF_8;
            vVar = v.ot(vVar + "; charset=utf-8");
        }
        return a(vVar, str.getBytes(charset));
    }

    public static ab a(@Nullable v vVar, byte[] bArr) {
        return a(vVar, bArr, 0, bArr.length);
    }

    public static ab a(@Nullable final v vVar, final byte[] bArr, final int i, final int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        okhttp3.internal.e.b(bArr.length, i, i2);
        return new ab() { // from class: okhttp3.ab.1
            @Override // okhttp3.ab
            @Nullable
            public v Jy() {
                return vVar;
            }

            @Override // okhttp3.ab
            public long contentLength() {
                return i2;
            }

            @Override // okhttp3.ab
            public void a(b.d dVar) throws IOException {
                dVar.h(bArr, i, i2);
            }
        };
    }

    public static ab a(@Nullable final v vVar, final File file) {
        if (file == null) {
            throw new NullPointerException("file == null");
        }
        return new ab() { // from class: okhttp3.ab.2
            @Override // okhttp3.ab
            @Nullable
            public v Jy() {
                return vVar;
            }

            @Override // okhttp3.ab
            public long contentLength() {
                return file.length();
            }

            @Override // okhttp3.ab
            public void a(b.d dVar) throws IOException {
                b.v vVarU = null;
                try {
                    vVarU = b.n.U(file);
                    dVar.b(vVarU);
                } finally {
                    okhttp3.internal.e.b(vVarU);
                }
            }
        };
    }
}
