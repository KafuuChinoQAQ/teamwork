package okhttp3;

import com.umeng.commonsdk.proguard.ap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class w extends ab {
    public static final v dLl = v.os("multipart/mixed");
    public static final v dLm = v.os("multipart/alternative");
    public static final v dLn = v.os("multipart/digest");
    public static final v dLo = v.os("multipart/parallel");
    public static final v dLp = v.os("multipart/form-data");
    private static final byte[] dLq = {58, 32};
    private static final byte[] dLr = {ap.k, 10};
    private static final byte[] dLs = {45, 45};
    private long baf = -1;
    private final b.f dLt;
    private final v dLu;
    private final v dLv;
    private final List<b> dLw;

    w(b.f fVar, v vVar, List<b> list) {
        this.dLt = fVar;
        this.dLu = vVar;
        this.dLv = v.os(vVar + "; boundary=" + fVar.aFU());
        this.dLw = okhttp3.internal.e.aZ(list);
    }

    @Override // okhttp3.ab
    public v Jy() {
        return this.dLv;
    }

    @Override // okhttp3.ab
    public long contentLength() throws IOException {
        long j = this.baf;
        if (j != -1) {
            return j;
        }
        long jA = a((b.d) null, true);
        this.baf = jA;
        return jA;
    }

    @Override // okhttp3.ab
    public void a(b.d dVar) throws IOException {
        a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long a(@Nullable b.d dVar, boolean z) throws IOException {
        b.c cVar;
        if (z) {
            dVar = new b.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.dLw.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            b bVar = this.dLw.get(i);
            s sVar = bVar.chg;
            ab abVar = bVar.dLy;
            dVar.E(dLs);
            dVar.e(this.dLt);
            dVar.E(dLr);
            if (sVar != null) {
                int size2 = sVar.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    dVar.oZ(sVar.os(i2)).E(dLq).oZ(sVar.ot(i2)).E(dLr);
                }
            }
            v vVarJy = abVar.Jy();
            if (vVarJy != null) {
                dVar.oZ("Content-Type: ").oZ(vVarJy.toString()).E(dLr);
            }
            long jContentLength = abVar.contentLength();
            if (jContentLength != -1) {
                dVar.oZ("Content-Length: ").co(jContentLength).E(dLr);
            } else if (z) {
                cVar.clear();
                return -1L;
            }
            dVar.E(dLr);
            if (z) {
                j += jContentLength;
            } else {
                abVar.a(dVar);
            }
            dVar.E(dLr);
        }
        dVar.E(dLs);
        dVar.e(this.dLt);
        dVar.E(dLs);
        dVar.E(dLr);
        if (!z) {
            return j;
        }
        long size3 = j + cVar.size();
        cVar.clear();
        return size3;
    }

    static StringBuilder b(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb;
    }

    public static final class b {

        @Nullable
        final s chg;
        final ab dLy;

        public static b b(@Nullable s sVar, ab abVar) {
            if (abVar == null) {
                throw new NullPointerException("body == null");
            }
            if (sVar != null && sVar.get("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (sVar != null && sVar.get("Content-Length") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new b(sVar, abVar);
        }

        public static b by(String str, String str2) {
            return b(str, null, ab.a((v) null, str2));
        }

        public static b b(String str, @Nullable String str2, ab abVar) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            w.b(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                w.b(sb, str2);
            }
            return b(s.n("Content-Disposition", sb.toString()), abVar);
        }

        private b(@Nullable s sVar, ab abVar) {
            this.chg = sVar;
            this.dLy = abVar;
        }
    }

    public static final class a {
        private final b.f dLt;
        private final List<b> dLw;
        private v dLx;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.dLx = w.dLl;
            this.dLw = new ArrayList();
            this.dLt = b.f.pa(str);
        }

        public a a(v vVar) {
            if (vVar == null) {
                throw new NullPointerException("type == null");
            }
            if (!vVar.type().equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + vVar);
            }
            this.dLx = vVar;
            return this;
        }

        public a a(@Nullable s sVar, ab abVar) {
            return a(b.b(sVar, abVar));
        }

        public a bx(String str, String str2) {
            return a(b.by(str, str2));
        }

        public a a(String str, @Nullable String str2, ab abVar) {
            return a(b.b(str, str2, abVar));
        }

        public a a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.dLw.add(bVar);
            return this;
        }

        public w aCV() {
            if (this.dLw.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new w(this.dLt, this.dLx, this.dLw);
        }
    }
}
