package com.b.a.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static String getChannel(Context context) {
        return E(context, null);
    }

    public static String E(Context context, String str) {
        b bVarAM = aM(context);
        return bVarAM == null ? str : bVarAM.getChannel();
    }

    public static b aM(Context context) {
        String strAN = aN(context);
        if (TextUtils.isEmpty(strAN)) {
            return null;
        }
        return c.p(new File(strAN));
    }

    private static String aN(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                return null;
            }
            return applicationInfo.sourceDir;
        } catch (Throwable unused) {
            return null;
        }
    }
}
