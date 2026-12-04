package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class at {
    public static AbstractPushManager a(Context context, f fVar) {
        return b(context, fVar);
    }

    private static AbstractPushManager b(Context context, f fVar) {
        m.a aVarM77a = m.m77a(fVar);
        if (aVarM77a == null || TextUtils.isEmpty(aVarM77a.f4459a) || TextUtils.isEmpty(aVarM77a.f4460b)) {
            return null;
        }
        return (AbstractPushManager) com.xiaomi.push.at.a(aVarM77a.f4459a, aVarM77a.f4460b, context);
    }
}
