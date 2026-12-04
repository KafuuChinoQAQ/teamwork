package com.alipay.sdk.e;

import com.alipay.sdk.i.o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1160b = o.a(24);

    public c(boolean z) {
        this.f1159a = z;
    }

    public d a(b bVar, boolean z) {
        byte[] bArrA;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.a().getBytes();
        byte[] bytes2 = bVar.b().getBytes();
        if (z) {
            try {
                bytes2 = com.alipay.sdk.c.c.a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.f1159a) {
            bArrA = a(bytes, a(this.f1160b, com.alipay.sdk.a.a.c), a(this.f1160b, bytes2));
        } else {
            bArrA = a(bytes, bytes2);
        }
        return new d(z, bArrA);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public b a(d dVar) {
        ByteArrayInputStream byteArrayInputStream;
        String str;
        String str2;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(dVar.b());
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str = new String(bArr2);
                    try {
                        byte[] bArr3 = new byte[5];
                        byteArrayInputStream.read(bArr3);
                        int iA = a(new String(bArr3));
                        if (iA > 0) {
                            byte[] bArrB = new byte[iA];
                            byteArrayInputStream.read(bArrB);
                            if (this.f1159a) {
                                bArrB = b(this.f1160b, bArrB);
                            }
                            if (dVar.a()) {
                                bArrB = com.alipay.sdk.c.c.b(bArrB);
                            }
                            str2 = new String(bArrB);
                        } else {
                            str2 = null;
                        }
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        e = e;
                        com.alipay.sdk.i.d.a(e);
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        str2 = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayInputStream = null;
            str = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                byteArrayInputStream2.close();
            }
            throw th;
        }
        if (str == null && str2 == null) {
            return null;
        }
        return new b(str, str2);
    }

    private static byte[] a(String str, String str2) {
        return com.alipay.sdk.c.d.a(str, str2);
    }

    private static byte[] a(String str, byte[] bArr) {
        return com.alipay.sdk.c.e.a(str, bArr);
    }

    private static byte[] b(String str, byte[] bArr) {
        return com.alipay.sdk.c.e.b(str, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    private static byte[] a(byte[]... bArr) throws Throwable {
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        byte[] byteArray = null;
        if (bArr != null) {
            ?? length = bArr.length;
            try {
                if (length != 0) {
                    try {
                        length = new ByteArrayOutputStream();
                        try {
                            dataOutputStream2 = new DataOutputStream(length);
                            try {
                                for (byte[] bArr2 : bArr) {
                                    dataOutputStream2.write(a(bArr2.length).getBytes());
                                    dataOutputStream2.write(bArr2);
                                }
                                dataOutputStream2.flush();
                                byteArray = length.toByteArray();
                                try {
                                    length.close();
                                } catch (Exception unused) {
                                }
                            } catch (Exception e) {
                                e = e;
                                com.alipay.sdk.i.d.a(e);
                                if (length != 0) {
                                    try {
                                        length.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                if (dataOutputStream2 != null) {
                                }
                                return byteArray;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            dataOutputStream2 = null;
                        } catch (Throwable th) {
                            th = th;
                            dataOutputStream = null;
                            if (length != 0) {
                                try {
                                    length.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                    throw th;
                                } catch (Exception unused4) {
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        length = 0;
                        dataOutputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        length = 0;
                        dataOutputStream = null;
                    }
                    try {
                        dataOutputStream2.close();
                    } catch (Exception unused5) {
                    }
                    return byteArray;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    private static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    private static int a(String str) {
        return Integer.parseInt(str);
    }
}
