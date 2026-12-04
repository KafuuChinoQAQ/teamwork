package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.push.Cif;
import com.xiaomi.push.ek;
import com.xiaomi.push.em;
import com.xiaomi.push.hl;
import com.xiaomi.push.hq;
import com.xiaomi.push.iq;
import com.xiaomi.push.ir;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static void a(Context context, Intent intent, Uri uri) {
        ek ekVarA;
        em emVar;
        if (context == null) {
            return;
        }
        ay.a(context).m44a();
        if (ek.a(context.getApplicationContext()).m279a() == null) {
            ek.a(context.getApplicationContext()).a(d.m55a(context.getApplicationContext()).m56a(), context.getPackageName(), com.xiaomi.push.service.ag.a(context.getApplicationContext()).a(hl.AwakeInfoUploadWaySwitch.a(), 0), new e());
            com.xiaomi.push.service.ag.a(context).a(new r(102, "awake online config", context));
        }
        if ((context instanceof Activity) && intent != null) {
            ekVarA = ek.a(context.getApplicationContext());
            emVar = em.ACTIVITY;
        } else {
            if (!(context instanceof Service) || intent == null) {
                if (uri == null || TextUtils.isEmpty(uri.toString())) {
                    return;
                }
                ek.a(context.getApplicationContext()).a(em.PROVIDER, context, (Intent) null, uri.toString());
                return;
            }
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                ekVarA = ek.a(context.getApplicationContext());
                emVar = em.SERVICE_COMPONENT;
            } else {
                ekVarA = ek.a(context.getApplicationContext());
                emVar = em.SERVICE_ACTION;
            }
        }
        ekVarA.a(emVar, context, intent, (String) null);
    }

    private static void a(Context context, Cif cif) {
        boolean zA = com.xiaomi.push.service.ag.a(context).a(hl.AwakeAppPingSwitch.a(), false);
        int iA = com.xiaomi.push.service.ag.a(context).a(hl.AwakeAppPingFrequency.a(), 0);
        if (iA >= 0 && iA < 30) {
            com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
            iA = 30;
        }
        if (iA < 0) {
            zA = false;
        }
        if (!com.xiaomi.push.l.m511a()) {
            a(context, cif, zA, iA);
        } else if (zA) {
            com.xiaomi.push.ai.a(context.getApplicationContext()).a((com.xiaomi.push.ai.a) new q(cif, context), iA);
        }
    }

    public static final <T extends ir<T, ?>> void a(Context context, T t, boolean z, int i) {
        byte[] bArrA = iq.a(t);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", bArrA);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        ay.a(context).m45a(intent);
    }

    public static void a(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.m17a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap map = new HashMap();
        map.put("awake_info", str);
        map.put("event_type", String.valueOf(9999));
        map.put(Message.DESCRIPTION, "ping message");
        Cif cif = new Cif();
        cif.b(d.m55a(context).m56a());
        cif.d(context.getPackageName());
        cif.c(hq.AwakeAppResponse.f511a);
        cif.a(com.xiaomi.push.service.aj.a());
        cif.f651a = map;
        a(context, cif);
    }

    public static void a(Context context, String str, int i, String str2) {
        Cif cif = new Cif();
        cif.b(str);
        cif.a(new HashMap());
        cif.m443a().put("extra_aw_app_online_cmd", String.valueOf(i));
        cif.m443a().put("extra_help_aw_info", str2);
        cif.a(com.xiaomi.push.service.aj.a());
        byte[] bArrA = iq.a(cif);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", bArrA);
        ay.a(context).m45a(intent);
    }
}
