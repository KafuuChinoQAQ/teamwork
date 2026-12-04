package com.umeng.commonsdk.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ai f4113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final av f4114b;

    public m() {
        this(new ac.a());
    }

    public m(ak akVar) {
        this.f4114b = new av();
        this.f4113a = akVar.a(this.f4114b);
    }

    public void a(j jVar, byte[] bArr) throws p {
        try {
            this.f4114b.a(bArr);
            jVar.read(this.f4113a);
        } finally {
            this.f4114b.e();
            this.f4113a.B();
        }
    }

    public void a(j jVar, String str, String str2) throws p {
        try {
            try {
                a(jVar, str.getBytes(str2));
                this.f4113a.B();
            } catch (UnsupportedEncodingException unused) {
                throw new p("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.f4113a.B();
            throw th;
        }
    }

    public void a(j jVar, byte[] bArr, q qVar, q... qVarArr) throws p {
        try {
            try {
                if (j(bArr, qVar, qVarArr) != null) {
                    jVar.read(this.f4113a);
                }
                this.f4114b.e();
                this.f4113a.B();
            } catch (Exception e) {
                throw new p(e);
            }
        } catch (Throwable th) {
            this.f4114b.e();
            this.f4113a.B();
            throw th;
        }
    }

    public Boolean a(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Boolean) a((byte) 2, bArr, qVar, qVarArr);
    }

    public Byte b(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Byte) a((byte) 3, bArr, qVar, qVarArr);
    }

    public Double c(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Double) a((byte) 4, bArr, qVar, qVarArr);
    }

    public Short d(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Short) a((byte) 6, bArr, qVar, qVarArr);
    }

    public Integer e(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Integer) a((byte) 8, bArr, qVar, qVarArr);
    }

    public Long f(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (Long) a((byte) 10, bArr, qVar, qVarArr);
    }

    public String g(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (String) a((byte) 11, bArr, qVar, qVarArr);
    }

    public ByteBuffer h(byte[] bArr, q qVar, q... qVarArr) throws p {
        return (ByteBuffer) a((byte) 100, bArr, qVar, qVarArr);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Short i(byte[] bArr, q qVar, q... qVarArr) throws p {
        Short shValueOf;
        try {
            try {
                if (j(bArr, qVar, qVarArr) != null) {
                    this.f4113a.j();
                    shValueOf = Short.valueOf(this.f4113a.l().c);
                } else {
                    shValueOf = null;
                }
                this.f4114b.e();
                this.f4113a.B();
                return shValueOf;
            } catch (Exception e) {
                throw new p(e);
            }
        } catch (Throwable th) {
            this.f4114b.e();
            this.f4113a.B();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Object a(byte b2, byte[] bArr, q qVar, q... qVarArr) throws p {
        Object objValueOf;
        try {
            try {
                ad adVarJ = j(bArr, qVar, qVarArr);
                if (adVarJ == null) {
                    objValueOf = null;
                } else if (b2 != 6) {
                    if (b2 != 8) {
                        if (b2 != 100) {
                            switch (b2) {
                                case 2:
                                    if (adVarJ.f4072b != 2) {
                                        objValueOf = null;
                                    } else {
                                        objValueOf = Boolean.valueOf(this.f4113a.t());
                                    }
                                    break;
                                case 3:
                                    if (adVarJ.f4072b != 3) {
                                        objValueOf = null;
                                    } else {
                                        objValueOf = Byte.valueOf(this.f4113a.u());
                                    }
                                    break;
                                case 4:
                                    if (adVarJ.f4072b != 4) {
                                        objValueOf = null;
                                    } else {
                                        objValueOf = Double.valueOf(this.f4113a.y());
                                    }
                                    break;
                                default:
                                    switch (b2) {
                                        case 10:
                                            if (adVarJ.f4072b != 10) {
                                                objValueOf = null;
                                            } else {
                                                objValueOf = Long.valueOf(this.f4113a.x());
                                            }
                                            break;
                                        case 11:
                                            if (adVarJ.f4072b != 11) {
                                                objValueOf = null;
                                            } else {
                                                objValueOf = this.f4113a.z();
                                            }
                                            break;
                                        default:
                                            objValueOf = null;
                                            break;
                                    }
                                    break;
                            }
                        } else if (adVarJ.f4072b == 11) {
                            objValueOf = this.f4113a.A();
                        } else {
                            objValueOf = null;
                        }
                    } else if (adVarJ.f4072b == 8) {
                        objValueOf = Integer.valueOf(this.f4113a.w());
                    } else {
                        objValueOf = null;
                    }
                } else if (adVarJ.f4072b == 6) {
                    objValueOf = Short.valueOf(this.f4113a.v());
                } else {
                    objValueOf = null;
                }
                this.f4114b.e();
                this.f4113a.B();
                return objValueOf;
            } catch (Exception e) {
                throw new p(e);
            }
        } catch (Throwable th) {
            this.f4114b.e();
            this.f4113a.B();
            throw th;
        }
    }

    private ad j(byte[] bArr, q qVar, q... qVarArr) throws p {
        this.f4114b.a(bArr);
        q[] qVarArr2 = new q[qVarArr.length + 1];
        int i = 0;
        qVarArr2[0] = qVar;
        int i2 = 0;
        while (i2 < qVarArr.length) {
            int i3 = i2 + 1;
            qVarArr2[i3] = qVarArr[i2];
            i2 = i3;
        }
        this.f4113a.j();
        ad adVarL = null;
        while (i < qVarArr2.length) {
            adVarL = this.f4113a.l();
            if (adVarL.f4072b == 0 || adVarL.c > qVarArr2[i].a()) {
                return null;
            }
            if (adVarL.c != qVarArr2[i].a()) {
                al.a(this.f4113a, adVarL.f4072b);
                this.f4113a.m();
            } else {
                i++;
                if (i < qVarArr2.length) {
                    this.f4113a.j();
                }
            }
        }
        return adVarL;
    }

    public void a(j jVar, String str) throws p {
        a(jVar, str.getBytes());
    }
}
