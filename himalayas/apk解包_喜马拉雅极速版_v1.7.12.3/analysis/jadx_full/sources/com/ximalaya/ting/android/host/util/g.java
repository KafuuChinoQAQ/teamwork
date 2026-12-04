package com.ximalaya.ting.android.host.util;

import android.content.Context;
import com.tencent.bugly.crashreport.CrashReport;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.MainApplication;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    /* JADX INFO: Access modifiers changed from: private */
    public static Context getContext() {
        return MainApplication.getMyApplicationContext();
    }

    public static String G(Map<String, String> map) {
        String strD = EncryptUtil.bH(getContext()).d(getContext(), d.dY(getContext()).F(map));
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strD);
        return strD;
    }

    public static String b(Map<String, String> map, boolean z) {
        if (z) {
            String strF = EncryptUtil.bH(getContext()).f(getContext(), d.dY(getContext()).F(map));
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strF);
            return strF;
        }
        return EncryptUtil.bH(getContext()).f(getContext(), map);
    }

    public static String c(Map<String, String> map, boolean z) {
        if (z) {
            String strG = EncryptUtil.bH(getContext()).g(getContext(), d.dY(getContext()).F(map));
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strG);
            return strG;
        }
        return EncryptUtil.bH(getContext()).g(getContext(), map);
    }

    public static void es(final boolean z) {
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.util.g.1
            @Override // java.lang.Runnable
            public void run() {
                int tracerPid = EncryptUtil.bH(g.getContext()).getTracerPid();
                if (z || tracerPid != 0) {
                    CrashReport.postCatchedException(new Exception("TracerPid" + tracerPid));
                }
            }
        });
    }
}
