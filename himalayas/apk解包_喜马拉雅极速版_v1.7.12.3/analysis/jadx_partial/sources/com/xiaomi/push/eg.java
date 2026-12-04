package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class eg {
    public static void a(Context context, String str, int i, String str2) {
        ai.a(context).a(new eh(context, str, i, str2));
    }

    private static void a(Context context, HashMap<String, String> map) {
        eo eoVarM279a = ek.a(context).m279a();
        if (eoVarM279a != null) {
            eoVarM279a.a(context, map);
        }
    }

    private static void b(Context context, HashMap<String, String> map) {
        eo eoVarM279a = ek.a(context).m279a();
        if (eoVarM279a != null) {
            eoVarM279a.c(context, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, String str, int i, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("awake_info", str);
            map.put("event_type", String.valueOf(i));
            map.put(Message.DESCRIPTION, str2);
            switch (ek.a(context).a()) {
                case 1:
                    a(context, map);
                    break;
                case 3:
                    a(context, map);
                case 2:
                    c(context, map);
                    break;
            }
            b(context, map);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private static void c(Context context, HashMap<String, String> map) {
        eo eoVarM279a = ek.a(context).m279a();
        if (eoVarM279a != null) {
            eoVarM279a.b(context, map);
        }
    }
}
