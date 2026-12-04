package b;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface v extends Closeable {
    long a(c cVar, long j) throws IOException;

    w aDS();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;
}
