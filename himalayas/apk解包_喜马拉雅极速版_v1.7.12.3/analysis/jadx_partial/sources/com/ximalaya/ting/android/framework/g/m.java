package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static void cw(Context context) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 9) {
            intent.setAction("android.settings.MANAGE_APPLICATIONS_SETTINGS");
            intent.setFlags(268435456);
            try {
                context.startActivity(intent);
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.e("IntentUtil", "cause: " + e.getCause() + ", message: " + e.getMessage());
            }
        }
    }
}
