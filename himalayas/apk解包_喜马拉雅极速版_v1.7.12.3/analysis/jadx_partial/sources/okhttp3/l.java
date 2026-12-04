package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static final Pattern dKu = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern dKv = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern dKw = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern dKx = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    private final boolean dKA;
    private final boolean dKB;
    private final boolean dKC;
    private final long dKy;
    private final boolean dKz;
    private final String domain;
    private final String name;
    private final String path;
    private final String value;

    private l(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.name = str;
        this.value = str2;
        this.dKy = j;
        this.domain = str3;
        this.path = str4;
        this.dKz = z;
        this.dKA = z2;
        this.dKC = z3;
        this.dKB = z4;
    }

    public String name() {
        return this.name;
    }

    public String value() {
        return this.value;
    }

    private static boolean domainMatch(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !okhttp3.internal.e.oF(str);
    }

    @Nullable
    public static l a(t tVar, String str) {
        return a(System.currentTimeMillis(), tVar, str);
    }

    @Nullable
    static l a(long j, t tVar, String str) {
        long j2;
        l lVar;
        String str2;
        String strSubstring;
        int length = str.length();
        char c = ';';
        int iA = okhttp3.internal.e.a(str, 0, length, ';');
        char c2 = '=';
        int iA2 = okhttp3.internal.e.a(str, 0, iA, '=');
        if (iA2 == iA) {
            return null;
        }
        String strV = okhttp3.internal.e.v(str, 0, iA2);
        if (strV.isEmpty() || okhttp3.internal.e.oE(strV) != -1) {
            return null;
        }
        String strV2 = okhttp3.internal.e.v(str, iA2 + 1, iA);
        if (okhttp3.internal.e.oE(strV2) != -1) {
            return null;
        }
        int i = iA + 1;
        String strOb = null;
        String str3 = null;
        long jOa = -1;
        long jL = 253402300799999L;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        while (i < length) {
            int iA3 = okhttp3.internal.e.a(str, i, length, c);
            int iA4 = okhttp3.internal.e.a(str, i, iA3, c2);
            String strV3 = okhttp3.internal.e.v(str, i, iA4);
            String strV4 = iA4 < iA3 ? okhttp3.internal.e.v(str, iA4 + 1, iA3) : "";
            if (strV3.equalsIgnoreCase("expires")) {
                try {
                    jL = l(strV4, 0, strV4.length());
                    z4 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (strV3.equalsIgnoreCase("max-age")) {
                jOa = oa(strV4);
                z4 = true;
            } else if (strV3.equalsIgnoreCase("domain")) {
                strOb = ob(strV4);
                z3 = false;
            } else if (strV3.equalsIgnoreCase("path")) {
                str3 = strV4;
            } else if (strV3.equalsIgnoreCase("secure")) {
                z = true;
            } else if (strV3.equalsIgnoreCase("httponly")) {
                z2 = true;
            }
            i = iA3 + 1;
            c = ';';
            c2 = '=';
        }
        if (jOa == Long.MIN_VALUE) {
            j2 = Long.MIN_VALUE;
        } else if (jOa != -1) {
            long j3 = j + (jOa <= 9223372036854775L ? jOa * 1000 : Long.MAX_VALUE);
            j2 = (j3 < j || j3 > 253402300799999L) ? 253402300799999L : j3;
        } else {
            j2 = jL;
        }
        String strACE = tVar.aCE();
        if (strOb == null) {
            str2 = strACE;
            lVar = null;
        } else {
            if (!domainMatch(strACE, strOb)) {
                return null;
            }
            lVar = null;
            str2 = strOb;
        }
        if (strACE.length() != str2.length() && PublicSuffixDatabase.aFA().oX(str2) == null) {
            return lVar;
        }
        if (str3 == 0 || !str3.startsWith("/")) {
            String strACG = tVar.aCG();
            int iLastIndexOf = strACG.lastIndexOf(47);
            strSubstring = iLastIndexOf != 0 ? strACG.substring(0, iLastIndexOf) : "/";
        } else {
            strSubstring = str3;
        }
        return new l(strV, strV2, j2, str2, strSubstring, z, z2, z3, z4);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static long l(String str, int i, int i2) {
        int iA = a(str, i, i2, false);
        Matcher matcher = dKx.matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iIndexOf = -1;
        int i6 = -1;
        int i7 = -1;
        while (iA < i2) {
            int iA2 = a(str, iA + 1, i2, true);
            matcher.region(iA, iA2);
            if (i4 == -1 && matcher.usePattern(dKx).matches()) {
                int i8 = Integer.parseInt(matcher.group(1));
                int i9 = Integer.parseInt(matcher.group(2));
                i7 = Integer.parseInt(matcher.group(3));
                i6 = i9;
                i4 = i8;
            } else if (i5 == -1 && matcher.usePattern(dKw).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1 && matcher.usePattern(dKv).matches()) {
                iIndexOf = dKv.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
            } else if (i3 == -1 && matcher.usePattern(dKu).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
            }
            iA = a(str, iA2 + 1, i2, false);
        }
        if (i3 >= 70 && i3 <= 99) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 <= 69) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i5 < 1 || i5 > 31) {
            throw new IllegalArgumentException();
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException();
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(okhttp3.internal.e.dMQ);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    private static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static long oa(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    private static String ob(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strOC = okhttp3.internal.e.oC(str);
        if (strOC != null) {
            return strOC;
        }
        throw new IllegalArgumentException();
    }

    public static List<l> a(t tVar, s sVar) {
        List<String> listOc = sVar.oc("Set-Cookie");
        int size = listOc.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            l lVarA = a(tVar, listOc.get(i));
            if (lVarA != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVarA);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String toString() {
        return toString(false);
    }

    String toString(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append('=');
        sb.append(this.value);
        if (this.dKB) {
            if (this.dKy == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(okhttp3.internal.c.d.format(new Date(this.dKy)));
            }
        }
        if (!this.dKC) {
            sb.append("; domain=");
            if (z) {
                sb.append(".");
            }
            sb.append(this.domain);
        }
        sb.append("; path=");
        sb.append(this.path);
        if (this.dKz) {
            sb.append("; secure");
        }
        if (this.dKA) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.name.equals(this.name) && lVar.value.equals(this.value) && lVar.domain.equals(this.domain) && lVar.path.equals(this.path) && lVar.dKy == this.dKy && lVar.dKz == this.dKz && lVar.dKA == this.dKA && lVar.dKB == this.dKB && lVar.dKC == this.dKC;
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.path.hashCode()) * 31;
        long j = this.dKy;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.dKz ? 1 : 0)) * 31) + (!this.dKA ? 1 : 0)) * 31) + (!this.dKB ? 1 : 0)) * 31) + (!this.dKC ? 1 : 0);
    }
}
