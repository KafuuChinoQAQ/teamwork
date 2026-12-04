package org.a.b.b;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends d implements org.a.a.a.a {
    Class[] dST;
    String[] dSU;
    Class[] dSV;

    a(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2) {
        super(i, str, cls);
        this.dST = clsArr;
        this.dSU = strArr;
        this.dSV = clsArr2;
    }

    public Class[] getParameterTypes() {
        if (this.dST == null) {
            this.dST = pg(3);
        }
        return this.dST;
    }

    public Class[] getExceptionTypes() {
        if (this.dSV == null) {
            this.dSV = pg(5);
        }
        return this.dSV;
    }
}
