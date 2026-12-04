package okhttp3.internal.b;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends RuntimeException {
    private IOException dOc;
    private IOException dOd;

    public e(IOException iOException) {
        super(iOException);
        this.dOc = iOException;
        this.dOd = iOException;
    }

    public IOException aEi() {
        return this.dOc;
    }

    public IOException aEj() {
        return this.dOd;
    }

    public void f(IOException iOException) {
        okhttp3.internal.e.a(this.dOc, iOException);
        this.dOd = iOException;
    }
}
