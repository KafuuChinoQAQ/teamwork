package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.ff;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gd;
import com.xiaomi.push.gf;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f4919a = new p();

    public static String a(al.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.g)) {
            sb = new StringBuilder();
            sb.append(bVar.f882a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f882a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    private static void a(Context context, Intent intent, al.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    al.b a(ff ffVar) {
        Collection<al.b> collectionM539a = al.a().m539a(Integer.toString(ffVar.a()));
        if (collectionM539a.isEmpty()) {
            return null;
        }
        Iterator<al.b> it = collectionM539a.iterator();
        if (collectionM539a.size() == 1) {
            return it.next();
        }
        String strG = ffVar.g();
        while (it.hasNext()) {
            al.b next = it.next();
            if (TextUtils.equals(strG, next.f885b)) {
                return next;
            }
        }
        return null;
    }

    al.b a(gd gdVar) {
        Collection<al.b> collectionM539a = al.a().m539a(gdVar.k());
        if (collectionM539a.isEmpty()) {
            return null;
        }
        Iterator<al.b> it = collectionM539a.iterator();
        if (collectionM539a.size() == 1) {
            return it.next();
        }
        String strM = gdVar.m();
        String strL = gdVar.l();
        while (it.hasNext()) {
            al.b next = it.next();
            if (TextUtils.equals(strM, next.f885b) || TextUtils.equals(strL, next.f885b)) {
                return next;
            }
        }
        return null;
    }

    @SuppressLint({"WrongConstant"})
    public void a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (com.xiaomi.push.l.c()) {
            intent.addFlags(16777216);
        }
        context.sendBroadcast(intent);
    }

    public void a(Context context, al.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f882a);
        intent.putExtra(ap.r, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(ap.p, bVar.f885b);
        intent.putExtra(ap.C, bVar.i);
        if (bVar.f876a == null || !"9".equals(bVar.g)) {
            a(context, intent, bVar);
            return;
        }
        try {
            bVar.f876a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f876a = null;
            com.xiaomi.channel.commonutils.logger.b.m17a("peer may died: " + bVar.f885b.substring(bVar.f885b.lastIndexOf(64)));
        }
    }

    public void a(Context context, al.b bVar, String str, String str2) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f882a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(ap.p, bVar.f885b);
        intent.putExtra(ap.C, bVar.i);
        a(context, intent, bVar);
    }

    public void a(Context context, al.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.f4919a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f882a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(ap.p, bVar.f885b);
        intent.putExtra(ap.C, bVar.i);
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, ff ffVar) {
        al.b bVarA = a(ffVar);
        if (bVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.f4919a.a(xMPushService, ffVar, bVarA);
            return;
        }
        String str2 = bVarA.f882a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", ffVar.m297a(bVarA.h));
        intent.putExtra(ap.C, bVarA.i);
        intent.putExtra(ap.v, bVarA.h);
        if (bVarA.f876a != null) {
            try {
                bVarA.f876a.send(Message.obtain(null, 17, intent));
                return;
            } catch (RemoteException unused) {
                bVarA.f876a = null;
                com.xiaomi.channel.commonutils.logger.b.m17a("peer may died: " + bVarA.f885b.substring(bVarA.f885b.lastIndexOf(64)));
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        a(xMPushService, intent, bVarA);
    }

    public void a(XMPushService xMPushService, String str, gd gdVar) {
        String str2;
        String str3;
        al.b bVarA = a(gdVar);
        if (bVarA != null) {
            if ("5".equalsIgnoreCase(str)) {
                this.f4919a.a(xMPushService, gdVar, bVarA);
                return;
            }
            String str4 = bVarA.f882a;
            if (gdVar instanceof gc) {
                str3 = "com.xiaomi.push.new_msg";
            } else if (gdVar instanceof gb) {
                str3 = "com.xiaomi.push.new_iq";
            } else if (gdVar instanceof gf) {
                str3 = "com.xiaomi.push.new_pres";
            } else {
                str2 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", gdVar.a());
            intent.putExtra(ap.C, bVarA.i);
            intent.putExtra(ap.v, bVarA.h);
            a(xMPushService, intent, bVarA);
            return;
        }
        str2 = "error while notify channel closed! channel " + str + " not registered";
        com.xiaomi.channel.commonutils.logger.b.d(str2);
    }
}
