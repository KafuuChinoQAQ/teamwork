package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.Cif;
import com.xiaomi.push.fa;
import com.xiaomi.push.hg;
import com.xiaomi.push.hq;
import com.xiaomi.push.ht;
import com.xiaomi.push.hu;
import com.xiaomi.push.hw;
import com.xiaomi.push.ig;
import com.xiaomi.push.ih;
import com.xiaomi.push.im;
import com.xiaomi.push.in;
import com.xiaomi.push.iq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, d.a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    private static void addPullNotificationTime(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        int iIntValue = TextUtils.isEmpty(str) ? 0 : Integer.valueOf(str).intValue();
        if (!z) {
            iIntValue = (iIntValue & (-4)) + com.xiaomi.push.g.a.NOT_ALLOWED.a();
        }
        return (short) iIntValue;
    }

    public static boolean isRegistered(Context context, String str) {
        return d.m55a(context).a(str) != null;
    }

    public static void onReceiveRegisterResult(Context context, ih ihVar) {
        d.a aVar;
        String strB = ihVar.b();
        if (ihVar.a() == 0 && (aVar = dataMap.get(strB)) != null) {
            aVar.a(ihVar.f704e, ihVar.f705f);
            d.m55a(context).a(strB, aVar);
        }
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(ihVar.f704e)) {
            arrayList = new ArrayList();
            arrayList.add(ihVar.f704e);
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fa.COMMAND_REGISTER.f354a, arrayList, ihVar.f694a, ihVar.f703d, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strB, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void onReceiveUnregisterResult(Context context, in inVar) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fa.COMMAND_UNREGISTER.f354a, null, inVar.f770a, inVar.f778d, null);
        String strA = inVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strA, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        if (d.m55a(context).m60a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            d.a aVarA = d.m55a(context).a(str);
            if (aVarA != null) {
                arrayList.add(aVarA.c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(fa.COMMAND_REGISTER.f354a, arrayList, 0L, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                Cif cif = new Cif();
                cif.b(str2);
                cif.c(hq.PullOfflineMessage.f511a);
                cif.a(com.xiaomi.push.service.aj.a());
                cif.a(false);
                ay.a(context).a(cif, hg.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - (sRegisterTimeMap.get(str) != null ? sRegisterTimeMap.get(str).longValue() : 0L)) < 5000) {
            com.xiaomi.channel.commonutils.logger.b.m17a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strA = com.xiaomi.push.ay.a(6);
        d.a aVar = new d.a(context);
        aVar.c(str2, str3, strA);
        dataMap.put(str, aVar);
        ig igVar = new ig();
        igVar.a(com.xiaomi.push.service.aj.a());
        igVar.b(str2);
        igVar.e(str3);
        igVar.d(str);
        igVar.f(strA);
        igVar.c(com.xiaomi.push.g.m322a(context, context.getPackageName()));
        igVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        igVar.g("3_6_19");
        igVar.a(30619);
        igVar.h(com.xiaomi.push.i.e(context));
        igVar.a(hu.Init);
        if (!com.xiaomi.push.l.d()) {
            String strG = com.xiaomi.push.i.g(context);
            if (!TextUtils.isEmpty(strG)) {
                if (com.xiaomi.push.l.m512b()) {
                    igVar.i(strG);
                }
                igVar.k(com.xiaomi.push.ay.a(strG));
            }
        }
        igVar.j(com.xiaomi.push.i.m416a());
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            igVar.c(iA);
        }
        Cif cif2 = new Cif();
        cif2.c(hq.HybridRegister.f511a);
        cif2.b(d.m55a(context).m56a());
        cif2.d(context.getPackageName());
        cif2.a(iq.a(igVar));
        cif2.a(com.xiaomi.push.service.aj.a());
        ay.a(context).a(cif2, hg.Notification, (ht) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        av.a(context, messageId);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage != null) {
            try {
                if (miPushMessage.getExtra() != null) {
                    try {
                        hw hwVar = new hw();
                        hwVar.b(d.m55a(context).m56a());
                        hwVar.a(miPushMessage.getMessageId());
                        hwVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
                        hwVar.a(getDeviceStatus(miPushMessage, z));
                        if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                            hwVar.c(miPushMessage.getTopic());
                        }
                        ay.a(context).a(hwVar, hg.AckMessage, false, PushMessageHelper.generateMessage(miPushMessage));
                        com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
                    } catch (Throwable th) {
                        com.xiaomi.channel.commonutils.logger.b.a(th);
                    }
                    return;
                }
            } finally {
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS);
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("do not ack message, message is null");
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb = new StringBuilder();
        sb.append("last_pull_notification_");
        sb.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb.toString(), -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        d.a aVarA = d.m55a(context).a(str);
        if (aVarA == null) {
            return;
        }
        im imVar = new im();
        imVar.a(com.xiaomi.push.service.aj.a());
        imVar.d(str);
        imVar.b(aVarA.f85a);
        imVar.c(aVarA.c);
        imVar.e(aVarA.f4449b);
        Cif cif = new Cif();
        cif.c(hq.HybridUnregister.f511a);
        cif.b(d.m55a(context).m56a());
        cif.d(context.getPackageName());
        cif.a(iq.a(imVar));
        cif.a(com.xiaomi.push.service.aj.a());
        ay.a(context).a(cif, hg.Notification, (ht) null);
        d.m55a(context).b(str);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        com.xiaomi.push.service.z.a(context, linkedList);
    }
}
