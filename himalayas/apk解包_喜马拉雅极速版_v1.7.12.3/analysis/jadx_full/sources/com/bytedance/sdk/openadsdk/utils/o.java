package com.bytedance.sdk.openadsdk.utils;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o {
    public static void a() {
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (contextA != null && t.c()) {
            t.e("TTAdSdk-InitChecker", "==当前进程名：" + a(contextA));
            t.e("TTAdSdk-InitChecker", "==穿山甲sdk接入，环境为debug，初始化配置检测开始==");
            String packageName = contextA.getPackageName();
            int i = contextA.getApplicationInfo().targetSdkVersion;
            PackageManager packageManager = contextA.getPackageManager();
            boolean z = false;
            boolean z2 = false;
            for (ProviderInfo providerInfo : packageManager.queryContentProviders(contextA.getApplicationInfo().processName, contextA.getApplicationInfo().uid, WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT)) {
                if ("com.bytedance.sdk.openadsdk.multipro.TTMultiProvider".equals(providerInfo.name)) {
                    String str = packageName + ".TTMultiProvider";
                    if (TextUtils.isEmpty(str) || !str.equals(providerInfo.authority)) {
                        t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTMultiProvider配置异常：android:authorities，请参考接入文档");
                    } else {
                        t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTMultiProvider配置正常");
                    }
                    z = true;
                } else {
                    if (providerInfo.authority.equals(packageName + ".TTFileProvider")) {
                        if (Build.VERSION.SDK_INT < 24 || i < 24) {
                            t.e("TTAdSdk-InitChecker", "TTFileProvider不需要适配：target=" + i + "&phone=" + Build.VERSION.SDK_INT + ", require=24");
                        } else {
                            if (providerInfo.exported) {
                                t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:exported，请参考接入文档");
                            }
                            if (!providerInfo.grantUriPermissions) {
                                t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置异常：android:grantUriPermissions，请参考接入文档");
                            }
                            try {
                                List<a> listA = a(contextA, Integer.valueOf(String.valueOf(packageManager.getProviderInfo(new ComponentName(packageName, providerInfo.name), TbsListener.ErrorCode.DOWNLOAD_INTERRUPT).metaData.get("android.support.FILE_PROVIDER_PATHS"))).intValue());
                                if (listA != null && !listA.isEmpty()) {
                                    List<a> listC = c();
                                    List<a> listD = d();
                                    for (a aVar : listA) {
                                        if (aVar != null) {
                                            listC.remove(aVar);
                                            listD.remove(aVar);
                                        }
                                    }
                                    if (listC.isEmpty() && listD.isEmpty()) {
                                        t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置正常");
                                    } else {
                                        Iterator<a> it = listC.iterator();
                                        while (it.hasNext()) {
                                            t.e("TTAdSdk-InitChecker", "    TTFileProvider缺少必要路径：" + it.next().toString());
                                        }
                                        Iterator<a> it2 = listD.iterator();
                                        while (it2.hasNext()) {
                                            t.e("TTAdSdk-InitChecker", "    TTFileProvider缺少可选路径：" + it2.next().toString());
                                        }
                                    }
                                } else {
                                    t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider中路径配置异常，请参考接入文档");
                                }
                            } catch (Throwable th) {
                                t.c("TTAdSdk-InitChecker", "AndroidManifest.xml中TTFileProvider配置错误，请参考接入文档", th);
                            }
                        }
                        z2 = true;
                    }
                }
            }
            try {
                String[] strArr = packageManager.getPackageInfo(packageName, Message.MESSAGE_BASE).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listB = b();
                    for (String str2 : strArr) {
                        if (str2 != null) {
                            listB.remove(str2);
                        }
                    }
                    if (listB.isEmpty()) {
                        t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中权限配置正常");
                    } else {
                        Iterator<String> it3 = listB.iterator();
                        while (it3.hasNext()) {
                            t.e("TTAdSdk-InitChecker", "    可能缺少权限：" + it3.next() + "，请参考接入文档");
                        }
                    }
                } else {
                    t.e("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置丢失，请参考接入文档");
                }
            } catch (Throwable th2) {
                t.c("TTAdSdk-InitChecker", "AndroidManifest.xml中uses-permission配置错误，请参考接入文档", th2);
            }
            try {
                if (Build.VERSION.SDK_INT < 23 || i < 23) {
                    t.e("TTAdSdk-InitChecker", "动态权限不需要适配：target=" + i + "&phone=" + Build.VERSION.SDK_INT + ", require=23");
                } else {
                    boolean zA = com.bytedance.sdk.openadsdk.core.g.d.a().a(contextA, "android.permission.READ_PHONE_STATE");
                    boolean zA2 = com.bytedance.sdk.openadsdk.core.g.d.a().a(contextA, "android.permission.ACCESS_COARSE_LOCATION");
                    boolean zA3 = com.bytedance.sdk.openadsdk.core.g.d.a().a(contextA, "android.permission.ACCESS_FINE_LOCATION");
                    boolean zA4 = com.bytedance.sdk.openadsdk.core.g.d.a().a(contextA, "android.permission.WRITE_EXTERNAL_STORAGE");
                    if (!zA) {
                        t.e("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.READ_PHONE_STATE");
                    } else {
                        t.e("TTAdSdk-InitChecker", "动态权限正常：android.permission.READ_PHONE_STATE");
                    }
                    if (!zA2) {
                        t.e("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_COARSE_LOCATION");
                    } else {
                        t.e("TTAdSdk-InitChecker", "动态权限正常：android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (!zA3) {
                        t.e("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.ACCESS_FINE_LOCATION");
                    } else {
                        t.e("TTAdSdk-InitChecker", "动态权限正常：android.permission.ACCESS_FINE_LOCATION");
                    }
                    if (!zA4) {
                        t.e("TTAdSdk-InitChecker", "动态权限没有获取，可能影响转化：android.permission.WRITE_EXTERNAL_STORAGE");
                    } else {
                        t.e("TTAdSdk-InitChecker", "动态权限正常：android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                }
            } catch (Throwable th3) {
                t.c("TTAdSdk-InitChecker", "动态权限获取异常，请检查并详细阅读接入文档", th3);
            }
            if (!z) {
                t.e("TTAdSdk-InitChecker", "××您没有配置TTMultiProvider，请参考接入文档，否则影响转化××");
            }
            if (!z2) {
                t.e("TTAdSdk-InitChecker", "××您没有配置TTFileProvider，请参考接入文档，否则影响转化××");
            }
            t.e("TTAdSdk-InitChecker", "==穿山甲sdk初始化配置检测结束==");
        }
    }

    private static String a(Context context) {
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return "unknown";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static List<String> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.ACCESS_WIFI_STATE");
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
        arrayList.add("android.permission.GET_TASKS");
        arrayList.add("android.permission.WAKE_LOCK");
        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        return arrayList;
    }

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("external-path", "tt_external_download", "Download"));
        arrayList.add(new a("external-files-path", "tt_external_files_download", "Download"));
        arrayList.add(new a("files-path", "tt_internal_file_download", "Download"));
        arrayList.add(new a("cache-path", "tt_internal_cache_download", "Download"));
        return arrayList;
    }

    private static List<a> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("external-path", "tt_external_root", "."));
        return arrayList;
    }

    private static List<a> a(Context context, int i) {
        try {
            ArrayList arrayList = new ArrayList();
            XmlResourceParser xml = context.getResources().getXml(i);
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType != 0 && eventType == 2) {
                    String name = xml.getName();
                    int attributeCount = xml.getAttributeCount();
                    String attributeValue = null;
                    String attributeValue2 = null;
                    for (int i2 = 0; i2 < attributeCount; i2++) {
                        String attributeName = xml.getAttributeName(i2);
                        if (attributeName.equals("name")) {
                            attributeValue = xml.getAttributeValue(i2);
                        } else if (attributeName.equals("path")) {
                            attributeValue2 = xml.getAttributeValue(i2);
                        }
                    }
                    if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(attributeValue) && !TextUtils.isEmpty(attributeValue2)) {
                        arrayList.add(new a(name, attributeValue, attributeValue2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f2341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2342b;
        String c;

        a(String str, String str2, String str3) {
            this.f2341a = str;
            this.f2342b = str2;
            this.c = str3;
        }

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof a) {
                a aVar = (a) obj;
                String str2 = this.f2341a;
                return str2 != null && str2.equals(aVar.f2341a) && (str = this.c) != null && str.equals(aVar.c);
            }
            return super.equals(obj);
        }

        public String toString() {
            try {
                return "<" + this.f2341a + " name=\"" + this.f2342b + "\" path=\"" + this.c + "\" />";
            } catch (Throwable unused) {
                return super.toString();
            }
        }
    }
}
