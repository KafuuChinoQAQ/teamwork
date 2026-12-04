package org.a.b.b;

import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
class c implements org.a.a.c {
    Object dTb;
    Object dTc;
    Object[] dTd;
    org.a.a.a.InterfaceC0333a dTe;
    private org.a.b.a.a dTf;

    static class a implements org.a.a.a.InterfaceC0333a {
        org.a.a.d dTg;
        org.a.a.a.d dTh;
        private int id;
        String kind;

        public a(int i, String str, org.a.a.d dVar, org.a.a.a.d dVar2) {
            this.kind = str;
            this.dTg = dVar;
            this.dTh = dVar2;
            this.id = i;
        }

        public String getKind() {
            return this.kind;
        }

        public org.a.a.d aGB() {
            return this.dTg;
        }

        String a(h hVar) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(hVar.pe(getKind()));
            stringBuffer.append("(");
            stringBuffer.append(((f) aGB()).a(hVar));
            stringBuffer.append(")");
            return stringBuffer.toString();
        }

        @Override // org.a.a.a.InterfaceC0333a
        public final String toString() {
            return a(h.dTy);
        }
    }

    public c(org.a.a.a.InterfaceC0333a interfaceC0333a, Object obj, Object obj2, Object[] objArr) {
        this.dTe = interfaceC0333a;
        this.dTb = obj;
        this.dTc = obj2;
        this.dTd = objArr;
    }

    @Override // org.a.a.a
    public Object aGy() {
        return this.dTb;
    }

    @Override // org.a.a.a
    public Object getTarget() {
        return this.dTc;
    }

    @Override // org.a.a.a
    public Object[] aGz() {
        if (this.dTd == null) {
            this.dTd = new Object[0];
        }
        Object[] objArr = this.dTd;
        Object[] objArr2 = new Object[objArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        return objArr2;
    }

    public final String toString() {
        return this.dTe.toString();
    }

    @Override // org.a.a.c
    public void a(org.a.b.a.a aVar) {
        this.dTf = aVar;
    }

    @Override // org.a.a.c
    public Object aGA() throws Throwable {
        org.a.b.a.a aVar = this.dTf;
        if (aVar == null) {
            return null;
        }
        return aVar.run(aVar.getState());
    }

    @Override // org.a.a.c
    public Object r(Object[] objArr) throws Throwable {
        int i;
        org.a.b.a.a aVar = this.dTf;
        if (aVar == null) {
            return null;
        }
        int flags = aVar.getFlags();
        int i2 = 1048576 & flags;
        boolean z = (65536 & flags) != 0;
        int i3 = (flags & Message.MESSAGE_BASE) != 0 ? 1 : 0;
        int i4 = (flags & 256) != 0 ? 1 : 0;
        boolean z2 = (flags & 16) != 0;
        boolean z3 = (flags & 1) != 0;
        Object[] state = this.dTf.getState();
        int i5 = i3 + 0 + ((!z2 || z) ? 0 : 1);
        if (i3 == 0 || i4 == 0) {
            i = 0;
        } else {
            state[0] = objArr[0];
            i = 1;
        }
        if (z2 && z3) {
            if (z) {
                i = i4 + 1;
                state[0] = objArr[i4];
            } else {
                char c = (i3 == 0 || i4 == 0) ? (char) 0 : (char) 1;
                int i6 = (i3 == 0 || i4 == 0) ? 0 : 1;
                int i7 = (z2 && z3 && !z) ? 1 : 0;
                state[i3] = objArr[c];
                i = i6 + i7;
            }
        }
        for (int i8 = i; i8 < objArr.length; i8++) {
            state[(i8 - i) + i5] = objArr[i8];
        }
        return this.dTf.run(state);
    }
}
