package org.a.b.b;

import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
class h {
    static h dTx = new h();
    static h dTy;
    static h dTz;
    boolean dTo = true;
    boolean dTp = true;
    boolean dTq = false;
    boolean dTr = false;
    boolean dTs = false;
    boolean dTt = true;
    boolean dTu = true;
    boolean dTv = true;
    int dTw;

    h() {
    }

    static {
        h hVar = dTx;
        hVar.dTo = true;
        hVar.dTp = false;
        hVar.dTq = false;
        hVar.dTr = false;
        hVar.dTs = true;
        hVar.dTt = false;
        hVar.dTu = false;
        hVar.dTw = 0;
        dTy = new h();
        h hVar2 = dTy;
        hVar2.dTo = true;
        hVar2.dTp = true;
        hVar2.dTq = false;
        hVar2.dTr = false;
        hVar2.dTs = false;
        dTx.dTw = 1;
        dTz = new h();
        h hVar3 = dTz;
        hVar3.dTo = false;
        hVar3.dTp = true;
        hVar3.dTq = false;
        hVar3.dTr = true;
        hVar3.dTs = false;
        hVar3.dTv = false;
        hVar3.dTw = 2;
    }

    String pe(String str) {
        int iLastIndexOf = str.lastIndexOf(45);
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    String ph(int i) {
        if (!this.dTr) {
            return "";
        }
        String string = Modifier.toString(i);
        if (string.length() == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(string);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }

    String pf(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    String b(Class cls, String str, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (!cls.isArray()) {
            if (z) {
                return pf(str).replace('$', '.');
            }
            return str.replace('$', '.');
        }
        Class<?> componentType = cls.getComponentType();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(b(componentType, componentType.getName(), z));
        stringBuffer.append("[]");
        return stringBuffer.toString();
    }

    public String A(Class cls) {
        return b(cls, cls.getName(), this.dTo);
    }

    public String f(Class cls, String str) {
        return b(cls, str, this.dTs);
    }

    public void a(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(A(clsArr[i]));
        }
    }

    public void b(StringBuffer stringBuffer, Class[] clsArr) {
        if (clsArr == null) {
            return;
        }
        if (!this.dTp) {
            if (clsArr.length == 0) {
                stringBuffer.append("()");
                return;
            } else {
                stringBuffer.append("(..)");
                return;
            }
        }
        stringBuffer.append("(");
        a(stringBuffer, clsArr);
        stringBuffer.append(")");
    }

    public void c(StringBuffer stringBuffer, Class[] clsArr) {
        if (!this.dTq || clsArr == null || clsArr.length == 0) {
            return;
        }
        stringBuffer.append(" throws ");
        a(stringBuffer, clsArr);
    }
}
