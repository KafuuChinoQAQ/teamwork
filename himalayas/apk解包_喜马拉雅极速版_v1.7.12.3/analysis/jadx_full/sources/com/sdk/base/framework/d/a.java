package com.sdk.base.framework.d;

import android.content.Context;
import android.os.Build;
import com.sdk.base.framework.bean.AInfo;
import com.sdk.base.framework.bean.KInfo;
import com.sdk.base.framework.bean.PInfo;
import com.sdk.base.framework.bean.SInfo;
import com.sdk.base.module.config.BaseConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f3021a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3022b = "";
    private static String c = "";

    public static AInfo a(Context context) {
        AInfo aInfo = new AInfo();
        aInfo.setN(com.sdk.base.framework.g.a.a.d(context));
        aInfo.setC(com.sdk.base.framework.g.a.a.b(context));
        aInfo.setV(com.sdk.base.framework.g.a.a.a(context));
        aInfo.setPk(com.sdk.base.framework.g.a.a.c(context));
        aInfo.setMd5(com.sdk.base.framework.g.a.a.e(context));
        return aInfo;
    }

    public static SInfo a() {
        SInfo sInfo = new SInfo();
        sInfo.setN(BaseConfig.n);
        sInfo.setC(BaseConfig.c);
        sInfo.setV(BaseConfig.v);
        sInfo.setCm(BaseConfig.cm);
        return sInfo;
    }

    public static ArrayList<KInfo> b(Context context) {
        return com.sdk.base.framework.g.c.a.a(context);
    }

    public static PInfo c(Context context) {
        PInfo pInfo = new PInfo();
        pInfo.setN(Build.MODEL);
        pInfo.setOs("Android");
        pInfo.setC(Build.VERSION.RELEASE);
        pInfo.setMac(com.sdk.base.framework.g.c.b.b(context));
        pInfo.setImei(com.sdk.base.framework.g.c.b.a(context));
        return pInfo;
    }
}
