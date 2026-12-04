package org.a.b.b;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
abstract class f implements org.a.a.d {
    private static boolean useCache = true;
    int aRa;
    ClassLoader dSX = null;
    String dTi;
    Class dTj;
    a dTk;
    private String dTl;
    String name;
    static String[] dME = new String[0];
    static Class[] bvp = new Class[0];

    private interface a {
        void S(int i, String str);

        String hQ(int i);
    }

    protected abstract String b(h hVar);

    f(int i, String str, Class cls) {
        this.aRa = -1;
        this.aRa = i;
        this.name = str;
        this.dTj = cls;
    }

    String a(h hVar) {
        String strB;
        if (useCache) {
            a aVar = this.dTk;
            if (aVar == null) {
                try {
                    this.dTk = new b();
                } catch (Throwable unused) {
                    useCache = false;
                }
                strB = null;
            } else {
                strB = aVar.hQ(hVar.dTw);
            }
        } else {
            strB = null;
        }
        if (strB == null) {
            strB = b(hVar);
        }
        if (useCache) {
            this.dTk.S(hVar.dTw, strB);
        }
        return strB;
    }

    public final String toString() {
        return a(h.dTy);
    }

    public int getModifiers() {
        if (this.aRa == -1) {
            this.aRa = pe(0);
        }
        return this.aRa;
    }

    public String getName() {
        if (this.name == null) {
            this.name = pd(1);
        }
        return this.name;
    }

    public Class aGC() {
        if (this.dTj == null) {
            this.dTj = pf(2);
        }
        return this.dTj;
    }

    public String aGD() {
        if (this.dTi == null) {
            this.dTi = aGC().getName();
        }
        return this.dTi;
    }

    private ClassLoader aGE() {
        if (this.dSX == null) {
            this.dSX = getClass().getClassLoader();
        }
        return this.dSX;
    }

    String pd(int i) {
        int iIndexOf = this.dTl.indexOf(45);
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i <= 0) {
                break;
            }
            i2 = iIndexOf + 1;
            iIndexOf = this.dTl.indexOf(45, i2);
            i = i3;
        }
        if (iIndexOf == -1) {
            iIndexOf = this.dTl.length();
        }
        return this.dTl.substring(i2, iIndexOf);
    }

    int pe(int i) {
        return Integer.parseInt(pd(i), 16);
    }

    Class pf(int i) {
        return org.a.b.b.b.a(pd(i), aGE());
    }

    Class[] pg(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(pd(i), Constants.COLON_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[iCountTokens];
        for (int i2 = 0; i2 < iCountTokens; i2++) {
            clsArr[i2] = org.a.b.b.b.a(stringTokenizer.nextToken(), aGE());
        }
        return clsArr;
    }

    private static final class b implements a {
        private SoftReference dTm;

        public b() {
            aGG();
        }

        @Override // org.a.b.b.f.a
        public String hQ(int i) {
            String[] strArrAGF = aGF();
            if (strArrAGF == null) {
                return null;
            }
            return strArrAGF[i];
        }

        @Override // org.a.b.b.f.a
        public void S(int i, String str) {
            String[] strArrAGF = aGF();
            if (strArrAGF == null) {
                strArrAGF = aGG();
            }
            strArrAGF[i] = str;
        }

        private String[] aGF() {
            return (String[]) this.dTm.get();
        }

        private String[] aGG() {
            String[] strArr = new String[3];
            this.dTm = new SoftReference(strArr);
            return strArr;
        }
    }
}
