package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.support.api.push.PushReceiver;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FCMPushHelper {
    public static void clearToken(Context context) {
        j.m74a(context, f.ASSEMBLE_PUSH_FCM);
    }

    public static void convertMessage(Intent intent) {
        j.a(intent);
    }

    public static boolean isFCMSwitchOpen(Context context) {
        return j.m76a(context, f.ASSEMBLE_PUSH_FCM) && MiPushClient.getOpenFCMPush(context);
    }

    public static void notifyFCMNotificationCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get(PushReceiver.BOUND_KEY.pushMsgKey);
        if (TextUtils.isEmpty(str) || (pushMessageReceiverA = j.a(context)) == null) {
            return;
        }
        pushMessageReceiverA.onNotificationMessageArrived(context, j.a(str));
    }

    public static void notifyFCMPassThoughMessageCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get(PushReceiver.BOUND_KEY.pushMsgKey);
        if (TextUtils.isEmpty(str) || (pushMessageReceiverA = j.a(context)) == null) {
            return;
        }
        pushMessageReceiverA.onReceivePassThroughMessage(context, j.a(str));
    }

    public static void reportFCMMessageDelete() {
        MiTinyDataClient.upload(j.b(f.ASSEMBLE_PUSH_FCM), "fcm", 1L, "some fcm messages was deleted ");
    }

    public static void uploadToken(Context context, String str) {
        j.a(context, f.ASSEMBLE_PUSH_FCM, str);
    }
}
