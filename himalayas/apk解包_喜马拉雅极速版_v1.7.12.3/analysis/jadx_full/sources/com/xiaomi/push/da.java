package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class da {
    public static int a(Context context, int i) {
        int iA = gr.a(context);
        if (-1 == iA) {
            return -1;
        }
        return (i * (iA == 0 ? 13 : 11)) / 10;
    }

    public static int a(hg hgVar) {
        return eu.a(hgVar.a());
    }

    public static int a(ir irVar, hg hgVar) {
        int iA;
        switch (db.f4573a[hgVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return eu.a(hgVar.a());
            case 11:
                iA = eu.a(hgVar.a());
                if (irVar != null) {
                    try {
                        if (irVar instanceof hx) {
                            String str = ((hx) irVar).f596d;
                            if (!TextUtils.isEmpty(str) && eu.a(eu.m281a(str)) != -1) {
                                iA = eu.a(eu.m281a(str));
                            }
                        } else if (irVar instanceof Cif) {
                            String str2 = ((Cif) irVar).f656d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (eu.a(eu.m281a(str2)) != -1) {
                                    iA = eu.a(eu.m281a(str2));
                                }
                                if (hq.UploadTinyData.equals(eu.m281a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Notification type error");
                        return iA;
                    }
                }
                break;
            case 12:
                iA = eu.a(hgVar.a());
                if (irVar != null) {
                    try {
                        if (irVar instanceof ib) {
                            String strA = ((ib) irVar).a();
                            if (!TextUtils.isEmpty(strA) && fa.a(strA) != -1) {
                                iA = fa.a(strA);
                            }
                        } else if (irVar instanceof ia) {
                            String strA2 = ((ia) irVar).a();
                            if (!TextUtils.isEmpty(strA2) && fa.a(strA2) != -1) {
                                return fa.a(strA2);
                            }
                        }
                    } catch (Exception unused2) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Command type error");
                    }
                }
                break;
            default:
                return -1;
        }
        return iA;
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int iA = a(context, i2);
        if (i != eu.a(hq.UploadTinyData)) {
            ev.a(context.getApplicationContext()).a(str, i, 1L, iA);
        }
    }

    public static void a(String str, Context context, ic icVar, int i) {
        hg hgVarA;
        if (context == null || icVar == null || (hgVarA = icVar.a()) == null) {
            return;
        }
        int iA = a(hgVarA);
        if (i <= 0) {
            byte[] bArrA = iq.a(icVar);
            i = bArrA != null ? bArrA.length : 0;
        }
        a(str, context, iA, i);
    }

    public static void a(String str, Context context, ir irVar, hg hgVar, int i) {
        a(str, context, a(irVar, hgVar), i);
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        ic icVar = new ic();
        try {
            iq.a(icVar, bArr);
            a(str, context, icVar, bArr.length);
        } catch (iw unused) {
            com.xiaomi.channel.commonutils.logger.b.m17a("fail to convert bytes to container");
        }
    }
}
