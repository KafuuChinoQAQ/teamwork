package com.vivo.push.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import com.vivo.push.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static com.vivo.push.model.b a(Context context) {
        com.vivo.push.model.b bVarE;
        Context applicationContext = context.getApplicationContext();
        com.vivo.push.model.b bVarD = d(applicationContext);
        if (bVarD != null) {
            o.d("PushPackageUtils", "get system push info :" + bVarD);
            return bVarD;
        }
        List<String> listE = e(applicationContext);
        com.vivo.push.model.b bVarE2 = e(applicationContext, applicationContext.getPackageName());
        if (listE.size() <= 0) {
            if (bVarE2 != null && bVarE2.d()) {
                bVarD = bVarE2;
            }
            o.a("PushPackageUtils", "findAllPushPackages error: find no package!");
        } else {
            com.vivo.push.model.b bVar = null;
            String strA = x.b(applicationContext).a("com.vivo.push.cur_pkg", null);
            if (TextUtils.isEmpty(strA) || !a(applicationContext, strA, "com.vivo.pushservice.action.METHOD") || (bVarD = e(applicationContext, strA)) == null || !bVarD.d()) {
                bVarD = null;
            }
            if (bVarE2 == null || !bVarE2.d()) {
                bVarE2 = null;
            }
            if (bVarD == null) {
                bVarD = null;
            }
            if (bVarE2 != null && (bVarD == null || (!bVarE2.c() ? bVarD.c() || bVarE2.b() > bVarD.b() : bVarD.c() && bVarE2.b() > bVarD.b()))) {
                bVarD = bVarE2;
            }
            HashMap map = new HashMap();
            if (bVarD == null) {
                bVarD = null;
            } else if (bVarD.c()) {
                bVar = bVarD;
                bVarD = null;
            }
            int size = listE.size();
            for (int i = 0; i < size; i++) {
                String str = listE.get(i);
                if (!TextUtils.isEmpty(str) && (bVarE = e(applicationContext, str)) != null) {
                    map.put(str, bVarE);
                    if (bVarE.d()) {
                        if (bVarE.c()) {
                            if (bVar == null || bVarE.b() > bVar.b()) {
                                bVar = bVarE;
                            }
                        } else if (bVarD == null || bVarE.b() > bVarD.b()) {
                            bVarD = bVarE;
                        }
                    }
                }
            }
            if (bVarD == null) {
                o.d("PushPackageUtils", "findSuitablePushPackage, all push app in balck list.");
                bVarD = bVar;
            }
        }
        if (bVarD != null) {
            if (bVarD.c()) {
                o.a(applicationContext, "查找最优包为:" + bVarD.a() + "(" + bVarD.b() + ", Black)");
            } else {
                o.a(applicationContext, "查找最优包为:" + bVarD.a() + "(" + bVarD.b() + ")");
            }
        } else {
            o.b(applicationContext, "查找最优包为空!");
        }
        return bVarD;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e3 A[Catch: Exception -> 0x00c6, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x00c6, blocks: (B:39:0x00c2, B:51:0x00e3), top: B:73:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String b(Context context) {
        String string;
        Throwable th;
        Cursor cursorQuery;
        Exception e;
        try {
            try {
                try {
                    cursorQuery = context.getContentResolver().query(z.f4392a, null, null, null, null);
                    if (cursorQuery != null) {
                        string = null;
                        boolean z = false;
                        while (cursorQuery.moveToNext()) {
                            try {
                                if ("pushPkgName".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                                    o.d("PushPackageUtils", "get system app is " + string);
                                } else if ("pushEnable".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                                    z = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("value")));
                                    o.d("PushPackageUtils", "get system app isSystemOpen is " + z);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                o.a("PushPackageUtils", "getSystemPush", e);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return string;
                            }
                        }
                        if (TextUtils.isEmpty(string)) {
                            if (cursorQuery != null) {
                                try {
                                    cursorQuery.close();
                                } catch (Exception e3) {
                                    o.a("PushPackageUtils", "close", e3);
                                }
                            }
                            return null;
                        }
                        if (z) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return string;
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e4) {
                                o.a("PushPackageUtils", "close", e4);
                            }
                        }
                        return null;
                    }
                    try {
                        o.a("PushPackageUtils", "cursor is null");
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e5) {
                                o.a("PushPackageUtils", "close", e5);
                            }
                        }
                        return null;
                    } catch (Exception e6) {
                        string = null;
                        e = e6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (context != 0) {
                        try {
                            context.close();
                        } catch (Exception e7) {
                            o.a("PushPackageUtils", "close", e7);
                        }
                    }
                    throw th;
                }
            } catch (Exception e8) {
                cursorQuery = null;
                e = e8;
                string = null;
            } catch (Throwable th3) {
                th = th3;
                context = 0;
                if (context != 0) {
                    context.close();
                }
                throw th;
            }
            o.a("PushPackageUtils", "getSystemPush", e);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e9) {
            o.a("PushPackageUtils", "close", e9);
        }
        return string;
    }

    private static com.vivo.push.model.b d(Context context) {
        String strB = b(context);
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        com.vivo.push.model.b bVar = new com.vivo.push.model.b(strB);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strB, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            if (packageInfo != null) {
                bVar.a(packageInfo.versionCode);
                bVar.a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                bVar.a(y.a(context, strB));
            }
            bVar.a(a(context, bVar.b()));
            bVar.b(a(context, strB));
            return bVar;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            o.d("PushPackageUtils", "PackageManager NameNotFoundException is null");
            return null;
        }
    }

    private static com.vivo.push.model.b e(Context context, String str) {
        ApplicationInfo applicationInfo = null;
        if (!TextUtils.isEmpty(str)) {
            if (a(context, str, "com.vivo.pushservice.action.METHOD") || a(context, str, "com.vivo.pushservice.action.RECEIVE")) {
                com.vivo.push.model.b bVar = new com.vivo.push.model.b(str);
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
                    if (packageInfo != null) {
                        bVar.a(packageInfo.versionCode);
                        bVar.a(packageInfo.versionName);
                        applicationInfo = packageInfo.applicationInfo;
                    }
                    if (applicationInfo != null) {
                        bVar.a(y.a(context, str));
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    o.a("PushPackageUtils", "getPushPackageInfo exception: ", e);
                }
                bVar.b(a(context, str));
                bVar.a(a(context, bVar.b()));
                return bVar;
            }
        }
        return null;
    }

    public static Set<String> c(Context context) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        HashSet hashSet = new HashSet();
        List<ResolveInfo> listQueryBroadcastReceivers2 = null;
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(new Intent("com.vivo.pushservice.action.RECEIVE"), 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        try {
            listQueryBroadcastReceivers2 = context.getPackageManager().queryBroadcastReceivers(new Intent("com.vivo.pushclient.action.RECEIVE"), 576);
        } catch (Exception unused2) {
        }
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
            listQueryBroadcastReceivers = listQueryBroadcastReceivers2;
        } else if (listQueryBroadcastReceivers2 != null && listQueryBroadcastReceivers2.size() > 0) {
            listQueryBroadcastReceivers.addAll(listQueryBroadcastReceivers2);
        }
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                if (resolveInfo != null) {
                    String str = resolveInfo.activityInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        hashSet.add(str);
                    }
                }
            }
        }
        return hashSet;
    }

    public static boolean a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            o.a("PushPackageUtils", "isEnablePush error: can not find push service.");
            return false;
        }
        int size = listQueryIntentServices.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ResolveInfo resolveInfo = listQueryIntentServices.get(i);
            if (resolveInfo != null && resolveInfo.serviceInfo != null) {
                String str2 = resolveInfo.serviceInfo.name;
                boolean z2 = resolveInfo.serviceInfo.exported;
                if ("com.vivo.push.sdk.service.PushService".equals(str2) && z2) {
                    boolean z3 = resolveInfo.serviceInfo.enabled;
                    int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, "com.vivo.push.sdk.service.PushService"));
                    boolean z4 = true;
                    if (componentEnabledSetting != 1 && (componentEnabledSetting != 0 || !z3)) {
                        z4 = false;
                    }
                    z = z4;
                }
            }
        }
        return z;
    }

    private static boolean a(Context context, long j) {
        com.vivo.push.cache.e eVarA = com.vivo.push.cache.b.a().a(context);
        if (eVarA != null) {
            return eVarA.isInBlackList(j);
        }
        return false;
    }

    private static boolean a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        return listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0;
    }

    public static boolean b(Context context, String str) {
        return a(context, str, "com.vivo.pushclient.action.RECEIVE");
    }

    public static boolean c(Context context, String str) {
        return a(context, str, "com.vivo.pushservice.action.RECEIVE");
    }

    public static boolean d(Context context, String str) {
        return a(context, str, "com.vivo.pushservice.action.METHOD");
    }

    private static List<String> e(Context context) {
        List<ResolveInfo> listQueryIntentServices;
        g.a("findAllCoreClientPush");
        ArrayList arrayList = new ArrayList();
        try {
            listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.vivo.pushservice.action.PUSH_SERVICE"), 576);
        } catch (Exception unused) {
            listQueryIntentServices = null;
        }
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            int size = listQueryIntentServices.size();
            for (int i = 0; i < size; i++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i);
                if (resolveInfo != null) {
                    String str = resolveInfo.serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            o.d("PushPackageUtils", "get all push packages is null");
        }
        return arrayList;
    }
}
