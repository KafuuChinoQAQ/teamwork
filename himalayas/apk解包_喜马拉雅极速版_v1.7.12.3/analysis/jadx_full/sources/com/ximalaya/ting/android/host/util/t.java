package com.ximalaya.ting.android.host.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.ximalaya.ting.android.framework.BaseApplication;

/* JADX INFO: loaded from: classes.dex */
public class t {
    private static Context context = BaseApplication.getMyApplicationContext();
    private static boolean cmD = false;
    private static boolean cmE = false;

    public static void init() {
        PackageInfo packageInfo;
        cmD = false;
        cmE = false;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception e) {
            e.printStackTrace();
            packageInfo = null;
        }
        if (packageInfo != null) {
            int i = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("SPKEY_VERSION_RECORD", 0);
            int i2 = packageInfo.versionCode;
            cmE = i == 0;
            cmD = (i == i2 || i == 0) ? false : true;
            com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_VERSION_RECORD", i2);
            if (cmD || cmE) {
                com.ximalaya.ting.android.opensdk.util.m.fr(context).j("SPKEY_FIRST_OPEN_NEW_VERSION", System.currentTimeMillis());
            }
            if (cmE && !cmD) {
                com.ximalaya.ting.android.opensdk.util.m.fr(context).j("SPKEY_FIRST_OPEN_NEW_INSTALL", System.currentTimeMillis());
            }
            if (cmD) {
                com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_LAST_VERSION_RECORD", i);
                com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_CURRENT_VERSION_RECORD", i2);
            }
            int i3 = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("SPKEY_CURRENT_VERSION_RECORD", 0);
            int i4 = packageInfo.versionCode;
            if (i3 == 0) {
                com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_CURRENT_VERSION_RECORD", i4);
                com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_LAST_VERSION_RECORD", 0);
            }
            if (i3 == 0 || i4 == i3) {
                return;
            }
            com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_CURRENT_VERSION_RECORD", i4);
            com.ximalaya.ting.android.opensdk.util.m.fr(context).m("SPKEY_LAST_VERSION_RECORD", i3);
        }
    }

    public static boolean ZE() {
        return cmD;
    }
}
