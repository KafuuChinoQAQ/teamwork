package okhttp3.internal;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.ab;
import okhttp3.ad;
import okhttp3.s;
import okhttp3.t;
import okhttp3.v;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final Method dMR;
    private static final Pattern dMS;
    public static final byte[] dMD = new byte[0];
    public static final String[] dME = new String[0];
    public static final ad dMF = ad.b(null, dMD);
    public static final ab dMG = ab.a((v) null, dMD);
    private static final b.f dMH = b.f.pd("efbbbf");
    private static final b.f dMI = b.f.pd("feff");
    private static final b.f dMJ = b.f.pd("fffe");
    private static final b.f dMK = b.f.pd("0000ffff");
    private static final b.f dML = b.f.pd("ffff0000");
    public static final Charset UTF_8 = Charset.forName("UTF-8");
    public static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    private static final Charset dMM = Charset.forName("UTF-16BE");
    private static final Charset dMN = Charset.forName("UTF-16LE");
    private static final Charset dMO = Charset.forName("UTF-32BE");
    private static final Charset dMP = Charset.forName("UTF-32LE");
    public static final TimeZone dMQ = TimeZone.getTimeZone("GMT");
    public static final Comparator<String> aRm = new Comparator<String>() { // from class: okhttp3.internal.e.1
        @Override // java.util.Comparator
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    public static int decodeHexDigit(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return (c - 'A') + 10;
    }

    static {
        Method declaredMethod = null;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        dMR = declaredMethod;
        dMS = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static void a(Throwable th, Throwable th2) {
        Method method = dMR;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    public static void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static void b(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(b.v vVar, int i, TimeUnit timeUnit) {
        try {
            return b(vVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean b(b.v vVar, int i, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jAGg = vVar.aDS().aGf() ? vVar.aDS().aGg() - jNanoTime : Long.MAX_VALUE;
        vVar.aDS().cp(Math.min(jAGg, timeUnit.toNanos(i)) + jNanoTime);
        try {
            b.c cVar = new b.c();
            while (vVar.a(cVar, 8192L) != -1) {
                cVar.clear();
            }
            if (jAGg == Long.MAX_VALUE) {
                vVar.aDS().aGi();
            } else {
                vVar.aDS().cp(jNanoTime + jAGg);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jAGg == Long.MAX_VALUE) {
                vVar.aDS().aGi();
            } else {
                vVar.aDS().cp(jNanoTime + jAGg);
            }
            return false;
        } catch (Throwable th) {
            if (jAGg == Long.MAX_VALUE) {
                vVar.aDS().aGi();
            } else {
                vVar.aDS().cp(jNanoTime + jAGg);
            }
            throw th;
        }
    }

    public static <T> List<T> aZ(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <K, V> Map<K, V> W(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static <T> List<T> q(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory o(final String str, final boolean z) {
        return new ThreadFactory() { // from class: okhttp3.internal.e.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    public static String[] a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0) {
            return false;
        }
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String a(t tVar, boolean z) {
        String strACE;
        if (tVar.aCE().contains(Constants.COLON_SEPARATOR)) {
            strACE = "[" + tVar.aCE() + "]";
        } else {
            strACE = tVar.aCE();
        }
        if (!z && tVar.aCF() == t.og(tVar.aCB())) {
            return strACE;
        }
        return strACE + Constants.COLON_SEPARATOR + tVar.aCF();
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static String[] c(String[] strArr, String str) {
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    public static int t(String str, int i, int i2) {
        while (i < i2) {
            switch (str.charAt(i)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    i++;
                    break;
                default:
                    return i;
            }
        }
        return i2;
    }

    public static int u(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            switch (str.charAt(i3)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    break;
                default:
                    return i3 + 1;
            }
        }
        return i;
    }

    public static String v(String str, int i, int i2) {
        int iT = t(str, i, i2);
        return str.substring(iT, u(str, iT, i2));
    }

    public static int a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static String oC(String str) {
        InetAddress inetAddressW;
        if (str.contains(Constants.COLON_SEPARATOR)) {
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressW = w(str, 1, str.length() - 1);
            } else {
                inetAddressW = w(str, 0, str.length());
            }
            if (inetAddressW == null) {
                return null;
            }
            byte[] address = inetAddressW.getAddress();
            if (address.length == 16) {
                return C(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty() || oD(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    private static boolean oD(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static int oE(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    public static boolean oF(String str) {
        return dMS.matcher(str).matches();
    }

    public static String format(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset a(b.e eVar, Charset charset) throws IOException {
        if (eVar.a(0L, dMH)) {
            eVar.ck(dMH.size());
            return UTF_8;
        }
        if (eVar.a(0L, dMI)) {
            eVar.ck(dMI.size());
            return dMM;
        }
        if (eVar.a(0L, dMJ)) {
            eVar.ck(dMJ.size());
            return dMN;
        }
        if (eVar.a(0L, dMK)) {
            eVar.ck(dMK.size());
            return dMO;
        }
        if (!eVar.a(0L, dML)) {
            return charset;
        }
        eVar.ck(dML.size());
        return dMP;
    }

    public static int a(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(str + " < 0");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str + " too large.");
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str + " too small.");
    }

    public static AssertionError c(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d A[LOOP:1: B:31:0x0050->B:35:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0063 A[EDGE_INSN: B:62:0x0063->B:36:0x0063 BREAK  A[LOOP:1: B:31:0x0050->B:35:0x005d], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Nullable
    private static InetAddress w(String str, int i, int i2) {
        int i3;
        int i4;
        int iDecodeHexDigit;
        byte[] bArr = new byte[16];
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (i < i2) {
            if (i5 == bArr.length) {
                return null;
            }
            int i8 = i + 2;
            if (i8 <= i2 && str.regionMatches(i, "::", 0, 2)) {
                if (i6 != -1) {
                    return null;
                }
                i5 += 2;
                if (i8 == i2) {
                    i6 = i5;
                    break;
                }
                i6 = i5;
                i7 = i8;
                i = i7;
                i3 = 0;
                while (i < i2) {
                    iDecodeHexDigit = decodeHexDigit(str.charAt(i));
                    if (iDecodeHexDigit == -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iDecodeHexDigit;
                    i++;
                }
                i4 = i - i7;
                if (i4 != 0) {
                }
                return null;
            }
            if (i5 == 0) {
                i7 = i;
            } else {
                if (!str.regionMatches(i, Constants.COLON_SEPARATOR, 0, 1)) {
                    if (!str.regionMatches(i, ".", 0, 1) || !a(str, i7, i2, bArr, i5 - 2)) {
                        return null;
                    }
                    i5 += 2;
                    break;
                }
                i7 = i + 1;
            }
            i = i7;
            i3 = 0;
            while (i < i2) {
                iDecodeHexDigit = decodeHexDigit(str.charAt(i));
                if (iDecodeHexDigit == -1) {
                    break;
                }
                i3 = (i3 << 4) + iDecodeHexDigit;
                i++;
            }
            i4 = i - i7;
            if (i4 != 0 || i4 > 4) {
                return null;
            }
            int i9 = i5 + 1;
            bArr[i5] = (byte) ((i3 >>> 8) & 255);
            i5 = i9 + 1;
            bArr[i9] = (byte) (i3 & 255);
        }
        if (i5 != bArr.length) {
            if (i6 == -1) {
                return null;
            }
            int i10 = i5 - i6;
            System.arraycopy(bArr, i6, bArr, bArr.length - i10, i10);
            Arrays.fill(bArr, i6, (bArr.length - i5) + i6, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException unused) {
            throw new AssertionError();
        }
    }

    private static boolean a(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    private static String C(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i2 < bArr.length) {
            int i5 = i2;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i2;
            if (i6 > i4 && i6 >= 4) {
                i3 = i2;
                i4 = i6;
            }
            i2 = i5 + 2;
        }
        b.c cVar = new b.c();
        while (i < bArr.length) {
            if (i == i3) {
                cVar.oY(58);
                i += i4;
                if (i == 16) {
                    cVar.oY(58);
                }
            } else {
                if (i > 0) {
                    cVar.oY(58);
                }
                cVar.cn(((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
                i += 2;
            }
        }
        return cVar.aFO();
    }

    public static X509TrustManager aDQ() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            }
            return (X509TrustManager) trustManagers[0];
        } catch (GeneralSecurityException e) {
            throw c("No System TLS", e);
        }
    }

    public static s ba(List<okhttp3.internal.e.c> list) {
        s.a aVar = new s.a();
        for (okhttp3.internal.e.c cVar : list) {
            a.dMB.a(aVar, cVar.dPe.aFU(), cVar.dPf.aFU());
        }
        return aVar.aCy();
    }
}
