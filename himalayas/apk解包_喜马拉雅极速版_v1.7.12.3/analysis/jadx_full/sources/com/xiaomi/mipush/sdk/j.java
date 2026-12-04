package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.huawei.hms.support.api.push.PushReceiver;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<String, String> f4455a = new HashMap<>();

    public static MiPushMessage a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has(Message.DESCRIPTION)) {
                    miPushMessage.setDescription(jSONObject.getString(Message.DESCRIPTION));
                }
                if (jSONObject.has(Message.TITLE)) {
                    miPushMessage.setTitle(jSONObject.getString(Message.TITLE));
                }
                if (jSONObject.has("content")) {
                    miPushMessage.setContent(jSONObject.getString("content"));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has(PushManager.MESSAGE_TYPE)) {
                    miPushMessage.setMessageType(jSONObject.getInt(PushManager.MESSAGE_TYPE));
                }
                if (jSONObject.has(CommandMessage.TYPE_ALIAS)) {
                    miPushMessage.setAlias(jSONObject.getString(CommandMessage.TYPE_ALIAS));
                }
                if (jSONObject.has("topic")) {
                    miPushMessage.setTopic(jSONObject.getString("topic"));
                }
                if (jSONObject.has("user_account")) {
                    miPushMessage.setUserAccount(jSONObject.getString("user_account"));
                }
                if (jSONObject.has("notifyId")) {
                    miPushMessage.setNotifyId(jSONObject.getInt("notifyId"));
                }
                if (jSONObject.has(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY)) {
                    miPushMessage.setCategory(jSONObject.getString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has("extra")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("extra");
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    while (itKeys != null && itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject2.getString(next));
                    }
                    if (map.size() > 0) {
                        miPushMessage.setExtra(map);
                    }
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
        }
        return miPushMessage;
    }

    protected static PushMessageReceiver a(Context context) {
        ResolveInfo next;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.activityInfo == null || !next.activityInfo.packageName.equals(context.getPackageName())) {
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if (next != null) {
                return (PushMessageReceiver) Class.forName(next.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            return null;
        }
    }

    protected static synchronized String a(Context context, String str) {
        String str2;
        str2 = f4455a.get(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public static String a(f fVar) {
        switch (l.f4457a[fVar.ordinal()]) {
            case 1:
                return "hms_push_token";
            case 2:
                return "fcm_push_token";
            case 3:
                return "cos_push_token";
            case 4:
                return "ftos_push_token";
            default:
                return null;
        }
    }

    public static HashMap<String, String> a(Context context, f fVar) {
        StringBuilder sb;
        ap apVar;
        HashMap<String, String> map = new HashMap<>();
        String strA = a(fVar);
        if (TextUtils.isEmpty(strA)) {
            return map;
        }
        String string = null;
        ApplicationInfo applicationInfo = null;
        switch (l.f4457a[fVar.ordinal()]) {
            case 1:
                try {
                    applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d(e.toString());
                }
                string = "brand:" + o.a(context).name() + Constants.WAVE_SEPARATOR + "token" + Constants.COLON_SEPARATOR + a(context, strA) + Constants.WAVE_SEPARATOR + "package_name" + Constants.COLON_SEPARATOR + context.getPackageName() + Constants.WAVE_SEPARATOR + Constants.APP_ID + Constants.COLON_SEPARATOR + (applicationInfo != null ? applicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID) : -1);
                break;
            case 2:
                sb = new StringBuilder();
                sb.append("brand:");
                apVar = ap.FCM;
                sb.append(apVar.name());
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("token");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(a(context, strA));
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("package_name");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(context.getPackageName());
                string = sb.toString();
                break;
            case 3:
                sb = new StringBuilder();
                sb.append("brand:");
                apVar = ap.OPPO;
                sb.append(apVar.name());
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("token");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(a(context, strA));
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("package_name");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(context.getPackageName());
                string = sb.toString();
                break;
            case 4:
                sb = new StringBuilder();
                sb.append("brand:");
                apVar = ap.VIVO;
                sb.append(apVar.name());
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("token");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(a(context, strA));
                sb.append(Constants.WAVE_SEPARATOR);
                sb.append("package_name");
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(context.getPackageName());
                string = sb.toString();
                break;
        }
        map.put(Constants.ASSEMBLE_PUSH_REG_INFO, string);
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m73a(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(f.ASSEMBLE_PUSH_HUAWEI);
        String strA2 = a(f.ASSEMBLE_PUSH_FCM);
        if (!TextUtils.isEmpty(sharedPreferences.getString(strA, "")) && TextUtils.isEmpty(sharedPreferences.getString(strA2, ""))) {
            z = true;
        }
        if (z) {
            ay.a(context).a(2, strA);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m74a(Context context, f fVar) {
        String strA = a(fVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.xiaomi.push.r.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strA, ""));
    }

    public static void a(Context context, f fVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strA = a(fVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        String string = sharedPreferences.getString(strA, "");
        if (!TextUtils.isEmpty(string) && str.equals(string)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : do not need to send token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : send token upload");
        a(fVar, str);
        bd bdVarA = m.a(fVar);
        if (bdVarA == null) {
            return;
        }
        ay.a(context).a((String) null, bdVarA, fVar);
    }

    public static void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey(PushReceiver.BOUND_KEY.pushMsgKey)) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, a(extras.getString(PushReceiver.BOUND_KEY.pushMsgKey)));
    }

    private static synchronized void a(f fVar, String str) {
        String strA = a(fVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : token is null");
        } else {
            f4455a.put(strA, str);
        }
    }

    public static void a(String str, int i) {
        MiTinyDataClient.upload("hms_push_error", str, 1L, "error code = " + i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m75a(Context context) {
        if (context == null) {
            return false;
        }
        return com.xiaomi.push.as.b(context);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m76a(Context context, f fVar) {
        if (m.m78a(fVar) != null) {
            return com.xiaomi.push.service.ag.a(context).a(m.m78a(fVar).a(), true);
        }
        return false;
    }

    public static String b(f fVar) {
        switch (l.f4457a[fVar.ordinal()]) {
            case 1:
                return "hms_push_error";
            case 2:
                return "fcm_push_error";
            case 3:
                return "cos_push_error";
            case 4:
                return "ftos_push_error";
            default:
                return null;
        }
    }

    public static void b(Context context) {
        g.a(context).register();
    }

    public static void b(Context context, f fVar, String str) {
        com.xiaomi.push.ai.a(context).a(new k(str, context, fVar));
    }

    public static void c(Context context) {
        g.a(context).unregister();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void d(Context context, f fVar, String str) {
        String strA = a(fVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        com.xiaomi.push.r.a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strA, str));
        com.xiaomi.channel.commonutils.logger.b.m17a("ASSEMBLE_PUSH : update sp file success!  " + str);
    }
}
