package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.vivo.push.PushClientConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
class ak {
    public static HashMap<String, String> a(Context context, String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put("appToken", d.m55a(context).b());
            map.put("regId", MiPushClient.getRegId(context));
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, d.m55a(context).m56a());
            map.put("regResource", d.m55a(context).e());
            if (!com.xiaomi.push.l.d()) {
                String strG = com.xiaomi.push.i.g(context);
                if (!TextUtils.isEmpty(strG)) {
                    map.put("imeiMd5", com.xiaomi.push.ay.a(strG));
                }
            }
            map.put("isMIUI", String.valueOf(com.xiaomi.push.l.m511a()));
            map.put("miuiVersion", com.xiaomi.push.l.m508a());
            map.put("devId", com.xiaomi.push.i.a(context, true));
            map.put("model", Build.MODEL);
            map.put(PushClientConstants.TAG_PKG_NAME, context.getPackageName());
            map.put(CommandMessage.SDK_VERSION, "3_6_19");
            map.put("androidVersion", String.valueOf(Build.VERSION.SDK_INT));
            map.put(com.umeng.commonsdk.proguard.e.w, Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
            map.put("andId", com.xiaomi.push.i.e(context));
            if (!TextUtils.isEmpty(str)) {
                map.put("clientInterfaceId", str);
            }
        } catch (Throwable unused) {
        }
        return map;
    }
}
