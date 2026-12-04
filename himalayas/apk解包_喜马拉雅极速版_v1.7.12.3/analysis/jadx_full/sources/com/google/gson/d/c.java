package com.google.gson.d;

import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class c implements Closeable, Flushable {
    private static final String[] aUk = new String[TbsListener.ErrorCode.DOWNLOAD_INTERRUPT];
    private static final String[] aUl;
    private String aUm;
    private String aUn;
    private boolean htmlSafe;
    private boolean lenient;
    private final Writer out;
    private String separator;
    private boolean serializeNulls;
    private int[] aTY = new int[32];
    private int aRU = 0;

    static {
        for (int i = 0; i <= 31; i++) {
            aUk[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = aUk;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        aUl = (String[]) strArr.clone();
        String[] strArr2 = aUl;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        fX(6);
        this.separator = Constants.COLON_SEPARATOR;
        this.serializeNulls = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.out = writer;
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.aUm = null;
            this.separator = Constants.COLON_SEPARATOR;
        } else {
            this.aUm = str;
            this.separator = ": ";
        }
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    public final void bk(boolean z) {
        this.htmlSafe = z;
    }

    public final boolean zU() {
        return this.htmlSafe;
    }

    public final void bl(boolean z) {
        this.serializeNulls = z;
    }

    public final boolean zV() {
        return this.serializeNulls;
    }

    public c zD() throws IOException {
        zX();
        return l(1, "[");
    }

    public c zE() throws IOException {
        return g(1, 2, "]");
    }

    public c zF() throws IOException {
        zX();
        return l(3, "{");
    }

    public c zG() throws IOException {
        return g(3, 5, "}");
    }

    private c l(int i, String str) throws IOException {
        Aa();
        fX(i);
        this.out.write(str);
        return this;
    }

    private c g(int i, int i2, String str) throws IOException {
        int iZW = zW();
        if (iZW != i2 && iZW != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.aUn != null) {
            throw new IllegalStateException("Dangling name: " + this.aUn);
        }
        this.aRU--;
        if (iZW == i2) {
            zY();
        }
        this.out.write(str);
        return this;
    }

    private void fX(int i) {
        int i2 = this.aRU;
        int[] iArr = this.aTY;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.aTY = iArr2;
        }
        int[] iArr3 = this.aTY;
        int i3 = this.aRU;
        this.aRU = i3 + 1;
        iArr3[i3] = i;
    }

    private int zW() {
        int i = this.aRU;
        if (i == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.aTY[i - 1];
    }

    private void fZ(int i) {
        this.aTY[this.aRU - 1] = i;
    }

    public c cb(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.aUn != null) {
            throw new IllegalStateException();
        }
        if (this.aRU == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.aUn = str;
        return this;
    }

    private void zX() throws IOException {
        if (this.aUn != null) {
            zZ();
            cf(this.aUn);
            this.aUn = null;
        }
    }

    public c cc(String str) throws IOException {
        if (str == null) {
            return zH();
        }
        zX();
        Aa();
        cf(str);
        return this;
    }

    public c zH() throws IOException {
        if (this.aUn != null) {
            if (this.serializeNulls) {
                zX();
            } else {
                this.aUn = null;
                return this;
            }
        }
        Aa();
        this.out.write("null");
        return this;
    }

    public c bi(boolean z) throws IOException {
        zX();
        Aa();
        this.out.write(z ? "true" : Bugly.SDK_IS_DEV);
        return this;
    }

    public c a(Boolean bool) throws IOException {
        if (bool == null) {
            return zH();
        }
        zX();
        Aa();
        this.out.write(bool.booleanValue() ? "true" : Bugly.SDK_IS_DEV);
        return this;
    }

    public c C(long j) throws IOException {
        zX();
        Aa();
        this.out.write(Long.toString(j));
        return this;
    }

    public c b(Number number) throws IOException {
        if (number == null) {
            return zH();
        }
        zX();
        String string = number.toString();
        if (!this.lenient && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        Aa();
        this.out.append((CharSequence) string);
        return this;
    }

    public void flush() throws IOException {
        if (this.aRU == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i = this.aRU;
        if (i > 1 || (i == 1 && this.aTY[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.aRU = 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    private void cf(String str) throws IOException {
        String str2;
        String[] strArr = this.htmlSafe ? aUl : aUk;
        this.out.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.out.write(str, i, i2 - i);
                    }
                    this.out.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.out.write(str, i, i2 - i);
                }
                this.out.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.out.write(str, i, length - i);
        }
        this.out.write("\"");
    }

    private void zY() throws IOException {
        if (this.aUm == null) {
            return;
        }
        this.out.write("\n");
        int i = this.aRU;
        for (int i2 = 1; i2 < i; i2++) {
            this.out.write(this.aUm);
        }
    }

    private void zZ() throws IOException {
        int iZW = zW();
        if (iZW == 5) {
            this.out.write(44);
        } else if (iZW != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        zY();
        fZ(4);
    }

    private void Aa() throws IOException {
        switch (zW()) {
            case 1:
                fZ(2);
                zY();
                return;
            case 2:
                this.out.append(',');
                zY();
                return;
            case 3:
            case 5:
            default:
                throw new IllegalStateException("Nesting problem.");
            case 4:
                this.out.append((CharSequence) this.separator);
                fZ(5);
                return;
            case 6:
                break;
            case 7:
                if (!this.lenient) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
                break;
        }
        fZ(7);
    }
}
