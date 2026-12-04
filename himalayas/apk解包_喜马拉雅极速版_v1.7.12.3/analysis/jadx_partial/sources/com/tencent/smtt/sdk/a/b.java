package com.tencent.smtt.sdk.a;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsCoreLoadStat;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.sdk.TbsShareManager;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.o;
import com.tencent.smtt.utils.p;
import com.tencent.smtt.utils.s;
import com.tencent.smtt.utils.v;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static byte[] f3681a;

    static {
        try {
            f3681a = "65dRa93L".getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    private static String a(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                byte[] bArrDigest = messageDigest.digest();
                if (bArrDigest != null) {
                    StringBuilder sb = new StringBuilder("");
                    if (bArrDigest != null && bArrDigest.length > 0) {
                        for (int i = 0; i < bArrDigest.length; i++) {
                            String upperCase = Integer.toHexString(bArrDigest[i] & 255).toUpperCase();
                            if (i > 0) {
                                sb.append(Constants.COLON_SEPARATOR);
                            }
                            if (upperCase.length() < 2) {
                                sb.append(0);
                            }
                            sb.append(upperCase);
                        }
                        return sb.toString();
                    }
                    return null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void a(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        new c("HttpUtils", thirdAppInfoNew, context).start();
    }

    private static void a(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    public static void a(Context context, String str, String str2, String str3, int i, boolean z, long j, boolean z2) {
        if (QbSdk.getSettings() != null && QbSdk.getSettings().containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.getSettings().get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            TbsLog.i("sdkreport", "[HttpUtils.doReport] -- SET_SENDREQUEST_AND_UPLOAD is false");
            return;
        }
        String str4 = "";
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (TbsConfig.APP_QQ.equals(applicationInfo.packageName)) {
                str4 = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0).versionName;
                if (!TextUtils.isEmpty(QbSdk.getQQBuildNumber())) {
                    str4 = str4 + "." + QbSdk.getQQBuildNumber();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            ThirdAppInfoNew thirdAppInfoNew = new ThirdAppInfoNew();
            thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
            v.a(context);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
            thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.b(context);
            String strA = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
            if (!TextUtils.isEmpty(strA)) {
                thirdAppInfoNew.sMetaData = strA;
            }
            thirdAppInfoNew.sGuid = str;
            if (z) {
                thirdAppInfoNew.sQua2 = str2;
                thirdAppInfoNew.bIsSandboxMode = z2;
            } else {
                thirdAppInfoNew.sQua2 = s.a(context);
            }
            thirdAppInfoNew.sLc = str3;
            String strE = com.tencent.smtt.utils.b.e(context);
            String strC = com.tencent.smtt.utils.b.c(context);
            String strD = com.tencent.smtt.utils.b.d(context);
            String strF = com.tencent.smtt.utils.b.f(context);
            if (strC != null && !"".equals(strC)) {
                thirdAppInfoNew.sImei = strC;
            }
            if (strD != null && !"".equals(strD)) {
                thirdAppInfoNew.sImsi = strD;
            }
            if (!TextUtils.isEmpty(strF)) {
                thirdAppInfoNew.sAndroidID = strF;
            }
            if (strE != null && !"".equals(strE)) {
                thirdAppInfoNew.sMac = strE;
            }
            thirdAppInfoNew.iPv = i;
            int i2 = 1;
            if (!TbsShareManager.isThirdPartyApp(context)) {
                if (!z) {
                    i2 = 0;
                }
                thirdAppInfoNew.iCoreType = i2;
                if (z && z2) {
                    thirdAppInfoNew.iCoreType = 3;
                }
            } else if (z) {
                if (TbsShareManager.getCoreFormOwn()) {
                    thirdAppInfoNew.iCoreType = 2;
                } else {
                    thirdAppInfoNew.iCoreType = 1;
                }
                if (z2) {
                    thirdAppInfoNew.iCoreType = 3;
                }
            } else {
                thirdAppInfoNew.iCoreType = 0;
            }
            thirdAppInfoNew.sAppVersionName = str4;
            thirdAppInfoNew.sAppSignature = a(context);
            if (!z) {
                thirdAppInfoNew.sWifiConnectedTime = j;
                thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
            }
            a(thirdAppInfoNew, context.getApplicationContext());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.InputStream] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String b(HttpURLConnection httpURLConnection, String str, boolean z) throws Throwable {
        Exception e;
        String str2 = "";
        ?? r1 = 0;
        byteArrayOutputStream = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        r1 = 0;
        try {
            try {
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    String contentEncoding = httpURLConnection.getContentEncoding();
                    if (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) {
                        httpURLConnection = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream : new InflaterInputStream(inputStream, new Inflater(true));
                    } else {
                        httpURLConnection = new GZIPInputStream(inputStream);
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[TbsListener.ErrorCode.DOWNLOAD_INTERRUPT];
                            while (true) {
                                int i = httpURLConnection.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i);
                            }
                            str2 = z ? new String(o.a().c(byteArrayOutputStream2.toByteArray())) : new String(o.b(byteArrayOutputStream2.toByteArray(), str));
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            if (httpURLConnection != 0) {
                                httpURLConnection.close();
                            }
                        } catch (Exception e3) {
                            e = e3;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            e.printStackTrace();
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (httpURLConnection != 0) {
                                httpURLConnection.close();
                            }
                            httpURLConnection = "HttpUtils";
                            StringBuilder sb = new StringBuilder();
                            sb.append("getResponseFromConnection,response=");
                            sb.append(str2);
                            r1 = ";isUseRSA=";
                            sb.append(";isUseRSA=");
                            sb.append(z);
                            TbsLog.i("HttpUtils", sb.toString());
                            return str2;
                        } catch (Throwable th) {
                            th = th;
                            r1 = byteArrayOutputStream2;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (httpURLConnection == 0) {
                                throw th;
                            }
                            try {
                                httpURLConnection.close();
                                throw th;
                            } catch (IOException e6) {
                                e6.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            } catch (Exception e9) {
                e = e9;
                httpURLConnection = 0;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = 0;
            }
            httpURLConnection = "HttpUtils";
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getResponseFromConnection,response=");
            sb2.append(str2);
            r1 = ";isUseRSA=";
            sb2.append(";isUseRSA=");
            sb2.append(z);
            TbsLog.i("HttpUtils", sb2.toString());
            return str2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (String str2 : str.split("\\|")) {
                try {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length == 2) {
                        a(context, strArrSplit[0], strArrSplit[1]);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            TbsPVConfig.getInstance(context).commit();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject c(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        String str;
        int i;
        String str2;
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("APPNAME", thirdAppInfoNew.sAppName);
            jSONObject.put("TIME", thirdAppInfoNew.sTime);
            jSONObject.put("QUA2", thirdAppInfoNew.sQua2);
            jSONObject.put("LC", thirdAppInfoNew.sLc);
            jSONObject.put("GUID", thirdAppInfoNew.sGuid);
            jSONObject.put("IMEI", thirdAppInfoNew.sImei);
            jSONObject.put("IMSI", thirdAppInfoNew.sImsi);
            jSONObject.put("MAC", thirdAppInfoNew.sMac);
            jSONObject.put("PV", thirdAppInfoNew.iPv);
            jSONObject.put("CORETYPE", thirdAppInfoNew.iCoreType);
            jSONObject.put("APPVN", thirdAppInfoNew.sAppVersionName);
            jSONObject.put("APPMETADATA", thirdAppInfoNew.sMetaData);
            jSONObject.put("VERSION_CODE", thirdAppInfoNew.sVersionCode);
            jSONObject.put("CPU", thirdAppInfoNew.sCpu);
            if ("com.tencent.mm".equals(thirdAppInfoNew.sAppName) || TbsConfig.APP_QQ.equals(thirdAppInfoNew.sAppName) || TbsConfig.APP_DEMO.equals(thirdAppInfoNew.sAppName)) {
                TbsDownloadUpload tbsDownloadUpload = new TbsDownloadUpload(context);
                tbsDownloadUpload.readTbsDownloadInfo(context);
                jSONObject.put("SIGNATURE", "" + tbsDownloadUpload.getNeedDownloadCode() + Constants.COLON_SEPARATOR + tbsDownloadUpload.getStartDownloadCode() + Constants.COLON_SEPARATOR + tbsDownloadUpload.getNeedDownloadReturn() + Constants.COLON_SEPARATOR + tbsDownloadUpload.getLocalCoreVersion());
            } else {
                if (thirdAppInfoNew.sAppSignature == null) {
                    str2 = "SIGNATURE";
                    str3 = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                } else {
                    str2 = "SIGNATURE";
                    str3 = thirdAppInfoNew.sAppSignature;
                }
                jSONObject.put(str2, str3);
            }
            jSONObject.put("PROTOCOL_VERSION", 3);
            jSONObject.put("ANDROID_ID", thirdAppInfoNew.sAndroidID);
            if (TbsShareManager.isThirdPartyApp(context)) {
                jSONObject.put("HOST_COREVERSION", TbsShareManager.getHostCoreVersions(context));
            } else {
                jSONObject.put("HOST_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
                jSONObject.put("DECOUPLE_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
            }
            if (thirdAppInfoNew.iCoreType == 0) {
                jSONObject.put("WIFICONNECTEDTIME", thirdAppInfoNew.sWifiConnectedTime);
                jSONObject.put("CORE_EXIST", thirdAppInfoNew.localCoreVersion);
                int i2 = TbsCoreLoadStat.mLoadErrorCode;
                if (thirdAppInfoNew.localCoreVersion <= 0) {
                    jSONObject.put("TBS_ERROR_CODE", TbsDownloadConfig.getInstance(context).getDownloadInterruptCode());
                } else {
                    jSONObject.put("TBS_ERROR_CODE", i2);
                }
                if (i2 == -1) {
                    TbsLog.e("sdkreport", "ATTENTION: Load errorCode missed!");
                }
            }
            TbsDownloadConfig.getInstance(context).uploadDownloadInterruptCodeIfNeeded(context);
            try {
                if (QbSdk.getTID() != null) {
                    if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_QQ)) {
                        jSONObject.put("TID", p.a().a(QbSdk.getTID()));
                        str = "TIDTYPE";
                        i = 1;
                    } else if (thirdAppInfoNew.sAppName.equals("com.tencent.mm")) {
                        jSONObject.put("TID", QbSdk.getTID());
                        str = "TIDTYPE";
                        i = 0;
                    }
                    jSONObject.put(str, i);
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            TbsLog.e("sdkreport", "getPostData exception!");
            return null;
        }
    }
}
