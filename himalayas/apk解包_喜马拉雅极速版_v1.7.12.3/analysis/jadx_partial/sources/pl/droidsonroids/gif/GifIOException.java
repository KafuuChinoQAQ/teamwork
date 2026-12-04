package pl.droidsonroids.gif;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class GifIOException extends IOException {
    private static final long serialVersionUID = 13038402904505L;
    public final d dUl;
    private final String dUm;

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.dUm == null) {
            return this.dUl.aGL();
        }
        return this.dUl.aGL() + ": " + this.dUm;
    }

    private GifIOException(int i, String str) {
        this.dUl = d.pk(i);
        this.dUm = str;
    }

    static GifIOException pl(int i) {
        if (i == d.NO_ERROR.errorCode) {
            return null;
        }
        return new GifIOException(i, null);
    }
}
