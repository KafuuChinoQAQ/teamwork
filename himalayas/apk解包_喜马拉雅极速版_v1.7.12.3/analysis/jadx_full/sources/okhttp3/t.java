package okhttp3;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    private static final char[] bSY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    final String dKZ;
    private final List<String> dLa;

    @Nullable
    private final List<String> dLb;

    @Nullable
    private final String fragment;
    private final String password;
    final int port;
    final String scheme;
    private final String url;
    private final String username;

    t(a aVar) {
        this.scheme = aVar.scheme;
        this.username = n(aVar.dLc, false);
        this.password = n(aVar.dLd, false);
        this.dKZ = aVar.dKZ;
        this.port = aVar.aCN();
        this.dLa = k(aVar.dLe, false);
        this.dLb = aVar.dLf != null ? k(aVar.dLf, true) : null;
        this.fragment = aVar.dLg != null ? n(aVar.dLg, false) : null;
        this.url = aVar.toString();
    }

    public URL aCz() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public URI aCA() {
        String string = aCM().aCO().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public String aCB() {
        return this.scheme;
    }

    public boolean aBN() {
        return this.scheme.equals("https");
    }

    public String aCC() {
        if (this.username.isEmpty()) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        return this.url.substring(length, okhttp3.internal.e.a(str, length, str.length(), ":@"));
    }

    public String aCD() {
        if (this.password.isEmpty()) {
            return "";
        }
        return this.url.substring(this.url.indexOf(58, this.scheme.length() + 3) + 1, this.url.indexOf(64));
    }

    public String aCE() {
        return this.dKZ;
    }

    public int aCF() {
        return this.port;
    }

    public static int og(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public String aCG() {
        int iIndexOf = this.url.indexOf(47, this.scheme.length() + 3);
        String str = this.url;
        return this.url.substring(iIndexOf, okhttp3.internal.e.a(str, iIndexOf, str.length(), "?#"));
    }

    static void a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public List<String> aCH() {
        int iIndexOf = this.url.indexOf(47, this.scheme.length() + 3);
        String str = this.url;
        int iA = okhttp3.internal.e.a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iA) {
            int i = iIndexOf + 1;
            int iA2 = okhttp3.internal.e.a(this.url, i, iA, '/');
            arrayList.add(this.url.substring(i, iA2));
            iIndexOf = iA2;
        }
        return arrayList;
    }

    @Nullable
    public String aCI() {
        if (this.dLb == null) {
            return null;
        }
        int iIndexOf = this.url.indexOf(63) + 1;
        String str = this.url;
        return this.url.substring(iIndexOf, okhttp3.internal.e.a(str, iIndexOf, str.length(), '#'));
    }

    static void b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static List<String> oh(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    public String aCJ() {
        if (this.dLb == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        b(sb, this.dLb);
        return sb.toString();
    }

    @Nullable
    public String aCK() {
        if (this.fragment == null) {
            return null;
        }
        return this.url.substring(this.url.indexOf(35) + 1);
    }

    public String aCL() {
        return oj("/...").om("").on("").aCP().toString();
    }

    @Nullable
    public t oi(String str) {
        a aVarOj = oj(str);
        if (aVarOj != null) {
            return aVarOj.aCP();
        }
        return null;
    }

    public a aCM() {
        a aVar = new a();
        aVar.scheme = this.scheme;
        aVar.dLc = aCC();
        aVar.dLd = aCD();
        aVar.dKZ = this.dKZ;
        aVar.port = this.port != og(this.scheme) ? this.port : -1;
        aVar.dLe.clear();
        aVar.dLe.addAll(aCH());
        aVar.op(aCI());
        aVar.dLg = aCK();
        return aVar;
    }

    @Nullable
    public a oj(String str) {
        try {
            return new a().b(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static t ok(String str) {
        return new a().b(null, str).aCP();
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof t) && ((t) obj).url.equals(this.url);
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public String toString() {
        return this.url;
    }

    public static final class a {

        @Nullable
        String dKZ;

        @Nullable
        List<String> dLf;

        @Nullable
        String dLg;

        @Nullable
        String scheme;
        String dLc = "";
        String dLd = "";
        int port = -1;
        final List<String> dLe = new ArrayList();

        public a() {
            this.dLe.add("");
        }

        public a ol(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.scheme = "http";
            } else if (str.equalsIgnoreCase("https")) {
                this.scheme = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        public a om(String str) {
            if (str == null) {
                throw new NullPointerException("username == null");
            }
            this.dLc = t.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a on(String str) {
            if (str == null) {
                throw new NullPointerException("password == null");
            }
            this.dLd = t.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a oo(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strR = r(str, 0, str.length());
            if (strR == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.dKZ = strR;
            return this;
        }

        public a ou(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.port = i;
            return this;
        }

        int aCN() {
            int i = this.port;
            return i != -1 ? i : t.og(this.scheme);
        }

        public a op(@Nullable String str) {
            this.dLf = str != null ? t.oh(t.a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        a aCO() {
            int size = this.dLe.size();
            for (int i = 0; i < size; i++) {
                this.dLe.set(i, t.a(this.dLe.get(i), "[]", true, true, false, true));
            }
            List<String> list = this.dLf;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = this.dLf.get(i2);
                    if (str != null) {
                        this.dLf.set(i2, t.a(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.dLg;
            if (str2 != null) {
                this.dLg = t.a(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public t aCP() {
            if (this.scheme == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.dKZ == null) {
                throw new IllegalStateException("host == null");
            }
            return new t(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.dLc.isEmpty() || !this.dLd.isEmpty()) {
                sb.append(this.dLc);
                if (!this.dLd.isEmpty()) {
                    sb.append(':');
                    sb.append(this.dLd);
                }
                sb.append('@');
            }
            String str2 = this.dKZ;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.dKZ);
                    sb.append(']');
                } else {
                    sb.append(this.dKZ);
                }
            }
            if (this.port != -1 || this.scheme != null) {
                int iACN = aCN();
                String str3 = this.scheme;
                if (str3 == null || iACN != t.og(str3)) {
                    sb.append(':');
                    sb.append(iACN);
                }
            }
            t.a(sb, this.dLe);
            if (this.dLf != null) {
                sb.append('?');
                t.b(sb, this.dLf);
            }
            if (this.dLg != null) {
                sb.append('#');
                sb.append(this.dLg);
            }
            return sb.toString();
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        a b(@Nullable t tVar, String str) {
            int iA;
            int i;
            int iT = okhttp3.internal.e.t(str, 0, str.length());
            int iU = okhttp3.internal.e.u(str, iT, str.length());
            int iO = o(str, iT, iU);
            if (iO != -1) {
                if (str.regionMatches(true, iT, "https:", 0, 6)) {
                    this.scheme = "https";
                    iT += 6;
                } else if (str.regionMatches(true, iT, "http:", 0, 5)) {
                    this.scheme = "http";
                    iT += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, iO) + "'");
                }
            } else if (tVar != null) {
                this.scheme = tVar.scheme;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int iP = p(str, iT, iU);
            char c = '#';
            if (iP >= 2 || tVar == null || !tVar.scheme.equals(this.scheme)) {
                int i2 = iT + iP;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iA = okhttp3.internal.e.a(str, i2, iU, "@/\\?#");
                    byte bCharAt = iA != iU ? str.charAt(iA) : (byte) -1;
                    if (bCharAt != -1 && bCharAt != c && bCharAt != 47 && bCharAt != 92) {
                        switch (bCharAt) {
                            case 63:
                                break;
                            case 64:
                                if (!z) {
                                    int iA2 = okhttp3.internal.e.a(str, i2, iA, ':');
                                    i = iA;
                                    String strA = t.a(str, i2, iA2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                    if (z2) {
                                        strA = this.dLc + "%40" + strA;
                                    }
                                    this.dLc = strA;
                                    if (iA2 != i) {
                                        this.dLd = t.a(str, iA2 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                        z = true;
                                    }
                                    z2 = true;
                                } else {
                                    i = iA;
                                    this.dLd += "%40" + t.a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                }
                                i2 = i + 1;
                                continue;
                                c = '#';
                                break;
                            default:
                                continue;
                                c = '#';
                                break;
                        }
                    }
                }
                int iQ = q(str, i2, iA);
                int i3 = iQ + 1;
                if (i3 < iA) {
                    this.dKZ = r(str, i2, iQ);
                    this.port = s(str, i3, iA);
                    if (this.port == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i3, iA) + '\"');
                    }
                } else {
                    this.dKZ = r(str, i2, iQ);
                    this.port = t.og(this.scheme);
                }
                if (this.dKZ == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i2, iQ) + '\"');
                }
                iT = iA;
            } else {
                this.dLc = tVar.aCC();
                this.dLd = tVar.aCD();
                this.dKZ = tVar.dKZ;
                this.port = tVar.port;
                this.dLe.clear();
                this.dLe.addAll(tVar.aCH());
                if (iT == iU || str.charAt(iT) == '#') {
                    op(tVar.aCI());
                }
            }
            int iA3 = okhttp3.internal.e.a(str, iT, iU, "?#");
            n(str, iT, iA3);
            if (iA3 < iU && str.charAt(iA3) == '?') {
                int iA4 = okhttp3.internal.e.a(str, iA3, iU, '#');
                this.dLf = t.oh(t.a(str, iA3 + 1, iA4, " \"'<>#", true, false, true, true, null));
                iA3 = iA4;
            }
            if (iA3 < iU && str.charAt(iA3) == '#') {
                this.dLg = t.a(str, 1 + iA3, iU, "", true, false, false, false, null);
            }
            return this;
        }

        private void n(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.dLe.clear();
                this.dLe.add("");
                i++;
            } else {
                List<String> list = this.dLe;
                list.set(list.size() - 1, "");
            }
            int i3 = i;
            while (i3 < i2) {
                int iA = okhttp3.internal.e.a(str, i3, i2, "/\\");
                boolean z = iA < i2;
                a(str, i3, iA, z, true);
                if (z) {
                    iA++;
                }
                i3 = iA;
            }
        }

        private void a(String str, int i, int i2, boolean z, boolean z2) {
            String strA = t.a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (oq(strA)) {
                return;
            }
            if (or(strA)) {
                aCQ();
                return;
            }
            List<String> list = this.dLe;
            if (list.get(list.size() - 1).isEmpty()) {
                List<String> list2 = this.dLe;
                list2.set(list2.size() - 1, strA);
            } else {
                this.dLe.add(strA);
            }
            if (z) {
                this.dLe.add("");
            }
        }

        private boolean oq(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean or(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void aCQ() {
            List<String> list = this.dLe;
            if (list.remove(list.size() - 1).isEmpty() && !this.dLe.isEmpty()) {
                List<String> list2 = this.dLe;
                list2.set(list2.size() - 1, "");
            } else {
                this.dLe.add("");
            }
        }

        private static int o(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
                return -1;
            }
            while (true) {
                i++;
                if (i >= i2) {
                    return -1;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                if (cCharAt2 == ':') {
                                    return i;
                                }
                                return -1;
                            }
                        }
                    }
                }
            }
        }

        private static int p(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private static int q(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static String r(String str, int i, int i2) {
            return okhttp3.internal.e.oC(t.b(str, i, i2, false));
        }

        private static int s(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(t.a(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException unused) {
                return -1;
            }
        }
    }

    static String n(String str, boolean z) {
        return b(str, 0, str.length(), z);
    }

    private List<String> k(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? n(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String b(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                b.c cVar = new b.c();
                cVar.x(str, i, i3);
                a(cVar, str, i3, i2, z);
                return cVar.aFO();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    static void a(b.c cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iDecodeHexDigit = okhttp3.internal.e.decodeHexDigit(str.charAt(i + 1));
                int iDecodeHexDigit2 = okhttp3.internal.e.decodeHexDigit(str.charAt(i3));
                if (iDecodeHexDigit != -1 && iDecodeHexDigit2 != -1) {
                    cVar.oY((iDecodeHexDigit << 4) + iDecodeHexDigit2);
                    i = i3;
                } else {
                    cVar.oO(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z) {
                cVar.oY(32);
            } else {
                cVar.oO(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static boolean m(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && okhttp3.internal.e.decodeHexDigit(str.charAt(i + 1)) != -1 && okhttp3.internal.e.decodeHexDigit(str.charAt(i3)) != -1;
    }

    static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || !z4)) {
                if (str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || m(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3))) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            b.c cVar = new b.c();
            cVar.x(str, i, iCharCount);
            a(cVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
            return cVar.aFO();
        }
        return str.substring(i, i2);
    }

    static void a(b.c cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        b.c cVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    cVar.oZ(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !m(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new b.c();
                    }
                    if (charset == null || charset.equals(okhttp3.internal.e.UTF_8)) {
                        cVar2.oO(iCodePointAt);
                    } else {
                        cVar2.a(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!cVar2.aFH()) {
                        int i3 = cVar2.readByte() & 255;
                        cVar.oY(37);
                        cVar.oY(bSY[(i3 >> 4) & 15]);
                        cVar.oY(bSY[i3 & 15]);
                    }
                } else {
                    cVar.oO(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
