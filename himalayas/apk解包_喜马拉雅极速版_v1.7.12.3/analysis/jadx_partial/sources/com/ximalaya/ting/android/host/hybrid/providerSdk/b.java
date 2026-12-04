package com.ximalaya.ting.android.host.hybrid.providerSdk;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.hybridviewmodule.HybridViewApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.i;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static void c(com.ximalaya.ting.android.hybridview.e.d.a aVar) {
        aVar.b(i.akl());
    }

    public static void a(String str, String str2, String str3, Component component, String str4, long j, z zVar) {
        String strValueOf = String.valueOf(zVar.ajo() == 0 ? 1 : 0);
        String strAjp = zVar.ajp();
        HashMap map = new HashMap();
        map.put("function", str3);
        map.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str2);
        map.put("jsv", com.ximalaya.ting.android.hybridview.h.d.akC());
        map.put("runloop", Long.valueOf(j));
        map.put("status", strValueOf);
        if (!TextUtils.isEmpty(strAjp)) {
            map.put("note", strAjp);
        }
        map.put("appid", str);
        Uri uri = Uri.parse(str2);
        boolean z = (uri == null || uri.getScheme() == null || !uri.getScheme().contains("file") || component == null) ? false : true;
        boolean z2 = "component.xm".equals(uri.getHost()) && component != null;
        if (z || z2) {
            map.put("apptype", "2");
            map.put("compid", component.getID());
            map.put("pageid", str4);
            map.put("compv", component.getVersion());
        } else {
            map.put("apptype", "1");
        }
        HybridViewApplication.QL().E(map);
    }
}
