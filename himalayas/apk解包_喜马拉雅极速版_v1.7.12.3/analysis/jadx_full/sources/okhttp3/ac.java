package okhttp3;

import java.io.Closeable;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ac implements Closeable {
    final s chg;
    final int code;
    final y dHl;

    @Nullable
    final r dHn;

    @Nullable
    private volatile d dMe;
    final aa dMk;

    @Nullable
    final ad dMl;

    @Nullable
    final ac dMm;

    @Nullable
    final ac dMn;

    @Nullable
    final ac dMo;
    final long dMp;
    final long dMq;
    final String message;

    ac(a aVar) {
        this.dMk = aVar.dMk;
        this.dHl = aVar.dHl;
        this.code = aVar.code;
        this.message = aVar.message;
        this.dHn = aVar.dHn;
        this.chg = aVar.dMf.aCy();
        this.dMl = aVar.dMl;
        this.dMm = aVar.dMm;
        this.dMn = aVar.dMn;
        this.dMo = aVar.dMo;
        this.dMp = aVar.dMp;
        this.dMq = aVar.dMq;
    }

    public aa aCa() {
        return this.dMk;
    }

    public y aDC() {
        return this.dHl;
    }

    public int aDD() {
        return this.code;
    }

    public boolean isSuccessful() {
        int i = this.code;
        return i >= 200 && i < 300;
    }

    public String message() {
        return this.message;
    }

    @Nullable
    public r aCf() {
        return this.dHn;
    }

    public List<String> ow(String str) {
        return this.chg.oc(str);
    }

    @Nullable
    public String ov(String str) {
        return bB(str, null);
    }

    @Nullable
    public String bB(String str, @Nullable String str2) {
        String str3 = this.chg.get(str);
        return str3 != null ? str3 : str2;
    }

    public s aDu() {
        return this.chg;
    }

    @Nullable
    public ad aDE() {
        return this.dMl;
    }

    public a aDF() {
        return new a(this);
    }

    @Nullable
    public ac aDG() {
        return this.dMm;
    }

    @Nullable
    public ac aDH() {
        return this.dMn;
    }

    @Nullable
    public ac aDI() {
        return this.dMo;
    }

    public d aDy() {
        d dVar = this.dMe;
        if (dVar != null) {
            return dVar;
        }
        d dVarA = d.a(this.chg);
        this.dMe = dVarA;
        return dVarA;
    }

    public long aDJ() {
        return this.dMp;
    }

    public long aDK() {
        return this.dMq;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ad adVar = this.dMl;
        if (adVar == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        adVar.close();
    }

    public String toString() {
        return "Response{protocol=" + this.dHl + ", code=" + this.code + ", message=" + this.message + ", url=" + this.dMk.aBA() + '}';
    }

    public static class a {
        int code;

        @Nullable
        y dHl;

        @Nullable
        r dHn;
        s.a dMf;

        @Nullable
        aa dMk;

        @Nullable
        ad dMl;

        @Nullable
        ac dMm;

        @Nullable
        ac dMn;

        @Nullable
        ac dMo;
        long dMp;
        long dMq;
        String message;

        public a() {
            this.code = -1;
            this.dMf = new s.a();
        }

        a(ac acVar) {
            this.code = -1;
            this.dMk = acVar.dMk;
            this.dHl = acVar.dHl;
            this.code = acVar.code;
            this.message = acVar.message;
            this.dHn = acVar.dHn;
            this.dMf = acVar.chg.aCw();
            this.dMl = acVar.dMl;
            this.dMm = acVar.dMm;
            this.dMn = acVar.dMn;
            this.dMo = acVar.dMo;
            this.dMp = acVar.dMp;
            this.dMq = acVar.dMq;
        }

        public a i(aa aaVar) {
            this.dMk = aaVar;
            return this;
        }

        public a a(y yVar) {
            this.dHl = yVar;
            return this;
        }

        public a ov(int i) {
            this.code = i;
            return this;
        }

        public a oz(String str) {
            this.message = str;
            return this;
        }

        public a a(@Nullable r rVar) {
            this.dHn = rVar;
            return this;
        }

        public a bC(String str, String str2) {
            this.dMf.bw(str, str2);
            return this;
        }

        public a bD(String str, String str2) {
            this.dMf.bu(str, str2);
            return this;
        }

        public a oA(String str) {
            this.dMf.of(str);
            return this;
        }

        public a c(s sVar) {
            this.dMf = sVar.aCw();
            return this;
        }

        public a a(@Nullable ad adVar) {
            this.dMl = adVar;
            return this;
        }

        public a d(@Nullable ac acVar) {
            if (acVar != null) {
                a("networkResponse", acVar);
            }
            this.dMm = acVar;
            return this;
        }

        public a e(@Nullable ac acVar) {
            if (acVar != null) {
                a("cacheResponse", acVar);
            }
            this.dMn = acVar;
            return this;
        }

        private void a(String str, ac acVar) {
            if (acVar.dMl != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (acVar.dMm != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (acVar.dMn != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (acVar.dMo == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        public a f(@Nullable ac acVar) {
            if (acVar != null) {
                g(acVar);
            }
            this.dMo = acVar;
            return this;
        }

        private void g(ac acVar) {
            if (acVar.dMl != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a bW(long j) {
            this.dMp = j;
            return this;
        }

        public a bX(long j) {
            this.dMq = j;
            return this;
        }

        public ac aDL() {
            if (this.dMk == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.dHl == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.code < 0) {
                throw new IllegalStateException("code < 0: " + this.code);
            }
            if (this.message == null) {
                throw new IllegalStateException("message == null");
            }
            return new ac(this);
        }
    }
}
