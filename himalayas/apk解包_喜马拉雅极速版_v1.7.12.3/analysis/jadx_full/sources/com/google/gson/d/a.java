package com.google.gson.d;

import com.google.gson.b.a.e;
import com.google.gson.b.f;
import com.tencent.bugly.Bugly;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public class a implements Closeable {
    private static final char[] aTQ = ")]}'\n".toCharArray();
    private int aRU;
    private String[] aRV;
    private int[] aRW;
    private long aTV;
    private int aTW;
    private String aTX;
    private final Reader in;
    private boolean lenient = false;
    private final char[] aTR = new char[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
    private int pos = 0;
    private int limit = 0;
    private int aTS = 0;
    private int aTT = 0;
    int aTU = 0;
    private int[] aTY = new int[32];

    static {
        f.aRl = new f() { // from class: com.google.gson.d.a.1
            @Override // com.google.gson.b.f
            public void i(a aVar) throws IOException {
                if (aVar instanceof e) {
                    ((e) aVar).zz();
                    return;
                }
                int iZL = aVar.aTU;
                if (iZL == 0) {
                    iZL = aVar.zL();
                }
                if (iZL == 13) {
                    aVar.aTU = 9;
                    return;
                }
                if (iZL == 12) {
                    aVar.aTU = 8;
                    return;
                }
                if (iZL == 14) {
                    aVar.aTU = 10;
                    return;
                }
                throw new IllegalStateException("Expected a name but was " + aVar.zw() + aVar.zA());
            }
        };
    }

    public a(Reader reader) {
        this.aRU = 0;
        int[] iArr = this.aTY;
        int i = this.aRU;
        this.aRU = i + 1;
        iArr[i] = 6;
        this.aRV = new String[32];
        this.aRW = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.in = reader;
    }

    public final void setLenient(boolean z) {
        this.lenient = z;
    }

    public final boolean isLenient() {
        return this.lenient;
    }

    public void beginArray() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 3) {
            fX(1);
            this.aRW[this.aRU - 1] = 0;
            this.aTU = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + zw() + zA());
        }
    }

    public void endArray() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 4) {
            this.aRU--;
            int[] iArr = this.aRW;
            int i = this.aRU - 1;
            iArr[i] = iArr[i] + 1;
            this.aTU = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + zw() + zA());
    }

    public void beginObject() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 1) {
            fX(3);
            this.aTU = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + zw() + zA());
        }
    }

    public void endObject() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 2) {
            this.aRU--;
            String[] strArr = this.aRV;
            int i = this.aRU;
            strArr[i] = null;
            int[] iArr = this.aRW;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
            this.aTU = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + zw() + zA());
    }

    public boolean hasNext() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        return (iZL == 2 || iZL == 4) ? false : true;
    }

    public b zw() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        switch (iZL) {
            case 1:
                return b.BEGIN_OBJECT;
            case 2:
                return b.END_OBJECT;
            case 3:
                return b.BEGIN_ARRAY;
            case 4:
                return b.END_ARRAY;
            case 5:
            case 6:
                return b.BOOLEAN;
            case 7:
                return b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return b.STRING;
            case 12:
            case 13:
            case 14:
                return b.NAME;
            case 15:
            case 16:
                return b.NUMBER;
            case 17:
                return b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    int zL() throws IOException {
        int iBj;
        int[] iArr = this.aTY;
        int i = this.aRU;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iBj2 = bj(true);
            if (iBj2 != 44) {
                if (iBj2 != 59) {
                    if (iBj2 == 93) {
                        this.aTU = 4;
                        return 4;
                    }
                    throw ce("Unterminated array");
                }
                zQ();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                this.aTY[this.aRU - 1] = 4;
                if (i2 == 5 && (iBj = bj(true)) != 44) {
                    if (iBj != 59) {
                        if (iBj == 125) {
                            this.aTU = 2;
                            return 2;
                        }
                        throw ce("Unterminated object");
                    }
                    zQ();
                }
                int iBj3 = bj(true);
                if (iBj3 == 34) {
                    this.aTU = 13;
                    return 13;
                }
                if (iBj3 == 39) {
                    zQ();
                    this.aTU = 12;
                    return 12;
                }
                if (iBj3 == 125) {
                    if (i2 != 5) {
                        this.aTU = 2;
                        return 2;
                    }
                    throw ce("Expected name");
                }
                zQ();
                this.pos--;
                if (d((char) iBj3)) {
                    this.aTU = 14;
                    return 14;
                }
                throw ce("Expected name");
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iBj4 = bj(true);
                if (iBj4 != 58) {
                    if (iBj4 == 61) {
                        zQ();
                        if (this.pos < this.limit || fY(1)) {
                            char[] cArr = this.aTR;
                            int i3 = this.pos;
                            if (cArr[i3] == '>') {
                                this.pos = i3 + 1;
                            }
                        }
                    } else {
                        throw ce("Expected ':'");
                    }
                }
            } else if (i2 == 6) {
                if (this.lenient) {
                    zT();
                }
                this.aTY[this.aRU - 1] = 7;
            } else if (i2 == 7) {
                if (bj(false) == -1) {
                    this.aTU = 17;
                    return 17;
                }
                zQ();
                this.pos--;
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iBj5 = bj(true);
        if (iBj5 == 34) {
            this.aTU = 9;
            return 9;
        }
        if (iBj5 == 39) {
            zQ();
            this.aTU = 8;
            return 8;
        }
        if (iBj5 != 44 && iBj5 != 59) {
            if (iBj5 == 91) {
                this.aTU = 3;
                return 3;
            }
            if (iBj5 != 93) {
                if (iBj5 == 123) {
                    this.aTU = 1;
                    return 1;
                }
                this.pos--;
                int iZM = zM();
                if (iZM != 0) {
                    return iZM;
                }
                int iZN = zN();
                if (iZN != 0) {
                    return iZN;
                }
                if (!d(this.aTR[this.pos])) {
                    throw ce("Expected value");
                }
                zQ();
                this.aTU = 10;
                return 10;
            }
            if (i2 == 1) {
                this.aTU = 4;
                return 4;
            }
        }
        if (i2 == 1 || i2 == 2) {
            zQ();
            this.pos--;
            this.aTU = 7;
            return 7;
        }
        throw ce("Unexpected value");
    }

    private int zM() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.aTR[this.pos];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = Bugly.SDK_IS_DEV;
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.pos + i2 >= this.limit && !fY(i2 + 1)) {
                return 0;
            }
            char c2 = this.aTR[this.pos + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || fY(length + 1)) && d(this.aTR[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.aTU = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    private int zN() throws IOException {
        char c;
        char[] cArr = this.aTR;
        int i = this.pos;
        int i2 = 0;
        int i3 = this.limit;
        int i4 = 0;
        char c2 = 0;
        boolean z = true;
        long j = 0;
        boolean z2 = false;
        while (true) {
            if (i + i4 == i3) {
                if (i4 == cArr.length) {
                    return i2;
                }
                if (fY(i4 + 1)) {
                    i = this.pos;
                    i3 = this.limit;
                    c = cArr[i + i4];
                    if (c != '+') {
                        i2 = 0;
                        if (c2 == 5) {
                            return 0;
                        }
                        c2 = 6;
                    } else if (c == 'E') {
                        i2 = 0;
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    } else {
                        i2 = 0;
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    }
                    i4++;
                }
            } else {
                c = cArr[i + i4];
                if (c != '+') {
                    i2 = 0;
                    if (c2 == 5) {
                        return 0;
                    }
                    c2 = 6;
                } else if (c == 'E' && c != 'e') {
                    switch (c) {
                        case '-':
                            i2 = 0;
                            if (c2 == 0) {
                                c2 = 1;
                                z2 = true;
                                continue;
                            } else {
                                if (c2 != 5) {
                                    return 0;
                                }
                                c2 = 6;
                            }
                            break;
                        case '.':
                            i2 = 0;
                            if (c2 != 2) {
                                return 0;
                            }
                            c2 = 3;
                            continue;
                            break;
                        default:
                            if (c >= '0' && c <= '9') {
                                if (c2 == 1 || c2 == 0) {
                                    j = -(c - '0');
                                    i2 = 0;
                                    c2 = 2;
                                } else if (c2 != 2) {
                                    if (c2 == 3) {
                                        i2 = 0;
                                        c2 = 4;
                                    } else if (c2 == 5 || c2 == 6) {
                                        i2 = 0;
                                        c2 = 7;
                                    } else {
                                        i2 = 0;
                                    }
                                } else {
                                    if (j == 0) {
                                        return 0;
                                    }
                                    long j2 = (10 * j) - ((long) (c - '0'));
                                    boolean z3 = j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                    j = j2;
                                    z = z3 & z;
                                    i2 = 0;
                                }
                            } else if (d(c)) {
                                return 0;
                            }
                            break;
                    }
                } else {
                    i2 = 0;
                    if (c2 == 2 && c2 != 4) {
                        return 0;
                    }
                    c2 = 5;
                }
                i4++;
            }
        }
        if (c2 == 2 && z && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
            if (!z2) {
                j = -j;
            }
            this.aTV = j;
            this.pos += i4;
            this.aTU = 15;
            return 15;
        }
        if (c2 != 2 && c2 != 4 && c2 != 7) {
            return 0;
        }
        this.aTW = i4;
        this.aTU = 16;
        return 16;
    }

    private boolean d(char c) throws IOException {
        switch (c) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
            case ',':
            case ':':
            case '[':
            case ']':
            case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
            case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                return false;
            case '#':
            case '/':
            case ';':
            case '=':
            case '\\':
                zQ();
                return false;
            default:
                return true;
        }
    }

    public String nextName() throws IOException {
        String strE;
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 14) {
            strE = zO();
        } else if (iZL == 12) {
            strE = e('\'');
        } else if (iZL == 13) {
            strE = e('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + zw() + zA());
        }
        this.aTU = 0;
        this.aRV[this.aRU - 1] = strE;
        return strE;
    }

    public String nextString() throws IOException {
        String str;
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 10) {
            str = zO();
        } else if (iZL == 8) {
            str = e('\'');
        } else if (iZL == 9) {
            str = e('\"');
        } else if (iZL == 11) {
            str = this.aTX;
            this.aTX = null;
        } else if (iZL == 15) {
            str = Long.toString(this.aTV);
        } else if (iZL == 16) {
            str = new String(this.aTR, this.pos, this.aTW);
            this.pos += this.aTW;
        } else {
            throw new IllegalStateException("Expected a string but was " + zw() + zA());
        }
        this.aTU = 0;
        int[] iArr = this.aRW;
        int i = this.aRU - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public boolean nextBoolean() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 5) {
            this.aTU = 0;
            int[] iArr = this.aRW;
            int i = this.aRU - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iZL == 6) {
            this.aTU = 0;
            int[] iArr2 = this.aRW;
            int i2 = this.aRU - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + zw() + zA());
    }

    public void nextNull() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 7) {
            this.aTU = 0;
            int[] iArr = this.aRW;
            int i = this.aRU - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + zw() + zA());
    }

    public double nextDouble() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 15) {
            this.aTU = 0;
            int[] iArr = this.aRW;
            int i = this.aRU - 1;
            iArr[i] = iArr[i] + 1;
            return this.aTV;
        }
        if (iZL == 16) {
            this.aTX = new String(this.aTR, this.pos, this.aTW);
            this.pos += this.aTW;
        } else if (iZL == 8 || iZL == 9) {
            this.aTX = e(iZL == 8 ? '\'' : '\"');
        } else if (iZL == 10) {
            this.aTX = zO();
        } else if (iZL != 11) {
            throw new IllegalStateException("Expected a double but was " + zw() + zA());
        }
        this.aTU = 11;
        double d = Double.parseDouble(this.aTX);
        if (!this.lenient && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new d("JSON forbids NaN and infinities: " + d + zA());
        }
        this.aTX = null;
        this.aTU = 0;
        int[] iArr2 = this.aRW;
        int i2 = this.aRU - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public long nextLong() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 15) {
            this.aTU = 0;
            int[] iArr = this.aRW;
            int i = this.aRU - 1;
            iArr[i] = iArr[i] + 1;
            return this.aTV;
        }
        if (iZL == 16) {
            this.aTX = new String(this.aTR, this.pos, this.aTW);
            this.pos += this.aTW;
        } else if (iZL == 8 || iZL == 9 || iZL == 10) {
            if (iZL == 10) {
                this.aTX = zO();
            } else {
                this.aTX = e(iZL == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.aTX);
                this.aTU = 0;
                int[] iArr2 = this.aRW;
                int i2 = this.aRU - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + zw() + zA());
        }
        this.aTU = 11;
        double d = Double.parseDouble(this.aTX);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.aTX + zA());
        }
        this.aTX = null;
        this.aTU = 0;
        int[] iArr3 = this.aRW;
        int i3 = this.aRU - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String e(char c) throws IOException {
        char[] cArr = this.aTR;
        StringBuilder sb = null;
        do {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.pos = i4;
                    int i5 = (i4 - i3) - 1;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.pos = i4;
                    int i6 = (i4 - i3) - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i6 + 1) * 2, 16));
                    }
                    sb.append(cArr, i3, i6);
                    sb.append(zS());
                    i = this.pos;
                    i2 = this.limit;
                    i3 = i;
                } else {
                    if (c2 == '\n') {
                        this.aTS++;
                        this.aTT = i4;
                    }
                    i = i4;
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i - i3) * 2, 16));
            }
            sb.append(cArr, i3, i - i3);
            this.pos = i;
        } while (fY(1));
        throw ce("Unterminated string");
    }

    private String zO() throws IOException {
        String string;
        int i = 0;
        StringBuilder sb = null;
        int i2 = 0;
        while (true) {
            int i3 = this.pos;
            if (i3 + i2 < this.limit) {
                switch (this.aTR[i3 + i2]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
                    case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        zQ();
                        break;
                    default:
                        i2++;
                        continue;
                }
                i = i2;
            } else if (i2 < this.aTR.length) {
                if (!fY(i2 + 1)) {
                    i = i2;
                }
            } else {
                if (sb == null) {
                    sb = new StringBuilder(Math.max(i2, 16));
                }
                sb.append(this.aTR, this.pos, i2);
                this.pos += i2;
                if (fY(1)) {
                    i2 = 0;
                }
            }
        }
        if (sb == null) {
            string = new String(this.aTR, this.pos, i);
        } else {
            sb.append(this.aTR, this.pos, i);
            string = sb.toString();
        }
        this.pos += i;
        return string;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void f(char c) throws IOException {
        char[] cArr = this.aTR;
        do {
            int i = this.pos;
            int i2 = this.limit;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.pos = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.pos = i3;
                    zS();
                    i = this.pos;
                    i2 = this.limit;
                } else {
                    if (c2 == '\n') {
                        this.aTS++;
                        this.aTT = i3;
                    }
                    i = i3;
                }
            }
            this.pos = i;
        } while (fY(1));
        throw ce("Unterminated string");
    }

    private void zP() throws IOException {
        int i;
        do {
            int i2 = 0;
            while (true) {
                i = this.pos;
                if (i + i2 < this.limit) {
                    switch (this.aTR[i + i2]) {
                        case '\t':
                        case '\n':
                        case '\f':
                        case '\r':
                        case ' ':
                        case ',':
                        case ':':
                        case '[':
                        case ']':
                        case TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED /* 123 */:
                        case TbsListener.ErrorCode.DOWNLOAD_THROWABLE /* 125 */:
                            break;
                        case '#':
                        case '/':
                        case ';':
                        case '=':
                        case '\\':
                            zQ();
                            break;
                        default:
                            i2++;
                            break;
                    }
                    this.pos += i2;
                    return;
                }
            }
            this.pos = i + i2;
        } while (fY(1));
    }

    public int nextInt() throws IOException {
        int iZL = this.aTU;
        if (iZL == 0) {
            iZL = zL();
        }
        if (iZL == 15) {
            long j = this.aTV;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.aTV + zA());
            }
            this.aTU = 0;
            int[] iArr = this.aRW;
            int i2 = this.aRU - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iZL == 16) {
            this.aTX = new String(this.aTR, this.pos, this.aTW);
            this.pos += this.aTW;
        } else if (iZL == 8 || iZL == 9 || iZL == 10) {
            if (iZL == 10) {
                this.aTX = zO();
            } else {
                this.aTX = e(iZL == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.aTX);
                this.aTU = 0;
                int[] iArr2 = this.aRW;
                int i4 = this.aRU - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + zw() + zA());
        }
        this.aTU = 11;
        double d = Double.parseDouble(this.aTX);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.aTX + zA());
        }
        this.aTX = null;
        this.aTU = 0;
        int[] iArr3 = this.aRW;
        int i6 = this.aRU - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.aTU = 0;
        this.aTY[0] = 8;
        this.aRU = 1;
        this.in.close();
    }

    public void skipValue() throws IOException {
        int i = 0;
        do {
            int iZL = this.aTU;
            if (iZL == 0) {
                iZL = zL();
            }
            if (iZL == 3) {
                fX(1);
                i++;
            } else if (iZL == 1) {
                fX(3);
                i++;
            } else if (iZL == 4 || iZL == 2) {
                this.aRU--;
                i--;
            } else if (iZL == 14 || iZL == 10) {
                zP();
            } else if (iZL == 8 || iZL == 12) {
                f('\'');
            } else if (iZL == 9 || iZL == 13) {
                f('\"');
            } else if (iZL == 16) {
                this.pos += this.aTW;
            }
            this.aTU = 0;
        } while (i != 0);
        int[] iArr = this.aRW;
        int i2 = this.aRU;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.aRV[i2 - 1] = "null";
    }

    private void fX(int i) {
        int i2 = this.aRU;
        int[] iArr = this.aTY;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.aRW, 0, iArr3, 0, this.aRU);
            System.arraycopy(this.aRV, 0, strArr, 0, this.aRU);
            this.aTY = iArr2;
            this.aRW = iArr3;
            this.aRV = strArr;
        }
        int[] iArr4 = this.aTY;
        int i3 = this.aRU;
        this.aRU = i3 + 1;
        iArr4[i3] = i;
    }

    private boolean fY(int i) throws IOException {
        int i2;
        char[] cArr = this.aTR;
        int i3 = this.aTT;
        int i4 = this.pos;
        this.aTT = i3 - i4;
        int i5 = this.limit;
        if (i5 != i4) {
            this.limit = i5 - i4;
            System.arraycopy(cArr, i4, cArr, 0, this.limit);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            Reader reader = this.in;
            int i6 = this.limit;
            int i7 = reader.read(cArr, i6, cArr.length - i6);
            if (i7 == -1) {
                return false;
            }
            this.limit += i7;
            if (this.aTS == 0 && (i2 = this.aTT) == 0 && this.limit > 0 && cArr[0] == 65279) {
                this.pos++;
                this.aTT = i2 + 1;
                i++;
            }
        } while (this.limit < i);
        return true;
    }

    private int bj(boolean z) throws IOException {
        char[] cArr = this.aTR;
        int i = this.pos;
        int i2 = this.limit;
        while (true) {
            if (i == i2) {
                this.pos = i;
                if (!fY(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + zA());
                }
                i = this.pos;
                i2 = this.limit;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.aTS++;
                this.aTT = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.pos = i3;
                    if (i3 == i2) {
                        this.pos--;
                        boolean zFY = fY(2);
                        this.pos++;
                        if (!zFY) {
                            return c;
                        }
                    }
                    zQ();
                    int i4 = this.pos;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.pos = i4 + 1;
                        if (!cd("*/")) {
                            throw ce("Unterminated comment");
                        }
                        i = this.pos + 2;
                        i2 = this.limit;
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.pos = i4 + 1;
                        zR();
                        i = this.pos;
                        i2 = this.limit;
                    }
                } else if (c == '#') {
                    this.pos = i3;
                    zQ();
                    zR();
                    i = this.pos;
                    i2 = this.limit;
                } else {
                    this.pos = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    private void zQ() throws IOException {
        if (!this.lenient) {
            throw ce("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void zR() throws IOException {
        char c;
        do {
            if (this.pos >= this.limit && !fY(1)) {
                return;
            }
            char[] cArr = this.aTR;
            int i = this.pos;
            this.pos = i + 1;
            c = cArr[i];
            if (c == '\n') {
                this.aTS++;
                this.aTT = this.pos;
                return;
            }
        } while (c != '\r');
    }

    private boolean cd(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.pos + length > this.limit && !fY(length)) {
                return false;
            }
            char[] cArr = this.aTR;
            int i = this.pos;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.aTR[this.pos + i2] == str.charAt(i2)) {
                    }
                }
                return true;
            }
            this.aTS++;
            this.aTT = i + 1;
            this.pos++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + zA();
    }

    String zA() {
        return " at line " + (this.aTS + 1) + " column " + ((this.pos - this.aTT) + 1) + " path " + getPath();
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.aRU;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.aTY[i2]) {
                case 1:
                case 2:
                    sb.append('[');
                    sb.append(this.aRW[i2]);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String[] strArr = this.aRV;
                    if (strArr[i2] != null) {
                        sb.append(strArr[i2]);
                    }
                    break;
            }
        }
        return sb.toString();
    }

    private char zS() throws IOException {
        int i;
        if (this.pos == this.limit && !fY(1)) {
            throw ce("Unterminated escape sequence");
        }
        char[] cArr = this.aTR;
        int i2 = this.pos;
        this.pos = i2 + 1;
        char c = cArr[i2];
        if (c == '\n') {
            this.aTS++;
            this.aTT = this.pos;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            switch (c) {
                case 't':
                    return '\t';
                case 'u':
                    if (this.pos + 4 > this.limit && !fY(4)) {
                        throw ce("Unterminated escape sequence");
                    }
                    char c2 = 0;
                    int i3 = this.pos;
                    int i4 = i3 + 4;
                    while (i3 < i4) {
                        char c3 = this.aTR[i3];
                        char c4 = (char) (c2 << 4);
                        if (c3 >= '0' && c3 <= '9') {
                            i = c3 - '0';
                        } else if (c3 >= 'a' && c3 <= 'f') {
                            i = (c3 - 'a') + 10;
                        } else {
                            if (c3 < 'A' || c3 > 'F') {
                                throw new NumberFormatException("\\u" + new String(this.aTR, this.pos, 4));
                            }
                            i = (c3 - 'A') + 10;
                        }
                        c2 = (char) (c4 + i);
                        i3++;
                    }
                    this.pos += 4;
                    return c2;
                default:
                    throw ce("Invalid escape sequence");
            }
        }
        return c;
    }

    private IOException ce(String str) throws IOException {
        throw new d(str + zA());
    }

    private void zT() throws IOException {
        bj(true);
        this.pos--;
        int i = this.pos;
        char[] cArr = aTQ;
        if (i + cArr.length > this.limit && !fY(cArr.length)) {
            return;
        }
        int i2 = 0;
        while (true) {
            char[] cArr2 = aTQ;
            if (i2 < cArr2.length) {
                if (this.aTR[this.pos + i2] != cArr2[i2]) {
                    return;
                } else {
                    i2++;
                }
            } else {
                this.pos += cArr2.length;
                return;
            }
        }
    }
}
