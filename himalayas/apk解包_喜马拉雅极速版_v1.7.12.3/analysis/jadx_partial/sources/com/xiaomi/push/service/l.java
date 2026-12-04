package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.fn;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f4935a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f939a;

    public interface a {
        void a();
    }

    public static synchronized k a(Context context) {
        if (f4935a != null) {
            return f4935a;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
        String string = sharedPreferences.getString("uuid", null);
        String string2 = sharedPreferences.getString("token", null);
        String string3 = sharedPreferences.getString("security", null);
        String string4 = sharedPreferences.getString(Constants.APP_ID, null);
        String string5 = sharedPreferences.getString("app_token", null);
        String string6 = sharedPreferences.getString("package_name", null);
        String string7 = sharedPreferences.getString("device_id", null);
        int i = sharedPreferences.getInt("env_type", 1);
        if (!TextUtils.isEmpty(string7) && string7.startsWith("a-")) {
            string7 = com.xiaomi.push.i.k(context);
            sharedPreferences.edit().putString("device_id", string7).commit();
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return null;
        }
        String strK = com.xiaomi.push.i.k(context);
        if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strK) && !TextUtils.isEmpty(string7) && !string7.equals(strK)) {
            com.xiaomi.channel.commonutils.logger.b.m17a("read_phone_state permission changes.");
        }
        f4935a = new k(string, string2, string3, string4, string5, string6, i);
        return f4935a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    public static synchronized k a(Context context, String str, String str2, String str3) {
        String strSubstring;
        PackageInfo packageInfo;
        TreeMap treeMap = new TreeMap();
        treeMap.put("devid", com.xiaomi.push.i.a(context, false));
        treeMap.put("devid1", com.xiaomi.push.i.a(context));
        if (f4935a == null || TextUtils.isEmpty(f4935a.f938a)) {
            strSubstring = null;
        } else {
            treeMap.put("uuid", f4935a.f938a);
            int iLastIndexOf = f4935a.f938a.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                strSubstring = f4935a.f938a.substring(iLastIndexOf + 1);
            } else {
                strSubstring = null;
            }
        }
        String strC = com.xiaomi.push.i.c(context);
        if (strC != null) {
            treeMap.put("vdevid", strC);
        }
        String strB = com.xiaomi.push.i.b(context);
        if (!TextUtils.isEmpty(strB)) {
            treeMap.put("gaid", strB);
        }
        if (m573a(context)) {
            str2 = "1000271";
        }
        String str4 = str2;
        if (m573a(context)) {
            str3 = "420100086271";
        }
        String str5 = str3;
        if (m573a(context)) {
            str = "com.xiaomi.xmsf";
        }
        String str6 = str;
        treeMap.put("appid", str4);
        treeMap.put("apptoken", str5);
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str6, 16384);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            packageInfo = null;
        }
        treeMap.put("appversion", packageInfo != null ? String.valueOf(packageInfo.versionCode) : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        treeMap.put("sdkversion", Integer.toString(30619));
        treeMap.put("packagename", str6);
        treeMap.put("model", Build.MODEL);
        treeMap.put("board", Build.BOARD);
        if (!com.xiaomi.push.l.d()) {
            String str7 = "";
            String strF = com.xiaomi.push.i.f(context);
            if (!TextUtils.isEmpty(strF)) {
                str7 = "" + com.xiaomi.push.ay.a(strF);
            }
            String strH = com.xiaomi.push.i.h(context);
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(strH)) {
                str7 = str7 + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
            }
            if (!TextUtils.isEmpty(str7)) {
                treeMap.put(Constants.EXTRA_KEY_IMEI_MD5, str7);
            }
        }
        treeMap.put(com.umeng.commonsdk.proguard.e.w, Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            treeMap.put("space_id", Integer.toString(iA));
        }
        String strN = com.xiaomi.push.i.n(context);
        if (!TextUtils.isEmpty(strN)) {
            treeMap.put("mac_address", com.xiaomi.push.ay.a(strN));
        }
        treeMap.put("android_id", com.xiaomi.push.i.e(context));
        treeMap.put("brand", Build.BRAND + "");
        com.xiaomi.push.aq aqVarA = com.xiaomi.push.as.a(context, m571a(context), treeMap);
        String strA = aqVarA != null ? aqVarA.a() : "";
        if (!TextUtils.isEmpty(strA)) {
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.getInt("code") == 0) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String string = jSONObject2.getString("ssecurity");
                String string2 = jSONObject2.getString("token");
                String string3 = jSONObject2.getString(com.ximalaya.ting.android.host.xdcs.a.b.USER_ID);
                if (TextUtils.isEmpty(strSubstring)) {
                    strSubstring = "an" + com.xiaomi.push.ay.a(6);
                }
                k kVar = new k(string3 + "@xiaomi.com/" + strSubstring, string2, string, str4, str5, str6, com.xiaomi.push.ab.a());
                a(context, kVar);
                com.xiaomi.push.i.a(context, jSONObject2.optString("vdevid"));
                f4935a = kVar;
                return kVar;
            }
            o.a(context, jSONObject.getInt("code"), jSONObject.optString(Message.DESCRIPTION));
            com.xiaomi.channel.commonutils.logger.b.m17a(strA);
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m571a(Context context) {
        StringBuilder sb;
        String str;
        String strA = com.xiaomi.push.service.a.a(context).a();
        if (com.xiaomi.push.ab.b()) {
            sb = new StringBuilder();
            sb.append("http://");
            sb.append(fn.f4669b);
            str = ":9085";
        } else if (com.xiaomi.push.o.China.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://cn.register.xmpush.xiaomi.com";
        } else if (com.xiaomi.push.o.Global.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Europe.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://fr.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.Russia.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://ru.register.xmpush.global.xiaomi.com";
        } else if (com.xiaomi.push.o.India.name().equals(strA)) {
            sb = new StringBuilder();
            str = "https://idmb.register.xmpush.global.xiaomi.com";
        } else {
            sb = new StringBuilder();
            sb.append("https://");
            str = com.xiaomi.push.ab.m94a() ? "sandbox.xmpush.xiaomi.com" : "register.xmpush.xiaomi.com";
        }
        sb.append(str);
        sb.append("/pass/v2/register");
        return sb.toString();
    }

    public static void a() {
        a aVar = f939a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m572a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f4935a = null;
        a();
    }

    public static void a(Context context, k kVar) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString("uuid", kVar.f938a);
        editorEdit.putString("security", kVar.c);
        editorEdit.putString("token", kVar.f4934b);
        editorEdit.putString(Constants.APP_ID, kVar.d);
        editorEdit.putString("package_name", kVar.f);
        editorEdit.putString("app_token", kVar.e);
        editorEdit.putString("device_id", com.xiaomi.push.i.k(context));
        editorEdit.putInt("env_type", kVar.f4933a);
        editorEdit.commit();
        a();
    }

    public static void a(a aVar) {
        f939a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m573a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
