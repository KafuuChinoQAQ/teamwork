package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f3626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3627b;
    private static Context c;
    private static Handler d;
    private static String e;
    private static ak g;
    private static HandlerThread h;
    private static Object f = new byte[0];
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static long l = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    protected static File a(int i2) {
        String str;
        String str2;
        File file = null;
        for (String str3 : TbsShareManager.getCoreProviderAppList()) {
            if (!str3.equals(c.getApplicationInfo().packageName)) {
                file = new File(com.tencent.smtt.utils.k.a(c, str3, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : "x5.tbs.org");
                if (!file.exists()) {
                    str = LOGTAG;
                    str2 = "can not find local backup core file";
                } else {
                    if (com.tencent.smtt.utils.a.a(c, file) == i2) {
                        TbsLog.i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                        break;
                    }
                    str = LOGTAG;
                    str2 = "version is not match";
                }
                TbsLog.i(str, str2);
            }
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    static String a(Context context) {
        String lowerCase;
        String str;
        String strReplaceAll;
        String str2;
        if (!TextUtils.isEmpty(f3627b)) {
            return f3627b;
        }
        Locale locale = Locale.getDefault();
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = Build.VERSION.RELEASE;
        try {
            str3 = new String(str3.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (str3 == null || str3.length() <= 0) {
            str3 = "1.0";
        }
        stringBuffer.append(str3);
        stringBuffer.append("; ");
        String language = locale.getLanguage();
        if (language != null) {
            stringBuffer.append(language.toLowerCase());
            String country = locale.getCountry();
            if (country != null) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                lowerCase = country.toLowerCase();
            }
            if ("REL".equals(Build.VERSION.CODENAME)) {
                str2 = Build.MODEL;
                try {
                    str2 = new String(str2.getBytes("UTF-8"), "ISO8859-1");
                } catch (Exception unused2) {
                }
                if (str2 == null) {
                    str2 = "; ";
                } else if (str2.length() > 0) {
                    stringBuffer.append("; ");
                }
                stringBuffer.append(str2);
            }
            if (Build.ID == null) {
                str = "";
            } else {
                str = Build.ID;
            }
            strReplaceAll = str.replaceAll("[一-龥]", "");
            if (strReplaceAll == null) {
                if (strReplaceAll.length() > 0) {
                    stringBuffer.append(" Build/");
                }
                String str4 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
                f3627b = str4;
                return str4;
            }
            stringBuffer.append(" Build/");
            strReplaceAll = "00";
            stringBuffer.append(strReplaceAll);
            String str5 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            f3627b = str5;
            return str5;
        }
        lowerCase = "en";
        stringBuffer.append(lowerCase);
        if ("REL".equals(Build.VERSION.CODENAME)) {
            str2 = Build.MODEL;
            str2 = new String(str2.getBytes("UTF-8"), "ISO8859-1");
            if (str2 == null) {
                str2 = "; ";
            } else if (str2.length() > 0) {
                stringBuffer.append("; ");
            }
            stringBuffer.append(str2);
        }
        if (Build.ID == null) {
            str = "";
        } else {
            str = Build.ID;
        }
        strReplaceAll = str.replaceAll("[一-龥]", "");
        if (strReplaceAll == null) {
            if (strReplaceAll.length() > 0) {
                stringBuffer.append(" Build/");
            }
            String str6 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            f3627b = str6;
            return str6;
        }
        stringBuffer.append(" Build/");
        strReplaceAll = "00";
        stringBuffer.append(strReplaceAll);
        String str7 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
        f3627b = str7;
        return str7;
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    private static JSONArray a(boolean z) {
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            File file = z ? new File(com.tencent.smtt.utils.k.a(c, str, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : "x5.tbs.org") : new File(com.tencent.smtt.utils.k.a(c, str, 4, false), "x5.tbs.decouple");
            if (file.exists()) {
                long jA = com.tencent.smtt.utils.a.a(c, file);
                if (jA > 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        }
                        if (jSONArray.optInt(i2) == jA) {
                            z2 = true;
                            break;
                        }
                        i2++;
                    }
                    if (!z2) {
                        jSONArray.put(jA);
                    }
                }
            }
        }
        return jSONArray;
    }

    private static JSONObject a(boolean z, boolean z2, boolean z3) throws Throwable {
        int i2;
        TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        String strA = a(c);
        String strD = com.tencent.smtt.utils.b.d(c);
        String strC = com.tencent.smtt.utils.b.c(c);
        String strF = com.tencent.smtt.utils.b.f(c);
        String id = TimeZone.getDefault().getID();
        String str = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) c.getSystemService("phone");
            if (telephonyManager != null) {
                id = telephonyManager.getSimCountryIso();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String str2 = id != null ? id : "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("TIMEZONEID", str);
            jSONObject.put("COUNTRYISO", str2);
            jSONObject.put("PROTOCOLVERSION", 1);
            if (TbsShareManager.isThirdPartyApp(c)) {
                i2 = QbSdk.c ? TbsShareManager.a(c, false) : TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            } else {
                i2 = z3 ? aq.a().i(c) : aq.a().m(c);
                if (i2 == 0 && aq.a().l(c)) {
                    i2 = -1;
                    if (TbsConfig.APP_QQ.equals(c.getApplicationInfo().packageName)) {
                        TbsDownloadUpload.clear();
                        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
                        tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        tbsDownloadUpload.commit();
                        TbsPVConfig.releaseInstance();
                        if (TbsPVConfig.getInstance(c).getLocalCoreVersionMoreTimes() == 1) {
                            i2 = aq.a().i(c);
                        }
                    }
                }
                TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + i2 + " isDownloadForeground=" + z2);
                if (z2 && !aq.a().l(c)) {
                    i2 = 0;
                }
            }
            if (z) {
                jSONObject.put("FUNCTION", 2);
            } else {
                jSONObject.put("FUNCTION", i2 == 0 ? 0 : 1);
            }
            if (TbsShareManager.isThirdPartyApp(c)) {
                JSONArray jSONArrayG = g();
                jSONObject.put("TBSVLARR", jSONArrayG);
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, jSONArrayG.toString());
                tbsDownloadConfig.commit();
                if (QbSdk.c) {
                    jSONObject.put("THIRDREQ", 1);
                }
            } else {
                JSONArray jSONArrayA = a(z3);
                if (Apn.getApnType(c) != 3 && jSONArrayA.length() != 0 && i2 == 0 && z) {
                    jSONObject.put("TBSBACKUPARR", jSONArrayA);
                }
            }
            jSONObject.put("APPN", c.getPackageName());
            jSONObject.put("APPVN", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43646);
            jSONObject.put("TBSV", i2);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            tbsDownloadConfig.commit();
            if (i2 != 0) {
                jSONObject.put("TBSBACKUPV", g.b(z3));
            }
            jSONObject.put("CPU", e);
            jSONObject.put("UA", strA);
            jSONObject.put("IMSI", a(strD));
            jSONObject.put("IMEI", a(strC));
            jSONObject.put("ANDROID_ID", a(strF));
            if (!TbsShareManager.isThirdPartyApp(c)) {
                if (i2 != 0) {
                    jSONObject.put("STATUS", QbSdk.a(c, i2) ? 0 : 1);
                } else {
                    jSONObject.put("STATUS", 0);
                }
                jSONObject.put("TBSDV", aq.a().h(c));
            }
            boolean z4 = TbsDownloadConfig.getInstance(c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
            Object objA = QbSdk.a(c, "can_unlzma", (Bundle) null);
            if ((objA == null || !(objA instanceof Boolean)) ? false : ((Boolean) objA).booleanValue() ? !z4 : false) {
                jSONObject.put("REQUEST_LZMA", 1);
            }
            if (getOverSea(c)) {
                jSONObject.put("OVERSEA", 1);
            }
            if (z2) {
                jSONObject.put("DOWNLOAD_FOREGROUND", 1);
            }
        } catch (Exception unused) {
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    private static void a(JSONArray jSONArray) {
        boolean z;
        String[] strArrF = f();
        int length = strArrF.length;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= length) {
                break;
            }
            String str = strArrF[i2];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(c, str, true);
                if (packageContext == null || aq.a().f(packageContext)) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i3) == sharedTbsCoreVersion) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (!z2) {
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                } else {
                    TbsLog.e(LOGTAG, "host check failed,packageName = " + str);
                }
            }
            i2++;
        }
        for (String str2 : f()) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(c, str2, true);
                if (packageContext2 == null || aq.a().f(packageContext2)) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= jSONArray.length()) {
                            z = false;
                            break;
                        } else {
                            if (jSONArray.optInt(i4) == coreShareDecoupleCoreVersion) {
                                z = true;
                                break;
                            }
                            i4++;
                        }
                    }
                    if (!z) {
                        jSONArray.put(coreShareDecoupleCoreVersion);
                    }
                } else {
                    TbsLog.e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message messageObtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            messageObtain.obj = tbsDownloaderCallback;
        }
        messageObtain.arg1 = 0;
        messageObtain.arg1 = z ? 1 : 0;
        messageObtain.arg2 = z2 ? 1 : 0;
        messageObtain.sendToTarget();
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i2 = -102;
        } else {
            if (!QbSdk.c && TbsShareManager.isThirdPartyApp(c) && !c()) {
                return false;
            }
            if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !"com.tencent.mm".equals(context.getApplicationInfo().packageName)) {
                    TbsLog.i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                tbsDownloadConfig.commit();
                j = z;
                TbsLog.i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || Build.VERSION.SDK_INT == 16 || Build.VERSION.SDK_INT == 17 || Build.VERSION.SDK_INT == 18) {
                Matcher matcher = null;
                e = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                if (TextUtils.isEmpty(e)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.e(LOGTAG, "can not support x86 devices!!");
                i2 = -104;
            } else {
                TbsLog.i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i2 = -103;
            }
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    private static boolean a(Context context, boolean z, boolean z2) {
        String str;
        boolean z3;
        long j2;
        boolean z4;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (z) {
            str = null;
            z3 = true;
        } else {
            String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i2 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null);
            String strA = com.tencent.smtt.utils.b.a(c);
            int iB = com.tencent.smtt.utils.b.b(c);
            String strA2 = com.tencent.smtt.utils.b.a(c, TBS_METADATA);
            TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] appVersionName=" + strA + " oldAppVersionName=" + string + " appVersionCode=" + iB + " oldAppVersionCode=" + i2 + " appMetadata=" + strA2 + " oldAppVersionMetadata=" + string2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            sb.append(j3);
            sb.append(" timeNow=");
            sb.append(jCurrentTimeMillis);
            TbsLog.i(LOGTAG, sb.toString());
            if (z2) {
                boolean zContains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK);
                TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=" + zContains);
                if (zContains) {
                    j2 = 0;
                    if (j3 == 0) {
                        j3 = jCurrentTimeMillis;
                    }
                } else {
                    j2 = 0;
                }
            } else {
                j2 = 0;
            }
            long j4 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, j2);
            long j5 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, j2);
            long retryInterval = tbsDownloadConfig.getRetryInterval();
            TbsLog.i(LOGTAG, "retryInterval = " + retryInterval + " s");
            TbsPVConfig.releaseInstance();
            int emergentCoreVersion = TbsPVConfig.getInstance(c).getEmergentCoreVersion();
            int i3 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            long j6 = jCurrentTimeMillis - j3;
            long j7 = retryInterval * 1000;
            if (j6 <= j7 && ((emergentCoreVersion <= aq.a().i(c) || emergentCoreVersion <= i3) && (!TbsShareManager.isThirdPartyApp(c) || j4 <= 0 || jCurrentTimeMillis - j4 <= j7 || j5 >= 11))) {
                if (TbsShareManager.isThirdPartyApp(c) && TbsShareManager.findCoreForThirdPartyApp(c) == 0 && !e()) {
                    aq.a().d(c);
                } else {
                    if (strA == null || iB == 0 || strA2 == null) {
                        if (TbsShareManager.isThirdPartyApp(c)) {
                            str = "timeNow - timeLastCheck is " + j6 + " TbsShareManager.findCoreForThirdPartyApp(sAppContext) is " + TbsShareManager.findCoreForThirdPartyApp(c) + " sendRequestWithSameHostCoreVersion() is " + e() + " appVersionName is " + strA + " appVersionCode is " + iB + " appMetadata is " + strA2 + " oldAppVersionName is " + string + " oldAppVersionCode is " + i2 + " oldAppVersionMetadata is " + string2;
                        }
                        z4 = false;
                    } else if (!strA.equals(string) || iB != i2 || !strA2.equals(string2)) {
                    }
                    str = null;
                    z4 = false;
                }
                str = null;
                z4 = true;
            } else {
                str = null;
                z4 = true;
            }
            z3 = z4;
        }
        if (!z3 && TbsShareManager.isThirdPartyApp(c)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
            tbsLogInfo.setErrorCode(-119);
            tbsLogInfo.setFailDetail(str);
            TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0298 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ae A[Catch: all -> 0x07d8, TryCatch #11 {, blocks: (B:109:0x029a, B:111:0x02a8, B:113:0x02ae, B:115:0x02b6, B:116:0x02d5), top: B:320:0x029a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02db  */
    /* JADX WARN: Code duplicated, block: B:121:0x02de  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0307  */
    /* JADX WARN: Code duplicated, block: B:132:0x030c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0312  */
    /* JADX WARN: Code duplicated, block: B:137:0x0319  */
    /* JADX WARN: Code duplicated, block: B:140:0x032e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0336  */
    /* JADX WARN: Code duplicated, block: B:147:0x033f  */
    /* JADX WARN: Code duplicated, block: B:151:0x034a  */
    /* JADX WARN: Code duplicated, block: B:154:0x035b A[Catch: Exception -> 0x0373, TRY_ENTER, TryCatch #10 {Exception -> 0x0373, blocks: (B:154:0x035b, B:156:0x0363), top: B:318:0x0359 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0363 A[Catch: Exception -> 0x0373, TRY_LEAVE, TryCatch #10 {Exception -> 0x0373, blocks: (B:154:0x035b, B:156:0x0363), top: B:318:0x0359 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0387  */
    /* JADX WARN: Code duplicated, block: B:169:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:175:0x03f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x040a  */
    /* JADX WARN: Code duplicated, block: B:190:0x044a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0463  */
    /* JADX WARN: Code duplicated, block: B:193:0x0471  */
    /* JADX WARN: Code duplicated, block: B:196:0x048c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0495  */
    /* JADX WARN: Code duplicated, block: B:200:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:203:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:208:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:210:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:213:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:217:0x050b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0511  */
    /* JADX WARN: Code duplicated, block: B:221:0x051f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x0521  */
    /* JADX WARN: Code duplicated, block: B:223:0x0528 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x052a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0531  */
    /* JADX WARN: Code duplicated, block: B:226:0x0538  */
    /* JADX WARN: Code duplicated, block: B:228:0x0540  */
    /* JADX WARN: Code duplicated, block: B:229:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0545  */
    /* JADX WARN: Code duplicated, block: B:231:0x0548 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x054a  */
    /* JADX WARN: Code duplicated, block: B:237:0x059a  */
    /* JADX WARN: Code duplicated, block: B:240:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:242:0x05db  */
    /* JADX WARN: Code duplicated, block: B:243:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:247:0x066d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0678 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:260:0x06c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0730  */
    /* JADX WARN: Code duplicated, block: B:277:0x0742  */
    /* JADX WARN: Code duplicated, block: B:285:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:289:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:308:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x029a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x032e, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @TargetApi(11)
    private static boolean a(String str, int i2, boolean z, boolean z2, boolean z3) throws Throwable {
        int i3;
        int i4;
        boolean z4;
        String string;
        int i5;
        int i6;
        boolean z5;
        String str2;
        String str3;
        boolean z6;
        int i7;
        boolean z7;
        int i8;
        int i9;
        long j2;
        long retryIntervalInSeconds;
        int iH;
        int i10;
        int i11;
        boolean z8;
        int i12;
        String str4;
        String str5;
        Map<String, Object> map;
        String str6;
        int i13;
        String str7;
        boolean z9;
        TbsLogReport tbsLogReport;
        TbsLogReport.EventType eventType;
        String str8;
        String str9;
        TbsLogReport tbsLogReport2;
        TbsLogReport.EventType eventType2;
        int iE;
        int i14;
        int i15;
        boolean z10;
        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + "isNeedInstall=" + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (TextUtils.isEmpty(str)) {
            tbsDownloadConfig.setDownloadInterruptCode(z ? -108 : -208);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        int i16 = jSONObject.getInt("RET");
        if (i16 != 0) {
            tbsDownloadConfig.setDownloadInterruptCode(z ? -109 : -209);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i16);
            return false;
        }
        int i17 = jSONObject.getInt("RESPONSECODE");
        String string2 = jSONObject.getString("DOWNLOADURL");
        String strOptString = jSONObject.optString("URLLIST", "");
        int i18 = jSONObject.getInt("TBSAPKSERVERVERSION");
        int i19 = jSONObject.getInt("DOWNLOADMAXFLOW");
        int i20 = jSONObject.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i21 = jSONObject.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i22 = jSONObject.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j3 = jSONObject.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j4 = jSONObject.getLong("TBSAPKFILESIZE");
        long jOptLong = jSONObject.optLong("RETRY_INTERVAL", 0L);
        int iOptInt = jSONObject.optInt("FLOWCTR", -1);
        try {
            i3 = jSONObject.getInt("USEBBACKUPVER");
        } catch (Exception unused) {
            i3 = 0;
        }
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(i3));
        if (z && QbSdk.i && TbsShareManager.isThirdPartyApp(c)) {
            try {
                i4 = i22;
                try {
                    TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME, jSONObject.optInt("BUGLY", 0) == 1);
                } catch (Throwable th) {
                    th = th;
                    TbsLog.i("qbsdk", "throwable:" + th.toString());
                }
            } catch (Throwable th2) {
                th = th2;
                i4 = i22;
            }
        } else {
            i4 = i22;
        }
        if (z) {
            try {
                int iOptInt2 = jSONObject.optInt("TEMPLATESWITCH", 0);
                boolean z11 = (iOptInt2 & 1) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME, z11);
                TbsLog.w(LOGTAG, "useCookieCompatiable:" + z11);
                boolean z12 = (iOptInt2 & 2) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_GET_APK_VERSION_SWITCH_FILE_NAME, z12);
                TbsLog.w(LOGTAG, "disableGetApkVersionByReadFile:" + z12);
                boolean z13 = (iOptInt2 & 4) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_UNPREINIT, z13);
                QbSdk.setDisableUnpreinitBySwitch(z13);
                TbsLog.i(LOGTAG, "disableUnpreinitBySwitch:" + z13);
                boolean z14 = (iOptInt2 & 8) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_USE_HOST_BACKUP_CORE, z14);
                QbSdk.setDisableUseHostBackupCoreBySwitch(z14);
                TbsLog.i(LOGTAG, "disableUseHostBackupCoreBySwitch:" + z14);
            } catch (Throwable th3) {
                TbsLog.i("qbsdk", "throwable:" + th3.toString());
            }
        }
        String string3 = "";
        try {
            string = jSONObject.getString("PKGMD5");
            try {
                i5 = jSONObject.getInt("RESETX5");
                try {
                    try {
                        try {
                            i6 = jSONObject.getInt("UPLOADLOG");
                            try {
                                if (jSONObject.has("RESETTOKEN")) {
                                    z4 = jSONObject.getInt("RESETTOKEN") != 0;
                                } else {
                                    z4 = false;
                                }
                                try {
                                    string3 = jSONObject.has("SETTOKEN") ? jSONObject.getString("SETTOKEN") : "";
                                    if (jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                                        z5 = jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK") != 0;
                                    } else {
                                        z5 = true;
                                    }
                                    try {
                                        str2 = string;
                                        z6 = z5;
                                        z7 = (jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") && jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") == 0) ? false : true;
                                        str3 = string3;
                                        i7 = i21;
                                    } catch (Exception unused2) {
                                        str2 = string;
                                        str3 = string3;
                                        z6 = z5;
                                        i7 = i21;
                                        z7 = true;
                                    }
                                } catch (Exception unused3) {
                                    z5 = true;
                                    str2 = string;
                                    str3 = string3;
                                    z6 = z5;
                                    i7 = i21;
                                    z7 = true;
                                    i8 = jSONObject.getInt("RESETDECOUPLECORE");
                                    i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                                    synchronized (f) {
                                        if (z4) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                                        }
                                        if (!TextUtils.isEmpty(str3)) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str3 + "&" + com.tencent.smtt.utils.o.c());
                                        }
                                        if (i5 == 1) {
                                            if (z) {
                                                i15 = -110;
                                            } else {
                                                i15 = -210;
                                            }
                                            tbsDownloadConfig.setDownloadInterruptCode(i15);
                                            Context context = c;
                                            if (i9 == 1) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            QbSdk.reset(context, z10);
                                            str4 = LOGTAG;
                                            str5 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
                                        } else {
                                            if (!z6) {
                                                tbsDownloadConfig.setTbsCoreLoadRenameFileLockEnable(z6);
                                            }
                                            if (!z7) {
                                                tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z7);
                                            }
                                            if (i8 == 1) {
                                                QbSdk.resetDecoupleCore(c);
                                            }
                                            if (i6 == 1) {
                                                d.removeMessages(104);
                                                Message.obtain(d, 104).sendToTarget();
                                            }
                                            try {
                                                try {
                                                    if (iOptInt == 1) {
                                                        retryIntervalInSeconds = jOptLong <= 604800 ? jOptLong : 604800L;
                                                        j2 = 0;
                                                        if (retryIntervalInSeconds <= 0) {
                                                        }
                                                        if (getRetryIntervalInSeconds() >= j2) {
                                                            retryIntervalInSeconds = getRetryIntervalInSeconds();
                                                        }
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                                                        if (z) {
                                                            i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                                                        } else {
                                                            i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                                        }
                                                        iH = i14;
                                                        i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                                                        if (z) {
                                                            iH = aq.a().h(c);
                                                        }
                                                        TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                                                        if (!TbsShareManager.isThirdPartyApp(c)) {
                                                            if (iH <= 0) {
                                                                if (iH == 0) {
                                                                    try {
                                                                        com.tencent.smtt.utils.k.b(aq.a().p(c));
                                                                    } catch (Throwable unused4) {
                                                                    }
                                                                }
                                                            } else if (iH == 0) {
                                                                com.tencent.smtt.utils.k.b(aq.a().p(c));
                                                            }
                                                        }
                                                        if (!TextUtils.isEmpty(string2)) {
                                                        }
                                                        TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                                                        if (i17 != 0) {
                                                            i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                                                            if (i11 > i18) {
                                                                g.c();
                                                                aq.a().o(c);
                                                            }
                                                            if (TbsShareManager.isThirdPartyApp(c)) {
                                                                z8 = false;
                                                            } else {
                                                                iE = aq.a().e(c, 0);
                                                                if (iE >= i18) {
                                                                    z8 = true;
                                                                } else {
                                                                    z8 = false;
                                                                }
                                                                TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                                                            }
                                                            if (i2 >= i18) {
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                                if (z) {
                                                                    if (TextUtils.isEmpty(string2)) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -124;
                                                                    } else if (i18 <= 0) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -125;
                                                                    } else if (i2 >= i18) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -127;
                                                                    } else {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -112;
                                                                    }
                                                                    map.put(str6, Integer.valueOf(i13));
                                                                } else {
                                                                    i12 = -212;
                                                                    if (TextUtils.isEmpty(string2)) {
                                                                        i12 = -217;
                                                                    } else if (i18 <= 0) {
                                                                        i12 = -218;
                                                                    } else if (i2 >= i18) {
                                                                        i12 = -219;
                                                                    }
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                                }
                                                                tbsDownloadConfig.commit();
                                                                str4 = LOGTAG;
                                                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                                            } else {
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                                if (z) {
                                                                    if (TextUtils.isEmpty(string2)) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -124;
                                                                    } else if (i18 <= 0) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -125;
                                                                    } else if (i2 >= i18) {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -127;
                                                                    } else {
                                                                        map = tbsDownloadConfig.f3623a;
                                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                                        i13 = -112;
                                                                    }
                                                                    map.put(str6, Integer.valueOf(i13));
                                                                } else {
                                                                    i12 = -212;
                                                                    if (TextUtils.isEmpty(string2)) {
                                                                        i12 = -217;
                                                                    } else if (i18 <= 0) {
                                                                        i12 = -218;
                                                                    } else if (i2 >= i18) {
                                                                        i12 = -219;
                                                                    }
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                                }
                                                                tbsDownloadConfig.commit();
                                                                str4 = LOGTAG;
                                                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                                            }
                                                            if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                                                g.c();
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                                                            }
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                                                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                                                            if (i18 > 0) {
                                                                if (i10 == 1) {
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                                                } else {
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                                                }
                                                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                                                            }
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                                                            tbsDownloadConfig.commit();
                                                            str7 = str2;
                                                            if (str7 != null) {
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                                                            }
                                                            if (z2) {
                                                                if (!z2) {
                                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                                    }
                                                                    if (!z) {
                                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                                    }
                                                                    z9 = true;
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                                } else {
                                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                                    }
                                                                    if (!z) {
                                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                                    }
                                                                    z9 = true;
                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                                }
                                                            } else if (!z2) {
                                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                                }
                                                                if (!z) {
                                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                                }
                                                                z9 = true;
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                            } else {
                                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                                }
                                                                if (!z) {
                                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                                }
                                                                z9 = true;
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                            }
                                                            if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                                                            }
                                                            tbsDownloadConfig.commit();
                                                            return z9;
                                                        }
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                        if (z) {
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                                                        } else {
                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                                            tbsDownloadConfig.setDownloadInterruptCode(-211);
                                                        }
                                                        tbsDownloadConfig.commit();
                                                        if (!TbsShareManager.isThirdPartyApp(c)) {
                                                            startDecoupleCoreIfNeeded();
                                                        }
                                                        str4 = LOGTAG;
                                                        str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                                                    } else {
                                                        j2 = 0;
                                                    }
                                                    i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                                                } catch (Exception unused5) {
                                                    i10 = 0;
                                                }
                                                if (z) {
                                                    i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                                                } else {
                                                    i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                                }
                                                iH = i14;
                                            } catch (Exception unused6) {
                                                iH = 0;
                                            }
                                            retryIntervalInSeconds = 86400;
                                            if (getRetryIntervalInSeconds() >= j2) {
                                                retryIntervalInSeconds = getRetryIntervalInSeconds();
                                            }
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                                            if (z) {
                                                iH = aq.a().h(c);
                                            }
                                            TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                                if (iH <= 0) {
                                                    if (iH == 0) {
                                                        com.tencent.smtt.utils.k.b(aq.a().p(c));
                                                    }
                                                } else if (iH == 0) {
                                                    com.tencent.smtt.utils.k.b(aq.a().p(c));
                                                }
                                            }
                                            if (!TextUtils.isEmpty(string2)) {
                                            }
                                            TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                                            if (i17 != 0) {
                                                i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                                                if (i11 > i18) {
                                                    g.c();
                                                    aq.a().o(c);
                                                }
                                                if (TbsShareManager.isThirdPartyApp(c)) {
                                                    iE = aq.a().e(c, 0);
                                                    if (iE >= i18) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                                                } else {
                                                    z8 = false;
                                                }
                                                if (i2 >= i18) {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                    if (z) {
                                                        if (TextUtils.isEmpty(string2)) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -124;
                                                        } else if (i18 <= 0) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -125;
                                                        } else if (i2 >= i18) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -127;
                                                        } else {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -112;
                                                        }
                                                        map.put(str6, Integer.valueOf(i13));
                                                    } else {
                                                        i12 = -212;
                                                        if (TextUtils.isEmpty(string2)) {
                                                            i12 = -217;
                                                        } else if (i18 <= 0) {
                                                            i12 = -218;
                                                        } else if (i2 >= i18) {
                                                            i12 = -219;
                                                        }
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                    }
                                                    tbsDownloadConfig.commit();
                                                    str4 = LOGTAG;
                                                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                                } else {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                    if (z) {
                                                        if (TextUtils.isEmpty(string2)) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -124;
                                                        } else if (i18 <= 0) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -125;
                                                        } else if (i2 >= i18) {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -127;
                                                        } else {
                                                            map = tbsDownloadConfig.f3623a;
                                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                            i13 = -112;
                                                        }
                                                        map.put(str6, Integer.valueOf(i13));
                                                    } else {
                                                        i12 = -212;
                                                        if (TextUtils.isEmpty(string2)) {
                                                            i12 = -217;
                                                        } else if (i18 <= 0) {
                                                            i12 = -218;
                                                        } else if (i2 >= i18) {
                                                            i12 = -219;
                                                        }
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                    }
                                                    tbsDownloadConfig.commit();
                                                    str4 = LOGTAG;
                                                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                                }
                                                if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                                    g.c();
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                                                }
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                                                if (i18 > 0) {
                                                    if (i10 == 1) {
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                                    } else {
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                                    }
                                                    TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                                                }
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                                                tbsDownloadConfig.commit();
                                                str7 = str2;
                                                if (str7 != null) {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                                                }
                                                if (z2) {
                                                    if (!z2) {
                                                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                        }
                                                        if (!z) {
                                                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                        }
                                                        z9 = true;
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                    } else {
                                                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                        }
                                                        if (!z) {
                                                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                        }
                                                        z9 = true;
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                    }
                                                } else if (!z2) {
                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                    }
                                                    if (!z) {
                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                    }
                                                    z9 = true;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                } else {
                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                    }
                                                    if (!z) {
                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                    }
                                                    z9 = true;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                }
                                                if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                                                }
                                                tbsDownloadConfig.commit();
                                                return z9;
                                            }
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                            if (z) {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                                            } else {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                                tbsDownloadConfig.setDownloadInterruptCode(-211);
                                            }
                                            tbsDownloadConfig.commit();
                                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                                startDecoupleCoreIfNeeded();
                                            }
                                            str4 = LOGTAG;
                                            str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                                        }
                                        TbsLog.i(str4, str5);
                                        return false;
                                    }
                                }
                            } catch (Exception unused7) {
                                string3 = "";
                                z4 = false;
                            }
                        } catch (Exception unused8) {
                            string3 = "";
                            z4 = false;
                            i6 = 0;
                            z5 = true;
                            str2 = string;
                            str3 = string3;
                            z6 = z5;
                            i7 = i21;
                            z7 = true;
                            i8 = jSONObject.getInt("RESETDECOUPLECORE");
                            i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                            synchronized (f) {
                                if (z4) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str3 + "&" + com.tencent.smtt.utils.o.c());
                                }
                                if (i5 == 1) {
                                    if (z) {
                                        i15 = -110;
                                    } else {
                                        i15 = -210;
                                    }
                                    tbsDownloadConfig.setDownloadInterruptCode(i15);
                                    Context context2 = c;
                                    if (i9 == 1) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    QbSdk.reset(context2, z10);
                                    str4 = LOGTAG;
                                    str5 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
                                } else {
                                    if (!z6) {
                                        tbsDownloadConfig.setTbsCoreLoadRenameFileLockEnable(z6);
                                    }
                                    if (!z7) {
                                        tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z7);
                                    }
                                    if (i8 == 1) {
                                        QbSdk.resetDecoupleCore(c);
                                    }
                                    if (i6 == 1) {
                                        d.removeMessages(104);
                                        Message.obtain(d, 104).sendToTarget();
                                    }
                                    if (iOptInt == 1) {
                                        if (jOptLong <= 604800) {
                                        }
                                        j2 = 0;
                                        if (retryIntervalInSeconds <= 0) {
                                        }
                                        if (getRetryIntervalInSeconds() >= j2) {
                                            retryIntervalInSeconds = getRetryIntervalInSeconds();
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                                        if (z) {
                                            i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                                        } else {
                                            i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                        }
                                        iH = i14;
                                        i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                                        if (z) {
                                            iH = aq.a().h(c);
                                        }
                                        TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                                        if (!TbsShareManager.isThirdPartyApp(c)) {
                                            if (iH <= 0) {
                                                if (iH == 0) {
                                                    com.tencent.smtt.utils.k.b(aq.a().p(c));
                                                }
                                            } else if (iH == 0) {
                                                com.tencent.smtt.utils.k.b(aq.a().p(c));
                                            }
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                        }
                                        TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                                        if (i17 != 0) {
                                            i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                                            if (i11 > i18) {
                                                g.c();
                                                aq.a().o(c);
                                            }
                                            if (TbsShareManager.isThirdPartyApp(c)) {
                                                iE = aq.a().e(c, 0);
                                                if (iE >= i18) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                                            } else {
                                                z8 = false;
                                            }
                                            if (i2 >= i18) {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                if (z) {
                                                    if (TextUtils.isEmpty(string2)) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -124;
                                                    } else if (i18 <= 0) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -125;
                                                    } else if (i2 >= i18) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -127;
                                                    } else {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -112;
                                                    }
                                                    map.put(str6, Integer.valueOf(i13));
                                                } else {
                                                    i12 = -212;
                                                    if (TextUtils.isEmpty(string2)) {
                                                        i12 = -217;
                                                    } else if (i18 <= 0) {
                                                        i12 = -218;
                                                    } else if (i2 >= i18) {
                                                        i12 = -219;
                                                    }
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                }
                                                tbsDownloadConfig.commit();
                                                str4 = LOGTAG;
                                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                            } else {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                                if (z) {
                                                    if (TextUtils.isEmpty(string2)) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -124;
                                                    } else if (i18 <= 0) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -125;
                                                    } else if (i2 >= i18) {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -127;
                                                    } else {
                                                        map = tbsDownloadConfig.f3623a;
                                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                        i13 = -112;
                                                    }
                                                    map.put(str6, Integer.valueOf(i13));
                                                } else {
                                                    i12 = -212;
                                                    if (TextUtils.isEmpty(string2)) {
                                                        i12 = -217;
                                                    } else if (i18 <= 0) {
                                                        i12 = -218;
                                                    } else if (i2 >= i18) {
                                                        i12 = -219;
                                                    }
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                                }
                                                tbsDownloadConfig.commit();
                                                str4 = LOGTAG;
                                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                            }
                                            if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                                g.c();
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                                            }
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                                            if (i18 > 0) {
                                                if (i10 == 1) {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                                } else {
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                                }
                                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                                            }
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                                            tbsDownloadConfig.commit();
                                            str7 = str2;
                                            if (str7 != null) {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                                            }
                                            if (z2) {
                                                if (!z2) {
                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                    }
                                                    if (!z) {
                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                    }
                                                    z9 = true;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                } else {
                                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                    }
                                                    if (!z) {
                                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                    }
                                                    z9 = true;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                                }
                                            } else if (!z2) {
                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                }
                                                if (!z) {
                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                }
                                                z9 = true;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                            } else {
                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                }
                                                if (!z) {
                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                }
                                                z9 = true;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                            }
                                            if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                                            }
                                            tbsDownloadConfig.commit();
                                            return z9;
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                        if (z) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                                        } else {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                            tbsDownloadConfig.setDownloadInterruptCode(-211);
                                        }
                                        tbsDownloadConfig.commit();
                                        if (!TbsShareManager.isThirdPartyApp(c)) {
                                            startDecoupleCoreIfNeeded();
                                        }
                                        str4 = LOGTAG;
                                        str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                                    } else {
                                        j2 = 0;
                                    }
                                    retryIntervalInSeconds = 86400;
                                    if (getRetryIntervalInSeconds() >= j2) {
                                        retryIntervalInSeconds = getRetryIntervalInSeconds();
                                    }
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                                    if (z) {
                                        i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                                    } else {
                                        i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                                    }
                                    iH = i14;
                                    i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                                    if (z) {
                                        iH = aq.a().h(c);
                                    }
                                    TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                                    if (!TbsShareManager.isThirdPartyApp(c)) {
                                        if (iH <= 0) {
                                            if (iH == 0) {
                                                com.tencent.smtt.utils.k.b(aq.a().p(c));
                                            }
                                        } else if (iH == 0) {
                                            com.tencent.smtt.utils.k.b(aq.a().p(c));
                                        }
                                    }
                                    if (!TextUtils.isEmpty(string2)) {
                                    }
                                    TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                                    if (i17 != 0) {
                                        i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                                        if (i11 > i18) {
                                            g.c();
                                            aq.a().o(c);
                                        }
                                        if (TbsShareManager.isThirdPartyApp(c)) {
                                            iE = aq.a().e(c, 0);
                                            if (iE >= i18) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                                        } else {
                                            z8 = false;
                                        }
                                        if (i2 >= i18) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                            if (z) {
                                                if (TextUtils.isEmpty(string2)) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -124;
                                                } else if (i18 <= 0) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -125;
                                                } else if (i2 >= i18) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -127;
                                                } else {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -112;
                                                }
                                                map.put(str6, Integer.valueOf(i13));
                                            } else {
                                                i12 = -212;
                                                if (TextUtils.isEmpty(string2)) {
                                                    i12 = -217;
                                                } else if (i18 <= 0) {
                                                    i12 = -218;
                                                } else if (i2 >= i18) {
                                                    i12 = -219;
                                                }
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                tbsDownloadConfig.setDownloadInterruptCode(i12);
                                            }
                                            tbsDownloadConfig.commit();
                                            str4 = LOGTAG;
                                            str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                        } else {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                            if (z) {
                                                if (TextUtils.isEmpty(string2)) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -124;
                                                } else if (i18 <= 0) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -125;
                                                } else if (i2 >= i18) {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -127;
                                                } else {
                                                    map = tbsDownloadConfig.f3623a;
                                                    str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                                    i13 = -112;
                                                }
                                                map.put(str6, Integer.valueOf(i13));
                                            } else {
                                                i12 = -212;
                                                if (TextUtils.isEmpty(string2)) {
                                                    i12 = -217;
                                                } else if (i18 <= 0) {
                                                    i12 = -218;
                                                } else if (i2 >= i18) {
                                                    i12 = -219;
                                                }
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                                tbsDownloadConfig.setDownloadInterruptCode(i12);
                                            }
                                            tbsDownloadConfig.commit();
                                            str4 = LOGTAG;
                                            str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                        }
                                        if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                            g.c();
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                                        TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                                        if (i18 > 0) {
                                            if (i10 == 1) {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                            } else {
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                            }
                                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                                        tbsDownloadConfig.commit();
                                        str7 = str2;
                                        if (str7 != null) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                                        }
                                        if (z2) {
                                            if (!z2) {
                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                }
                                                if (!z) {
                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                }
                                                z9 = true;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                            } else {
                                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                                }
                                                if (!z) {
                                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                                }
                                                z9 = true;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                            }
                                        } else if (!z2) {
                                            if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                            }
                                            if (!z) {
                                                tbsDownloadConfig.setDownloadInterruptCode(-216);
                                            }
                                            z9 = true;
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                        } else {
                                            if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                            }
                                            if (!z) {
                                                tbsDownloadConfig.setDownloadInterruptCode(-216);
                                            }
                                            z9 = true;
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                        }
                                        if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                                        }
                                        tbsDownloadConfig.commit();
                                        return z9;
                                    }
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                    if (z) {
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                                    } else {
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                        tbsDownloadConfig.setDownloadInterruptCode(-211);
                                    }
                                    tbsDownloadConfig.commit();
                                    if (!TbsShareManager.isThirdPartyApp(c)) {
                                        startDecoupleCoreIfNeeded();
                                    }
                                    str4 = LOGTAG;
                                    str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                                }
                                TbsLog.i(str4, str5);
                                return false;
                            }
                        }
                        i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                    } catch (Exception unused9) {
                        i9 = 0;
                    }
                    i8 = jSONObject.getInt("RESETDECOUPLECORE");
                } catch (Exception unused10) {
                    i8 = 0;
                }
            } catch (Exception unused11) {
                z4 = false;
                i5 = 0;
                i6 = 0;
                z5 = true;
                str2 = string;
                str3 = string3;
                z6 = z5;
                i7 = i21;
                z7 = true;
                i8 = jSONObject.getInt("RESETDECOUPLECORE");
                i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f) {
                    if (z4) {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str3 + "&" + com.tencent.smtt.utils.o.c());
                    }
                    if (i5 == 1) {
                        if (z) {
                            i15 = -110;
                        } else {
                            i15 = -210;
                        }
                        tbsDownloadConfig.setDownloadInterruptCode(i15);
                        Context context3 = c;
                        if (i9 == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        QbSdk.reset(context3, z10);
                        str4 = LOGTAG;
                        str5 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
                    } else {
                        if (!z6) {
                            tbsDownloadConfig.setTbsCoreLoadRenameFileLockEnable(z6);
                        }
                        if (!z7) {
                            tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z7);
                        }
                        if (i8 == 1) {
                            QbSdk.resetDecoupleCore(c);
                        }
                        if (i6 == 1) {
                            d.removeMessages(104);
                            Message.obtain(d, 104).sendToTarget();
                        }
                        if (iOptInt == 1) {
                            if (jOptLong <= 604800) {
                            }
                            j2 = 0;
                            if (retryIntervalInSeconds <= 0) {
                            }
                            if (getRetryIntervalInSeconds() >= j2) {
                                retryIntervalInSeconds = getRetryIntervalInSeconds();
                            }
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                            if (z) {
                                i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                            } else {
                                i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                            }
                            iH = i14;
                            i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                            if (z) {
                                iH = aq.a().h(c);
                            }
                            TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                if (iH <= 0) {
                                    if (iH == 0) {
                                        com.tencent.smtt.utils.k.b(aq.a().p(c));
                                    }
                                } else if (iH == 0) {
                                    com.tencent.smtt.utils.k.b(aq.a().p(c));
                                }
                            }
                            if (!TextUtils.isEmpty(string2)) {
                            }
                            TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                            if (i17 != 0) {
                                i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                                if (i11 > i18) {
                                    g.c();
                                    aq.a().o(c);
                                }
                                if (TbsShareManager.isThirdPartyApp(c)) {
                                    iE = aq.a().e(c, 0);
                                    if (iE >= i18) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                                } else {
                                    z8 = false;
                                }
                                if (i2 >= i18) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                    if (z) {
                                        if (TextUtils.isEmpty(string2)) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -124;
                                        } else if (i18 <= 0) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -125;
                                        } else if (i2 >= i18) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -127;
                                        } else {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -112;
                                        }
                                        map.put(str6, Integer.valueOf(i13));
                                    } else {
                                        i12 = -212;
                                        if (TextUtils.isEmpty(string2)) {
                                            i12 = -217;
                                        } else if (i18 <= 0) {
                                            i12 = -218;
                                        } else if (i2 >= i18) {
                                            i12 = -219;
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                                    }
                                    tbsDownloadConfig.commit();
                                    str4 = LOGTAG;
                                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                } else {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                    if (z) {
                                        if (TextUtils.isEmpty(string2)) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -124;
                                        } else if (i18 <= 0) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -125;
                                        } else if (i2 >= i18) {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -127;
                                        } else {
                                            map = tbsDownloadConfig.f3623a;
                                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                            i13 = -112;
                                        }
                                        map.put(str6, Integer.valueOf(i13));
                                    } else {
                                        i12 = -212;
                                        if (TextUtils.isEmpty(string2)) {
                                            i12 = -217;
                                        } else if (i18 <= 0) {
                                            i12 = -218;
                                        } else if (i2 >= i18) {
                                            i12 = -219;
                                        }
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                                    }
                                    tbsDownloadConfig.commit();
                                    str4 = LOGTAG;
                                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                                }
                                if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                    g.c();
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                                }
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                                if (i18 > 0) {
                                    if (i10 == 1) {
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                    } else {
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                    }
                                    TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                                }
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                                tbsDownloadConfig.commit();
                                str7 = str2;
                                if (str7 != null) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                                }
                                if (z2) {
                                    if (!z2) {
                                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                        }
                                        if (!z) {
                                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                                        }
                                        z9 = true;
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                    } else {
                                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                        }
                                        if (!z) {
                                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                                        }
                                        z9 = true;
                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                    }
                                } else if (!z2) {
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                    }
                                    if (!z) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z9 = true;
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                } else {
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                    }
                                    if (!z) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z9 = true;
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                }
                                if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                                }
                                tbsDownloadConfig.commit();
                                return z9;
                            }
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            if (z) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                            } else {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                tbsDownloadConfig.setDownloadInterruptCode(-211);
                            }
                            tbsDownloadConfig.commit();
                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                startDecoupleCoreIfNeeded();
                            }
                            str4 = LOGTAG;
                            str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                        } else {
                            j2 = 0;
                        }
                        retryIntervalInSeconds = 86400;
                        if (getRetryIntervalInSeconds() >= j2) {
                            retryIntervalInSeconds = getRetryIntervalInSeconds();
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                        if (z) {
                            i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                        } else {
                            i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        }
                        iH = i14;
                        i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                        if (z) {
                            iH = aq.a().h(c);
                        }
                        TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                        if (!TbsShareManager.isThirdPartyApp(c)) {
                            if (iH <= 0) {
                                if (iH == 0) {
                                    com.tencent.smtt.utils.k.b(aq.a().p(c));
                                }
                            } else if (iH == 0) {
                                com.tencent.smtt.utils.k.b(aq.a().p(c));
                            }
                        }
                        if (!TextUtils.isEmpty(string2)) {
                        }
                        TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                        if (i17 != 0) {
                            i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                            if (i11 > i18) {
                                g.c();
                                aq.a().o(c);
                            }
                            if (TbsShareManager.isThirdPartyApp(c)) {
                                iE = aq.a().e(c, 0);
                                if (iE >= i18) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                            } else {
                                z8 = false;
                            }
                            if (i2 >= i18) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                if (z) {
                                    if (TextUtils.isEmpty(string2)) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -124;
                                    } else if (i18 <= 0) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -125;
                                    } else if (i2 >= i18) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -127;
                                    } else {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -112;
                                    }
                                    map.put(str6, Integer.valueOf(i13));
                                } else {
                                    i12 = -212;
                                    if (TextUtils.isEmpty(string2)) {
                                        i12 = -217;
                                    } else if (i18 <= 0) {
                                        i12 = -218;
                                    } else if (i2 >= i18) {
                                        i12 = -219;
                                    }
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                }
                                tbsDownloadConfig.commit();
                                str4 = LOGTAG;
                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                            } else {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                if (z) {
                                    if (TextUtils.isEmpty(string2)) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -124;
                                    } else if (i18 <= 0) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -125;
                                    } else if (i2 >= i18) {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -127;
                                    } else {
                                        map = tbsDownloadConfig.f3623a;
                                        str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                                        i13 = -112;
                                    }
                                    map.put(str6, Integer.valueOf(i13));
                                } else {
                                    i12 = -212;
                                    if (TextUtils.isEmpty(string2)) {
                                        i12 = -217;
                                    } else if (i18 <= 0) {
                                        i12 = -218;
                                    } else if (i2 >= i18) {
                                        i12 = -219;
                                    }
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                                    tbsDownloadConfig.setDownloadInterruptCode(i12);
                                }
                                tbsDownloadConfig.commit();
                                str4 = LOGTAG;
                                str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                            }
                            if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                g.c();
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                            }
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                            if (i18 > 0) {
                                if (i10 == 1) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                } else {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                                }
                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                            }
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                            tbsDownloadConfig.commit();
                            str7 = str2;
                            if (str7 != null) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                            }
                            if (z2) {
                                if (!z2) {
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                    }
                                    if (!z) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z9 = true;
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                } else {
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                    }
                                    if (!z) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z9 = true;
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                }
                            } else if (!z2) {
                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                }
                                if (!z) {
                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                }
                                z9 = true;
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            } else {
                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                }
                                if (!z) {
                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                }
                                z9 = true;
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            }
                            if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                            }
                            tbsDownloadConfig.commit();
                            return z9;
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        if (z) {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                        } else {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                            tbsDownloadConfig.setDownloadInterruptCode(-211);
                        }
                        tbsDownloadConfig.commit();
                        if (!TbsShareManager.isThirdPartyApp(c)) {
                            startDecoupleCoreIfNeeded();
                        }
                        str4 = LOGTAG;
                        str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                    }
                    TbsLog.i(str4, str5);
                    return false;
                }
            }
        } catch (Exception unused12) {
            z4 = false;
            string = null;
        }
        synchronized (f) {
            if (z4) {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
            }
            if (!TextUtils.isEmpty(str3) && str3.length() == 96) {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str3 + "&" + com.tencent.smtt.utils.o.c());
            }
        }
        if (i5 == 1) {
            if (z) {
                i15 = -110;
            } else {
                i15 = -210;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i15);
            Context context4 = c;
            if (i9 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            QbSdk.reset(context4, z10);
            str4 = LOGTAG;
            str5 = "[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=" + z;
        } else {
            if (!z6) {
                tbsDownloadConfig.setTbsCoreLoadRenameFileLockEnable(z6);
            }
            if (!z7) {
                tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z7);
            }
            if (i8 == 1) {
                QbSdk.resetDecoupleCore(c);
            }
            if (i6 == 1) {
                d.removeMessages(104);
                Message.obtain(d, 104).sendToTarget();
            }
            if (iOptInt == 1) {
                if (jOptLong <= 604800) {
                }
                j2 = 0;
                if (retryIntervalInSeconds <= 0) {
                }
                if (getRetryIntervalInSeconds() >= j2) {
                    retryIntervalInSeconds = getRetryIntervalInSeconds();
                }
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
                if (z) {
                    i14 = jSONObject.getInt("DECOUPLECOREVERSION");
                } else {
                    i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                }
                iH = i14;
                i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                if (z && !TbsShareManager.isThirdPartyApp(c) && iH == 0) {
                    iH = aq.a().h(c);
                }
                TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
                if (!TbsShareManager.isThirdPartyApp(c)) {
                    if (iH <= 0 && iH != aq.a().h(c) && iH == aq.a().i(c)) {
                        aq.a().n(c);
                    } else if (iH == 0) {
                        com.tencent.smtt.utils.k.b(aq.a().p(c));
                    }
                }
                if (!TextUtils.isEmpty(string2) && TbsShareManager.isThirdPartyApp(c)) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    tbsDownloadConfig.commit();
                    if (z) {
                        TbsShareManager.writeCoreInfoForThirdPartyApp(c, i18, false);
                    }
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #4,current app is third app...");
                    return false;
                }
                TbsLog.i(LOGTAG, "in response responseCode is " + i17);
                if (i17 != 0) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                    } else {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                        tbsDownloadConfig.setDownloadInterruptCode(-211);
                    }
                    tbsDownloadConfig.commit();
                    if (!TbsShareManager.isThirdPartyApp(c)) {
                        startDecoupleCoreIfNeeded();
                    }
                    str4 = LOGTAG;
                    str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
                } else {
                    i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                    if (i11 > i18) {
                        g.c();
                        aq.a().o(c);
                    }
                    if (TbsShareManager.isThirdPartyApp(c)) {
                        iE = aq.a().e(c, 0);
                        if (iE >= i18) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                    } else {
                        z8 = false;
                    }
                    if ((i2 >= i18 && !TextUtils.isEmpty(string2) && !z8) || i10 == 1) {
                        if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                            g.c();
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                        TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                        if (i18 > 0) {
                            if (i10 == 1) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                            } else {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                            }
                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                        tbsDownloadConfig.commit();
                        str7 = str2;
                        if (str7 != null) {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                        }
                        if (z2 || !z3 || !aq.a().b(c, i18)) {
                            if (!z2 && z3) {
                                if (g.a(z2, i17 == 1 || i17 == 2)) {
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                    TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                                    tbsLogInfo.setErrorCode(100);
                                    tbsLogInfo.setFailDetail("use local backup apk in needDownload" + g.f3714a);
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                        tbsLogReport2 = TbsLogReport.getInstance(c);
                                        eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                    } else {
                                        tbsLogReport2 = TbsLogReport.getInstance(c);
                                        eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                    }
                                    tbsLogReport2.eventReport(eventType2, tbsLogInfo);
                                    str8 = LOGTAG;
                                    str9 = "[TbsDownloader.readResponse] ##7 set needDownload=false";
                                } else {
                                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                                    }
                                    if (!z) {
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z9 = true;
                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                }
                            } else if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 || !g.a()) {
                                if (!z) {
                                    tbsDownloadConfig.setDownloadInterruptCode(-216);
                                }
                                z9 = true;
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            } else {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(c).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(100);
                                tbsLogInfo2.setFailDetail("installDecoupleCoreFromBackup" + g.f3714a);
                                if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                                    tbsLogReport = TbsLogReport.getInstance(c);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(c);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, tbsLogInfo2);
                                str8 = LOGTAG;
                                str9 = "[TbsDownloader.readResponse] ##8 set needDownload=false";
                            }
                            if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                            }
                            tbsDownloadConfig.commit();
                            return z9;
                        }
                        if (z) {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -113);
                        } else {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -213);
                            tbsDownloadConfig.setDownloadInterruptCode(-213);
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        str8 = LOGTAG;
                        str9 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
                        TbsLog.i(str8, str9);
                        z9 = true;
                        if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                        }
                        tbsDownloadConfig.commit();
                        return z9;
                    }
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        if (TextUtils.isEmpty(string2)) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -124;
                        } else if (i18 <= 0) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -125;
                        } else if (i2 >= i18) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -127;
                        } else {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -112;
                        }
                        map.put(str6, Integer.valueOf(i13));
                    } else {
                        i12 = -212;
                        if (TextUtils.isEmpty(string2)) {
                            i12 = -217;
                        } else if (i18 <= 0) {
                            i12 = -218;
                        } else if (i2 >= i18) {
                            i12 = -219;
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                    }
                    tbsDownloadConfig.commit();
                    str4 = LOGTAG;
                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                }
            } else {
                j2 = 0;
            }
            retryIntervalInSeconds = 86400;
            if (getRetryIntervalInSeconds() >= j2) {
                retryIntervalInSeconds = getRetryIntervalInSeconds();
            }
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(retryIntervalInSeconds));
            if (z) {
                i14 = jSONObject.getInt("DECOUPLECOREVERSION");
            } else {
                i14 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
            }
            iH = i14;
            i10 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
            if (z) {
                iH = aq.a().h(c);
            }
            TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + iH);
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(iH));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i10));
            if (!TbsShareManager.isThirdPartyApp(c)) {
                if (iH <= 0) {
                    if (iH == 0) {
                        com.tencent.smtt.utils.k.b(aq.a().p(c));
                    }
                } else if (iH == 0) {
                    com.tencent.smtt.utils.k.b(aq.a().p(c));
                }
            }
            if (!TextUtils.isEmpty(string2)) {
            }
            TbsLog.i(LOGTAG, "in response responseCode is " + i17);
            if (i17 != 0) {
                i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                if (i11 > i18) {
                    g.c();
                    aq.a().o(c);
                }
                if (TbsShareManager.isThirdPartyApp(c)) {
                    iE = aq.a().e(c, 0);
                    if (iE >= i18) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    TbsLog.i(LOGTAG, "tmpCoreVersion is " + iE + " tbsDownloadVersion is" + i18);
                } else {
                    z8 = false;
                }
                if (i2 >= i18) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        if (TextUtils.isEmpty(string2)) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -124;
                        } else if (i18 <= 0) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -125;
                        } else if (i2 >= i18) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -127;
                        } else {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -112;
                        }
                        map.put(str6, Integer.valueOf(i13));
                    } else {
                        i12 = -212;
                        if (TextUtils.isEmpty(string2)) {
                            i12 = -217;
                        } else if (i18 <= 0) {
                            i12 = -218;
                        } else if (i2 >= i18) {
                            i12 = -219;
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                    }
                    tbsDownloadConfig.commit();
                    str4 = LOGTAG;
                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                } else {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        if (TextUtils.isEmpty(string2)) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -124;
                        } else if (i18 <= 0) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -125;
                        } else if (i2 >= i18) {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -127;
                        } else {
                            map = tbsDownloadConfig.f3623a;
                            str6 = TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                            i13 = -112;
                        }
                        map.put(str6, Integer.valueOf(i13));
                    } else {
                        i12 = -212;
                        if (TextUtils.isEmpty(string2)) {
                            i12 = -217;
                        } else if (i18 <= 0) {
                            i12 = -218;
                        } else if (i2 >= i18) {
                            i12 = -219;
                        }
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i12));
                        tbsDownloadConfig.setDownloadInterruptCode(i12);
                    }
                    tbsDownloadConfig.commit();
                    str4 = LOGTAG;
                    str5 = "version error or downloadUrl empty ,return ahead tbsLocalVersion=" + i2 + " tbsDownloadVersion=" + i18 + " tbsLastDownloadVersion=" + i11 + " downloadUrl=" + string2;
                }
                if (!string2.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                    g.c();
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0);
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0);
                }
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i18));
                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i18);
                if (i18 > 0) {
                    if (i10 == 1) {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                    } else {
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
                    }
                    TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i10);
                }
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string2);
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, strOptString);
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i19));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i20));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i7));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i4));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                tbsDownloadConfig.commit();
                str7 = str2;
                if (str7 != null) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str7);
                }
                if (z2) {
                    if (!z2) {
                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                        }
                        if (!z) {
                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                        }
                        z9 = true;
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                    } else {
                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                        }
                        if (!z) {
                            tbsDownloadConfig.setDownloadInterruptCode(-216);
                        }
                        z9 = true;
                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                    }
                } else if (!z2) {
                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                    }
                    if (!z) {
                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                    }
                    z9 = true;
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                } else {
                    if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                    }
                    if (!z) {
                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                    }
                    z9 = true;
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                }
                if (jSONObject.optInt("stop_pre_oat", 0) == z9) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z9));
                }
                tbsDownloadConfig.commit();
                return z9;
            }
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i17));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
            if (z) {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
            } else {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                tbsDownloadConfig.setDownloadInterruptCode(-211);
            }
            tbsDownloadConfig.commit();
            if (!TbsShareManager.isThirdPartyApp(c)) {
                startDecoupleCoreIfNeeded();
            }
            str4 = LOGTAG;
            str5 = "[TbsDownloader.readResponse] return #5,responseCode=0";
        }
        TbsLog.i(str4, str5);
        return false;
    }

    protected static File b(int i2) {
        String str;
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i3 = 0;
        while (i3 < length) {
            String str2 = coreProviderAppList[i3];
            File file2 = new File(com.tencent.smtt.utils.k.a(c, str2, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : "x5.tbs.org");
            if (file2.exists() && com.tencent.smtt.utils.a.a(c, file2) == i2) {
                str = LOGTAG;
                sb = new StringBuilder();
            } else {
                file2 = new File(com.tencent.smtt.utils.k.a(c, str2, 4, false), "x5.tbs.decouple");
                if (file2.exists() && com.tencent.smtt.utils.a.a(c, file2) == i2) {
                    str = LOGTAG;
                    sb = new StringBuilder();
                } else {
                    i3++;
                    file = file2;
                }
            }
            sb.append("local tbs version fond,path = ");
            sb.append(file2.getAbsolutePath());
            TbsLog.i(str, sb.toString());
            return file2;
        }
        return file;
    }

    @TargetApi(11)
    static void b(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        ak.c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    private static void b(JSONArray jSONArray) throws Throwable {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int iA = aq.a().a(TbsShareManager.getHostCorePathAppDefined());
            boolean z = false;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (jSONArray.optInt(i2) == iA) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return;
            }
            jSONArray.put(iA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x0312 A[Catch: Throwable -> 0x0381, TryCatch #2 {Throwable -> 0x0381, blocks: (B:107:0x02f0, B:109:0x0312, B:110:0x0338, B:113:0x0365, B:112:0x033e), top: B:127:0x02f0 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x033c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x033e A[Catch: Throwable -> 0x0381, TryCatch #2 {Throwable -> 0x0381, blocks: (B:107:0x02f0, B:109:0x0312, B:110:0x0338, B:113:0x0365, B:112:0x033e), top: B:127:0x02f0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:37:0x0108  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0180  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x0221  */
    /* JADX WARN: Code duplicated, block: B:87:0x022d  */
    /* JADX WARN: Code duplicated, block: B:89:0x024f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0299 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x029b  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b4  */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x022d, please report this as an issue */
    public static boolean b(boolean z, boolean z2, boolean z3, boolean z4) throws Throwable {
        TbsDownloadUpload tbsDownloadUpload;
        Map<String, Object> map;
        String str;
        int i2;
        TbsDownloadConfig tbsDownloadConfig;
        File file;
        String str2;
        File file2;
        String str3;
        File file3;
        String str4;
        File file4;
        String str5;
        boolean z5;
        int i3;
        long jCurrentTimeMillis;
        TbsDownloadUpload tbsDownloadUpload2;
        Map<String, Object> map2;
        String str6;
        int i4;
        String str7;
        String str8;
        TbsDownloadUpload tbsDownloadUpload3;
        Map<String, Object> map3;
        String str9;
        int i5;
        Matcher matcher;
        TbsDownloadUpload tbsDownloadUpload4;
        Map<String, Object> map4;
        String str10;
        int i6;
        TbsDownloadUpload tbsDownloadUpload5;
        Map<String, Object> map5;
        String str11;
        int i7;
        if (!z) {
            if (!z3) {
                tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
                map = tbsDownloadUpload.f3625a;
                str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                i2 = TbsListener.ErrorCode.STARTDOWNLOAD_5;
            }
            if (QbSdk.n == null && QbSdk.n.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
                if (!z) {
                    if (!z3) {
                        tbsDownloadUpload5 = TbsDownloadUpload.getInstance(c);
                        map5 = tbsDownloadUpload5.f3625a;
                        str11 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                        i7 = TbsListener.ErrorCode.STARTDOWNLOAD_6;
                    }
                    return false;
                }
                tbsDownloadUpload5 = TbsDownloadUpload.getInstance(c);
                map5 = tbsDownloadUpload5.f3625a;
                str11 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                i7 = TbsListener.ErrorCode.NEEDDOWNLOAD_6;
                map5.put(str11, Integer.valueOf(i7));
                tbsDownloadUpload5.commit();
                return false;
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
            if (aq.a().c(c)) {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
                if (z) {
                    if (!z3) {
                        tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
                        map4 = tbsDownloadUpload4.f3625a;
                        str10 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                        i6 = TbsListener.ErrorCode.STARTDOWNLOAD_7;
                    }
                    return false;
                }
                tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
                map4 = tbsDownloadUpload4.f3625a;
                str10 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                i6 = TbsListener.ErrorCode.NEEDDOWNLOAD_7;
                map4.put(str10, Integer.valueOf(i6));
                tbsDownloadUpload4.commit();
                return false;
            }
            tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
            String strA = com.tencent.smtt.utils.k.a(c, 1);
            if (getOverSea(c)) {
                str2 = "x5.oversea.tbs.org";
            } else {
                str2 = "x5.tbs.org";
            }
            file = new File(strA, str2);
            String strA2 = com.tencent.smtt.utils.k.a(c, 2);
            if (getOverSea(c)) {
                str3 = "x5.oversea.tbs.org";
            } else {
                str3 = "x5.tbs.org";
            }
            file2 = new File(strA2, str3);
            String strA3 = com.tencent.smtt.utils.k.a(c, 3);
            if (getOverSea(c)) {
                str4 = "x5.oversea.tbs.org";
            } else {
                str4 = "x5.tbs.org";
            }
            file3 = new File(strA3, str4);
            String strA4 = com.tencent.smtt.utils.k.a(c, 4);
            if (getOverSea(c)) {
                str5 = "x5.oversea.tbs.org";
            } else {
                str5 = "x5.tbs.org";
            }
            file4 = new File(strA4, str5);
            if (!file4.exists()) {
                if (file3.exists()) {
                    file3.renameTo(file4);
                } else if (file2.exists()) {
                    file2.renameTo(file4);
                } else if (file.exists()) {
                    file.renameTo(file4);
                }
            }
            if (e == null) {
                e = com.tencent.smtt.utils.b.a();
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, e);
                tbsDownloadConfig.commit();
            }
            if (TextUtils.isEmpty(e)) {
                z5 = false;
            } else {
                matcher = null;
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(e);
                } catch (Exception unused) {
                }
                if (matcher == null && matcher.find()) {
                    if (TbsShareManager.isThirdPartyApp(c)) {
                        TbsLog.e(LOGTAG, "don't support x86 devices,skip send request");
                        TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                        if (z) {
                            tbsDownloadConfig.setDownloadInterruptCode(-104);
                            tbsLogInfo.setErrorCode(-104);
                        } else {
                            tbsDownloadConfig.setDownloadInterruptCode(-205);
                            tbsLogInfo.setErrorCode(-205);
                        }
                        tbsLogInfo.setFailDetail("mycpu is " + e);
                        TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                    } else if (z) {
                        tbsDownloadConfig.setDownloadInterruptCode(-104);
                    } else {
                        tbsDownloadConfig.setDownloadInterruptCode(-205);
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
            tbsDownloadConfig.commit();
            JSONObject jSONObjectA = a(z, z2, z3);
            try {
                i3 = jSONObjectA.getInt("TBSV");
            } catch (Exception unused2) {
                i3 = -1;
            }
            if (z5 || i3 != -1) {
                jCurrentTimeMillis = System.currentTimeMillis();
                if (TbsShareManager.isThirdPartyApp(c)) {
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(jCurrentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
                }
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(jCurrentTimeMillis));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, com.tencent.smtt.utils.b.a(c, TBS_METADATA));
                tbsDownloadConfig.commit();
                if (z5) {
                    if (!z) {
                        if (!z3) {
                            tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                            map2 = tbsDownloadUpload2.f3625a;
                            str6 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                            i4 = TbsListener.ErrorCode.STARTDOWNLOAD_8;
                        }
                        return false;
                    }
                    tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                    map2 = tbsDownloadUpload2.f3625a;
                    str6 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                    i4 = TbsListener.ErrorCode.NEEDDOWNLOAD_8;
                    map2.put(str6, Integer.valueOf(i4));
                    tbsDownloadUpload2.commit();
                    return false;
                }
            }
            if (i3 != -1 && !z3) {
                if (z) {
                    tbsDownloadUpload3 = TbsDownloadUpload.getInstance(c);
                    map3 = tbsDownloadUpload3.f3625a;
                    str9 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                    i5 = TbsListener.ErrorCode.NEEDDOWNLOAD_10;
                } else {
                    if (z3) {
                        return false;
                    }
                    tbsDownloadUpload3 = TbsDownloadUpload.getInstance(c);
                    map3 = tbsDownloadUpload3.f3625a;
                    str9 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                    i5 = TbsListener.ErrorCode.STARTDOWNLOAD_10;
                }
                map3.put(str9, Integer.valueOf(i5));
                tbsDownloadUpload3.commit();
                return false;
            }
            try {
                String strD = com.tencent.smtt.utils.v.a(c).d();
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + strD);
                if (z) {
                    if (!z3) {
                        TbsDownloadUpload tbsDownloadUpload6 = TbsDownloadUpload.getInstance(c);
                        tbsDownloadUpload6.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_9));
                        tbsDownloadUpload6.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 1);
                        tbsDownloadUpload6.commit();
                        str7 = LOGTAG;
                        str8 = "sendRequest download 168";
                    }
                    return a(com.tencent.smtt.utils.n.a(strD, jSONObjectA.toString().getBytes("utf-8"), new ao(tbsDownloadConfig, z), false), i3, z, z2, z4);
                }
                TbsDownloadUpload tbsDownloadUpload7 = TbsDownloadUpload.getInstance(c);
                tbsDownloadUpload7.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_9));
                tbsDownloadUpload7.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 1);
                tbsDownloadUpload7.commit();
                str7 = LOGTAG;
                str8 = "sendRequest query 148";
                TbsLog.i(str7, str8);
                return a(com.tencent.smtt.utils.n.a(strD, jSONObjectA.toString().getBytes("utf-8"), new ao(tbsDownloadConfig, z), false), i3, z, z2, z4);
            } catch (Throwable th) {
                th.printStackTrace();
                tbsDownloadConfig.setDownloadInterruptCode(z ? -106 : -206);
                return false;
            }
        }
        tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
        map = tbsDownloadUpload.f3625a;
        str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        i2 = TbsListener.ErrorCode.NEEDDOWNLOAD_5;
        map.put(str, Integer.valueOf(i2));
        tbsDownloadUpload.commit();
        if (QbSdk.n == null) {
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (aq.a().c(c)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
            if (z) {
                if (!z3) {
                    tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
                    map4 = tbsDownloadUpload4.f3625a;
                    str10 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                    i6 = TbsListener.ErrorCode.STARTDOWNLOAD_7;
                }
                return false;
            }
            tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
            map4 = tbsDownloadUpload4.f3625a;
            str10 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
            i6 = TbsListener.ErrorCode.NEEDDOWNLOAD_7;
            map4.put(str10, Integer.valueOf(i6));
            tbsDownloadUpload4.commit();
            return false;
        }
        tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        String strA5 = com.tencent.smtt.utils.k.a(c, 1);
        if (getOverSea(c)) {
            str2 = "x5.oversea.tbs.org";
        } else {
            str2 = "x5.tbs.org";
        }
        file = new File(strA5, str2);
        String strA6 = com.tencent.smtt.utils.k.a(c, 2);
        if (getOverSea(c)) {
            str3 = "x5.oversea.tbs.org";
        } else {
            str3 = "x5.tbs.org";
        }
        file2 = new File(strA6, str3);
        String strA7 = com.tencent.smtt.utils.k.a(c, 3);
        if (getOverSea(c)) {
            str4 = "x5.oversea.tbs.org";
        } else {
            str4 = "x5.tbs.org";
        }
        file3 = new File(strA7, str4);
        String strA8 = com.tencent.smtt.utils.k.a(c, 4);
        if (getOverSea(c)) {
            str5 = "x5.oversea.tbs.org";
        } else {
            str5 = "x5.tbs.org";
        }
        file4 = new File(strA8, str5);
        if (!file4.exists()) {
            if (file3.exists()) {
                file3.renameTo(file4);
            } else if (file2.exists()) {
                file2.renameTo(file4);
            } else if (file.exists()) {
                file.renameTo(file4);
            }
        }
        if (e == null) {
            e = com.tencent.smtt.utils.b.a();
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, e);
            tbsDownloadConfig.commit();
        }
        if (TextUtils.isEmpty(e)) {
            matcher = null;
            matcher = Pattern.compile("i686|mips|x86_64").matcher(e);
            if (matcher == null) {
                z5 = false;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
        tbsDownloadConfig.commit();
        JSONObject jSONObjectA2 = a(z, z2, z3);
        i3 = jSONObjectA2.getInt("TBSV");
        if (z5) {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (TbsShareManager.isThirdPartyApp(c)) {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(jCurrentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
            }
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(jCurrentTimeMillis));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, com.tencent.smtt.utils.b.a(c, TBS_METADATA));
            tbsDownloadConfig.commit();
            if (z5) {
                if (!z) {
                    if (!z3) {
                        tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                        map2 = tbsDownloadUpload2.f3625a;
                        str6 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                        i4 = TbsListener.ErrorCode.STARTDOWNLOAD_8;
                    }
                    return false;
                }
                tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                map2 = tbsDownloadUpload2.f3625a;
                str6 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                i4 = TbsListener.ErrorCode.NEEDDOWNLOAD_8;
                map2.put(str6, Integer.valueOf(i4));
                tbsDownloadUpload2.commit();
                return false;
            }
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            if (TbsShareManager.isThirdPartyApp(c)) {
                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(jCurrentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
            }
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(jCurrentTimeMillis));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, com.tencent.smtt.utils.b.a(c));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(com.tencent.smtt.utils.b.b(c)));
            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, com.tencent.smtt.utils.b.a(c, TBS_METADATA));
            tbsDownloadConfig.commit();
            if (z5) {
                if (!z) {
                    if (!z3) {
                        tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                        map2 = tbsDownloadUpload2.f3625a;
                        str6 = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
                        i4 = TbsListener.ErrorCode.STARTDOWNLOAD_8;
                    }
                    return false;
                }
                tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                map2 = tbsDownloadUpload2.f3625a;
                str6 = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
                i4 = TbsListener.ErrorCode.NEEDDOWNLOAD_8;
                map2.put(str6, Integer.valueOf(i4));
                tbsDownloadUpload2.commit();
                return false;
            }
        }
        if (i3 != -1) {
        }
        String strD2 = com.tencent.smtt.utils.v.a(c).d();
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + strD2);
        if (z) {
            if (!z3) {
                TbsDownloadUpload tbsDownloadUpload8 = TbsDownloadUpload.getInstance(c);
                tbsDownloadUpload8.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_9));
                tbsDownloadUpload8.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 1);
                tbsDownloadUpload8.commit();
                str7 = LOGTAG;
                str8 = "sendRequest download 168";
            }
            return a(com.tencent.smtt.utils.n.a(strD2, jSONObjectA2.toString().getBytes("utf-8"), new ao(tbsDownloadConfig, z), false), i3, z, z2, z4);
        }
        TbsDownloadUpload tbsDownloadUpload9 = TbsDownloadUpload.getInstance(c);
        tbsDownloadUpload9.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_9));
        tbsDownloadUpload9.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 1);
        tbsDownloadUpload9.commit();
        str7 = LOGTAG;
        str8 = "sendRequest query 148";
        TbsLog.i(str7, str8);
        return a(com.tencent.smtt.utils.n.a(strD2, jSONObjectA2.toString().getBytes("utf-8"), new ao(tbsDownloadConfig, z), false), i3, z, z2, z4);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091 A[LOOP:2: B:32:0x0084->B:37:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[EDGE_INSN: B:51:0x0095->B:39:0x0095 BREAK  A[LOOP:2: B:32:0x0084->B:37:0x0091], SYNTHETIC] */
    private static void c(JSONArray jSONArray) {
        int backupDecoupleCoreVersion;
        Context packageContext;
        int i2;
        String str;
        StringBuilder sb;
        boolean z;
        if (TbsPVConfig.getInstance(c).isDisableHostBackupCore()) {
            return;
        }
        for (String str2 : f()) {
            int backupCoreVersion = TbsShareManager.getBackupCoreVersion(c, str2);
            boolean z2 = true;
            if (backupCoreVersion <= 0) {
                backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(c, str2);
                if (backupDecoupleCoreVersion <= 0) {
                    packageContext = TbsShareManager.getPackageContext(c, str2, false);
                    if (packageContext != null || aq.a().f(packageContext)) {
                        i2 = 0;
                        while (true) {
                            if (i2 < jSONArray.length()) {
                                z2 = false;
                                break;
                            } else if (jSONArray.optInt(i2) == backupDecoupleCoreVersion) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (!z2) {
                            jSONArray.put(backupDecoupleCoreVersion);
                        }
                    } else {
                        str = LOGTAG;
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str2);
                        TbsLog.e(str, sb.toString());
                    }
                }
            } else {
                Context packageContext2 = TbsShareManager.getPackageContext(c, str2, false);
                if (packageContext2 == null || aq.a().f(packageContext2)) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jSONArray.length()) {
                            z = false;
                            break;
                        } else {
                            if (jSONArray.optInt(i3) == backupCoreVersion) {
                                z = true;
                                break;
                            }
                            i3++;
                        }
                    }
                    if (!z) {
                        jSONArray.put(backupCoreVersion);
                    }
                    backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(c, str2);
                    if (backupDecoupleCoreVersion <= 0) {
                        packageContext = TbsShareManager.getPackageContext(c, str2, false);
                        if (packageContext != null) {
                        }
                        i2 = 0;
                        while (true) {
                            if (i2 < jSONArray.length()) {
                                z2 = false;
                                break;
                            } else {
                                if (jSONArray.optInt(i2) == backupDecoupleCoreVersion) {
                                    break;
                                    break;
                                }
                                i2++;
                            }
                        }
                        if (!z2) {
                            jSONArray.put(backupDecoupleCoreVersion);
                        }
                    }
                } else {
                    str = LOGTAG;
                    sb = new StringBuilder();
                }
                sb.append("host check failed,packageName = ");
                sb.append(str2);
                TbsLog.e(str, sb.toString());
            }
        }
    }

    private static boolean c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    private static synchronized void d() {
        if (h == null) {
            h = ap.a();
            try {
                g = new ak(c);
                d = new an(h.getLooper());
            } catch (Exception unused) {
                i = true;
                TbsLog.e(LOGTAG, "TbsApkDownloader init has Exception");
            }
        }
    }

    private static boolean e() throws Throwable {
        try {
            return TbsDownloadConfig.getInstance(c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    private static String[] f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.f(c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[length + 1];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    private static JSONArray g() throws Throwable {
        if (!TbsShareManager.isThirdPartyApp(c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        a(jSONArray);
        c(jSONArray);
        b(jSONArray);
        return jSONArray;
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return aq.a().h(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return aq.a().h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        if (!k) {
            k = true;
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                j = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + j);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + j);
        }
        return j;
    }

    public static long getRetryIntervalInSeconds() {
        return l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static boolean h() {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else {
            if (com.tencent.smtt.utils.k.b(c)) {
                if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                    long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                    if (j2 >= tbsDownloadConfig.getDownloadMaxflow()) {
                        TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                        i2 = -120;
                    }
                }
                return true;
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    public static boolean isDownloadForeground() {
        ak akVar = g;
        return akVar != null && akVar.d();
    }

    public static synchronized boolean isDownloading() {
        TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + f3626a);
        return f3626a;
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        boolean zContains;
        boolean z4;
        int i2;
        TbsDownloadUpload.clear();
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_1));
        tbsDownloadUpload.commit();
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (aq.f3723b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1,return false");
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1));
            tbsDownloadUpload.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        c = context.getApplicationContext();
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2,return false");
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_2));
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2));
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        d();
        if (i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3,return false");
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_3));
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3));
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean zA = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + zA);
        if (zA) {
            a(z2, tbsDownloaderCallback, z3);
            tbsDownloadConfig.setDownloadInterruptCode(-114);
        } else {
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.NEEDDOWNLOAD_4));
            tbsDownloadUpload.commit();
        }
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        if (QbSdk.c || !TbsShareManager.isThirdPartyApp(context)) {
            zContains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + zContains);
            z4 = (zContains || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z4 = false;
            zContains = false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z4 + ",hasNeedDownloadKey=" + zContains);
        if (!z4) {
            int iM = aq.a().m(c);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + iM + ",needSendRequest=" + zA);
            if (zA || iM <= 0) {
                d.removeMessages(103);
                ((iM > 0 || zA) ? Message.obtain(d, 103, 1, 0, c) : Message.obtain(d, 103, 0, 0, c)).sendToTarget();
                i2 = -121;
            } else {
                i2 = -119;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i2);
        } else if (h()) {
            tbsDownloadConfig.setDownloadInterruptCode(-118);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#6");
        } else {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z4 = false;
        }
        if (!zA && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z4);
        tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z4 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4));
        tbsDownloadUpload.commit();
        return z4;
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != aq.a().h(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
    }

    public static boolean needSendRequest(Context context, boolean z) throws Throwable {
        c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!a(c, z)) {
            return false;
        }
        int iM = aq.a().m(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + iM);
        if (iM > 0) {
            return false;
        }
        if (a(c, false, true)) {
            return true;
        }
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        boolean zContains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + zContains);
        boolean z2 = !zContains ? true : tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z2);
        boolean z3 = z2 && h();
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z3);
        return z3;
    }

    public static void setAppContext(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        c = context.getApplicationContext();
    }

    public static void setRetryIntervalInSeconds(Context context, long j2) {
        if (context == null) {
            return;
        }
        if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
            l = j2;
        }
        TbsLog.i(LOGTAG, "mRetryIntervalInSeconds is " + l);
    }

    public static boolean startDecoupleCoreIfNeeded() throws Throwable {
        String str;
        StringBuilder sb;
        int iH;
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(c)) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1 || d == null) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        long j2 = TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L);
        if (System.currentTimeMillis() - j2 < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i2 <= 0 || i2 == aq.a().h(c)) {
            str = LOGTAG;
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" getTbsCoreShareDecoupleCoreVersion is ");
            iH = aq.a().h(c);
        } else {
            if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #4");
                f3626a = true;
                d.removeMessages(108);
                Message messageObtain = Message.obtain(d, 108, QbSdk.m);
                messageObtain.arg1 = 0;
                messageObtain.sendToTarget();
                TbsDownloadConfig.getInstance(c).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
                return true;
            }
            str = LOGTAG;
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
            sb.append(TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            sb.append(" deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
            iH = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        sb.append(iH);
        TbsLog.i(str, sb.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_1));
        tbsDownloadUpload.commit();
        TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
        if (aq.f3723b) {
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_2));
            tbsDownloadUpload.commit();
            return;
        }
        int i2 = 1;
        f3626a = true;
        c = context.getApplicationContext();
        TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-200);
        if (Build.VERSION.SDK_INT < 8) {
            QbSdk.m.onDownloadFinish(110);
            TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-201);
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_3));
            tbsDownloadUpload.commit();
            return;
        }
        d();
        if (i) {
            QbSdk.m.onDownloadFinish(TbsListener.ErrorCode.THREAD_INIT_ERROR);
            TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-202);
            tbsDownloadUpload.f3625a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf(TbsListener.ErrorCode.STARTDOWNLOAD_4));
            tbsDownloadUpload.commit();
            return;
        }
        if (z) {
            stopDownload();
        }
        d.removeMessages(101);
        d.removeMessages(100);
        Message messageObtain = Message.obtain(d, 101, QbSdk.m);
        if (!z) {
            i2 = 0;
        }
        messageObtain.arg1 = i2;
        messageObtain.sendToTarget();
    }

    public static void stopDownload() {
        if (i) {
            return;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
        ak akVar = g;
        if (akVar != null) {
            akVar.b();
        }
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(100);
            d.removeMessages(101);
            d.removeMessages(108);
        }
    }
}
