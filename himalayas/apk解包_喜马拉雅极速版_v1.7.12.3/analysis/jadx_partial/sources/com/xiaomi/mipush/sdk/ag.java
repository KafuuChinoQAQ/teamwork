package com.xiaomi.mipush.sdk;

import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.hg;
import com.xiaomi.push.ht;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
final class ag implements Runnable {
    ag() {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.push.l.d() || com.xiaomi.push.i.f(MiPushClient.sContext) == null) {
            return;
        }
        Cif cif = new Cif();
        cif.b(d.m55a(MiPushClient.sContext).m56a());
        cif.c("client_info_update");
        cif.a(com.xiaomi.push.service.aj.a());
        cif.a(new HashMap());
        String str = "";
        String strF = com.xiaomi.push.i.f(MiPushClient.sContext);
        if (!TextUtils.isEmpty(strF)) {
            str = "" + com.xiaomi.push.ay.a(strF);
        }
        String strH = com.xiaomi.push.i.h(MiPushClient.sContext);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strH)) {
            str = str + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
        }
        if (!TextUtils.isEmpty(str)) {
            cif.m443a().put(Constants.EXTRA_KEY_IMEI_MD5, str);
        }
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            cif.m443a().put("space_id", Integer.toString(iA));
        }
        ay.a(MiPushClient.sContext).a(cif, hg.Notification, false, (ht) null);
    }
}
