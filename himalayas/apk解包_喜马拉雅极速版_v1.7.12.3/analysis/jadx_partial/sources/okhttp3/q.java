package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class q extends ab {
    private static final v dKN = v.os("application/x-www-form-urlencoded");
    private final List<String> dKO;
    private final List<String> dKP;

    q(List<String> list, List<String> list2) {
        this.dKO = okhttp3.internal.e.aZ(list);
        this.dKP = okhttp3.internal.e.aZ(list2);
    }

    @Override // okhttp3.ab
    public v Jy() {
        return dKN;
    }

    @Override // okhttp3.ab
    public long contentLength() {
        return a((b.d) null, true);
    }

    @Override // okhttp3.ab
    public void a(b.d dVar) throws IOException {
        a(dVar, false);
    }

    private long a(@Nullable b.d dVar, boolean z) {
        b.c cVarAFF;
        if (z) {
            cVarAFF = new b.c();
        } else {
            cVarAFF = dVar.aFF();
        }
        int size = this.dKO.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVarAFF.oY(38);
            }
            cVarAFF.oZ(this.dKO.get(i));
            cVarAFF.oY(61);
            cVarAFF.oZ(this.dKP.get(i));
        }
        if (!z) {
            return 0L;
        }
        long size2 = cVarAFF.size();
        cVarAFF.clear();
        return size2;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        private final List<String> dKQ;
        private final List<String> dKR;
        private final Charset dKS;

        public a() {
            this(null);
        }

        public a(Charset charset) {
            this.dKQ = new ArrayList();
            this.dKR = new ArrayList();
            this.dKS = charset;
        }

        public a bs(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.dKQ.add(t.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.dKS));
            this.dKR.add(t.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.dKS));
            return this;
        }

        public q aCq() {
            return new q(this.dKQ, this.dKR);
        }
    }
}
