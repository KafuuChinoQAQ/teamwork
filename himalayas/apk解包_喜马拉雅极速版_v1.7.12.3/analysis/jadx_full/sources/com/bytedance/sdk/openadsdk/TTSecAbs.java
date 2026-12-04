package com.bytedance.sdk.openadsdk;

import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class TTSecAbs {
    public String NM_getAppKey() {
        return "df979cdb-05a7-448c-bece-92d5005a1247";
    }

    public String NM_getInstallId() {
        return null;
    }

    public abstract String NM_pullSg();

    public abstract String NM_pullVer(String str);

    public abstract void NM_reportNow(String str);

    public abstract void NM_setParams(String str);

    public String NM_getDeviceId() {
        return i.a(n.a());
    }

    public Map<String, Object> NM_getCustomInfo() {
        if (h.b().d() == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(Constants.APP_ID, h.b().d());
        return map;
    }
}
