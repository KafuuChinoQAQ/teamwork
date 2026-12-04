package org.json.alipay;

import com.tencent.bugly.Bugly;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reader f5006b;
    private char c;
    private boolean d;

    private c(Reader reader) {
        this.f5006b = reader.markSupported() ? reader : new BufferedReader(reader);
        this.d = false;
        this.f5005a = 0;
    }

    public c(String str) {
        this(new StringReader(str));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String a(int i) throws JSONException {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.d) {
            this.d = false;
            cArr[0] = this.c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int i3 = this.f5006b.read(cArr, i2, i - i2);
                if (i3 == -1) {
                    break;
                }
                i2 += i3;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f5005a += i2;
        if (i2 < i) {
            throw a("Substring bounds error");
        }
        this.c = cArr[i - 1];
        return new String(cArr);
    }

    public final JSONException a(String str) {
        return new JSONException(str + toString());
    }

    public final void a() {
        int i;
        if (this.d || (i = this.f5005a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f5005a = i - 1;
        this.d = true;
    }

    public final char b() throws JSONException {
        if (this.d) {
            this.d = false;
            if (this.c != 0) {
                this.f5005a++;
            }
            return this.c;
        }
        try {
            int i = this.f5006b.read();
            if (i <= 0) {
                this.c = (char) 0;
                return (char) 0;
            }
            this.f5005a++;
            this.c = (char) i;
            return this.c;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    public final char c() {
        char cB;
        char cB2;
        while (true) {
            char cB3 = b();
            if (cB3 == '/') {
                char cB4 = b();
                if (cB4 == '*') {
                    while (true) {
                        char cB5 = b();
                        if (cB5 == 0) {
                            throw a("Unclosed comment");
                        }
                        if (cB5 == '*') {
                            if (b() == '/') {
                                break;
                            }
                            a();
                        }
                    }
                } else {
                    if (cB4 != '/') {
                        a();
                        return '/';
                    }
                    do {
                        cB = b();
                        if (cB == '\n' || cB == '\r') {
                            break;
                        }
                    } while (cB != 0);
                }
            } else if (cB3 == '#') {
                do {
                    cB2 = b();
                    if (cB2 == '\n' || cB2 == '\r') {
                        break;
                    }
                } while (cB2 != 0);
            } else if (cB3 == 0 || cB3 > ' ') {
                return cB3;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object d() {
        String strA;
        char c = c();
        if (c != '\"') {
            if (c != '[') {
                if (c == '{') {
                    a();
                    return new b(this);
                }
                switch (c) {
                    case '\'':
                        break;
                    case '(':
                        break;
                    default:
                        StringBuffer stringBuffer = new StringBuffer();
                        char cB = c;
                        while (cB >= ' ' && ",:]}/\\\"[{;=#".indexOf(cB) < 0) {
                            stringBuffer.append(cB);
                            cB = b();
                        }
                        a();
                        String strTrim = stringBuffer.toString().trim();
                        if (strTrim.equals("")) {
                            throw a("Missing value");
                        }
                        if (strTrim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        }
                        if (strTrim.equalsIgnoreCase(Bugly.SDK_IS_DEV)) {
                            return Boolean.FALSE;
                        }
                        if (strTrim.equalsIgnoreCase("null")) {
                            return b.f5003a;
                        }
                        if ((c < '0' || c > '9') && c != '.' && c != '-' && c != '+') {
                            return strTrim;
                        }
                        if (c == '0') {
                            try {
                                return (strTrim.length() <= 2 || !(strTrim.charAt(1) == 'x' || strTrim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(strTrim, 8)) : new Integer(Integer.parseInt(strTrim.substring(2), 16));
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            try {
                                try {
                                    return new Integer(strTrim);
                                } catch (Exception unused2) {
                                    return strTrim;
                                }
                            } catch (Exception unused3) {
                                return new Double(strTrim);
                            }
                        } catch (Exception unused4) {
                            return new Long(strTrim);
                        }
                }
            }
            a();
            return new a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char cB2 = b();
            if (cB2 != 0 && cB2 != '\n' && cB2 != '\r') {
                if (cB2 == '\\') {
                    cB2 = b();
                    if (cB2 == 'b') {
                        stringBuffer2.append('\b');
                    } else if (cB2 == 'f') {
                        cB2 = '\f';
                    } else if (cB2 == 'n') {
                        stringBuffer2.append('\n');
                    } else if (cB2 != 'r') {
                        if (cB2 != 'x') {
                            switch (cB2) {
                                case 't':
                                    cB2 = '\t';
                                    break;
                                case 'u':
                                    strA = a(4);
                                    break;
                            }
                        } else {
                            strA = a(2);
                        }
                        cB2 = (char) Integer.parseInt(strA, 16);
                    } else {
                        stringBuffer2.append('\r');
                    }
                } else if (cB2 == c) {
                    return stringBuffer2.toString();
                }
                stringBuffer2.append(cB2);
            }
        }
        throw a("Unterminated string");
    }

    public final String toString() {
        return " at character " + this.f5005a;
    }
}
