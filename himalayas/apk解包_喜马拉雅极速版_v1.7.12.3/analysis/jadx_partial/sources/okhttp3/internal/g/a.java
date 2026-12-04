package okhttp3.internal.g;

import b.n;
import b.u;
import b.v;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface a {
    public static final a dRo = new a() { // from class: okhttp3.internal.g.a.1
        @Override // okhttp3.internal.g.a
        public v U(File file) throws FileNotFoundException {
            return n.U(file);
        }

        @Override // okhttp3.internal.g.a
        public u V(File file) throws FileNotFoundException {
            try {
                return n.V(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return n.V(file);
            }
        }

        @Override // okhttp3.internal.g.a
        public u W(File file) throws FileNotFoundException {
            try {
                return n.W(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return n.W(file);
            }
        }

        @Override // okhttp3.internal.g.a
        public void X(File file) throws IOException {
            if (file.delete() || !file.exists()) {
                return;
            }
            throw new IOException("failed to delete " + file);
        }

        @Override // okhttp3.internal.g.a
        public boolean Y(File file) {
            return file.exists();
        }

        @Override // okhttp3.internal.g.a
        public long Z(File file) {
            return file.length();
        }

        @Override // okhttp3.internal.g.a
        public void h(File file, File file2) throws IOException {
            X(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // okhttp3.internal.g.a
        public void aa(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("not a readable directory: " + file);
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    aa(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete " + file2);
                }
            }
        }
    };

    v U(File file) throws FileNotFoundException;

    u V(File file) throws FileNotFoundException;

    u W(File file) throws FileNotFoundException;

    void X(File file) throws IOException;

    boolean Y(File file);

    long Z(File file);

    void aa(File file) throws IOException;

    void h(File file, File file2) throws IOException;
}
