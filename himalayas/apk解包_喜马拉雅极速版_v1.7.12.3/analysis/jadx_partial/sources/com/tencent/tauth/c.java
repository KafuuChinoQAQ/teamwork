package com.tencent.tauth;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.tencent.open.a.f;
import com.tencent.open.d.e;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static c bkJ;
    private final com.tencent.connect.b.c bju;

    private c(String str, Context context) {
        this.bju = com.tencent.connect.b.c.d(str, context);
    }

    public static synchronized c e(String str, Context context) {
        com.tencent.open.d.d.a(context.getApplicationContext());
        f.c("openSDK_LOG.Tencent", "createInstance()  -- start, appId = " + str);
        if (bkJ == null) {
            bkJ = new c(str, context);
        } else if (!str.equals(bkJ.getAppId())) {
            bkJ.bt(context);
            bkJ = new c(str, context);
        }
        if (!a(context, str)) {
            return null;
        }
        e.S(context, str);
        f.c("openSDK_LOG.Tencent", "createInstance()  -- end");
        return bkJ;
    }

    private static boolean a(Context context, String str) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.tauth.AuthActivity"), 0);
            try {
                context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.tencent.connect.common.AssistActivity"), 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                f.e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.connect.common.AssistActivity\n" + ("没有在AndroidManifest.xml中检测到com.tencent.connect.common.AssistActivity,请加上com.tencent.connect.common.AssistActivity,详细信息请查看官网文档.\n配置示例如下: \n<activity\n     android:name=\"com.tencent.connect.common.AssistActivity\"\n     android:screenOrientation=\"behind\"\n     android:theme=\"@android:style/Theme.Translucent.NoTitleBar\"\n     android:configChanges=\"orientation|keyboardHidden\">\n</activity>"));
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            f.e("openSDK_LOG.Tencent", "AndroidManifest.xml 没有检测到com.tencent.tauth.AuthActivity" + (("没有在AndroidManifest.xml中检测到com.tencent.tauth.AuthActivity,请加上com.tencent.tauth.AuthActivity,并配置<data android:scheme=\"tencent" + str + "\" />,详细信息请查看官网文档.") + "\n配置示例如下: \n<activity\n     android:name=\"com.tencent.tauth.AuthActivity\"\n     android:noHistory=\"true\"\n     android:launchMode=\"singleTask\">\n<intent-filter>\n    <action android:name=\"android.intent.action.VIEW\" />\n    <category android:name=\"android.intent.category.DEFAULT\" />\n    <category android:name=\"android.intent.category.BROWSABLE\" />\n    <data android:scheme=\"tencent" + str + "\" />\n</intent-filter>\n</activity>"));
            return false;
        }
    }

    public void bt(Context context) {
        f.c("openSDK_LOG.Tencent", "logout()");
        this.bju.FM().G(null, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        this.bju.FM().et(null);
    }

    public void a(Activity activity, Bundle bundle, b bVar) {
        f.c("openSDK_LOG.Tencent", "shareToQQ()");
        new com.tencent.connect.c.a(activity, this.bju.FM()).a(activity, bundle, bVar);
    }

    public void d(Activity activity, Bundle bundle, b bVar) {
        f.c("openSDK_LOG.Tencent", "shareToQzone()");
        new com.tencent.connect.c.b(activity, this.bju.FM()).d(activity, bundle, bVar);
    }

    public static boolean b(int i, int i2, Intent intent, b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("onActivityResultData() reqcode = ");
        sb.append(i);
        sb.append(", resultcode = ");
        sb.append(i2);
        sb.append(", data = null ? ");
        sb.append(intent == null);
        sb.append(", listener = null ? ");
        sb.append(bVar == null);
        f.c("openSDK_LOG.Tencent", sb.toString());
        return com.tencent.connect.common.b.FN().a(i, i2, intent, bVar);
    }

    public String getAppId() {
        return this.bju.FM().getAppId();
    }
}
