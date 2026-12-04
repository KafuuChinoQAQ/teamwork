package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    private final String[] dKX;

    s(a aVar) {
        this.dKX = (String[]) aVar.dKY.toArray(new String[aVar.dKY.size()]);
    }

    private s(String[] strArr) {
        this.dKX = strArr;
    }

    @Nullable
    public String get(String str) {
        return b(this.dKX, str);
    }

    public int size() {
        return this.dKX.length / 2;
    }

    public String os(int i) {
        return this.dKX[i * 2];
    }

    public String ot(int i) {
        return this.dKX[(i * 2) + 1];
    }

    public Set<String> aCv() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(os(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public List<String> oc(String str) {
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(os(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(ot(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public a aCw() {
        a aVar = new a();
        Collections.addAll(aVar.dKY, this.dKX);
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof s) && Arrays.equals(((s) obj).dKX, this.dKX);
    }

    public int hashCode() {
        return Arrays.hashCode(this.dKX);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(os(i));
            sb.append(": ");
            sb.append(ot(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public Map<String, List<String>> aCx() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            String lowerCase = os(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(ot(i));
        }
        return treeMap;
    }

    private static String b(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static s n(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        }
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            if (strArr2[i] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i] = strArr2[i].trim();
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str = strArr2[i2];
            String str2 = strArr2[i2 + 1];
            od(str);
            bt(str2, str);
        }
        return new s(strArr2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static void od(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(okhttp3.internal.e.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static void bt(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("value for name " + str2 + " == null");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(okhttp3.internal.e.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        final List<String> dKY = new ArrayList(20);

        a oe(String str) {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR, 1);
            if (iIndexOf != -1) {
                return bv(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
            }
            if (str.startsWith(Constants.COLON_SEPARATOR)) {
                return bv("", str.substring(1));
            }
            return bv("", str);
        }

        public a bu(String str, String str2) {
            s.od(str);
            s.bt(str2, str);
            return bv(str, str2);
        }

        a bv(String str, String str2) {
            this.dKY.add(str);
            this.dKY.add(str2.trim());
            return this;
        }

        public a of(String str) {
            int i = 0;
            while (i < this.dKY.size()) {
                if (str.equalsIgnoreCase(this.dKY.get(i))) {
                    this.dKY.remove(i);
                    this.dKY.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public a bw(String str, String str2) {
            s.od(str);
            s.bt(str2, str);
            of(str);
            bv(str, str2);
            return this;
        }

        public String get(String str) {
            for (int size = this.dKY.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.dKY.get(size))) {
                    return this.dKY.get(size + 1);
                }
            }
            return null;
        }

        public s aCy() {
            return new s(this);
        }
    }
}
