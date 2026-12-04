package com.google.gson.b.a;

import com.google.gson.q;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.gson.d.a {
    private static final Reader aRR = new Reader() { // from class: com.google.gson.b.a.e.1
        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object aRS = new Object();
    private Object[] aRT;
    private int aRU;
    private String[] aRV;
    private int[] aRW;

    public e(com.google.gson.k kVar) {
        super(aRR);
        this.aRT = new Object[32];
        this.aRU = 0;
        this.aRV = new String[32];
        this.aRW = new int[32];
        push(kVar);
    }

    @Override // com.google.gson.d.a
    public void beginArray() throws IOException {
        a(com.google.gson.d.b.BEGIN_ARRAY);
        push(((com.google.gson.h) zx()).iterator());
        this.aRW[this.aRU - 1] = 0;
    }

    @Override // com.google.gson.d.a
    public void endArray() throws IOException {
        a(com.google.gson.d.b.END_ARRAY);
        zy();
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.d.a
    public void beginObject() throws IOException {
        a(com.google.gson.d.b.BEGIN_OBJECT);
        push(((com.google.gson.n) zx()).entrySet().iterator());
    }

    @Override // com.google.gson.d.a
    public void endObject() throws IOException {
        a(com.google.gson.d.b.END_OBJECT);
        zy();
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.d.a
    public boolean hasNext() throws IOException {
        com.google.gson.d.b bVarZw = zw();
        return (bVarZw == com.google.gson.d.b.END_OBJECT || bVarZw == com.google.gson.d.b.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.d.a
    public com.google.gson.d.b zw() throws IOException {
        if (this.aRU == 0) {
            return com.google.gson.d.b.END_DOCUMENT;
        }
        Object objZx = zx();
        if (objZx instanceof Iterator) {
            boolean z = this.aRT[this.aRU - 2] instanceof com.google.gson.n;
            Iterator it = (Iterator) objZx;
            if (!it.hasNext()) {
                return z ? com.google.gson.d.b.END_OBJECT : com.google.gson.d.b.END_ARRAY;
            }
            if (z) {
                return com.google.gson.d.b.NAME;
            }
            push(it.next());
            return zw();
        }
        if (objZx instanceof com.google.gson.n) {
            return com.google.gson.d.b.BEGIN_OBJECT;
        }
        if (objZx instanceof com.google.gson.h) {
            return com.google.gson.d.b.BEGIN_ARRAY;
        }
        if (objZx instanceof q) {
            q qVar = (q) objZx;
            if (qVar.isString()) {
                return com.google.gson.d.b.STRING;
            }
            if (qVar.isBoolean()) {
                return com.google.gson.d.b.BOOLEAN;
            }
            if (qVar.isNumber()) {
                return com.google.gson.d.b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objZx instanceof com.google.gson.m) {
            return com.google.gson.d.b.NULL;
        }
        if (objZx == aRS) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new AssertionError();
    }

    private Object zx() {
        return this.aRT[this.aRU - 1];
    }

    private Object zy() {
        Object[] objArr = this.aRT;
        int i = this.aRU - 1;
        this.aRU = i;
        Object obj = objArr[i];
        objArr[this.aRU] = null;
        return obj;
    }

    private void a(com.google.gson.d.b bVar) throws IOException {
        if (zw() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + zw() + zA());
    }

    @Override // com.google.gson.d.a
    public String nextName() throws IOException {
        a(com.google.gson.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) zx()).next();
        String str = (String) entry.getKey();
        this.aRV[this.aRU - 1] = str;
        push(entry.getValue());
        return str;
    }

    @Override // com.google.gson.d.a
    public String nextString() throws IOException {
        com.google.gson.d.b bVarZw = zw();
        if (bVarZw != com.google.gson.d.b.STRING && bVarZw != com.google.gson.d.b.NUMBER) {
            throw new IllegalStateException("Expected " + com.google.gson.d.b.STRING + " but was " + bVarZw + zA());
        }
        String strYW = ((q) zy()).yW();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strYW;
    }

    @Override // com.google.gson.d.a
    public boolean nextBoolean() throws IOException {
        a(com.google.gson.d.b.BOOLEAN);
        boolean asBoolean = ((q) zy()).getAsBoolean();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asBoolean;
    }

    @Override // com.google.gson.d.a
    public void nextNull() throws IOException {
        a(com.google.gson.d.b.NULL);
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.d.a
    public double nextDouble() throws IOException {
        com.google.gson.d.b bVarZw = zw();
        if (bVarZw != com.google.gson.d.b.NUMBER && bVarZw != com.google.gson.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.gson.d.b.NUMBER + " but was " + bVarZw + zA());
        }
        double asDouble = ((q) zx()).getAsDouble();
        if (!isLenient() && (Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + asDouble);
        }
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asDouble;
    }

    @Override // com.google.gson.d.a
    public long nextLong() throws IOException {
        com.google.gson.d.b bVarZw = zw();
        if (bVarZw != com.google.gson.d.b.NUMBER && bVarZw != com.google.gson.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.gson.d.b.NUMBER + " but was " + bVarZw + zA());
        }
        long asLong = ((q) zx()).getAsLong();
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asLong;
    }

    @Override // com.google.gson.d.a
    public int nextInt() throws IOException {
        com.google.gson.d.b bVarZw = zw();
        if (bVarZw != com.google.gson.d.b.NUMBER && bVarZw != com.google.gson.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.google.gson.d.b.NUMBER + " but was " + bVarZw + zA());
        }
        int asInt = ((q) zx()).getAsInt();
        zy();
        int i = this.aRU;
        if (i > 0) {
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return asInt;
    }

    @Override // com.google.gson.d.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.aRT = new Object[]{aRS};
        this.aRU = 1;
    }

    @Override // com.google.gson.d.a
    public void skipValue() throws IOException {
        if (zw() == com.google.gson.d.b.NAME) {
            nextName();
            this.aRV[this.aRU - 2] = "null";
        } else {
            zy();
            int i = this.aRU;
            if (i > 0) {
                this.aRV[i - 1] = "null";
            }
        }
        int i2 = this.aRU;
        if (i2 > 0) {
            int[] iArr = this.aRW;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.d.a
    public String toString() {
        return getClass().getSimpleName();
    }

    public void zz() throws IOException {
        a(com.google.gson.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) zx()).next();
        push(entry.getValue());
        push(new q((String) entry.getKey()));
    }

    private void push(Object obj) {
        int i = this.aRU;
        Object[] objArr = this.aRT;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.aRW, 0, iArr, 0, this.aRU);
            System.arraycopy(this.aRV, 0, strArr, 0, this.aRU);
            this.aRT = objArr2;
            this.aRW = iArr;
            this.aRV = strArr;
        }
        Object[] objArr3 = this.aRT;
        int i2 = this.aRU;
        this.aRU = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // com.google.gson.d.a
    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.aRU) {
            Object[] objArr = this.aRT;
            if (objArr[i] instanceof com.google.gson.h) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.aRW[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof com.google.gson.n) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.aRV;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    private String zA() {
        return " at path " + getPath();
    }
}
