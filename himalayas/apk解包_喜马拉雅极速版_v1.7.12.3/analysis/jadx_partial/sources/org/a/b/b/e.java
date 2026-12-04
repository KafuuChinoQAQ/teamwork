package org.a.b.b;

/* JADX INFO: loaded from: classes.dex */
class e extends a implements org.a.a.a.c {
    Class dRK;

    e(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        super(i, str, cls, clsArr, strArr, clsArr2);
        this.dRK = cls2;
    }

    public Class getReturnType() {
        if (this.dRK == null) {
            this.dRK = pf(6);
        }
        return this.dRK;
    }

    @Override // org.a.b.b.f
    protected String b(h hVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(hVar.ph(getModifiers()));
        if (hVar.dTp) {
            stringBuffer.append(hVar.A(getReturnType()));
        }
        if (hVar.dTp) {
            stringBuffer.append(" ");
        }
        stringBuffer.append(hVar.f(aGC(), aGD()));
        stringBuffer.append(".");
        stringBuffer.append(getName());
        hVar.b(stringBuffer, getParameterTypes());
        hVar.c(stringBuffer, getExceptionTypes());
        return stringBuffer.toString();
    }
}
