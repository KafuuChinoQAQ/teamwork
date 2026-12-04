package com.vivo.push.util;

import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static int a(com.vivo.push.b.c cVar) {
        v vVarB = v.b();
        int iB = cVar.b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iB2 = vVarB.b("com.vivo.push_preferences.operate." + iB + "OPERATE_COUNT");
        long jB = jCurrentTimeMillis - vVarB.b("com.vivo.push_preferences.operate." + iB + "START_TIME", 0L);
        if (jB > 86400000 || jB < 0) {
            vVarB.a("com.vivo.push_preferences.operate." + iB + "START_TIME", System.currentTimeMillis());
            vVarB.a("com.vivo.push_preferences.operate." + iB + "OPERATE_COUNT", 1);
            return 0;
        }
        if (iB2 >= cVar.f()) {
            return CommonCode.StatusCode.API_CLIENT_EXPIRED;
        }
        vVarB.a("com.vivo.push_preferences.operate." + iB + "OPERATE_COUNT", iB2 + 1);
        return 0;
    }
}
