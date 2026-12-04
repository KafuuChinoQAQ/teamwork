package b;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class s {

    @Nullable
    static r dSK;
    static long dSM;

    private s() {
    }

    static r aGw() {
        synchronized (s.class) {
            if (dSK != null) {
                r rVar = dSK;
                dSK = rVar.dSK;
                rVar.dSK = null;
                dSM -= 8192;
                return rVar;
            }
            return new r();
        }
    }

    static void b(r rVar) {
        if (rVar.dSK != null || rVar.dSL != null) {
            throw new IllegalArgumentException();
        }
        if (rVar.dSI) {
            return;
        }
        synchronized (s.class) {
            if (dSM + 8192 > 65536) {
                return;
            }
            dSM += 8192;
            rVar.dSK = dSK;
            rVar.limit = 0;
            rVar.pos = 0;
            dSK = rVar;
        }
    }
}
