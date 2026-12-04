package okhttp3.internal.e;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface l {
    public static final l dQP = new l() { // from class: okhttp3.internal.e.l.1
        @Override // okhttp3.internal.e.l
        public boolean c(int i, List<c> list, boolean z) {
            return true;
        }

        @Override // okhttp3.internal.e.l
        public void e(int i, b bVar) {
        }

        @Override // okhttp3.internal.e.l
        public boolean h(int i, List<c> list) {
            return true;
        }

        @Override // okhttp3.internal.e.l
        public boolean b(int i, b.e eVar, int i2, boolean z) throws IOException {
            eVar.ck(i2);
            return true;
        }
    };

    boolean b(int i, b.e eVar, int i2, boolean z) throws IOException;

    boolean c(int i, List<c> list, boolean z);

    void e(int i, b bVar);

    boolean h(int i, List<c> list);
}
