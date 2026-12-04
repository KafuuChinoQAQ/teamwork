package okhttp3.internal.e;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends IOException {
    public final b dQy;

    public n(b bVar) {
        super("stream was reset: " + bVar);
        this.dQy = bVar;
    }
}
