package com.tencent.connect.b;

import android.os.Build;
import com.tencent.open.a.f;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.tencent.connect.common.a {
    public static String bjp = "libwbsafeedit";
    public static String bjq;

    static {
        bjq = bjp + ".so";
        String str = Build.CPU_ABI;
        if (str != null && !str.equals("")) {
            if (str.equalsIgnoreCase("arm64-v8a")) {
                bjp = "libwbsafeedit_64";
                bjq = bjp + ".so";
                f.c("openSDK_LOG.AuthAgent", "is arm64-v8a architecture");
                return;
            }
            if (str.equalsIgnoreCase("x86")) {
                bjp = "libwbsafeedit_x86";
                bjq = bjp + ".so";
                f.c("openSDK_LOG.AuthAgent", "is x86 architecture");
                return;
            }
            if (str.equalsIgnoreCase("x86_64")) {
                bjp = "libwbsafeedit_x86_64";
                bjq = bjp + ".so";
                f.c("openSDK_LOG.AuthAgent", "is x86_64 architecture");
                return;
            }
            bjp = "libwbsafeedit";
            bjq = bjp + ".so";
            f.c("openSDK_LOG.AuthAgent", "is arm(default) architecture");
            return;
        }
        bjp = "libwbsafeedit";
        bjq = bjp + ".so";
        f.c("openSDK_LOG.AuthAgent", "is arm(default) architecture");
    }

    public a(b bVar) {
        super(bVar);
    }
}
