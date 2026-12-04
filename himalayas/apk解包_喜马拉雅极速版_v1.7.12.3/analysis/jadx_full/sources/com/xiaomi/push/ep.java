package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.bugly.CrashModule;

/* JADX INFO: loaded from: classes.dex */
class ep implements en {
    ep() {
    }

    private void a(Context context, String str) {
        String str2;
        String str3;
        try {
            if (TextUtils.isEmpty(str) || context == null) {
                str2 = com.umeng.analytics.pro.b.L;
                str3 = "B get a incorrect message";
            } else {
                String[] strArrSplit = str.split("/");
                if (strArrSplit.length <= 0 || TextUtils.isEmpty(strArrSplit[strArrSplit.length - 1])) {
                    str2 = com.umeng.analytics.pro.b.L;
                    str3 = "B get a incorrect message";
                } else {
                    String str4 = strArrSplit[strArrSplit.length - 1];
                    if (TextUtils.isEmpty(str4)) {
                        eg.a(context, com.umeng.analytics.pro.b.L, 1008, "B get a incorrect message");
                        return;
                    }
                    String strDecode = Uri.decode(str4);
                    if (TextUtils.isEmpty(strDecode)) {
                        eg.a(context, com.umeng.analytics.pro.b.L, 1008, "B get a incorrect message");
                        return;
                    }
                    String strB = ef.b(strDecode);
                    if (!TextUtils.isEmpty(strB)) {
                        eg.a(context, strB, 1007, "play with provider successfully");
                        return;
                    } else {
                        str2 = com.umeng.analytics.pro.b.L;
                        str3 = "B get a incorrect message";
                    }
                }
            }
            eg.a(context, str2, 1008, str3);
        } catch (Exception e) {
            eg.a(context, com.umeng.analytics.pro.b.L, 1008, "B meet a exception" + e.getMessage());
        }
    }

    private void a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str2)) {
                eg.a(context, com.umeng.analytics.pro.b.L, 1008, "argument error");
                return;
            } else {
                eg.a(context, str2, 1008, "argument error");
                return;
            }
        }
        if (!com.xiaomi.push.service.f.b(context, str)) {
            eg.a(context, str2, 1003, "B is not ready");
            return;
        }
        eg.a(context, str2, 1002, "B is ready");
        eg.a(context, str2, CrashModule.MODULE_ID, "A is ready");
        String strA = ef.a(str2);
        try {
            if (TextUtils.isEmpty(strA)) {
                eg.a(context, str2, 1008, "info is empty");
                return;
            }
            String type = context.getContentResolver().getType(ef.a(str, strA));
            if (TextUtils.isEmpty(type) || !"success".equals(type)) {
                eg.a(context, str2, 1008, "A is fail to help B's provider");
            } else {
                eg.a(context, str2, 1005, "A is successful");
                eg.a(context, str2, 1006, "The job is finished");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            eg.a(context, str2, 1008, "A meet a exception when help B's provider");
        }
    }

    @Override // com.xiaomi.push.en
    public void a(Context context, Intent intent, String str) {
        a(context, str);
    }

    @Override // com.xiaomi.push.en
    public void a(Context context, ej ejVar) {
        if (ejVar != null) {
            a(context, ejVar.b(), ejVar.d());
        } else {
            eg.a(context, com.umeng.analytics.pro.b.L, 1008, "A receive incorrect message");
        }
    }
}
