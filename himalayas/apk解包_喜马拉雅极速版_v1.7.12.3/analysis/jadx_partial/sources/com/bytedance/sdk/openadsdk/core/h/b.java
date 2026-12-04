package com.bytedance.sdk.openadsdk.core.h;

import android.content.Context;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static void a(Context context, k kVar) {
        d.r(context, kVar, "playable_preload", "preload_start", null);
    }

    public static void a(Context context, k kVar, long j, long j2) {
        HashMap map = new HashMap();
        map.put("loadzip_success_time", Long.valueOf(j));
        map.put("unzip_success_time", Long.valueOf(j2));
        d.r(context, kVar, "playable_preload", "preload_success", map);
    }

    public static void a(Context context, k kVar, int i, String str) {
        HashMap map = new HashMap();
        map.put("error_code", Integer.valueOf(i));
        map.put("error_reason", str);
        d.r(context, kVar, "playable_preload", "preload_fail", map);
    }
}
