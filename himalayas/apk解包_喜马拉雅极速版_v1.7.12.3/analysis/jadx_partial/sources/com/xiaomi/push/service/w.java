package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.Cif;
import com.xiaomi.push.da;
import com.xiaomi.push.ff;
import com.xiaomi.push.fm;
import com.xiaomi.push.fx;
import com.xiaomi.push.gd;
import com.xiaomi.push.hg;
import com.xiaomi.push.hv;
import com.xiaomi.push.ic;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import com.xiaomi.push.iw;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class w {
    static ff a(XMPushService xMPushService, byte[] bArr) {
        ic icVar = new ic();
        try {
            iq.a(icVar, bArr);
            return a(l.a((Context) xMPushService), xMPushService, icVar);
        } catch (iw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static ff a(k kVar, Context context, ic icVar) {
        try {
            ff ffVar = new ff();
            ffVar.a(5);
            ffVar.c(kVar.f938a);
            ffVar.b(a(icVar));
            ffVar.a("SECMSG", Message.MESSAGE);
            String str = kVar.f938a;
            icVar.f634a.f560a = str.substring(0, str.indexOf("@"));
            icVar.f634a.f564c = str.substring(str.indexOf("/") + 1);
            ffVar.a(iq.a(icVar), kVar.c);
            ffVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m17a("try send mi push message. packagename:" + icVar.f639b + " action:" + icVar.f632a);
            return ffVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static ic a(String str, String str2) {
        Cif cif = new Cif();
        cif.b(str2);
        cif.c("package uninstalled");
        cif.a(gd.i());
        cif.a(false);
        return a(str, str2, cif, hg.Notification);
    }

    static <T extends ir<T, ?>> ic a(String str, String str2, T t, hg hgVar) {
        byte[] bArrA = iq.a(t);
        ic icVar = new ic();
        hv hvVar = new hv();
        hvVar.f559a = 5L;
        hvVar.f560a = "fakeid";
        icVar.a(hvVar);
        icVar.a(ByteBuffer.wrap(bArrA));
        icVar.a(hgVar);
        icVar.b(true);
        icVar.b(str);
        icVar.a(false);
        icVar.a(str2);
        return icVar;
    }

    private static String a(ic icVar) {
        if (icVar.f633a != null && icVar.f633a.f550b != null) {
            String str = icVar.f633a.f550b.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return icVar.f639b;
    }

    static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    static void a(XMPushService xMPushService) {
        k kVarA = l.a(xMPushService.getApplicationContext());
        if (kVarA != null) {
            al.b bVarA = l.a(xMPushService.getApplicationContext()).a(xMPushService);
            a(xMPushService, bVarA);
            al.a().a(bVarA);
            bc.a(xMPushService).a(new x("GAID", 172800L, xMPushService, kVarA));
        }
    }

    static void a(XMPushService xMPushService, ic icVar) {
        da.a(icVar.b(), xMPushService.getApplicationContext(), icVar, -1);
        fm fmVarM527a = xMPushService.m527a();
        if (fmVarM527a == null) {
            throw new fx("try send msg while connection is null.");
        }
        if (!fmVarM527a.mo303a()) {
            throw new fx("Don't support XMPP connection.");
        }
        ff ffVarA = a(l.a((Context) xMPushService), xMPushService, icVar);
        if (ffVarA != null) {
            fmVarM527a.b(ffVarA);
        }
    }

    static void a(XMPushService xMPushService, al.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new y(xMPushService));
    }

    static void a(XMPushService xMPushService, String str, byte[] bArr) throws fx {
        da.a(str, xMPushService.getApplicationContext(), bArr);
        fm fmVarM527a = xMPushService.m527a();
        if (fmVarM527a == null) {
            throw new fx("try send msg while connection is null.");
        }
        if (!fmVarM527a.mo303a()) {
            throw new fx("Don't support XMPP connection.");
        }
        ff ffVarA = a(xMPushService, bArr);
        if (ffVarA != null) {
            fmVarM527a.b(ffVarA);
        } else {
            o.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
        }
    }
}
