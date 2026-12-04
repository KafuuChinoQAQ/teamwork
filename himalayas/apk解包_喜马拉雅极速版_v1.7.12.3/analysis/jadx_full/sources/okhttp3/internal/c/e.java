package okhttp3.internal.c;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import okhttp3.aa;
import okhttp3.ac;
import okhttp3.m;
import okhttp3.s;
import okhttp3.t;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private static final b.f dOx = b.f.pa("\"\\");
    private static final b.f dOy = b.f.pa("\t ,=");

    public static long j(ac acVar) {
        return d(acVar.aDu());
    }

    public static long d(s sVar) {
        return oN(sVar.get("Content-Length"));
    }

    private static long oN(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean a(ac acVar, s sVar, aa aaVar) {
        for (String str : l(acVar)) {
            if (!okhttp3.internal.e.e(sVar.oc(str), aaVar.ow(str))) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(ac acVar) {
        return e(acVar.aDu());
    }

    public static boolean e(s sVar) {
        return f(sVar).contains("*");
    }

    private static Set<String> l(ac acVar) {
        return f(acVar.aDu());
    }

    public static Set<String> f(s sVar) {
        Set<String> setEmptySet = Collections.emptySet();
        int size = sVar.size();
        Set<String> treeSet = setEmptySet;
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(sVar.os(i))) {
                String strOt = sVar.ot(i);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strOt.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    public static s m(ac acVar) {
        return b(acVar.aDG().aCa().aDu(), acVar.aDu());
    }

    public static s b(s sVar, s sVar2) {
        Set<String> setF = f(sVar2);
        if (setF.isEmpty()) {
            return new s.a().aCy();
        }
        s.a aVar = new s.a();
        int size = sVar.size();
        for (int i = 0; i < size; i++) {
            String strOs = sVar.os(i);
            if (setF.contains(strOs)) {
                aVar.bu(strOs, sVar.ot(i));
            }
        }
        return aVar.aCy();
    }

    public static void a(m mVar, t tVar, s sVar) {
        if (mVar == m.dKD) {
            return;
        }
        List<okhttp3.l> listA = okhttp3.l.a(tVar, sVar);
        if (listA.isEmpty()) {
            return;
        }
        mVar.a(tVar, listA);
    }

    public static boolean n(ac acVar) {
        if (acVar.aCa().aDt().equals("HEAD")) {
            return false;
        }
        int iADD = acVar.aDD();
        return (((iADD >= 100 && iADD < 200) || iADD == 204 || iADD == 304) && j(acVar) == -1 && !"chunked".equalsIgnoreCase(acVar.ov("Transfer-Encoding"))) ? false : true;
    }

    public static int i(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int A(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int B(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
