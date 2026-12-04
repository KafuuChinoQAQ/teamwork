package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class TbsLinuxToolsJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3630a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3631b = false;

    public TbsLinuxToolsJni(Context context) {
        a(context);
    }

    private native int ChmodInner(String str, String str2);

    private void a(Context context) {
        File fileQ;
        synchronized (TbsLinuxToolsJni.class) {
            TbsLog.i("TbsLinuxToolsJni", "TbsLinuxToolsJni init mbIsInited is " + f3631b);
            if (f3631b) {
                return;
            }
            f3631b = true;
            try {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    String strA = TbsShareManager.a();
                    if (strA == null) {
                        strA = TbsShareManager.c(context);
                    }
                    fileQ = new File(strA);
                } else {
                    fileQ = aq.a().q(context);
                }
                if (fileQ != null) {
                    if (!new File(fileQ.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so").exists() && !TbsShareManager.isThirdPartyApp(context)) {
                        fileQ = aq.a().p(context);
                    }
                    if (fileQ != null) {
                        TbsLog.i("TbsLinuxToolsJni", "TbsLinuxToolsJni init tbsSharePath is " + fileQ.getAbsolutePath());
                        System.load(fileQ.getAbsolutePath() + File.separator + "liblinuxtoolsfortbssdk_jni.so");
                        f3630a = true;
                    }
                }
                ChmodInner("/checkChmodeExists", "700");
            } catch (Throwable th) {
                th.printStackTrace();
                f3630a = false;
                TbsLog.i("TbsLinuxToolsJni", "TbsLinuxToolsJni init error !!! " + th.getMessage() + " ## " + th.getCause());
            }
        }
    }

    public int a(String str, String str2) {
        if (f3630a) {
            return ChmodInner(str, str2);
        }
        TbsLog.e("TbsLinuxToolsJni", "jni not loaded!", true);
        return -1;
    }
}
