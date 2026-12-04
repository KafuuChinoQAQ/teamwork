package com.cm.base.infoc.e;

import android.content.ContentValues;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f2524a;

    public static void a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            byteArrayOutputStream.write(b.a((Short) 0));
            return;
        }
        byte[] bArrA = a(str);
        if (bArrA == null || bArrA.length == 0) {
            byteArrayOutputStream.write(b.a((Short) 0));
        } else {
            byteArrayOutputStream.write(b.a(Short.valueOf((short) bArrA.length)));
            byteArrayOutputStream.write(bArrA);
        }
    }

    private static byte[] a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b(str);
        } catch (Exception e) {
            h.a(e);
            return null;
        }
    }

    private static byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return b.a((Short) 0);
        }
        try {
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] ^ 136);
            }
            return bytes;
        } catch (Exception e) {
            h.a(e);
            return b.a((Short) 0);
        }
    }

    public static byte[] a() {
        try {
            com.cm.base.infoc.c.b bVarWU = com.cm.base.infoc.a.wU();
            if (f2524a == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(b.a((Short) 1));
                a(byteArrayOutputStream, bVarWU.a());
                a(byteArrayOutputStream, bVarWU.b());
                byteArrayOutputStream.write(b.a(Short.valueOf(bVarWU.xb())));
                byteArrayOutputStream.write(b.a(Short.valueOf(bVarWU.xc())));
                a(byteArrayOutputStream, bVarWU.e());
                byteArrayOutputStream.write(b.a(bVarWU.f()));
                a(byteArrayOutputStream, bVarWU.g());
                a(byteArrayOutputStream, bVarWU.h());
                a(byteArrayOutputStream, bVarWU.i());
                a(byteArrayOutputStream, bVarWU.j());
                a(byteArrayOutputStream, bVarWU.k());
                a(byteArrayOutputStream, bVarWU.l());
                a(byteArrayOutputStream, bVarWU.m());
                byteArrayOutputStream.write(b.f(bVarWU.xd()));
                byteArrayOutputStream.write(b.a(Short.valueOf(bVarWU.xe())));
                a(byteArrayOutputStream, bVarWU.p());
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                f2524a = byteArrayOutputStream.toByteArray();
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byteArrayOutputStream2.write(f2524a);
            byteArrayOutputStream2.write(b.a(bVarWU.q()));
            a(byteArrayOutputStream2, bVarWU.r());
            return byteArrayOutputStream2.toByteArray();
        } catch (IOException e) {
            h.a(e);
            return new byte[0];
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    public static byte[] a(com.cm.base.infoc.c.d dVar, ContentValues contentValues) {
        byte[] bArrA;
        boolean zBooleanValue;
        if (dVar == null || contentValues == null) {
            h.b("serializeData error : datFileItem == null || contentValues == null");
            return null;
        }
        if (dVar.f2512b == -1) {
            String[] strArrSplit = dVar.f2511a.split(" ");
            String str = strArrSplit[0];
            if (!TextUtils.isEmpty(str) && str.contains(Constants.COLON_SEPARATOR)) {
                String[] strArrSplit2 = str.split(Constants.COLON_SEPARATOR);
                h.a("====================解析数据==============   " + strArrSplit2[0]);
                dVar.f2512b = Integer.parseInt(strArrSplit2[1]);
            }
            int length = strArrSplit.length;
            if (length > 1) {
                ArrayList arrayList = new ArrayList();
                for (int i = 1; i < length; i++) {
                    String str2 = strArrSplit[i];
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList.add(str2);
                    }
                }
                dVar.c = arrayList;
            }
            dVar.f2511a = null;
        }
        List<String> list = dVar.c;
        int size = list.size();
        int size2 = contentValues.size();
        if (size > size2) {
            h.b(dVar.d + "埋点表中,kfmt.dat文件中字段长度和传入数据长度不同， .dat文件中该埋点长度是：" + size + " ,传入数据长度是：" + size2);
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((size - 1) / 8) + 1];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                String str3 = list.get(i3);
                if (str3.contains(Constants.COLON_SEPARATOR)) {
                    String[] strArrSplit3 = str3.split(Constants.COLON_SEPARATOR);
                    String str4 = strArrSplit3[0];
                    String str5 = strArrSplit3[1];
                    try {
                        switch (str5) {
                            case "int":
                                byteArrayOutputStream.write(b.a((int) contentValues.getAsLong(str4).longValue()));
                                break;
                            case "int64":
                                byteArrayOutputStream.write(b.B(contentValues.getAsLong(str4).longValue()));
                                break;
                            case "string":
                                a(byteArrayOutputStream, contentValues.getAsString(str4));
                                break;
                            case "short":
                                byteArrayOutputStream.write(b.a(Short.valueOf((short) contentValues.getAsInteger(str4).intValue())));
                                break;
                            case "binary":
                                try {
                                    bArrA = contentValues.getAsByteArray(str4);
                                    if (bArrA == null) {
                                        bArrA = b.a(contentValues.getAsString(str4));
                                    }
                                    break;
                                } catch (Exception unused) {
                                    bArrA = b.a(contentValues.getAsString(str4));
                                }
                                if (bArrA == null || bArrA.length == 0) {
                                    byteArrayOutputStream.write(b.a((Short) 0));
                                    break;
                                } else {
                                    byteArrayOutputStream.write(b.a(Short.valueOf((short) bArrA.length)));
                                    byteArrayOutputStream.write(bArrA);
                                    break;
                                }
                                break;
                            case "byte":
                                byteArrayOutputStream.write((byte) contentValues.getAsShort(str4).shortValue());
                                break;
                            case "bit":
                                Object obj = contentValues.get(str4);
                                try {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    break;
                                } catch (ClassCastException unused2) {
                                    if (str5 instanceof CharSequence) {
                                        zBooleanValue = Boolean.valueOf(obj.toString().trim()).booleanValue() || "1".equals(obj.toString().trim());
                                    } else {
                                        zBooleanValue = (obj instanceof Number) && ((Number) obj).intValue() != 0;
                                    }
                                }
                                if (zBooleanValue) {
                                    bArr[i2 / 8] = (byte) (bArr[i2 / 8] | (1 << (i2 % 8)));
                                }
                                i2++;
                                break;
                        }
                    } catch (Exception unused3) {
                        h.b(dVar.d + "埋点表中 " + str4 + "字段类型错误，请对照kfmt.dat文件中修改相应类型");
                        try {
                            byteArrayOutputStream.write(b.a((Short) 0));
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            } catch (IOException e2) {
                h.a(e2);
            }
        }
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream2.write(b.a(Short.valueOf((short) dVar.f2512b)));
            if (i2 > 0) {
                byteArrayOutputStream2.write(Arrays.copyOf(bArr, ((i2 - 1) / 8) + 1));
            }
            byteArrayOutputStream2.write(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream2.flush();
            byteArrayOutputStream2.close();
        } catch (IOException e3) {
            h.a(e3);
        }
        return byteArrayOutputStream2.toByteArray();
    }
}
