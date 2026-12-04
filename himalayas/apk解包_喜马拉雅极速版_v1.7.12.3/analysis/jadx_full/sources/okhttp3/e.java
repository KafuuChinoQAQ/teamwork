package okhttp3;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface e extends Cloneable {

    public interface a {
        e g(aa aaVar);
    }

    void a(f fVar);

    aa aCa();

    ac aCb() throws IOException;

    void cancel();

    boolean isCanceled();
}
