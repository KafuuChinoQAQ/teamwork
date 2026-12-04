package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.e;
import com.umeng.commonsdk.proguard.s;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4150a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f4151b = "";
    private static final String c = "EnvelopeManager";
    private static String d;
    private static boolean f;
    private int e = 0;

    public static long a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        JSONObject jSONObjectB = b(context);
        if (jSONObjectB != null && jSONObjectB.toString() != null && jSONObjectB.toString().getBytes() != null) {
            long length = jSONObjectB.toString().getBytes().length;
            if (ULog.DEBUG) {
                Log.i(c, "headerLen size is " + length);
            }
            j -= length;
        }
        if (ULog.DEBUG) {
            Log.i(c, "free size is " + j);
        }
        return j;
    }

    private JSONObject a(int i, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x02f2 A[Catch: Exception -> 0x02ec, TRY_ENTER, TryCatch #1 {Exception -> 0x02ec, blocks: (B:132:0x02dc, B:142:0x02f2, B:144:0x02fa, B:145:0x02fe, B:147:0x0304, B:149:0x030a, B:151:0x030e, B:153:0x0312), top: B:168:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02fa A[Catch: Exception -> 0x02ec, TryCatch #1 {Exception -> 0x02ec, blocks: (B:132:0x02dc, B:142:0x02f2, B:144:0x02fa, B:145:0x02fe, B:147:0x0304, B:149:0x030a, B:151:0x030e, B:153:0x0312), top: B:168:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0304 A[Catch: Exception -> 0x02ec, TryCatch #1 {Exception -> 0x02ec, blocks: (B:132:0x02dc, B:142:0x02f2, B:144:0x02fa, B:145:0x02fe, B:147:0x0304, B:149:0x030a, B:151:0x030e, B:153:0x0312), top: B:168:0x02dc }] */
    public JSONObject a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> itKeys;
        String next;
        String str;
        String string;
        Envelope envelopeA;
        String str2;
        String str3;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        JSONObject jSONObject3 = null;
        if (context == null || jSONObject2 == null) {
            return a(110, (JSONObject) null);
        }
        try {
            JSONObject jSONObjectB = b(context);
            if (jSONObjectB != null && jSONObject != null) {
                jSONObjectB = a(jSONObjectB, jSONObject);
            }
            if (jSONObjectB != null && jSONObject2 != null) {
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (next2 != null && (next2 instanceof String) && (str3 = next2) != null && jSONObject2.opt(str3) != null) {
                        try {
                            jSONObjectB.put(str3, jSONObject2.opt(str3));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (jSONObjectB != null) {
                StringBuilder sb = new StringBuilder();
                if (jSONObjectB.length() > 0) {
                    if (jSONObjectB.has("push")) {
                        String strOptString = jSONObjectB.optJSONObject("header").optString(e.au);
                        if (!TextUtils.isEmpty(e.ao) && !TextUtils.isEmpty(strOptString)) {
                            sb.append(e.ao);
                            sb.append("==");
                            sb.append(strOptString);
                            sb.append("&=");
                        }
                    }
                    if (jSONObjectB.has("share")) {
                        String strOptString2 = jSONObjectB.optJSONObject("header").optString(e.av);
                        if (!TextUtils.isEmpty(e.ap) && !TextUtils.isEmpty(strOptString2)) {
                            sb.append(e.ap);
                            sb.append("==");
                            sb.append(strOptString2);
                            sb.append("&=");
                        }
                    }
                    if (jSONObjectB.has("analytics")) {
                        if (jSONObjectB.has("dplus")) {
                            str2 = "ad";
                        } else {
                            str2 = e.al;
                            if (jSONObjectB.optJSONObject("header").has("st")) {
                                str2 = e.ar;
                            }
                        }
                        String strOptString3 = jSONObjectB.optJSONObject("header").optString("sdk_version");
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(strOptString3)) {
                            sb.append(str2);
                            sb.append("==");
                            sb.append(strOptString3);
                            sb.append("&=");
                        }
                    }
                    if (jSONObjectB.has("dplus")) {
                        String strOptString4 = jSONObjectB.optJSONObject("header").optString("sdk_version");
                        if (jSONObjectB.has("analytics")) {
                            if (!sb.toString().contains("ad") && !TextUtils.isEmpty("ad") && !TextUtils.isEmpty(strOptString4)) {
                                sb.append("ad");
                                sb.append("==");
                                sb.append(strOptString4);
                                sb.append("&=");
                            }
                        } else if (!TextUtils.isEmpty(e.am) && !TextUtils.isEmpty(strOptString4)) {
                            sb.append(e.am);
                            sb.append("==");
                            sb.append(strOptString4);
                            sb.append("&=");
                        }
                    }
                    if (jSONObjectB.has(e.ak)) {
                        String strOptString5 = jSONObjectB.optJSONObject("header").optString(e.aw);
                        if (!TextUtils.isEmpty(e.aq) && !TextUtils.isEmpty(strOptString5)) {
                            sb.append(e.aq);
                            sb.append("==");
                            sb.append(strOptString5);
                            sb.append("&=");
                        }
                    }
                }
                string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return a(101, jSONObjectB);
                }
                if (string.endsWith("&=")) {
                    string = string.substring(0, string.length() - 2);
                }
            } else {
                string = null;
            }
            if (jSONObjectB != null) {
                try {
                    com.umeng.commonsdk.statistics.idtracking.e eVarA = com.umeng.commonsdk.statistics.idtracking.e.a(context);
                    if (eVarA != null) {
                        eVarA.a();
                        String strEncodeToString = Base64.encodeToString(new s().a(eVarA.b()), 0);
                        if (!TextUtils.isEmpty(strEncodeToString)) {
                            JSONObject jSONObject4 = jSONObjectB.getJSONObject("header");
                            jSONObject4.put(e.V, strEncodeToString);
                            jSONObjectB.put("header", jSONObject4);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (jSONObjectB != null && DataHelper.largeThanMaxSize(jSONObjectB.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return a(113, jSONObjectB);
            }
            if (jSONObjectB != null) {
                envelopeA = a(context, jSONObjectB.toString().getBytes());
                if (envelopeA == null) {
                    return a(111, jSONObjectB);
                }
            } else {
                envelopeA = null;
            }
            if (envelopeA != null && DataHelper.largeThanMaxSize(envelopeA.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return a(114, jSONObjectB);
            }
            int iA = a(context, envelopeA, string, jSONObjectB != null ? jSONObjectB.optJSONObject("header").optString("app_version") : null);
            if (iA != 0) {
                return a(iA, jSONObjectB);
            }
            if (ULog.DEBUG) {
                Log.i(c, "constructHeader size is " + jSONObjectB.toString().getBytes().length);
            }
            return jSONObjectB;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("header", jSONObject);
                    } catch (JSONException unused3) {
                    } catch (Exception e) {
                        e = e;
                        jSONObject3 = jSONObject5;
                        UMCrashManager.reportCrash(context, e);
                        return a(110, jSONObject3);
                    }
                    jSONObject3 = jSONObject5;
                    if (jSONObject2 != null) {
                        if (jSONObject3 == null) {
                            jSONObject3 = new JSONObject();
                        }
                        if (jSONObject2 != null) {
                            itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                next = itKeys.next();
                                if (next == null && (next instanceof String) && (str = next) != null && jSONObject2.opt(str) != null) {
                                    try {
                                        jSONObject3.put(str, jSONObject2.opt(str));
                                    } catch (Exception unused4) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else if (jSONObject2 != null) {
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                if (jSONObject2 != null) {
                    itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        next = itKeys.next();
                        if (next == null) {
                        }
                    }
                }
            }
            return a(110, jSONObject3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0253 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x020b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0213 A[Catch: ClassNotFoundException | Throwable -> 0x022c, Exception -> 0x0239, TRY_LEAVE, TryCatch #1 {Exception -> 0x0239, blocks: (B:49:0x0207, B:51:0x020b, B:53:0x0213, B:57:0x022d, B:59:0x0233), top: B:96:0x0207, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x022a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0233 A[Catch: Exception -> 0x0239, Throwable -> 0x02a3, TRY_LEAVE, TryCatch #1 {Exception -> 0x0239, blocks: (B:49:0x0207, B:51:0x020b, B:53:0x0213, B:57:0x022d, B:59:0x0233), top: B:96:0x0207, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0249 A[Catch: Exception -> 0x024f, Throwable -> 0x02a3, TRY_LEAVE, TryCatch #0 {Exception -> 0x024f, blocks: (B:63:0x023d, B:65:0x0249), top: B:94:0x023d, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0257 A[Catch: Exception -> 0x0266, Throwable -> 0x02a3, TryCatch #3 {Throwable -> 0x02a3, blocks: (B:3:0x0001, B:6:0x000f, B:41:0x01c0, B:42:0x01e1, B:43:0x01f3, B:45:0x01fd, B:49:0x0207, B:57:0x022d, B:59:0x0233, B:63:0x023d, B:65:0x0249, B:69:0x0253, B:71:0x0257, B:73:0x025d, B:74:0x0266, B:75:0x0274, B:77:0x027e, B:79:0x0281, B:82:0x028c, B:84:0x0291, B:86:0x0297, B:68:0x0250, B:62:0x023a, B:48:0x0204, B:9:0x001b, B:11:0x006d, B:13:0x007c, B:15:0x0086, B:16:0x008b, B:18:0x0095, B:19:0x009a, B:21:0x00a4, B:22:0x00a9, B:24:0x0107, B:25:0x0124, B:27:0x0168, B:32:0x0189, B:34:0x0193, B:35:0x019a, B:37:0x01b0, B:38:0x01b7, B:28:0x0170, B:30:0x017a, B:31:0x0182, B:12:0x0075, B:51:0x020b, B:53:0x0213), top: B:100:0x0001, inners: #0, #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x027e A[Catch: Throwable -> 0x02a3, TRY_LEAVE, TryCatch #3 {Throwable -> 0x02a3, blocks: (B:3:0x0001, B:6:0x000f, B:41:0x01c0, B:42:0x01e1, B:43:0x01f3, B:45:0x01fd, B:49:0x0207, B:57:0x022d, B:59:0x0233, B:63:0x023d, B:65:0x0249, B:69:0x0253, B:71:0x0257, B:73:0x025d, B:74:0x0266, B:75:0x0274, B:77:0x027e, B:79:0x0281, B:82:0x028c, B:84:0x0291, B:86:0x0297, B:68:0x0250, B:62:0x023a, B:48:0x0204, B:9:0x001b, B:11:0x006d, B:13:0x007c, B:15:0x0086, B:16:0x008b, B:18:0x0095, B:19:0x009a, B:21:0x00a4, B:22:0x00a9, B:24:0x0107, B:25:0x0124, B:27:0x0168, B:32:0x0189, B:34:0x0193, B:35:0x019a, B:37:0x01b0, B:38:0x01b7, B:28:0x0170, B:30:0x017a, B:31:0x0182, B:12:0x0075, B:51:0x020b, B:53:0x0213), top: B:100:0x0001, inners: #0, #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0291 A[Catch: Throwable -> 0x02a3, TryCatch #3 {Throwable -> 0x02a3, blocks: (B:3:0x0001, B:6:0x000f, B:41:0x01c0, B:42:0x01e1, B:43:0x01f3, B:45:0x01fd, B:49:0x0207, B:57:0x022d, B:59:0x0233, B:63:0x023d, B:65:0x0249, B:69:0x0253, B:71:0x0257, B:73:0x025d, B:74:0x0266, B:75:0x0274, B:77:0x027e, B:79:0x0281, B:82:0x028c, B:84:0x0291, B:86:0x0297, B:68:0x0250, B:62:0x023a, B:48:0x0204, B:9:0x001b, B:11:0x006d, B:13:0x007c, B:15:0x0086, B:16:0x008b, B:18:0x0095, B:19:0x009a, B:21:0x00a4, B:22:0x00a9, B:24:0x0107, B:25:0x0124, B:27:0x0168, B:32:0x0189, B:34:0x0193, B:35:0x019a, B:37:0x01b0, B:38:0x01b7, B:28:0x0170, B:30:0x017a, B:31:0x0182, B:12:0x0075, B:51:0x020b, B:53:0x0213), top: B:100:0x0001, inners: #0, #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static JSONObject b(Context context) {
        JSONObject jSONObject;
        byte[] bArrA;
        String strImprintProperty;
        String str;
        Class<?> cls;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (!TextUtils.isEmpty(d)) {
                try {
                    jSONObject = new JSONObject(d);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                jSONObject = new JSONObject();
                jSONObject.put(e.o, DeviceConfig.getAppMD5Signature(context));
                jSONObject.put(e.p, DeviceConfig.getAppSHA1Key(context));
                jSONObject.put(e.q, DeviceConfig.getAppHashKey(context));
                jSONObject.put("app_version", DeviceConfig.getAppVersionName(context));
                jSONObject.put("version_code", Integer.parseInt(DeviceConfig.getAppVersionCode(context)));
                jSONObject.put(e.u, DeviceConfig.getDeviceIdUmengMD5(context));
                jSONObject.put(e.v, DeviceConfig.getCPU());
                String mccmnc = DeviceConfig.getMCCMNC(context);
                if (!TextUtils.isEmpty(mccmnc)) {
                    jSONObject.put(e.A, mccmnc);
                    f4151b = mccmnc;
                } else {
                    jSONObject.put(e.A, "");
                }
                String subOSName = DeviceConfig.getSubOSName(context);
                if (!TextUtils.isEmpty(subOSName)) {
                    jSONObject.put(e.J, subOSName);
                }
                String subOSVersion = DeviceConfig.getSubOSVersion(context);
                if (!TextUtils.isEmpty(subOSVersion)) {
                    jSONObject.put(e.K, subOSVersion);
                }
                String deviceType = DeviceConfig.getDeviceType(context);
                if (!TextUtils.isEmpty(deviceType)) {
                    jSONObject.put(e.af, deviceType);
                }
                jSONObject.put("package_name", DeviceConfig.getPackageName(context));
                jSONObject.put(e.t, "Android");
                jSONObject.put("device_id", DeviceConfig.getDeviceId(context));
                jSONObject.put("device_model", Build.MODEL);
                jSONObject.put(e.D, Build.BOARD);
                jSONObject.put(e.E, Build.BRAND);
                jSONObject.put(e.F, Build.TIME);
                jSONObject.put(e.G, Build.MANUFACTURER);
                jSONObject.put(e.H, Build.ID);
                jSONObject.put(e.I, Build.DEVICE);
                jSONObject.put(e.w, "Android");
                jSONObject.put(e.x, Build.VERSION.RELEASE);
                int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                if (resolutionArray != null) {
                    jSONObject.put(e.y, resolutionArray[1] + "*" + resolutionArray[0]);
                }
                jSONObject.put(e.z, DeviceConfig.getMac(context));
                jSONObject.put(e.L, DeviceConfig.getTimeZone(context));
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                jSONObject.put(e.N, localeInfo[0]);
                jSONObject.put(e.M, localeInfo[1]);
                jSONObject.put(e.O, DeviceConfig.getNetworkOperatorName(context));
                jSONObject.put(e.r, DeviceConfig.getAppName(context));
                String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    jSONObject.put(e.P, "wifi");
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject.put(e.P, "2G/3G");
                } else {
                    jSONObject.put(e.P, "unknow");
                }
                if (!"".equals(networkAccessMode[1])) {
                    jSONObject.put(e.Q, networkAccessMode[1]);
                }
                jSONObject.put(e.f4103b, SdkVersion.SDK_VERSION);
                jSONObject.put(e.c, SdkVersion.SDK_TYPE);
                if (!TextUtils.isEmpty(f4150a)) {
                    jSONObject.put("module", f4150a);
                }
                d = jSONObject.toString();
            }
            if (jSONObject == null) {
                return null;
            }
            try {
                jSONObject.put(e.R, sharedPreferences.getInt("successful_request", 0));
                jSONObject.put(e.S, sharedPreferences.getInt(e.S, 0));
                jSONObject.put(e.T, sharedPreferences.getInt("last_request_spent_ms", 0));
            } catch (Exception unused2) {
            }
            jSONObject.put("channel", UMUtils.getChannel(context));
            jSONObject.put("appkey", UMUtils.getAppkey(context));
            try {
                String deviceToken = UMUtils.getDeviceToken(context);
                if (!TextUtils.isEmpty(deviceToken)) {
                    jSONObject.put(e.f4102a, deviceToken);
                    try {
                        if (SdkVersion.SDK_TYPE != 1) {
                            try {
                                cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
                                if (cls != null) {
                                    str = (String) cls.getMethod("getUmtt", Context.class).invoke(cls, context);
                                } else {
                                    str = null;
                                }
                            } catch (Throwable unused3) {
                                str = null;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put(e.e, str);
                                try {
                                    strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                                    if (!TextUtils.isEmpty(strImprintProperty)) {
                                        jSONObject.put(e.f, strImprintProperty);
                                        try {
                                            if (SdkVersion.SDK_TYPE != 1 && com.umeng.commonsdk.proguard.a.b(context) != null) {
                                                jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                            }
                                        } catch (Exception unused4) {
                                        }
                                        try {
                                            jSONObject.put("wrapper_type", a.f4148a);
                                            jSONObject.put("wrapper_version", a.f4149b);
                                        } catch (Exception unused5) {
                                        }
                                        bArrA = ImprintHandler.getImprintService(context).a();
                                        if (bArrA == null && bArrA.length > 0) {
                                            try {
                                                jSONObject.put(e.U, Base64.encodeToString(bArrA, 0));
                                            } catch (JSONException e) {
                                                UMCrashManager.reportCrash(context, e);
                                            }
                                            if (jSONObject != null) {
                                                return new JSONObject().put("header", jSONObject);
                                            }
                                        } else if (jSONObject != null && jSONObject.length() > 0) {
                                            return new JSONObject().put("header", jSONObject);
                                        }
                                    } else {
                                        if (SdkVersion.SDK_TYPE != 1) {
                                            jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                        }
                                        jSONObject.put("wrapper_type", a.f4148a);
                                        jSONObject.put("wrapper_version", a.f4149b);
                                        bArrA = ImprintHandler.getImprintService(context).a();
                                        if (bArrA == null) {
                                            if (jSONObject != null) {
                                                return new JSONObject().put("header", jSONObject);
                                            }
                                        } else if (jSONObject != null) {
                                            return new JSONObject().put("header", jSONObject);
                                        }
                                    }
                                } catch (Exception e2) {
                                    UMCrashManager.reportCrash(context, e2);
                                }
                            } else {
                                strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                                if (!TextUtils.isEmpty(strImprintProperty)) {
                                    jSONObject.put(e.f, strImprintProperty);
                                    if (SdkVersion.SDK_TYPE != 1) {
                                        jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                    }
                                    jSONObject.put("wrapper_type", a.f4148a);
                                    jSONObject.put("wrapper_version", a.f4149b);
                                    bArrA = ImprintHandler.getImprintService(context).a();
                                    if (bArrA == null) {
                                        if (jSONObject != null) {
                                            return new JSONObject().put("header", jSONObject);
                                        }
                                    } else if (jSONObject != null) {
                                        return new JSONObject().put("header", jSONObject);
                                    }
                                } else {
                                    if (SdkVersion.SDK_TYPE != 1) {
                                        jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                    }
                                    jSONObject.put("wrapper_type", a.f4148a);
                                    jSONObject.put("wrapper_version", a.f4149b);
                                    bArrA = ImprintHandler.getImprintService(context).a();
                                    if (bArrA == null) {
                                        if (jSONObject != null) {
                                            return new JSONObject().put("header", jSONObject);
                                        }
                                    } else if (jSONObject != null) {
                                        return new JSONObject().put("header", jSONObject);
                                    }
                                }
                            }
                        } else {
                            strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                            if (!TextUtils.isEmpty(strImprintProperty)) {
                                jSONObject.put(e.f, strImprintProperty);
                                if (SdkVersion.SDK_TYPE != 1) {
                                    jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                }
                                jSONObject.put("wrapper_type", a.f4148a);
                                jSONObject.put("wrapper_version", a.f4149b);
                                bArrA = ImprintHandler.getImprintService(context).a();
                                if (bArrA == null) {
                                    if (jSONObject != null) {
                                        return new JSONObject().put("header", jSONObject);
                                    }
                                } else if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            } else {
                                if (SdkVersion.SDK_TYPE != 1) {
                                    jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                                }
                                jSONObject.put("wrapper_type", a.f4148a);
                                jSONObject.put("wrapper_version", a.f4149b);
                                bArrA = ImprintHandler.getImprintService(context).a();
                                if (bArrA == null) {
                                    if (jSONObject != null) {
                                        return new JSONObject().put("header", jSONObject);
                                    }
                                } else if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            }
                        }
                    } catch (Exception e3) {
                        UMCrashManager.reportCrash(context, e3);
                    }
                } else if (SdkVersion.SDK_TYPE != 1) {
                    cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent");
                    if (cls != null) {
                        str = (String) cls.getMethod("getUmtt", Context.class).invoke(cls, context);
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(e.e, str);
                        strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                        if (!TextUtils.isEmpty(strImprintProperty)) {
                            jSONObject.put(e.f, strImprintProperty);
                            if (SdkVersion.SDK_TYPE != 1) {
                                jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                            }
                            jSONObject.put("wrapper_type", a.f4148a);
                            jSONObject.put("wrapper_version", a.f4149b);
                            bArrA = ImprintHandler.getImprintService(context).a();
                            if (bArrA == null) {
                                if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            } else if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        } else {
                            if (SdkVersion.SDK_TYPE != 1) {
                                jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                            }
                            jSONObject.put("wrapper_type", a.f4148a);
                            jSONObject.put("wrapper_version", a.f4149b);
                            bArrA = ImprintHandler.getImprintService(context).a();
                            if (bArrA == null) {
                                if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            } else if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        }
                    } else {
                        strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                        if (!TextUtils.isEmpty(strImprintProperty)) {
                            jSONObject.put(e.f, strImprintProperty);
                            if (SdkVersion.SDK_TYPE != 1) {
                                jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                            }
                            jSONObject.put("wrapper_type", a.f4148a);
                            jSONObject.put("wrapper_version", a.f4149b);
                            bArrA = ImprintHandler.getImprintService(context).a();
                            if (bArrA == null) {
                                if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            } else if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        } else {
                            if (SdkVersion.SDK_TYPE != 1) {
                                jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                            }
                            jSONObject.put("wrapper_type", a.f4148a);
                            jSONObject.put("wrapper_version", a.f4149b);
                            bArrA = ImprintHandler.getImprintService(context).a();
                            if (bArrA == null) {
                                if (jSONObject != null) {
                                    return new JSONObject().put("header", jSONObject);
                                }
                            } else if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        }
                    }
                } else {
                    strImprintProperty = UMEnvelopeBuild.imprintProperty(context, e.f, null);
                    if (!TextUtils.isEmpty(strImprintProperty)) {
                        jSONObject.put(e.f, strImprintProperty);
                        if (SdkVersion.SDK_TYPE != 1) {
                            jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                        }
                        jSONObject.put("wrapper_type", a.f4148a);
                        jSONObject.put("wrapper_version", a.f4149b);
                        bArrA = ImprintHandler.getImprintService(context).a();
                        if (bArrA == null) {
                            if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        } else if (jSONObject != null) {
                            return new JSONObject().put("header", jSONObject);
                        }
                    } else {
                        if (SdkVersion.SDK_TYPE != 1) {
                            jSONObject.put(e.g, com.umeng.commonsdk.proguard.a.b(context));
                        }
                        jSONObject.put("wrapper_type", a.f4148a);
                        jSONObject.put("wrapper_version", a.f4149b);
                        bArrA = ImprintHandler.getImprintService(context).a();
                        if (bArrA == null) {
                            if (jSONObject != null) {
                                return new JSONObject().put("header", jSONObject);
                            }
                        } else if (jSONObject != null) {
                            return new JSONObject().put("header", jSONObject);
                        }
                    }
                }
            } catch (Exception e4) {
                UMCrashManager.reportCrash(context, e4);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        return null;
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt("header") != null && (jSONObject.opt("header") instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt("header");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && (next instanceof String) && (str = next) != null && jSONObject2.opt(str) != null) {
                    try {
                        jSONObject3.put(str, jSONObject2.opt(str));
                        if (str.equals(com.umeng.analytics.pro.b.i) && (jSONObject2.opt(str) instanceof Integer)) {
                            this.e = ((Integer) jSONObject2.opt(str)).intValue();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    private Envelope a(Context context, byte[] bArr) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int iIntValue = -1;
        try {
            if (!TextUtils.isEmpty(strImprintProperty)) {
                iIntValue = Integer.valueOf(strImprintProperty).intValue();
            }
        } catch (NumberFormatException e) {
            UMCrashManager.reportCrash(context, e);
        }
        if (iIntValue == 0) {
            return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (iIntValue == 1) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (f) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    private int a(Context context, Envelope envelope, String str, String str2) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        return UMFrUtils.saveEnvelopeFile(context, str + "&&" + str2 + "_" + System.currentTimeMillis() + "_envelope.log", envelope.toBinary());
    }

    public static void a(boolean z) {
        f = z;
    }
}
