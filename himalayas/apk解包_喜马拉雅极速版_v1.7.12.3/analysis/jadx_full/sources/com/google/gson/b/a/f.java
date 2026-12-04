package com.google.gson.b.a;

import com.google.gson.q;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.gson.d.c {
    private static final Writer aRX = new Writer() { // from class: com.google.gson.b.a.f.1
        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final q aRY = new q("closed");
    private final List<com.google.gson.k> aRZ;
    private String aSa;
    private com.google.gson.k aSb;

    @Override // com.google.gson.d.c, java.io.Flushable
    public void flush() throws IOException {
    }

    public f() {
        super(aRX);
        this.aRZ = new ArrayList();
        this.aSb = com.google.gson.m.aQC;
    }

    public com.google.gson.k zB() {
        if (!this.aRZ.isEmpty()) {
            throw new IllegalStateException("Expected one JSON element but was " + this.aRZ);
        }
        return this.aSb;
    }

    private com.google.gson.k zC() {
        List<com.google.gson.k> list = this.aRZ;
        return list.get(list.size() - 1);
    }

    private void b(com.google.gson.k kVar) {
        if (this.aSa != null) {
            if (!kVar.zb() || zV()) {
                ((com.google.gson.n) zC()).a(this.aSa, kVar);
            }
            this.aSa = null;
            return;
        }
        if (this.aRZ.isEmpty()) {
            this.aSb = kVar;
            return;
        }
        com.google.gson.k kVarZC = zC();
        if (kVarZC instanceof com.google.gson.h) {
            ((com.google.gson.h) kVarZC).a(kVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c zD() throws IOException {
        com.google.gson.h hVar = new com.google.gson.h();
        b(hVar);
        this.aRZ.add(hVar);
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c zE() throws IOException {
        if (this.aRZ.isEmpty() || this.aSa != null) {
            throw new IllegalStateException();
        }
        if (zC() instanceof com.google.gson.h) {
            List<com.google.gson.k> list = this.aRZ;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c zF() throws IOException {
        com.google.gson.n nVar = new com.google.gson.n();
        b(nVar);
        this.aRZ.add(nVar);
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c zG() throws IOException {
        if (this.aRZ.isEmpty() || this.aSa != null) {
            throw new IllegalStateException();
        }
        if (zC() instanceof com.google.gson.n) {
            List<com.google.gson.k> list = this.aRZ;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c cb(String str) throws IOException {
        if (this.aRZ.isEmpty() || this.aSa != null) {
            throw new IllegalStateException();
        }
        if (zC() instanceof com.google.gson.n) {
            this.aSa = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c cc(String str) throws IOException {
        if (str == null) {
            return zH();
        }
        b(new q(str));
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c zH() throws IOException {
        b(com.google.gson.m.aQC);
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c bi(boolean z) throws IOException {
        b(new q(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c a(Boolean bool) throws IOException {
        if (bool == null) {
            return zH();
        }
        b(new q(bool));
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c C(long j) throws IOException {
        b(new q((Number) Long.valueOf(j)));
        return this;
    }

    @Override // com.google.gson.d.c
    public com.google.gson.d.c b(Number number) throws IOException {
        if (number == null) {
            return zH();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        b(new q(number));
        return this;
    }

    @Override // com.google.gson.d.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.aRZ.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.aRZ.add(aRY);
    }
}
