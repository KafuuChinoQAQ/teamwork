package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class bf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4445a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f79a;

    bf(Context context, boolean z) {
        this.f4445a = context;
        this.f79a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, String> map;
        String str;
        String strD;
        com.xiaomi.channel.commonutils.logger.b.m17a("do sync info");
        Cif cif = new Cif(com.xiaomi.push.service.aj.a(), false);
        d dVarM55a = d.m55a(this.f4445a);
        cif.c(hq.SyncInfo.f511a);
        cif.b(dVarM55a.m56a());
        cif.d(this.f4445a.getPackageName());
        cif.f651a = new HashMap();
        Map<String, String> map2 = cif.f651a;
        Context context = this.f4445a;
        com.xiaomi.push.n.a(map2, "app_version", com.xiaomi.push.g.m322a(context, context.getPackageName()));
        Map<String, String> map3 = cif.f651a;
        Context context2 = this.f4445a;
        com.xiaomi.push.n.a(map3, Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context2, context2.getPackageName())));
        com.xiaomi.push.n.a(cif.f651a, "push_sdk_vn", "3_6_19");
        com.xiaomi.push.n.a(cif.f651a, "push_sdk_vc", Integer.toString(30619));
        com.xiaomi.push.n.a(cif.f651a, "token", dVarM55a.b());
        if (!com.xiaomi.push.l.d()) {
            String strA = com.xiaomi.push.ay.a(com.xiaomi.push.i.f(this.f4445a));
            String strH = com.xiaomi.push.i.h(this.f4445a);
            if (!TextUtils.isEmpty(strH)) {
                strA = strA + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
            }
            if (!TextUtils.isEmpty(strA)) {
                com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_IMEI_MD5, strA);
            }
        }
        com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_REG_ID, dVarM55a.m63c());
        com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_REG_SECRET, dVarM55a.d());
        com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(this.f4445a).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
        if (this.f79a) {
            com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_ALIASES_MD5, be.c(MiPushClient.getAllAlias(this.f4445a)));
            com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_TOPICS_MD5, be.c(MiPushClient.getAllTopic(this.f4445a)));
            map = cif.f651a;
            str = Constants.EXTRA_KEY_ACCOUNTS_MD5;
            strD = be.c(MiPushClient.getAllUserAccount(this.f4445a));
        } else {
            com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_ALIASES, be.d(MiPushClient.getAllAlias(this.f4445a)));
            com.xiaomi.push.n.a(cif.f651a, Constants.EXTRA_KEY_TOPICS, be.d(MiPushClient.getAllTopic(this.f4445a)));
            map = cif.f651a;
            str = Constants.EXTRA_KEY_ACCOUNTS;
            strD = be.d(MiPushClient.getAllUserAccount(this.f4445a));
        }
        com.xiaomi.push.n.a(map, str, strD);
        ay.a(this.f4445a).a(cif, hg.Notification, false, (ht) null);
    }
}
