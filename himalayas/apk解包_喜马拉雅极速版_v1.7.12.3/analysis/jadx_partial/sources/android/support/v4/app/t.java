package android.support.v4.app;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    public interface a<D> {
        void a(android.support.v4.content.b<D> bVar);

        void a(android.support.v4.content.b<D> bVar, D d);
    }

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
