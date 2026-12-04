package okhttp3.internal.a;

import b.n;
import b.u;
import b.v;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable, Flushable {
    static final /* synthetic */ boolean XH = !d.class.desiredAssertionStatus();
    static final Pattern dNk = Pattern.compile("[a-z0-9_-]{1,120}");
    boolean closed;
    private final Executor dKc;
    final okhttp3.internal.g.a dNl;
    final File dNm;
    private final File dNn;
    private final File dNo;
    private final File dNp;
    private final int dNq;
    private long dNr;
    final int dNs;
    b.d dNt;
    int dNv;
    boolean dNw;
    boolean dNx;
    boolean dNy;
    boolean dNz;
    private long size = 0;
    final LinkedHashMap<String, b> dNu = new LinkedHashMap<>(0, 0.75f, true);
    private long dNA = 0;
    private final Runnable dKf = new Runnable() { // from class: okhttp3.internal.a.d.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                if ((!d.this.dNx) || d.this.closed) {
                    return;
                }
                try {
                    d.this.trimToSize();
                } catch (IOException unused) {
                    d.this.dNy = true;
                }
                try {
                    if (d.this.aEc()) {
                        d.this.aEb();
                        d.this.dNv = 0;
                    }
                } catch (IOException unused2) {
                    d.this.dNz = true;
                    d.this.dNt = n.b(n.aGq());
                }
            }
        }
    };

    d(okhttp3.internal.g.a aVar, File file, int i, int i2, long j, Executor executor) {
        this.dNl = aVar;
        this.dNm = file;
        this.dNq = i;
        this.dNn = new File(file, "journal");
        this.dNo = new File(file, "journal.tmp");
        this.dNp = new File(file, "journal.bkp");
        this.dNs = i2;
        this.dNr = j;
        this.dKc = executor;
    }

    public synchronized void initialize() throws IOException {
        if (!XH && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.dNx) {
            return;
        }
        if (this.dNl.Y(this.dNp)) {
            if (this.dNl.Y(this.dNn)) {
                this.dNl.X(this.dNp);
            } else {
                this.dNl.h(this.dNp, this.dNn);
            }
        }
        if (this.dNl.Y(this.dNn)) {
            try {
                aDY();
                aEa();
                this.dNx = true;
                return;
            } catch (IOException e) {
                okhttp3.internal.h.f.aFx().b(5, "DiskLruCache " + this.dNm + " is corrupt: " + e.getMessage() + ", removing", e);
                try {
                    delete();
                    this.closed = false;
                    aEb();
                    this.dNx = true;
                } catch (Throwable th) {
                    this.closed = false;
                    throw th;
                }
            }
        }
        aEb();
        this.dNx = true;
    }

    public static d a(okhttp3.internal.g.a aVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        return new d(aVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.internal.e.o("OkHttp DiskLruCache", true)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void aDY() throws IOException {
        b.e eVarC = n.c(this.dNl.U(this.dNn));
        try {
            String strAFP = eVarC.aFP();
            String strAFP2 = eVarC.aFP();
            String strAFP3 = eVarC.aFP();
            String strAFP4 = eVarC.aFP();
            String strAFP5 = eVarC.aFP();
            if (!"libcore.io.DiskLruCache".equals(strAFP) || !"1".equals(strAFP2) || !Integer.toString(this.dNq).equals(strAFP3) || !Integer.toString(this.dNs).equals(strAFP4) || !"".equals(strAFP5)) {
                throw new IOException("unexpected journal header: [" + strAFP + ", " + strAFP2 + ", " + strAFP4 + ", " + strAFP5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    oI(eVarC.aFP());
                    i++;
                } catch (EOFException unused) {
                    this.dNv = i - this.dNu.size();
                    if (!eVarC.aFH()) {
                        aEb();
                    } else {
                        this.dNt = aDZ();
                    }
                    okhttp3.internal.e.b(eVarC);
                    return;
                }
            }
        } catch (Throwable th) {
            okhttp3.internal.e.b(eVarC);
            throw th;
        }
    }

    private b.d aDZ() throws FileNotFoundException {
        return n.b(new e(this.dNl.W(this.dNn)) { // from class: okhttp3.internal.a.d.2
            static final /* synthetic */ boolean XH = !d.class.desiredAssertionStatus();

            @Override // okhttp3.internal.a.e
            protected void d(IOException iOException) {
                if (!XH && !Thread.holdsLock(d.this)) {
                    throw new AssertionError();
                }
                d.this.dNw = true;
            }
        });
    }

    private void oI(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.dNu.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        b bVar = this.dNu.get(strSubstring);
        if (bVar == null) {
            bVar = new b(strSubstring);
            this.dNu.put(strSubstring, bVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            bVar.dNI = true;
            bVar.dNJ = null;
            bVar.o(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            bVar.dNJ = new a(bVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void aEa() throws IOException {
        this.dNl.X(this.dNo);
        Iterator<b> it = this.dNu.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i = 0;
            if (next.dNJ == null) {
                while (i < this.dNs) {
                    this.size += next.dNF[i];
                    i++;
                }
            } else {
                next.dNJ = null;
                while (i < this.dNs) {
                    this.dNl.X(next.dNG[i]);
                    this.dNl.X(next.dNH[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    synchronized void aEb() throws IOException {
        if (this.dNt != null) {
            this.dNt.close();
        }
        b.d dVarB = n.b(this.dNl.V(this.dNo));
        try {
            dVarB.oZ("libcore.io.DiskLruCache").oY(10);
            dVarB.oZ("1").oY(10);
            dVarB.co(this.dNq).oY(10);
            dVarB.co(this.dNs).oY(10);
            dVarB.oY(10);
            for (b bVar : this.dNu.values()) {
                if (bVar.dNJ != null) {
                    dVarB.oZ("DIRTY").oY(32);
                    dVarB.oZ(bVar.key);
                    dVarB.oY(10);
                } else {
                    dVarB.oZ("CLEAN").oY(32);
                    dVarB.oZ(bVar.key);
                    bVar.c(dVarB);
                    dVarB.oY(10);
                }
            }
            dVarB.close();
            if (this.dNl.Y(this.dNn)) {
                this.dNl.h(this.dNn, this.dNp);
            }
            this.dNl.h(this.dNo, this.dNn);
            this.dNl.X(this.dNp);
            this.dNt = aDZ();
            this.dNw = false;
            this.dNz = false;
        } catch (Throwable th) {
            dVarB.close();
            throw th;
        }
    }

    public synchronized c oJ(String str) throws IOException {
        initialize();
        aEd();
        oM(str);
        b bVar = this.dNu.get(str);
        if (bVar != null && bVar.dNI) {
            c cVarAEe = bVar.aEe();
            if (cVarAEe == null) {
                return null;
            }
            this.dNv++;
            this.dNt.oZ("READ").oY(32).oZ(str).oY(10);
            if (aEc()) {
                this.dKc.execute(this.dKf);
            }
            return cVarAEe;
        }
        return null;
    }

    @Nullable
    public a oK(String str) throws IOException {
        return p(str, -1L);
    }

    synchronized a p(String str, long j) throws IOException {
        initialize();
        aEd();
        oM(str);
        b bVar = this.dNu.get(str);
        if (j != -1 && (bVar == null || bVar.dNK != j)) {
            return null;
        }
        if (bVar != null && bVar.dNJ != null) {
            return null;
        }
        if (!this.dNy && !this.dNz) {
            this.dNt.oZ("DIRTY").oY(32).oZ(str).oY(10);
            this.dNt.flush();
            if (this.dNw) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(str);
                this.dNu.put(str, bVar);
            }
            a aVar = new a(bVar);
            bVar.dNJ = aVar;
            return aVar;
        }
        this.dKc.execute(this.dKf);
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    synchronized void a(a aVar, boolean z) throws IOException {
        b bVar = aVar.dNC;
        if (bVar.dNJ != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.dNI) {
            for (int i = 0; i < this.dNs; i++) {
                if (!aVar.dND[i]) {
                    aVar.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!this.dNl.Y(bVar.dNH[i])) {
                    aVar.abort();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.dNs; i2++) {
            File file = bVar.dNH[i2];
            if (z) {
                if (this.dNl.Y(file)) {
                    File file2 = bVar.dNG[i2];
                    this.dNl.h(file, file2);
                    long j = bVar.dNF[i2];
                    long jZ = this.dNl.Z(file2);
                    bVar.dNF[i2] = jZ;
                    this.size = (this.size - j) + jZ;
                }
            } else {
                this.dNl.X(file);
            }
        }
        this.dNv++;
        bVar.dNJ = null;
        if (bVar.dNI | z) {
            bVar.dNI = true;
            this.dNt.oZ("CLEAN").oY(32);
            this.dNt.oZ(bVar.key);
            bVar.c(this.dNt);
            this.dNt.oY(10);
            if (z) {
                long j2 = this.dNA;
                this.dNA = 1 + j2;
                bVar.dNK = j2;
            }
        } else {
            this.dNu.remove(bVar.key);
            this.dNt.oZ("REMOVE").oY(32);
            this.dNt.oZ(bVar.key);
            this.dNt.oY(10);
        }
        this.dNt.flush();
        if (this.size > this.dNr || aEc()) {
            this.dKc.execute(this.dKf);
        }
    }

    boolean aEc() {
        int i = this.dNv;
        return i >= 2000 && i >= this.dNu.size();
    }

    public synchronized boolean oL(String str) throws IOException {
        initialize();
        aEd();
        oM(str);
        b bVar = this.dNu.get(str);
        if (bVar == null) {
            return false;
        }
        boolean zA = a(bVar);
        if (zA && this.size <= this.dNr) {
            this.dNy = false;
        }
        return zA;
    }

    boolean a(b bVar) throws IOException {
        if (bVar.dNJ != null) {
            bVar.dNJ.detach();
        }
        for (int i = 0; i < this.dNs; i++) {
            this.dNl.X(bVar.dNG[i]);
            this.size -= bVar.dNF[i];
            bVar.dNF[i] = 0;
        }
        this.dNv++;
        this.dNt.oZ("REMOVE").oY(32).oZ(bVar.key).oY(10);
        this.dNu.remove(bVar.key);
        if (aEc()) {
            this.dKc.execute(this.dKf);
        }
        return true;
    }

    public synchronized boolean isClosed() {
        return this.closed;
    }

    private synchronized void aEd() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.dNx) {
            aEd();
            trimToSize();
            this.dNt.flush();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.dNx && !this.closed) {
            for (b bVar : (b[]) this.dNu.values().toArray(new b[this.dNu.size()])) {
                if (bVar.dNJ != null) {
                    bVar.dNJ.abort();
                }
            }
            trimToSize();
            this.dNt.close();
            this.dNt = null;
            this.closed = true;
            return;
        }
        this.closed = true;
    }

    void trimToSize() throws IOException {
        while (this.size > this.dNr) {
            a(this.dNu.values().iterator().next());
        }
        this.dNy = false;
    }

    public void delete() throws IOException {
        close();
        this.dNl.aa(this.dNm);
    }

    private void oM(String str) {
        if (dNk.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public final class c implements Closeable {
        private final long[] dNF;
        private final long dNK;
        private final v[] dNL;
        private final String key;

        c(String str, long j, v[] vVarArr, long[] jArr) {
            this.key = str;
            this.dNK = j;
            this.dNL = vVarArr;
            this.dNF = jArr;
        }

        @Nullable
        public a aEf() throws IOException {
            return d.this.p(this.key, this.dNK);
        }

        public v ox(int i) {
            return this.dNL[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (v vVar : this.dNL) {
                okhttp3.internal.e.b(vVar);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class a {
        private boolean dGY;
        final b dNC;
        final boolean[] dND;

        a(b bVar) {
            this.dNC = bVar;
            this.dND = bVar.dNI ? null : new boolean[d.this.dNs];
        }

        void detach() {
            if (this.dNC.dNJ == this) {
                for (int i = 0; i < d.this.dNs; i++) {
                    try {
                        d.this.dNl.X(this.dNC.dNH[i]);
                    } catch (IOException unused) {
                    }
                }
                this.dNC.dNJ = null;
            }
        }

        public u ow(int i) {
            synchronized (d.this) {
                if (this.dGY) {
                    throw new IllegalStateException();
                }
                if (this.dNC.dNJ != this) {
                    return n.aGq();
                }
                if (!this.dNC.dNI) {
                    this.dND[i] = true;
                }
                try {
                    return new e(d.this.dNl.V(this.dNC.dNH[i])) { // from class: okhttp3.internal.a.d.a.1
                        @Override // okhttp3.internal.a.e
                        protected void d(IOException iOException) {
                            synchronized (d.this) {
                                a.this.detach();
                            }
                        }
                    };
                } catch (FileNotFoundException unused) {
                    return n.aGq();
                }
            }
        }

        public void commit() throws IOException {
            synchronized (d.this) {
                if (this.dGY) {
                    throw new IllegalStateException();
                }
                if (this.dNC.dNJ == this) {
                    d.this.a(this, true);
                }
                this.dGY = true;
            }
        }

        public void abort() throws IOException {
            synchronized (d.this) {
                if (this.dGY) {
                    throw new IllegalStateException();
                }
                if (this.dNC.dNJ == this) {
                    d.this.a(this, false);
                }
                this.dGY = true;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class b {
        final long[] dNF;
        final File[] dNG;
        final File[] dNH;
        boolean dNI;
        a dNJ;
        long dNK;
        final String key;

        b(String str) {
            this.key = str;
            this.dNF = new long[d.this.dNs];
            this.dNG = new File[d.this.dNs];
            this.dNH = new File[d.this.dNs];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < d.this.dNs; i++) {
                sb.append(i);
                this.dNG[i] = new File(d.this.dNm, sb.toString());
                sb.append(".tmp");
                this.dNH[i] = new File(d.this.dNm, sb.toString());
                sb.setLength(length);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        void o(String[] strArr) throws IOException {
            if (strArr.length != d.this.dNs) {
                throw p(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.dNF[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw p(strArr);
                }
            }
        }

        void c(b.d dVar) throws IOException {
            for (long j : this.dNF) {
                dVar.oY(32).co(j);
            }
        }

        private IOException p(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        c aEe() {
            if (!Thread.holdsLock(d.this)) {
                throw new AssertionError();
            }
            v[] vVarArr = new v[d.this.dNs];
            long[] jArr = (long[]) this.dNF.clone();
            for (int i = 0; i < d.this.dNs; i++) {
                try {
                    vVarArr[i] = d.this.dNl.U(this.dNG[i]);
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < d.this.dNs && vVarArr[i2] != null; i2++) {
                        okhttp3.internal.e.b(vVarArr[i2]);
                    }
                    try {
                        d.this.a(this);
                        return null;
                    } catch (IOException unused2) {
                        return null;
                    }
                }
            }
            return d.this.new c(this.key, this.dNK, vVarArr, jArr);
        }
    }
}
