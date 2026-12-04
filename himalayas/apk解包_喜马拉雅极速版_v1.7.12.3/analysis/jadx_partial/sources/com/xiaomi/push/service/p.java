package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.xiaomi.push.Cif;
import com.xiaomi.push.da;
import com.xiaomi.push.ev;
import com.xiaomi.push.ff;
import com.xiaomi.push.fx;
import com.xiaomi.push.ga;
import com.xiaomi.push.gc;
import com.xiaomi.push.gd;
import com.xiaomi.push.gr;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import com.xiaomi.push.hw;
import com.xiaomi.push.ic;
import com.xiaomi.push.iq;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static Intent a(byte[] bArr, long j) {
        ic icVarA = a(bArr);
        if (icVarA == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(icVarA.f639b);
        return intent;
    }

    public static ic a(Context context, ic icVar) {
        hw hwVar = new hw();
        hwVar.b(icVar.m429a());
        ht htVarM428a = icVar.m428a();
        if (htVarM428a != null) {
            hwVar.a(htVarM428a.m393a());
            hwVar.a(htVarM428a.m391a());
            if (!TextUtils.isEmpty(htVarM428a.m398b())) {
                hwVar.c(htVarM428a.m398b());
            }
        }
        hwVar.a(iq.a(context, icVar));
        ic icVarA = w.a(icVar.b(), icVar.m429a(), hwVar, hg.AckMessage);
        ht htVarM392a = icVar.m428a().m392a();
        htVarM392a.a("mat", Long.toString(System.currentTimeMillis()));
        icVarA.a(htVarM392a);
        return icVarA;
    }

    public static ic a(byte[] bArr) {
        ic icVar = new ic();
        try {
            iq.a(icVar, bArr);
            return icVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    private static void a(XMPushService xMPushService, ic icVar) {
        xMPushService.a(new q(4, xMPushService, icVar));
    }

    private static void a(XMPushService xMPushService, ic icVar, String str) {
        xMPushService.a(new u(4, xMPushService, icVar, str));
    }

    private static void a(XMPushService xMPushService, ic icVar, String str, String str2) {
        xMPushService.a(new v(4, xMPushService, icVar, str, str2));
    }

    public static void a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) {
        ev evVarA;
        String strB;
        String strB2;
        String strM393a;
        int i;
        String str2;
        ev evVarA2;
        String strB3;
        String strB4;
        String strM393a2;
        String str3;
        boolean zA;
        ic icVarA = a(bArr);
        ht htVarM428a = icVarA.m428a();
        String strM393a3 = null;
        if (bArr != null) {
            da.a(icVarA.b(), xMPushService.getApplicationContext(), null, icVarA.a(), bArr.length);
        }
        if (c(icVarA) && a(xMPushService, str)) {
            if (z.e(icVarA)) {
                ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "old message received by new SDK.");
            }
            c(xMPushService, icVarA);
            return;
        }
        if (a(icVarA) && !a(xMPushService, str) && !b(icVarA)) {
            if (z.e(icVarA)) {
                ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "new message received by old SDK.");
            }
            d(xMPushService, icVarA);
            return;
        }
        if ((!z.m582a(icVarA) || !com.xiaomi.push.g.m325b((Context) xMPushService, icVarA.f639b)) && !a(xMPushService, intent)) {
            if (!com.xiaomi.push.g.m325b((Context) xMPushService, icVarA.f639b)) {
                if (z.e(icVarA)) {
                    ev.a(xMPushService.getApplicationContext()).b(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "receive a message, but the package is removed.");
                }
                a(xMPushService, icVarA);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m17a("receive a mipush message, we can see the app, but we can't see the receiver.");
                if (z.e(icVarA)) {
                    ev.a(xMPushService.getApplicationContext()).b(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "receive a mipush message, we can see the app, but we can't see the receiver.");
                    return;
                }
                return;
            }
        }
        if (hg.Registration == icVarA.a()) {
            String strB5 = icVarA.b();
            SharedPreferences.Editor editorEdit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
            editorEdit.putString(strB5, icVarA.f635a);
            editorEdit.commit();
            ev.a(xMPushService.getApplicationContext()).a(strB5, "E100003", htVarM428a.m393a(), 6003, "receive a register message");
            if (!TextUtils.isEmpty(htVarM428a.m393a())) {
                intent.putExtra("messageId", htVarM428a.m393a());
                intent.putExtra("eventMessageType", 6000);
            }
        }
        if (z.c(icVarA)) {
            ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), CommonCode.StatusCode.API_CLIENT_EXPIRED, System.currentTimeMillis(), "receive notification message ");
            if (!TextUtils.isEmpty(htVarM428a.m393a())) {
                intent.putExtra("messageId", htVarM428a.m393a());
                intent.putExtra("eventMessageType", 1000);
            }
        }
        if (z.m587b(icVarA)) {
            ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), 2001, System.currentTimeMillis(), "receive passThrough message");
            if (!TextUtils.isEmpty(htVarM428a.m393a())) {
                intent.putExtra("messageId", htVarM428a.m393a());
                intent.putExtra("eventMessageType", 2000);
            }
        }
        if (z.m582a(icVarA)) {
            ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), com.ximalaya.ting.android.hybridview.b.a.cHt, System.currentTimeMillis(), "receive business message");
            if (!TextUtils.isEmpty(htVarM428a.m393a())) {
                intent.putExtra("messageId", htVarM428a.m393a());
                intent.putExtra("eventMessageType", 3000);
            }
        }
        if (htVarM428a != null && !TextUtils.isEmpty(htVarM428a.m401c()) && !TextUtils.isEmpty(htVarM428a.d()) && htVarM428a.f548b != 1 && (z.m584a(htVarM428a.m394a()) || !z.m581a((Context) xMPushService, icVarA.f639b))) {
            if (htVarM428a != null) {
                strM393a3 = htVarM428a.f546a != null ? htVarM428a.f546a.get("jobkey") : null;
                if (TextUtils.isEmpty(strM393a3)) {
                    strM393a3 = htVarM428a.m393a();
                }
                zA = ab.a(xMPushService, icVarA.f639b, strM393a3);
            } else {
                zA = false;
            }
            if (zA) {
                ev.a(xMPushService.getApplicationContext()).c(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "drop a duplicate message");
                com.xiaomi.channel.commonutils.logger.b.m17a("drop a duplicate message, key=" + strM393a3);
            } else {
                z.c cVarM578a = z.m578a((Context) xMPushService, icVarA, bArr);
                if (cVarM578a.f4956a > 0 && !TextUtils.isEmpty(cVarM578a.f964a)) {
                    gr.a(xMPushService, cVarM578a.f964a, cVarM578a.f4956a, true, false, System.currentTimeMillis());
                }
                if (!z.m582a(icVarA)) {
                    Intent intent2 = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
                    intent2.putExtra("mipush_payload", bArr);
                    intent2.setPackage(icVarA.f639b);
                    try {
                        List<ResolveInfo> listQueryBroadcastReceivers = xMPushService.getPackageManager().queryBroadcastReceivers(intent2, 0);
                        if (listQueryBroadcastReceivers != null && !listQueryBroadcastReceivers.isEmpty()) {
                            xMPushService.sendBroadcast(intent2, w.a(icVarA.f639b));
                        }
                    } catch (Exception e) {
                        xMPushService.sendBroadcast(intent2, w.a(icVarA.f639b));
                        ev.a(xMPushService.getApplicationContext()).b(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), e.getMessage());
                    }
                }
            }
            b(xMPushService, icVarA);
        } else if ("com.xiaomi.xmsf".contains(icVarA.f639b) && !icVarA.m436b() && htVarM428a != null && htVarM428a.m394a() != null && htVarM428a.m394a().containsKey("ab")) {
            b(xMPushService, icVarA);
            com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + htVarM428a.m393a());
        } else if (a(xMPushService, str, icVarA, htVarM428a)) {
            if (htVarM428a != null && !TextUtils.isEmpty(htVarM428a.m393a())) {
                if (z.m587b(icVarA)) {
                    evVarA = ev.a(xMPushService.getApplicationContext());
                    strB = icVarA.b();
                    strB2 = z.b(icVarA);
                    strM393a = htVarM428a.m393a();
                    i = 2002;
                    str2 = "try send passThrough message Broadcast";
                } else {
                    if (z.m582a(icVarA)) {
                        evVarA2 = ev.a(xMPushService.getApplicationContext());
                        strB3 = icVarA.b();
                        strB4 = z.b(icVarA);
                        strM393a2 = htVarM428a.m393a();
                        str3 = "try show awake message , but it don't show in foreground";
                    } else if (z.c(icVarA)) {
                        evVarA2 = ev.a(xMPushService.getApplicationContext());
                        strB3 = icVarA.b();
                        strB4 = z.b(icVarA);
                        strM393a2 = htVarM428a.m393a();
                        str3 = "try show notification message , but it don't show in foreground";
                    } else if (z.d(icVarA)) {
                        evVarA = ev.a(xMPushService.getApplicationContext());
                        strB = icVarA.b();
                        strB2 = "E100003";
                        strM393a = htVarM428a.m393a();
                        i = 6004;
                        str2 = "try send register broadcast";
                    }
                    evVarA2.a(strB3, strB4, strM393a2, str3);
                }
                evVarA.a(strB, strB2, strM393a, i, str2);
            }
            xMPushService.sendBroadcast(intent, w.a(icVarA.f639b));
        } else {
            ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "passThough message: not permit to send broadcast ");
        }
        if (icVarA.a() != hg.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
            return;
        }
        xMPushService.stopSelf();
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> mapM394a;
        ic icVarA = a(bArr);
        if (icVarA == null) {
            return;
        }
        if (TextUtils.isEmpty(icVarA.f639b)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("receive a mipush message without package name");
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Intent intentA = a(bArr, lValueOf.longValue());
        String strA = z.a(icVarA);
        gr.a(xMPushService, strA, j, true, true, System.currentTimeMillis());
        ht htVarM428a = icVarA.m428a();
        if (htVarM428a != null) {
            htVarM428a.a("mrt", Long.toString(lValueOf.longValue()));
        }
        if (hg.SendMessage == icVarA.a() && m.a(xMPushService).m574a(icVarA.f639b) && !z.m582a(icVarA)) {
            String strM393a = "";
            if (htVarM428a != null) {
                strM393a = htVarM428a.m393a();
                if (z.e(icVarA)) {
                    ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), strM393a, "Drop a message for unregistered");
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("Drop a message for unregistered, msgid=" + strM393a);
            a(xMPushService, icVarA, icVarA.f639b);
            return;
        }
        if (hg.SendMessage == icVarA.a() && m.a(xMPushService).m576c(icVarA.f639b) && !z.m582a(icVarA)) {
            String strM393a2 = "";
            if (htVarM428a != null) {
                strM393a2 = htVarM428a.m393a();
                if (z.e(icVarA)) {
                    ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), strM393a2, "Drop a message for push closed");
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m17a("Drop a message for push closed, msgid=" + strM393a2);
            a(xMPushService, icVarA, icVarA.f639b);
            return;
        }
        if (hg.SendMessage == icVarA.a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), icVarA.f639b)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + icVarA.f639b);
            a(xMPushService, icVarA, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + icVarA.f639b);
            if (htVarM428a == null || !z.e(icVarA)) {
                return;
            }
            ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "Receive a message with wrong package name");
            return;
        }
        if (htVarM428a != null && htVarM428a.m393a() != null) {
            com.xiaomi.channel.commonutils.logger.b.m17a(String.format("receive a message, appid=%1$s, msgid= %2$s", icVarA.m429a(), htVarM428a.m393a()));
        }
        if (htVarM428a != null && (mapM394a = htVarM428a.m394a()) != null && mapM394a.containsKey("hide") && "true".equalsIgnoreCase(mapM394a.get("hide"))) {
            b(xMPushService, icVarA);
            return;
        }
        if (htVarM428a != null && htVarM428a.m394a() != null && htVarM428a.m394a().containsKey("__miid")) {
            String str = htVarM428a.m394a().get("__miid");
            String strA2 = com.xiaomi.push.t.a(xMPushService.getApplicationContext());
            if (TextUtils.isEmpty(strA2) || !TextUtils.equals(str, strA2)) {
                if (z.e(icVarA)) {
                    ev.a(xMPushService.getApplicationContext()).a(icVarA.b(), z.b(icVarA), htVarM428a.m393a(), "miid already logout or anther already login");
                }
                com.xiaomi.channel.commonutils.logger.b.m17a(str + " should be login, but got " + strA2);
                a(xMPushService, icVarA, "miid already logout or anther already login", str + " should be login, but got " + strA2);
                return;
            }
        }
        a(xMPushService, strA, bArr, intentA);
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            return (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) ? false : true;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            return (packageManager.queryBroadcastReceivers(intent2, 32).isEmpty() && packageManager.queryIntentServices(intent, 32).isEmpty()) ? false : true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static boolean a(ic icVar) {
        return "com.xiaomi.xmsf".equals(icVar.f639b) && icVar.m428a() != null && icVar.m428a().m394a() != null && icVar.m428a().m394a().containsKey("miui_package_name");
    }

    private static boolean a(XMPushService xMPushService, String str, ic icVar, ht htVar) {
        boolean z = true;
        if (htVar != null && htVar.m394a() != null && htVar.m394a().containsKey("__check_alive") && htVar.m394a().containsKey("__awake")) {
            Cif cif = new Cif();
            cif.b(icVar.m429a());
            cif.d(str);
            cif.c(hq.AwakeSystemApp.f511a);
            cif.a(htVar.m393a());
            cif.f651a = new HashMap();
            boolean zM324a = com.xiaomi.push.g.m324a(xMPushService.getApplicationContext(), str);
            cif.f651a.put("app_running", Boolean.toString(zM324a));
            if (!zM324a) {
                boolean z2 = Boolean.parseBoolean(htVar.m394a().get("__awake"));
                cif.f651a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                w.a(xMPushService, w.a(icVar.b(), icVar.m429a(), cif, hg.Notification));
            } catch (fx e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }

    private static void b(XMPushService xMPushService, ic icVar) {
        xMPushService.a(new r(4, xMPushService, icVar));
    }

    private static boolean b(ic icVar) {
        Map<String, String> mapM394a = icVar.m428a().m394a();
        return mapM394a != null && mapM394a.containsKey("notify_effect");
    }

    private static void c(XMPushService xMPushService, ic icVar) {
        xMPushService.a(new s(4, xMPushService, icVar));
    }

    private static boolean c(ic icVar) {
        if (icVar.m428a() == null || icVar.m428a().m394a() == null) {
            return false;
        }
        return "1".equals(icVar.m428a().m394a().get("obslete_ads_message"));
    }

    private static void d(XMPushService xMPushService, ic icVar) {
        xMPushService.a(new t(4, xMPushService, icVar));
    }

    public void a(Context context, al.b bVar, boolean z, int i, String str) {
        k kVarA;
        if (z || (kVarA = l.a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        try {
            l.a(context, kVarA.f, kVarA.d, kVarA.e);
        } catch (IOException | JSONException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, ff ffVar, al.b bVar) {
        try {
            a(xMPushService, ffVar.m297a(bVar.h), ffVar.c());
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, gd gdVar, al.b bVar) {
        if (!(gdVar instanceof gc)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("not a mipush message");
            return;
        }
        gc gcVar = (gc) gdVar;
        ga gaVarA = gcVar.a(com.umeng.commonsdk.proguard.e.ap);
        if (gaVarA != null) {
            try {
                a(xMPushService, au.a(au.a(bVar.h, gcVar.j()), gaVarA.c()), gr.a(gdVar.mo330a()));
            } catch (IllegalArgumentException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
    }
}
