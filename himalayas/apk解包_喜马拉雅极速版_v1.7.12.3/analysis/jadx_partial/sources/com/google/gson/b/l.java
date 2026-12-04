package com.google.gson.b;

import com.google.gson.b.a.n;
import com.google.gson.o;
import com.google.gson.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static com.google.gson.k h(com.google.gson.d.a aVar) throws o {
        boolean z;
        try {
            try {
                aVar.zw();
                z = false;
                try {
                    return n.aTw.b(aVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return com.google.gson.m.aQC;
                    }
                    throw new t(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (com.google.gson.d.d e3) {
            throw new t(e3);
        } catch (IOException e4) {
            throw new com.google.gson.l(e4);
        } catch (NumberFormatException e5) {
            throw new t(e5);
        }
    }

    public static void a(com.google.gson.k kVar, com.google.gson.d.c cVar) throws IOException {
        n.aTw.a(cVar, kVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    private static final class a extends Writer {
        private final Appendable aRF;
        private final C0109a aRG = new C0109a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        a(Appendable appendable) {
            this.aRF = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C0109a c0109a = this.aRG;
            c0109a.aRH = cArr;
            this.aRF.append(c0109a, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.aRF.append((char) i);
        }

        /* JADX INFO: renamed from: com.google.gson.b.l$a$a, reason: collision with other inner class name */
        static class C0109a implements CharSequence {
            char[] aRH;

            C0109a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.aRH.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.aRH[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.aRH, i, i2 - i);
            }
        }
    }
}
