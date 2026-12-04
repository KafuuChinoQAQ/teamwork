package com.tencent.mm.opensdk.channel.a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.utils.Log;
import com.tencent.mm.opensdk.utils.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: com.tencent.mm.opensdk.channel.a.a$a, reason: collision with other inner class name */
    public static class C0160a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3529a;
        public String action;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3530b;
        public Bundle bundle;
        public String content;
    }

    public static boolean a(Context context, C0160a c0160a) {
        String str;
        String str2;
        if (context == null) {
            str = "MicroMsg.SDK.MMessage";
            str2 = "send fail, invalid argument";
        } else {
            if (!d.a(c0160a.action)) {
                String str3 = null;
                if (!d.a(c0160a.f3529a)) {
                    str3 = c0160a.f3529a + ".permission.MM_MESSAGE";
                }
                Intent intent = new Intent(c0160a.action);
                if (c0160a.bundle != null) {
                    intent.putExtras(c0160a.bundle);
                }
                String packageName = context.getPackageName();
                intent.putExtra(ConstantsAPI.SDK_VERSION, 620823552);
                intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
                intent.putExtra(ConstantsAPI.CONTENT, c0160a.content);
                intent.putExtra(ConstantsAPI.APP_SUPORT_CONTENT_TYPE, c0160a.f3530b);
                intent.putExtra(ConstantsAPI.CHECK_SUM, b.a(c0160a.content, 620823552, packageName));
                context.sendBroadcast(intent, str3);
                Log.d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str3);
                return true;
            }
            str = "MicroMsg.SDK.MMessage";
            str2 = "send fail, action is null";
        }
        Log.e(str, str2);
        return false;
    }
}
