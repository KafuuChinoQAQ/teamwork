package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hv;
import com.xiaomi.push.hw;
import com.xiaomi.push.hx;
import com.xiaomi.push.ib;
import com.xiaomi.push.ic;
import com.xiaomi.push.ih;
import com.xiaomi.push.ii;
import com.xiaomi.push.ij;
import com.xiaomi.push.il;
import com.xiaomi.push.in;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ar {
    protected static <T extends ir<T, ?>> ic a(Context context, T t, hg hgVar) {
        return a(context, t, hgVar, !hgVar.equals(hg.Registration), context.getPackageName(), d.m55a(context).m56a());
    }

    protected static <T extends ir<T, ?>> ic a(Context context, T t, hg hgVar, boolean z, String str, String str2) {
        String str3;
        byte[] bArrA = iq.a(t);
        if (bArrA != null) {
            ic icVar = new ic();
            if (z) {
                String strD = d.m55a(context).d();
                if (TextUtils.isEmpty(strD)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        bArrA = com.xiaomi.push.h.b(com.xiaomi.push.av.a(strD), bArrA);
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
                    }
                }
            }
            hv hvVar = new hv();
            hvVar.f559a = 5L;
            hvVar.f560a = "fakeid";
            icVar.a(hvVar);
            icVar.a(ByteBuffer.wrap(bArrA));
            icVar.a(hgVar);
            icVar.b(true);
            icVar.b(str);
            icVar.a(z);
            icVar.a(str2);
            return icVar;
        }
        str3 = "invoke convertThriftObjectToBytes method, return null.";
        com.xiaomi.channel.commonutils.logger.b.m17a(str3);
        return null;
    }

    public static ir a(Context context, ic icVar) {
        byte[] bArrM434a;
        if (icVar.m436b()) {
            try {
                bArrM434a = com.xiaomi.push.h.a(com.xiaomi.push.av.a(d.m55a(context).d()), icVar.m434a());
            } catch (Exception e) {
                throw new v("the aes decrypt failed.", e);
            }
        } else {
            bArrM434a = icVar.m434a();
        }
        ir irVarA = a(icVar.a(), icVar.f640b);
        if (irVarA != null) {
            iq.a(irVarA, bArrM434a);
        }
        return irVarA;
    }

    private static ir a(hg hgVar, boolean z) {
        switch (as.f4430a[hgVar.ordinal()]) {
            case 1:
                return new ih();
            case 2:
                return new in();
            case 3:
                return new il();
            case 4:
                return new ip();
            case 5:
                return new ij();
            case 6:
                return new hw();
            case 7:
                return new ib();
            case 8:
                return new ii();
            case 9:
                if (z) {
                    return new Cif();
                }
                hx hxVar = new hx();
                hxVar.a(true);
                return hxVar;
            case 10:
                return new ib();
            default:
                return null;
        }
    }
}
