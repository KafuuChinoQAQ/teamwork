package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.utils.FileProvider;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.TbsLogClient;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class QbSdk {
    private static String A = null;
    private static boolean B = false;
    private static boolean C = false;
    private static TbsListener D = null;
    private static TbsListener E = null;
    public static final int EXTENSION_INIT_FAILURE = -99999;
    private static boolean F = false;
    public static final String FILERADER_MENUDATA = "menuData";
    private static boolean G = false;
    public static String KEY_SET_SENDREQUEST_AND_UPLOAD = null;
    public static final String LOGIN_TYPE_KEY_PARTNER_CALL_POS = "PosID";
    public static final String LOGIN_TYPE_KEY_PARTNER_ID = "ChannelID";
    public static final String PARAM_KEY_FEATUREID = "param_key_featureid";
    public static final String PARAM_KEY_FUNCTIONID = "param_key_functionid";
    public static final String PARAM_KEY_POSITIONID = "param_key_positionid";
    public static final int QBMODE = 2;
    public static final String SVNVERSION = "jnizz";
    public static final int TBSMODE = 1;
    public static final String TID_QQNumber_Prefix = "QQ:";
    public static final int VERSION = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f3598a;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f3599b;
    static boolean c;
    static String d;
    static boolean e;
    static long f;
    static long g;
    static Object h;
    static boolean i;
    public static boolean isDefaultDialog;
    static boolean j;
    static boolean k;
    static volatile boolean l;
    static TbsListener m;
    public static boolean mDisableUseHostBackupCore;
    static Map<String, Object> n;
    private static int o;
    private static String p;
    private static Class<?> q;
    private static Object r;
    private static boolean s;
    public static boolean sIsVersionPrinted;
    private static String[] t;
    private static String u;
    private static String v;
    private static boolean w;
    private static int x;
    private static int y;
    private static String z;

    public interface PreInitCallback {
        void onCoreInitFinished();

        void onViewInitFinished(boolean z);
    }

    static {
        ajc$preClinit();
        sIsVersionPrinted = false;
        o = 0;
        p = "";
        q = null;
        r = null;
        f3598a = false;
        f3599b = false;
        c = true;
        s = false;
        u = "NULL";
        v = "UNKNOWN";
        e = false;
        f = 0L;
        g = 0L;
        h = new Object();
        isDefaultDialog = false;
        w = false;
        i = true;
        j = true;
        k = false;
        x = 0;
        y = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;
        z = null;
        A = null;
        l = f3598a;
        mDisableUseHostBackupCore = false;
        B = false;
        C = true;
        D = null;
        E = null;
        F = false;
        G = false;
        m = new o();
        KEY_SET_SENDREQUEST_AND_UPLOAD = "SET_SENDREQUEST_AND_UPLOAD";
        n = null;
    }

    static Bundle a(Context context, Bundle bundle) {
        TbsLogReport tbsLogReport;
        String str;
        if (a(context)) {
            Object objA = com.tencent.smtt.utils.r.a(r, "incrUpdate", (Class<?>[]) new Class[]{Context.class, Bundle.class}, context, bundle);
            if (objA != null) {
                return (Bundle) objA;
            }
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "incrUpdate return null!";
        } else {
            tbsLogReport = TbsLogReport.getInstance(context);
            str = "initForPatch return false!";
        }
        tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_ERROR, str);
        return null;
    }

    private static Bundle a(Context context, Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("style", map.get("style") == null ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : map.get("style"));
            try {
                bundle.putInt("topBarBgColor", Color.parseColor(map.get("topBarBgColor")));
            } catch (Exception unused) {
            }
            if (map != null && map.containsKey(FILERADER_MENUDATA)) {
                JSONObject jSONObject = new JSONObject(map.get(FILERADER_MENUDATA));
                JSONArray jSONArray = jSONObject.getJSONArray("menuItems");
                if (jSONArray != null) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    for (int i2 = 0; i2 < jSONArray.length() && i2 < 5; i2++) {
                        try {
                            JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                            arrayList.add(i2, BitmapFactory.decodeResource(context.getResources(), jSONObject2.getInt("iconResId")));
                            jSONObject2.put("iconResId", i2);
                        } catch (Exception unused2) {
                        }
                    }
                    bundle.putParcelableArrayList("resArray", arrayList);
                }
                bundle.putString(FILERADER_MENUDATA, jSONObject.toString());
            }
            return bundle;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    static Object a(Context context, String str, Bundle bundle) {
        if (!a(context)) {
            return Integer.valueOf(EXTENSION_INIT_FAILURE);
        }
        Object objA = com.tencent.smtt.utils.r.a(r, "miscCall", (Class<?>[]) new Class[]{String.class, Bundle.class}, str, bundle);
        if (objA != null) {
            return objA;
        }
        return null;
    }

    static String a() {
        return p;
    }

    static synchronized void a(Context context, String str) {
        if (f3598a) {
            return;
        }
        f3598a = true;
        v = "forceSysWebViewInner: " + str;
        TbsLog.e("QbSdk", "QbSdk.SysWebViewForcedInner..." + v);
        TbsCoreLoadStat.getInstance().a(context, 401, new Throwable(v));
    }

    static boolean a(Context context) {
        try {
            if (q != null) {
                return true;
            }
            File fileQ = aq.a().q(context);
            if (fileQ == null) {
                TbsLog.e("QbSdk", "QbSdk initExtension (false) optDir == null");
                return false;
            }
            File file = new File(fileQ, "tbs_sdk_extension_dex.jar");
            if (!file.exists()) {
                TbsLog.e("QbSdk", "QbSdk initExtension (false) dexFile.exists()=false", true);
                return false;
            }
            TbsLog.i("QbSdk", "new DexLoader #3 dexFile is " + file.getAbsolutePath());
            ca.a().b(context);
            q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, fileQ.getAbsolutePath(), null).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            return true;
        } catch (Throwable th) {
            TbsLog.e("QbSdk", "initExtension sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    static boolean a(Context context, int i2) {
        return a(context, i2, ILoginResultCode.ACCOUNT_FROZE);
    }

    static boolean a(Context context, int i2, int i3) {
        Map<String, Object> map = n;
        if (map != null && map.containsKey(KEY_SET_SENDREQUEST_AND_UPLOAD) && n.get(KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            TbsLog.i("QbSdk", "[QbSdk.isX5Disabled] -- SET_SENDREQUEST_AND_UPLOAD is false");
            return true;
        }
        if (!c(context)) {
            return true;
        }
        Object objA = com.tencent.smtt.utils.r.a(r, "isX5Disabled", (Class<?>[]) new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i2), 43646, Integer.valueOf(i3));
        if (objA == null && (objA = com.tencent.smtt.utils.r.a(r, "isX5Disabled", (Class<?>[]) new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(i2), 43646)) == null) {
            return true;
        }
        return ((Boolean) objA).booleanValue();
    }

    private static boolean a(Context context, String str, String str2) {
        return isSuportOpenFile(str2, 2);
    }

    @SuppressLint({"NewApi"})
    private static boolean a(Context context, boolean z2) {
        int iA;
        File file;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i2;
        Exception exc;
        TbsLog.initIfNeed(context);
        if (!sIsVersionPrinted) {
            TbsLog.i("QbSdk", "svn revision: jnizz; SDK_VERSION_CODE: 43646; SDK_VERSION_NAME: 4.3.0.1072");
            sIsVersionPrinted = true;
        }
        if (f3598a && !z2) {
            TbsLog.e("QbSdk", "QbSdk init: " + v, false);
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED, new Throwable(v));
            return false;
        }
        if (f3599b) {
            TbsLog.e("QbSdk", "QbSdk init mIsSysWebViewForcedByOuter = true", true);
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable(u));
            return false;
        }
        if (!C) {
            d(context);
        }
        try {
            File fileQ = aq.a().q(context);
            if (fileQ == null) {
                TbsLog.e("QbSdk", "QbSdk init (false) optDir == null");
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_TBSCORE_SHARE_DIR, new Throwable("QbSdk.init (false) TbsCoreShareDir is null"));
                return false;
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                if (o != 0 && o != TbsShareManager.d(context)) {
                    q = null;
                    r = null;
                    TbsLog.e("QbSdk", "QbSdk init (false) ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY!");
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, new Throwable("sTbsVersion: " + o + "; AvailableTbsCoreVersion: " + TbsShareManager.d(context)));
                    return false;
                }
                iA = TbsShareManager.d(context);
            } else if (o != 0) {
                iA = aq.a().a(true, context);
                if (o != iA) {
                    q = null;
                    r = null;
                    TbsLog.e("QbSdk", "QbSdk init (false) not isThirdPartyApp tbsCoreInstalledVer=" + iA, true);
                    TbsLog.e("QbSdk", "QbSdk init (false) not isThirdPartyApp sTbsVersion=" + o, true);
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, new Throwable("sTbsVersion: " + o + "; tbsCoreInstalledVer: " + iA));
                    return false;
                }
            } else {
                iA = 0;
            }
            o = iA;
            if (q != null && r != null) {
                return true;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(aq.a().q(context), "tbs_sdk_extension_dex.jar");
            } else {
                if (!TbsShareManager.j(context)) {
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, new Throwable("isShareTbsCoreAvailable false!"));
                    return false;
                }
                file = new File(TbsShareManager.c(context), "tbs_sdk_extension_dex.jar");
            }
            if (file.exists()) {
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : fileQ.getAbsolutePath();
                TbsLog.i("QbSdk", "QbSdk init optDirExtension #1 is " + hostCorePathAppDefined);
                TbsLog.i("QbSdk", "new DexLoader #1 dexFile is " + file.getAbsolutePath());
                ca.a().b(context);
                q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, null).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                loadTBSSDKExtension(context, file.getParent());
                com.tencent.smtt.utils.r.a(r, "setClientVersion", (Class<?>[]) new Class[]{Integer.TYPE}, 1);
                return true;
            }
            try {
                TbsLog.e("QbSdk", "QbSdk init (false) tbs_sdk_extension_dex.jar is not exist!");
                int i3 = aq.a().i(context);
                if (new File(file.getParentFile(), "tbs_jars_fusion_dex.jar").exists()) {
                    if (i3 > 0) {
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITH_CORE;
                        exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                    } else {
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX_WITHOUT_CORE;
                        exc = new Exception("tbs_sdk_extension_dex not exist(with fusion dex)!" + i3);
                    }
                } else if (i3 > 0) {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITH_CORE;
                    exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                } else {
                    tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                    i2 = TbsListener.ErrorCode.INFO_INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX_WITHOUT_CORE;
                    exc = new Exception("tbs_sdk_extension_dex not exist(without fusion dex)!" + i3);
                }
                tbsCoreLoadStat.a(context, i2, exc);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return false;
        } catch (Throwable th2) {
            TbsLog.e("QbSdk", "QbSdk init Throwable: " + Log.getStackTraceString(th2));
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.THROWABLE_QBSDK_INIT, th2);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x017d  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x018d, please report this as an issue */
    static boolean a(Context context, boolean z2, boolean z3) {
        int i2;
        String string;
        TbsCoreLoadStat tbsCoreLoadStat;
        int iIntValue;
        Throwable th;
        int disabledCoreVersion = TbsPVConfig.getInstance(context).getDisabledCoreVersion();
        boolean z4 = false;
        if (disabledCoreVersion != 0 && disabledCoreVersion == aq.a().i(context)) {
            TbsLog.e("QbSdk", "force use sys by remote switch");
            return false;
        }
        if (TbsShareManager.isThirdPartyApp(context) && !TbsShareManager.i(context)) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY);
            return false;
        }
        if (!a(context, z2)) {
            TbsLog.e("QbSdk", "QbSdk.init failure!");
            return false;
        }
        boolean z5 = true;
        Object objA = com.tencent.smtt.utils.r.a(r, "canLoadX5Core", (Class<?>[]) new Class[]{Integer.TYPE}, 43646);
        if (objA == null) {
            Object objA2 = com.tencent.smtt.utils.r.a(r, "canLoadX5", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(a.a()));
            if (objA2 == null) {
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_NULL);
            } else {
                if ((objA2 instanceof String) && ((String) objA2).equalsIgnoreCase("AuthenticationFail")) {
                    return false;
                }
                if (objA2 instanceof Boolean) {
                    o = s.d();
                    boolean zA = a(context, s.d());
                    Boolean bool = (Boolean) objA2;
                    if (bool.booleanValue() && !zA) {
                        z4 = true;
                    }
                    if (!z4) {
                        TbsLog.e(TbsListener.tag_load_error, "318");
                        TbsLog.w(TbsListener.tag_load_error, "isX5Disable:" + zA);
                        TbsLog.w(TbsListener.tag_load_error, "(Boolean) ret:" + bool);
                    }
                    return z4;
                }
            }
        } else {
            if ((objA instanceof String) && ((String) objA).equalsIgnoreCase("AuthenticationFail")) {
                return false;
            }
            if (!(objA instanceof Bundle)) {
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE, new Throwable("" + objA));
                TbsLog.e(TbsListener.tag_load_error, "ret not instance of bundle");
                return false;
            }
            Bundle bundle = (Bundle) objA;
            if (bundle.isEmpty()) {
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_EMPTY_BUNDLE, new Throwable("" + objA));
                TbsLog.e(TbsListener.tag_load_error, "empty bundle");
                return false;
            }
            int i3 = -1;
            try {
                i3 = bundle.getInt("result_code", -1);
            } catch (Exception e2) {
                TbsLog.e("QbSdk", "bundle.getInt(KEY_RESULT_CODE) error : " + e2.toString());
            }
            boolean z6 = i3 == 0;
            if (TbsShareManager.isThirdPartyApp(context)) {
                s.a(TbsShareManager.d(context));
                p = String.valueOf(TbsShareManager.d(context));
                if (p.length() == 5) {
                    p = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT + p;
                }
                if (p.length() != 6) {
                    p = "";
                }
            } else {
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 12) {
                            string = bundle.getString("tbs_core_version", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                        } else {
                            p = bundle.getString("tbs_core_version");
                            if (p == null) {
                                string = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                            }
                            o = Integer.parseInt(p);
                            s.a(o);
                            i2 = o;
                            if (i2 == 0) {
                                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sTbsVersion is 0"));
                                return false;
                            }
                            if ((i2 > 0 || i2 > 25442) && o != 25472) {
                            }
                            if (z5) {
                                TbsLog.e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + o);
                                com.tencent.smtt.utils.k.b(aq.a().q(context));
                                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("is_obsolete --> delete old core:" + o));
                                return false;
                            }
                        }
                        p = string;
                    } catch (Exception unused) {
                        p = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                    }
                    o = Integer.parseInt(p);
                } catch (NumberFormatException unused2) {
                    o = 0;
                }
                s.a(o);
                i2 = o;
                if (i2 == 0) {
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sTbsVersion is 0"));
                    return false;
                }
                z5 = i2 > 0 ? false : false;
                if (z5) {
                    TbsLog.e(TbsDownloader.LOGTAG, "is_obsolete --> delete old core:" + o);
                    com.tencent.smtt.utils.k.b(aq.a().q(context));
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("is_obsolete --> delete old core:" + o));
                    return false;
                }
            }
            try {
                t = bundle.getStringArray("tbs_jarfiles");
                if (!(t instanceof String[])) {
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("sJarFiles not instanceof String[]: " + t));
                    return false;
                }
                try {
                    d = bundle.getString("tbs_librarypath");
                    Object objA3 = null;
                    if (i3 != 0) {
                        try {
                            objA3 = com.tencent.smtt.utils.r.a(r, "getErrorCodeForLogReport", (Class<?>[]) new Class[0], new Object[0]);
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    switch (i3) {
                        case -2:
                            if (objA3 instanceof Integer) {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                iIntValue = ((Integer) objA3).intValue();
                                th = new Throwable("detail: " + objA3);
                            } else {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                iIntValue = TbsListener.ErrorCode.INFO_DISABLE_X5;
                                th = new Throwable("detail: " + objA3);
                            }
                            tbsCoreLoadStat.a(context, iIntValue, th);
                            break;
                        case -1:
                            if (!(objA3 instanceof Integer)) {
                                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, new Throwable("detail: " + objA3));
                            } else {
                                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                                iIntValue = ((Integer) objA3).intValue();
                                th = new Throwable("detail: " + objA3);
                                tbsCoreLoadStat.a(context, iIntValue, th);
                            }
                            break;
                        case 0:
                            break;
                        default:
                            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, new Throwable("detail: " + objA3 + "errcode" + i3));
                            break;
                    }
                    z4 = z6;
                } catch (Exception unused3) {
                    return false;
                }
            } catch (Throwable th2) {
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_GETSTRINGARRAY_JARFILE, th2);
                return false;
            }
        }
        if (!z4) {
            TbsLog.e(TbsListener.tag_load_error, "319");
        }
        return z4;
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", QbSdk.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.tencent.smtt.sdk.b.a.f", "", "", "", "void"), 0);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.tencent.smtt.sdk.b.a.f", "", "", "", "void"), 0);
    }

    protected static String b() {
        Object objInvokeStaticMethod;
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b() || (objInvokeStaticMethod = caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "getGUID", new Class[0], new Object[0])) == null || !(objInvokeStaticMethod instanceof String)) {
            return null;
        }
        return (String) objInvokeStaticMethod;
    }

    static boolean b(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null) {
            return false;
        }
        try {
            if (!context.getApplicationInfo().packageName.contains("com.tencent.portfolio")) {
                return true;
            }
            TbsLog.i("QbSdk", "clearPluginConfigFile #1");
            String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            String str = context.getPackageManager().getPackageInfo("com.tencent.portfolio", 0).versionName;
            TbsLog.i("QbSdk", "clearPluginConfigFile oldAppVersionName is " + string + " newAppVersionName is " + str);
            if (string == null || string.contains(str) || (sharedPreferences = context.getSharedPreferences("plugin_setting", 0)) == null) {
                return true;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.commit();
            TbsLog.i("QbSdk", "clearPluginConfigFile done");
            return true;
        } catch (Throwable th) {
            TbsLog.i("QbSdk", "clearPluginConfigFile error is " + th.getMessage());
            return false;
        }
    }

    private static boolean c(Context context) {
        File file;
        try {
            if (q != null) {
                return true;
            }
            File fileQ = aq.a().q(context);
            if (fileQ == null) {
                TbsLog.e("QbSdk", "QbSdk initForX5DisableConfig (false) optDir == null");
                return false;
            }
            if (!TbsShareManager.isThirdPartyApp(context)) {
                file = new File(aq.a().q(context), "tbs_sdk_extension_dex.jar");
            } else {
                if (!TbsShareManager.j(context)) {
                    TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE);
                    return false;
                }
                file = new File(TbsShareManager.c(context), "tbs_sdk_extension_dex.jar");
            }
            if (!file.exists()) {
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, new Exception("initForX5DisableConfig failure -- tbs_sdk_extension_dex.jar is not exist!"));
                return false;
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : fileQ.getAbsolutePath();
            TbsLog.i("QbSdk", "QbSdk init optDirExtension #3 is " + hostCorePathAppDefined);
            TbsLog.i("QbSdk", "new DexLoader #4 dexFile is " + file.getAbsolutePath());
            ca.a().b(context);
            q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, null).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
            loadTBSSDKExtension(context, file.getParent());
            com.tencent.smtt.utils.r.a(r, "setClientVersion", (Class<?>[]) new Class[]{Integer.TYPE}, 1);
            return true;
        } catch (Throwable th) {
            TbsLog.e("QbSdk", "initForX5DisableConfig sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    /* JADX WARN: Code duplicated, block: B:13:? A[RETURN, SYNTHETIC] */
    public static boolean canLoadVideo(Context context) {
        TbsCoreLoadStat tbsCoreLoadStat;
        int i2;
        Object objA = com.tencent.smtt.utils.r.a(r, "canLoadVideo", (Class<?>[]) new Class[]{Integer.TYPE}, 0);
        if (objA != null) {
            if (!((Boolean) objA).booleanValue()) {
                tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                i2 = TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_FALSE;
            }
            if (objA == null) {
                return false;
            }
            return ((Boolean) objA).booleanValue();
        }
        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
        i2 = TbsListener.ErrorCode.ERROR_CANLOADVIDEO_RETURN_NULL;
        tbsCoreLoadStat.a(context, i2);
        if (objA == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static boolean canLoadX5(Context context) {
        return a(context, false, false);
    }

    public static boolean canLoadX5FirstTimeThirdApp(Context context) {
        try {
            if (context.getApplicationInfo().packageName.contains("com.moji.mjweather") && Build.VERSION.SDK_INT == 19) {
                return true;
            }
            if (q == null) {
                File fileQ = aq.a().q(context);
                if (fileQ == null) {
                    TbsLog.e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) optDir == null");
                    return false;
                }
                File file = new File(TbsShareManager.c(context), "tbs_sdk_extension_dex.jar");
                if (!file.exists()) {
                    TbsLog.e("QbSdk", "QbSdk canLoadX5FirstTimeThirdApp (false) dexFile.exists()=false", true);
                    return false;
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : fileQ.getAbsolutePath();
                TbsLog.i("QbSdk", "QbSdk init optDirExtension #2 is " + hostCorePathAppDefined);
                TbsLog.i("QbSdk", "new DexLoader #2 dexFile is " + file.getAbsolutePath());
                ca.a().b(context);
                q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, hostCorePathAppDefined, null).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                if (r == null) {
                    if (TbsShareManager.e(context) == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return false;
                    }
                    loadTBSSDKExtension(context, file.getParent());
                }
            }
            Object objA = com.tencent.smtt.utils.r.a(r, "canLoadX5CoreForThirdApp", (Class<?>[]) new Class[0], new Object[0]);
            if (objA == null || !(objA instanceof Boolean)) {
                return false;
            }
            return ((Boolean) objA).booleanValue();
        } catch (Throwable th) {
            TbsLog.e("QbSdk", "canLoadX5FirstTimeThirdApp sys WebView: " + Log.getStackTraceString(th));
            return false;
        }
    }

    public static void canOpenFile(Context context, String str, ValueCallback<Boolean> valueCallback) {
        new h(context, str, valueCallback).start();
    }

    public static boolean canOpenMimeFileType(Context context, String str) {
        if (!a(context, false)) {
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.FileInputStream, java.io.InputStream] */
    public static boolean canOpenWebPlus(Context context) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ?? fileInputStream;
        if (x == 0) {
            x = a.a();
        }
        TbsLog.i("QbSdk", "canOpenWebPlus - totalRAM: " + x);
        boolean z2 = false;
        if (Build.VERSION.SDK_INT < 7 || x < y || context == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream2 = null;
        ?? r0 = 0;
        ?? r1 = 0;
        bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(new File(aq.a().q(context), "tbs.conf")));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty("android_sdk_max_supported");
                    String property2 = properties.getProperty("android_sdk_min_supported");
                    int i2 = Integer.parseInt(property);
                    int i3 = Integer.parseInt(property2);
                    int i4 = Integer.parseInt(Build.VERSION.SDK);
                    if (i4 <= i2 && i4 >= i3) {
                        int i5 = Integer.parseInt(properties.getProperty("tbs_core_version"));
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused) {
                        }
                        try {
                            try {
                                fileInputStream = new FileInputStream(new File(aq.s(context), "tbs_extension.conf"));
                                try {
                                    ?? properties2 = new Properties();
                                    properties2.load(fileInputStream);
                                    int i6 = Integer.parseInt(properties2.getProperty("tbs_local_version"));
                                    int i7 = Integer.parseInt(properties2.getProperty(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE_FOR_SWITCH));
                                    ?? r2 = properties2;
                                    r2 = properties2;
                                    if (i5 != 88888888) {
                                        if (i6 == 88888888 || i5 > i6) {
                                            r2 = properties2;
                                        } else if (i5 == i6) {
                                            if (i7 <= 0 || i7 == com.tencent.smtt.utils.b.b(context)) {
                                                boolean z3 = Boolean.parseBoolean(properties2.getProperty("x5_disabled"));
                                                r2 = z3;
                                                if (z3) {
                                                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences;
                                                    String str = TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE;
                                                    r2 = str;
                                                    if (!sharedPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_SWITCH_BACKUPCORE_ENABLE, false)) {
                                                        z2 = true;
                                                        r2 = str;
                                                    }
                                                }
                                            } else {
                                                r2 = properties2;
                                            }
                                        }
                                    }
                                    try {
                                        fileInputStream.close();
                                        r1 = r2;
                                    } catch (Exception unused2) {
                                    }
                                } catch (Throwable unused3) {
                                    r0 = fileInputStream;
                                    TbsLog.i("QbSdk", "canOpenWebPlus - isX5Disabled Exception");
                                    if (r0 != 0) {
                                        try {
                                            r0.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    z2 = true;
                                    r1 = r0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = r1;
                            }
                        } catch (Throwable unused5) {
                        }
                        return !z2;
                    }
                    TbsLog.i("QbSdk", "canOpenWebPlus - sdkVersion: " + i4);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused6) {
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception unused7) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean canUseVideoFeatrue(Context context, int i2) {
        Object objA = com.tencent.smtt.utils.r.a(r, "canUseVideoFeatrue", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(i2));
        if (objA == null || !(objA instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static boolean checkApkExist(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static boolean checkContentProviderPrivilage(Context context) {
        if (context == null || context.getApplicationInfo().targetSdkVersion < 24 || Build.VERSION.SDK_INT < 24 || TbsConfig.APP_QQ.equals(context.getApplicationInfo().packageName)) {
            return true;
        }
        try {
            if (!TextUtils.isEmpty(context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), "android.support.v4.content.FileProvider"), 0).authority)) {
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getApplicationInfo().packageName + ".provider", TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        if (providerInfoResolveContentProvider == null) {
            Log.e("QbSdk", "Must declare com.tencent.smtt.utils.FileProvider in AndroidManifest above Android 7.0,please view document in x5.tencent.com");
        }
        return providerInfoResolveContentProvider != null;
    }

    public static void checkTbsValidity(Context context) {
        if (context == null || com.tencent.smtt.utils.t.a(context)) {
            return;
        }
        TbsLog.e("QbSdk", "sys WebView: SysWebViewForcedBy checkTbsValidity");
        TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE);
        forceSysWebView();
    }

    public static void clear(Context context) {
    }

    public static void clearAllWebViewCache(Context context, boolean z2) {
        Throwable th;
        boolean z3;
        TbsLog.i("QbSdk", "clearAllWebViewCache(" + context + ", " + z2 + ")");
        boolean z4 = false;
        try {
            if (new WebView(context).getWebViewClientExtension() != null) {
                try {
                    ca caVarA = ca.a();
                    if (caVarA != null && caVarA.b()) {
                        caVarA.c().a(context, z2);
                    }
                    z4 = true;
                } catch (Throwable th2) {
                    th = th2;
                    z3 = true;
                    TbsLog.e("QbSdk", "clearAllWebViewCache exception 2 -- " + Log.getStackTraceString(th));
                    z4 = z3;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z3 = false;
        }
        if (z4) {
            TbsLog.i("QbSdk", "is_in_x5_mode --> no need to clear system webview!");
            return;
        }
        try {
            android.webkit.WebView webView = new android.webkit.WebView(context);
            if (Build.VERSION.SDK_INT >= 11) {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            }
            webView.clearCache(true);
            if (z2) {
                android.webkit.CookieSyncManager.createInstance(context);
                android.webkit.CookieManager.getInstance().removeAllCookie();
            }
            android.webkit.WebViewDatabase.getInstance(context).clearUsernamePassword();
            android.webkit.WebViewDatabase.getInstance(context).clearHttpAuthUsernamePassword();
            android.webkit.WebViewDatabase.getInstance(context).clearFormData();
            android.webkit.WebStorage.getInstance().deleteAllData();
            android.webkit.WebIconDatabase.getInstance().removeAllIcons();
        } catch (Throwable th4) {
            TbsLog.e("QbSdk", "clearAllWebViewCache exception 1 -- " + Log.getStackTraceString(th4));
        }
    }

    public static void closeFileReader(Context context) {
        ca caVarA = ca.a();
        caVarA.a(context);
        if (caVarA.b()) {
            caVarA.c().p();
        }
    }

    public static void continueLoadSo(Context context) {
        if ("com.tencent.mm".equals(getCurrentProcessName(context)) && WebView.mWebViewCreated) {
            com.tencent.smtt.utils.r.a(r, "continueLoadSo", (Class<?>[]) new Class[0], new Object[0]);
        }
    }

    public static boolean createMiniQBShortCut(Context context, String str, String str2, Drawable drawable) {
        ca caVarA;
        if (context != null && !TbsDownloader.getOverSea(context) && !isMiniQBShortCutExist(context, str, str2) && (caVarA = ca.a()) != null && caVarA.b()) {
            Bitmap bitmap = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
            DexLoader dexLoaderB = caVarA.c().b();
            TbsLog.e("QbSdk", "qbsdk createMiniQBShortCut");
            Object objInvokeStaticMethod = dexLoaderB.invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "createMiniQBShortCut", new Class[]{Context.class, String.class, String.class, Bitmap.class}, context, str, str2, bitmap);
            TbsLog.e("QbSdk", "qbsdk after createMiniQBShortCut ret: " + objInvokeStaticMethod);
            if (objInvokeStaticMethod != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c A[Catch: Throwable -> 0x005b, TRY_LEAVE, TryCatch #0 {Throwable -> 0x005b, blocks: (B:18:0x0037, B:19:0x0044, B:21:0x004c), top: B:59:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[PHI: r3 r5 r7
      0x007c: PHI (r3v3 android.content.SharedPreferences) = (r3v4 android.content.SharedPreferences), (r3v15 android.content.SharedPreferences) binds: [B:30:0x0062, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r5v2 int) = (r5v3 int), (r5v7 int) binds: [B:30:0x0062, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r7v1 int) = (r7v2 int), (r7v5 int) binds: [B:30:0x0062, B:20:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c A[Catch: Throwable -> 0x00e5, TryCatch #4 {Throwable -> 0x00e5, blocks: (B:34:0x0080, B:36:0x008c, B:38:0x00a1, B:39:0x00a4, B:40:0x00bc, B:42:0x00dc, B:41:0x00c0), top: B:67:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1 A[Catch: Throwable -> 0x00e5, TryCatch #4 {Throwable -> 0x00e5, blocks: (B:34:0x0080, B:36:0x008c, B:38:0x00a1, B:39:0x00a4, B:40:0x00bc, B:42:0x00dc, B:41:0x00c0), top: B:67:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[Catch: Throwable -> 0x00e5, TryCatch #4 {Throwable -> 0x00e5, blocks: (B:34:0x0080, B:36:0x008c, B:38:0x00a1, B:39:0x00a4, B:40:0x00bc, B:42:0x00dc, B:41:0x00c0), top: B:67:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0124 A[Catch: Throwable -> 0x0133, TRY_LEAVE, TryCatch #3 {Throwable -> 0x0133, blocks: (B:51:0x011c, B:53:0x0124), top: B:65:0x011c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00c0, please report this as an issue */
    private static void d(Context context) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        String str2;
        File fileA;
        int i6;
        int i7;
        C = true;
        int i8 = 0;
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
            int i9 = sharedPreferences.getInt("tbs_preload_x5_recorder", -1);
            if (i9 >= 0) {
                i9++;
                if (i9 > 4) {
                    return;
                } else {
                    i2 = i9;
                }
            } else {
                i2 = -1;
            }
            try {
                i3 = aq.a().i(context);
                if (i3 <= 0) {
                    return;
                }
                if (i9 <= 4) {
                    try {
                        sharedPreferences.edit().putInt("tbs_preload_x5_recorder", i9).commit();
                        i7 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                        if (i7 >= 0) {
                            i4 = i7 + 1;
                            sharedPreferences.edit().putInt("tbs_preload_x5_counter", i4).commit();
                        } else {
                            i4 = -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        TbsLog.e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                    }
                } else {
                    i7 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                    if (i7 >= 0) {
                        i4 = i7 + 1;
                        sharedPreferences.edit().putInt("tbs_preload_x5_counter", i4).commit();
                    } else {
                        i4 = -1;
                    }
                }
                if (i4 > 3) {
                    if (i2 > 0 || i2 > 3) {
                        i8 = -1;
                    } else {
                        TbsLog.i("QbSdk", "QbSdk - preload_x5_check -- before creation!");
                        ca.a().a(context);
                        TbsLog.i("QbSdk", "QbSdk - preload_x5_check -- after creation!");
                    }
                    try {
                        i6 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                        if (i6 > 0) {
                            sharedPreferences.edit().putInt("tbs_preload_x5_counter", i6 - 1).commit();
                        }
                    } catch (Throwable th2) {
                        TbsLog.e("QbSdk", "tbs_preload_x5_counter Dec exception:" + Log.getStackTraceString(th2));
                    }
                    TbsLog.i("QbSdk", "QbSdk -- preload_x5_check result:" + i8);
                    return;
                }
                try {
                    i5 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (i5 == i3) {
                        com.tencent.smtt.utils.k.a(aq.a().q(context), false);
                        fileA = am.a(context).a();
                        if (fileA != null) {
                            com.tencent.smtt.utils.k.a(fileA, false);
                        }
                        str = "QbSdk";
                        str2 = "QbSdk - preload_x5_check: tbs core " + i3 + " is deleted!";
                    } else {
                        str = "QbSdk";
                        str2 = "QbSdk - preload_x5_check -- reset exception core_ver:" + i3 + "; value:" + i5;
                    }
                    TbsLog.e(str, str2);
                    editorEdit.putInt("tbs_precheck_disable_version", i5);
                    editorEdit.commit();
                } catch (Throwable th3) {
                    TbsLog.e("QbSdk", "tbs_preload_x5_counter disable version exception:" + Log.getStackTraceString(th3));
                }
            } catch (Throwable th4) {
                th = th4;
                i3 = -1;
                TbsLog.e("QbSdk", "tbs_preload_x5_counter Inc exception:" + Log.getStackTraceString(th));
                i4 = -1;
                if (i4 > 3) {
                    if (i2 > 0) {
                        i8 = -1;
                    } else {
                        i8 = -1;
                    }
                    i6 = sharedPreferences.getInt("tbs_preload_x5_counter", -1);
                    if (i6 > 0) {
                        sharedPreferences.edit().putInt("tbs_preload_x5_counter", i6 - 1).commit();
                    }
                    TbsLog.i("QbSdk", "QbSdk -- preload_x5_check result:" + i8);
                    return;
                }
                i5 = sharedPreferences.getInt("tbs_preload_x5_version", -1);
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                if (i5 == i3) {
                    com.tencent.smtt.utils.k.a(aq.a().q(context), false);
                    fileA = am.a(context).a();
                    if (fileA != null) {
                        com.tencent.smtt.utils.k.a(fileA, false);
                    }
                    str = "QbSdk";
                    str2 = "QbSdk - preload_x5_check: tbs core " + i3 + " is deleted!";
                } else {
                    str = "QbSdk";
                    str2 = "QbSdk - preload_x5_check -- reset exception core_ver:" + i3 + "; value:" + i5;
                }
                TbsLog.e(str, str2);
                editorEdit2.putInt("tbs_precheck_disable_version", i5);
                editorEdit2.commit();
            }
        } catch (Throwable th5) {
            th = th5;
            i2 = -1;
        }
    }

    public static boolean deleteMiniQBShortCut(Context context, String str, String str2) {
        ca caVarA;
        return (context == null || TbsDownloader.getOverSea(context) || (caVarA = ca.a()) == null || !caVarA.b() || caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "deleteMiniQBShortCut", new Class[]{Context.class, String.class, String.class}, context, str, str2) == null) ? false : true;
    }

    public static void disAllowThirdAppDownload() {
        c = false;
    }

    public static void disableAutoCreateX5Webview() {
        j = false;
    }

    public static void fileInfoDetect(Context context, String str, android.webkit.ValueCallback<String> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            return;
        }
        try {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "fileInfoDetect", new Class[]{Context.class, String.class, android.webkit.ValueCallback.class}, context, str, valueCallback);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void forceSysWebView() {
        f3599b = true;
        u = "SysWebViewForcedByOuter: " + Log.getStackTraceString(new Throwable());
        TbsLog.e("QbSdk", "sys WebView: SysWebViewForcedByOuter");
    }

    public static long getApkFileSize(Context context) {
        if (context != null) {
            return TbsDownloadConfig.getInstance(context.getApplicationContext()).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
        }
        return 0L;
    }

    public static String getCurrentProcessName(Context context) {
        try {
            int iMyPid = Process.myPid();
            String str = "";
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    str = runningAppProcessInfo.processName;
                }
            }
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String[] getDexLoaderFileList(Context context, Context context2, String str) {
        String[] strArr = t;
        if (!(strArr instanceof String[])) {
            Object objA = com.tencent.smtt.utils.r.a(r, "getJarFiles", (Class<?>[]) new Class[]{Context.class, Context.class, String.class}, context, context2, str);
            boolean z2 = objA instanceof String[];
            Object obj = objA;
            if (!z2) {
                obj = new String[]{""};
            }
            return (String[]) obj;
        }
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr2[i2] = str + t[i2];
        }
        return strArr2;
    }

    public static boolean getDownloadWithoutWifi() {
        return F;
    }

    public static boolean getIsSysWebViewForcedByOuter() {
        return f3599b;
    }

    public static boolean getJarFilesAndLibraryPath(Context context) {
        Object obj = r;
        if (obj == null) {
            TbsLog.i("QbSdk", "getJarFilesAndLibraryPath sExtensionObj is null");
            return false;
        }
        Bundle bundle = (Bundle) com.tencent.smtt.utils.r.a(obj, "canLoadX5CoreAndNotLoadSo", (Class<?>[]) new Class[]{Integer.TYPE}, 43646);
        if (bundle != null) {
            t = bundle.getStringArray("tbs_jarfiles");
            d = bundle.getString("tbs_librarypath");
            return true;
        }
        TbsLog.i("QbSdk", "getJarFilesAndLibraryPath bundle is null and coreverison is " + aq.a().a(true, context));
        return false;
    }

    public static String getMiniQBVersion(Context context) {
        ca caVarA = ca.a();
        caVarA.a(context);
        if (caVarA == null || !caVarA.b()) {
            return null;
        }
        return caVarA.c().f();
    }

    public static boolean getOnlyDownload() {
        return k;
    }

    public static String getQQBuildNumber() {
        return A;
    }

    public static Map<String, Object> getSettings() {
        return n;
    }

    public static boolean getTBSInstalling() {
        return G;
    }

    public static String getTID() {
        return z;
    }

    public static String getTbsResourcesPath(Context context) {
        return TbsShareManager.g(context);
    }

    public static int getTbsSdkVersion() {
        return 43646;
    }

    public static int getTbsVersion(Context context) throws Throwable {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.a(context, false);
        }
        int i2 = aq.a().i(context);
        if (i2 == 0 && am.a(context).c() == 3) {
            reset(context);
        }
        return i2;
    }

    public static int getTbsVersionForCrash(Context context) {
        if (TbsShareManager.isThirdPartyApp(context)) {
            return TbsShareManager.a(context, false);
        }
        int iJ = aq.a().j(context);
        if (iJ == 0 && am.a(context).c() == 3) {
            reset(context);
        }
        return iJ;
    }

    public static int getTmpDirTbsVersion(Context context) {
        if (am.a(context).c() == 2) {
            return aq.a().e(context, 0);
        }
        if (am.a(context).b("copy_status") == 1) {
            return aq.a().e(context, 1);
        }
        return 0;
    }

    public static void initBuglyAsync(boolean z2) {
        i = z2;
    }

    public static void initForinitAndNotLoadSo(Context context) {
        String str;
        String str2;
        if (q == null) {
            File fileQ = aq.a().q(context);
            if (fileQ == null) {
                str = "QbSdk";
                str2 = "QbSdk initForinitAndNotLoadSo optDir == null";
            } else {
                File file = new File(fileQ, "tbs_sdk_extension_dex.jar");
                if (file.exists()) {
                    String absolutePath = fileQ.getAbsolutePath();
                    ca.a().b(context);
                    q = new DexLoader(file.getParent(), context, new String[]{file.getAbsolutePath()}, absolutePath, null).loadClass("com.tencent.tbs.sdk.extension.TbsSDKExtension");
                    return;
                }
                str = "QbSdk";
                str2 = "QbSdk initForinitAndNotLoadSo dexFile.exists()=false";
            }
            Log.e(str, str2);
        }
    }

    public static void initTbsSettings(Map<String, Object> map) {
        Map<String, Object> map2 = n;
        if (map2 == null) {
            n = map;
            return;
        }
        try {
            map2.putAll(map);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void initX5Environment(Context context, PreInitCallback preInitCallback) {
        if (context == null) {
            TbsLog.e("QbSdk", "initX5Environment,context=null");
            return;
        }
        b(context);
        E = new m(context, preInitCallback);
        if (TbsShareManager.isThirdPartyApp(context)) {
            aq.a().b(context, true);
        }
        TbsDownloader.needDownload(context, false, false, true, new n(context, preInitCallback));
    }

    public static boolean installLocalQbApk(Context context, String str, String str2, Bundle bundle) {
        s sVarA = s.a(true);
        sVarA.a(context, false, false);
        if (sVarA == null || !sVarA.b()) {
            return false;
        }
        return sVarA.a().a(context, str, str2, bundle);
    }

    public static boolean intentDispatch(WebView webView, Intent intent, String str, String str2) {
        if (webView == null) {
            return false;
        }
        if (str.startsWith("mttbrowser://miniqb/ch=icon?")) {
            Context context = webView.getContext();
            int iIndexOf = str.indexOf("url=");
            str = iIndexOf > 0 ? str.substring(iIndexOf + 4) : null;
            HashMap map = new HashMap();
            String str3 = "unknown";
            try {
                str3 = context.getApplicationInfo().packageName;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            map.put(LOGIN_TYPE_KEY_PARTNER_ID, str3);
            map.put(LOGIN_TYPE_KEY_PARTNER_CALL_POS, "14004");
            if (com.tencent.smtt.sdk.a.d.a(context, "miniqb://home".equals(str) ? "qb://navicard/addCard?cardId=168&cardName=168" : str, map, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
                ca caVarA = ca.a();
                if (caVarA != null && caVarA.b() && caVarA.c().a(context, str, null, str2, null) == 0) {
                    return true;
                }
                webView.loadUrl(str);
            }
        } else {
            webView.loadUrl(str);
        }
        return false;
    }

    public static boolean isMiniQBShortCutExist(Context context, String str, String str2) {
        ca caVarA;
        Object objInvokeStaticMethod;
        if (context == null || TbsDownloader.getOverSea(context) || (caVarA = ca.a()) == null || !caVarA.b() || (objInvokeStaticMethod = caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "isMiniQBShortCutExist", new Class[]{Context.class, String.class}, context, str)) == null) {
            return false;
        }
        return (objInvokeStaticMethod instanceof Boolean ? (Boolean) objInvokeStaticMethod : false).booleanValue();
    }

    public static boolean isNeedInitX5FirstTime() {
        return w;
    }

    public static boolean isSuportOpenFile(String str, int i2) {
        List listAsList;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"rar", "zip", "tar", "bz2", "gz", "7z", "doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub", "chm", "html", "htm", "xml", "mht", TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, "ini", "log", "bat", "php", "js", "lrc", "jpg", "jpeg", "png", "gif", "bmp", "tiff", "webp", "mp3", com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOv, "aac", com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOw, "wav", "ogg", "mid", "ra", "wma", "mpga", "ape", "flac", "RTSP", "RTP", "SDP", "RTMP", "mp4", "flv", "avi", "3gp", "3gpp", "webm", "ts", "ogv", "m3u8", "asf", "wmv", "rmvb", "rm", "f4v", "dat", "mov", "mpg", "mkv", "mpeg", "mpeg1", "mpeg2", "xvid", "dvd", "vcd", "vob", "divx"};
        String[] strArr2 = {"doc", "docx", "ppt", "pptx", "xls", "xlsx", "txt", "pdf", "epub"};
        switch (i2) {
            case 1:
                listAsList = Arrays.asList(strArr2);
                break;
            case 2:
                listAsList = Arrays.asList(strArr);
                break;
            default:
                return false;
        }
        return listAsList.contains(str.toLowerCase());
    }

    public static boolean isTbsCoreInited() {
        s sVarA = s.a(false);
        return sVarA != null && sVarA.g();
    }

    public static boolean isX5DisabledSync(Context context) {
        if (am.a(context).c() == 2) {
            return false;
        }
        if (!c(context)) {
            return true;
        }
        Object objA = com.tencent.smtt.utils.r.a(r, "isX5DisabledSync", (Class<?>[]) new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(aq.a().i(context)), 43646);
        if (objA != null) {
            return ((Boolean) objA).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void loadTBSSDKExtension(Context context, String str) throws NoSuchMethodException {
        Constructor<?> constructor;
        boolean z2;
        Object objNewInstance;
        if (r != null) {
            return;
        }
        synchronized (QbSdk.class) {
            if (r != null) {
                return;
            }
            if (q == null) {
                TbsLog.i("QbSdk", "QbSdk loadTBSSDKExtension sExtensionClass is null");
            }
            try {
                constructor = q.getConstructor(Context.class, Context.class, String.class, String.class, String.class);
                z2 = true;
            } catch (Throwable unused) {
                constructor = null;
                z2 = false;
            }
            try {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    Context contextE = TbsShareManager.e(context);
                    if (contextE == null && TbsShareManager.getHostCorePathAppDefined() == null) {
                        TbsLogReport.getInstance(context.getApplicationContext()).setLoadErrorCode(TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, "host context is null!");
                        return;
                    } else if (z2) {
                        objNewInstance = constructor.newInstance(context, contextE, TbsShareManager.getHostCorePathAppDefined(), str, null);
                    } else {
                        objNewInstance = contextE == null ? q.getConstructor(Context.class, Context.class, String.class).newInstance(context, contextE, TbsShareManager.getHostCorePathAppDefined(), str, null) : q.getConstructor(Context.class, Context.class).newInstance(context, contextE);
                    }
                } else if (z2) {
                    String str2 = (!"com.tencent.mm".equals(getCurrentProcessName(context)) || WebView.mWebViewCreated) ? null : "notLoadSo";
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    objNewInstance = constructor.newInstance(context, context, null, str, str2);
                } else {
                    Constructor<?> constructor2 = q.getConstructor(Context.class, Context.class);
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    objNewInstance = constructor2.newInstance(context, context);
                }
                r = objNewInstance;
            } catch (Throwable th) {
                TbsLog.e("QbSdk", "throwable" + Log.getStackTraceString(th));
            }
        }
    }

    public static void openBrowserList(Context context, String str, ValueCallback<String> valueCallback) {
        String str2;
        if (context == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse(str));
        String strC = com.tencent.smtt.sdk.b.a.i.c(str);
        isDefaultDialog = false;
        com.tencent.smtt.sdk.b.a.f fVar = new com.tencent.smtt.sdk.b.a.f(context, "选择其它应用打开", intent, valueCallback, strC);
        String strA = fVar.a();
        if (strA != null && !TextUtils.isEmpty(strA)) {
            if (TbsConfig.APP_QB.equals(strA)) {
                intent.putExtra(LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationContext().getPackageName());
                intent.putExtra(LOGIN_TYPE_KEY_PARTNER_CALL_POS, "4");
            }
            intent.setPackage(strA);
            context.startActivity(intent);
            if (valueCallback == null) {
                return;
            }
            str2 = "default browser:" + strA;
        } else {
            if (!isDefaultDialog) {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, (Object) null, fVar);
                try {
                    fVar.show();
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                    fVar.setOnDismissListener(new j(valueCallback));
                    return;
                } catch (Throwable th) {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                    throw th;
                }
            }
            new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new r()).show();
            if (valueCallback == null) {
                return;
            } else {
                str2 = "can not open";
            }
        }
        valueCallback.onReceiveValue(str2);
    }

    public static int openFileReader(Context context, String str, HashMap<String, String> map, ValueCallback<String> valueCallback) {
        String str2;
        String str3;
        TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        if (!checkContentProviderPrivilage(context)) {
            return -5;
        }
        if (str == null) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue("filepath error");
            }
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_FILEPATHISNULL);
            Log.e("QbSdk", "open openFileReader filepath error ret -1");
            return -1;
        }
        String strSubstring = str.substring(str.lastIndexOf(".") + 1, str.length());
        if ("apk".equalsIgnoreCase(strSubstring)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
            }
            Uri uriA = FileProvider.a(context, str);
            if (uriA == null) {
                valueCallback.onReceiveValue("uri failed");
                return -6;
            }
            intent.setDataAndType(uriA, "application/vnd.android.package-archive");
            context.startActivity(intent);
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE);
            Log.e("QbSdk", "open openFileReader ret = 4");
            return 4;
        }
        if (!com.tencent.smtt.sdk.a.d.b(context)) {
            str2 = "QbSdk";
            str3 = "openFileReader QQ browser not installed";
        } else {
            if (!a(context, str, strSubstring)) {
                Log.e("QbSdk", "openFileReader open in QB isQBSupport: false  ret = 3");
                openFileReaderListWithQBDownload(context, str, valueCallback);
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                return 3;
            }
            if (startQBForDoc(context, str, 4, 0, strSubstring, a(context, map))) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue("open QB");
                }
                TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT);
                Log.e("QbSdk", "open openFileReader open QB ret = 1");
                return 1;
            }
            str2 = "QbSdk";
            str3 = "openFileReader startQBForDoc return false";
        }
        Log.d(str2, str3);
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("local", "true");
        TbsLog.setWriteLogJIT(true);
        int iStartMiniQBToLoadUrl = startMiniQBToLoadUrl(context, str, map, valueCallback);
        if (iStartMiniQBToLoadUrl == 0) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBSUCCESS);
            return 2;
        }
        openFileReaderListWithQBDownload(context, str, valueCallback);
        TbsLogReport.getInstance(context).setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_MINIQBFAILED, "" + iStartMiniQBToLoadUrl);
        return 3;
    }

    public static void openFileReaderListWithQBDownload(Context context, String str, ValueCallback<String> valueCallback) {
        String str2;
        if (context == null || context.getApplicationInfo().packageName.equals("com.tencent.qim") || context.getApplicationInfo().packageName.equals("com.tencent.tim") || context.getApplicationInfo().packageName.equals("com.tencent.androidqqmail")) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        String strC = com.tencent.smtt.sdk.b.a.i.c(str);
        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        Uri uriA = FileProvider.a(context, str);
        if (uriA == null) {
            valueCallback.onReceiveValue("uri failed");
            return;
        }
        intent.setDataAndType(uriA, strC);
        isDefaultDialog = false;
        com.tencent.smtt.sdk.b.a.f fVar = new com.tencent.smtt.sdk.b.a.f(context, "选择其它应用打开", intent, valueCallback, strC);
        String strA = fVar.a();
        if (strA != null && !TextUtils.isEmpty(strA) && checkApkExist(context, strA)) {
            if (TbsConfig.APP_QB.equals(strA)) {
                intent.putExtra(LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationContext().getPackageName());
                intent.putExtra(LOGIN_TYPE_KEY_PARTNER_CALL_POS, "4");
            }
            intent.setPackage(strA);
            context.startActivity(intent);
            if (valueCallback == null) {
                return;
            }
            str2 = "default browser:" + strA;
        } else {
            if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && isDefaultDialog) {
                new AlertDialog.Builder(context).setTitle("提示").setMessage("此文件无法打开").setPositiveButton("确定", new p()).show();
                return;
            }
            if (!isDefaultDialog) {
                try {
                    org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) null, fVar);
                    try {
                        fVar.show();
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                        fVar.setOnDismissListener(new q(valueCallback));
                        return;
                    } catch (Throwable th) {
                        PluginAgent.aspectOf().afterDialogShow(aVarA);
                        throw th;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    str2 = "TbsReaderDialogClosed";
                }
            } else if (valueCallback == null) {
                return;
            } else {
                str2 = "can not open";
            }
        }
        valueCallback.onReceiveValue(str2);
    }

    public static synchronized void preInit(Context context) {
        preInit(context, null);
    }

    public static synchronized void preInit(Context context, PreInitCallback preInitCallback) {
        TbsLog.initIfNeed(context);
        TbsLog.i("QbSdk", "preInit -- processName: " + getCurrentProcessName(context));
        TbsLog.i("QbSdk", "preInit -- stack: " + Log.getStackTraceString(new Throwable("#")));
        l = f3598a;
        if (!s) {
            l lVar = new l(context, new k(Looper.getMainLooper(), preInitCallback, context));
            lVar.setName("tbs_preinit");
            lVar.setPriority(10);
            lVar.start();
            s = true;
        }
    }

    public static void reset(Context context) {
        reset(context, false);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public static void reset(Context context, boolean z2) {
        boolean z3;
        TbsLog.e("QbSdk", "QbSdk reset!", true);
        try {
            TbsDownloader.stopDownload();
            if (!z2 || TbsShareManager.isThirdPartyApp(context)) {
                z3 = false;
            } else {
                int iH = aq.a().h(context);
                int i2 = aq.a().i(context);
                if (iH <= 43300 || iH == i2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            TbsDownloader.b(context);
            com.tencent.smtt.utils.k.a(context.getDir("tbs", 0), false, "core_share_decouple");
            TbsLog.i("QbSdk", "delete downloaded apk success", true);
            aq.f3722a.set(0);
            File file = new File(context.getFilesDir(), TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME);
            if (file.exists()) {
                file.delete();
            }
            if (z3) {
                com.tencent.smtt.utils.k.b(aq.a().p(context), aq.a().f(context, 0));
                aq.a().b(context);
            }
        } catch (Throwable th) {
            TbsLog.e("QbSdk", "QbSdk reset exception:" + Log.getStackTraceString(th));
        }
    }

    public static void resetDecoupleCore(Context context) {
        TbsLog.e("QbSdk", "QbSdk resetDecoupleCore!", true);
        try {
            com.tencent.smtt.utils.k.b(aq.a().p(context));
        } catch (Throwable th) {
            TbsLog.e("QbSdk", "QbSdk resetDecoupleCore exception:" + Log.getStackTraceString(th));
        }
    }

    public static void setCurrentID(String str) {
        if (str != null && str.startsWith(TID_QQNumber_Prefix)) {
            String strSubstring = str.substring(3);
            z = "0000000000000000".substring(strSubstring.length()) + strSubstring;
        }
    }

    public static void setDisableUnpreinitBySwitch(boolean z2) {
        B = z2;
        TbsLog.i("QbSdk", "setDisableUnpreinitBySwitch -- mDisableUnpreinitBySwitch is " + B);
    }

    public static void setDisableUseHostBackupCoreBySwitch(boolean z2) {
        mDisableUseHostBackupCore = z2;
        TbsLog.i("QbSdk", "setDisableUseHostBackupCoreBySwitch -- mDisableUseHostBackupCore is " + mDisableUseHostBackupCore);
    }

    public static void setDownloadWithoutWifi(boolean z2) {
        F = z2;
    }

    public static void setNeedInitX5FirstTime(boolean z2) {
        w = z2;
    }

    public static void setOnlyDownload(boolean z2) {
        k = z2;
    }

    public static void setQQBuildNumber(String str) {
        A = str;
    }

    public static void setTBSInstallingStatus(boolean z2) {
        G = z2;
    }

    public static void setTbsListener(TbsListener tbsListener) {
        D = tbsListener;
    }

    public static void setTbsLogClient(TbsLogClient tbsLogClient) {
        TbsLog.setTbsLogClient(tbsLogClient);
    }

    public static void setUploadCode(Context context, int i2) {
        TbsDownloadUpload tbsDownloadUpload;
        Map<String, Object> map;
        String str;
        if (i2 >= 130 && i2 <= 139) {
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f3625a;
            str = TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE;
        } else {
            if (i2 < 150 || i2 > 159) {
                return;
            }
            tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            map = tbsDownloadUpload.f3625a;
            str = TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE;
        }
        map.put(str, Integer.valueOf(i2));
        tbsDownloadUpload.commit();
    }

    public static int startMiniQBToLoadUrl(Context context, String str, HashMap<String, String> map, android.webkit.ValueCallback<String> valueCallback) {
        TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS);
        if (context == null) {
            return -100;
        }
        ca caVarA = ca.a();
        caVarA.a(context);
        if (!caVarA.b()) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE);
            Log.e("QbSdk", "startMiniQBToLoadUrl  ret = -102");
            return -102;
        }
        if (context != null && context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") && getTbsVersion(context) < 25487) {
            return -101;
        }
        int iA = caVarA.c().a(context, str, map, null, valueCallback);
        if (iA == 0) {
            TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS);
        } else {
            TbsLogReport.getInstance(context).setLoadErrorCode(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "" + iA);
        }
        Log.e("QbSdk", "startMiniQBToLoadUrl  ret = " + iA);
        return iA;
    }

    public static boolean startQBForDoc(Context context, String str, int i2, int i3, String str2, Bundle bundle) {
        HashMap map = new HashMap();
        map.put(LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationContext().getApplicationInfo().processName);
        map.put(LOGIN_TYPE_KEY_PARTNER_CALL_POS, Integer.toString(i2));
        return com.tencent.smtt.sdk.a.d.a(context, str, i3, str2, map, bundle);
    }

    public static boolean startQBForVideo(Context context, String str, int i2) {
        HashMap map = new HashMap();
        map.put(LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationInfo().processName);
        map.put(LOGIN_TYPE_KEY_PARTNER_CALL_POS, Integer.toString(i2));
        return com.tencent.smtt.sdk.a.d.a(context, str, (HashMap<String, String>) map);
    }

    public static boolean startQBToLoadurl(Context context, String str, int i2, WebView webView) {
        ca caVarA;
        Object objInvokeStaticMethod;
        IX5WebViewBase iX5WebViewBase;
        HashMap map = new HashMap();
        map.put(LOGIN_TYPE_KEY_PARTNER_ID, context.getApplicationInfo().processName);
        map.put(LOGIN_TYPE_KEY_PARTNER_CALL_POS, Integer.toString(i2));
        if (webView == null) {
            try {
                String str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
                if ((str2 == "com.tencent.mm" || str2 == TbsConfig.APP_QQ) && (caVarA = ca.a()) != null && caVarA.b() && (objInvokeStaticMethod = caVarA.c().b().invokeStaticMethod("com.tencent.smtt.webkit.WebViewList", "getCurrentMainWebviewJustForQQandWechat", new Class[0], new Object[0])) != null && (iX5WebViewBase = (IX5WebViewBase) objInvokeStaticMethod) != null) {
                    webView = (WebView) iX5WebViewBase.getView().getParent();
                }
            } catch (Exception unused) {
            }
        }
        return com.tencent.smtt.sdk.a.d.a(context, str, map, "QbSdk.startQBToLoadurl", webView) == 0;
    }

    public static boolean startQBWithBrowserlist(Context context, String str, int i2) {
        boolean zStartQBToLoadurl = startQBToLoadurl(context, str, i2, null);
        if (!zStartQBToLoadurl) {
            openBrowserList(context, str, null);
        }
        return zStartQBToLoadurl;
    }

    public static boolean startQbOrMiniQBToLoadUrl(Context context, String str, HashMap<String, String> map, ValueCallback<String> valueCallback) {
        if (context == null) {
            return false;
        }
        ca caVarA = ca.a();
        caVarA.a(context);
        if (map != null && "5".equals(map.get(LOGIN_TYPE_KEY_PARTNER_CALL_POS)) && caVarA.b()) {
        }
        if (com.tencent.smtt.sdk.a.d.a(context, str, map, "QbSdk.startMiniQBToLoadUrl", null) != 0) {
            return caVarA.b() && (context == null || !context.getApplicationInfo().packageName.equals("com.nd.android.pandahome2") || getTbsVersion(context) >= 25487) && caVarA.c().a(context, str, map, null, valueCallback) == 0;
        }
        return true;
    }

    public static void unForceSysWebView() {
        f3599b = false;
        TbsLog.e("QbSdk", "sys WebView: unForceSysWebView called");
    }

    public static synchronized boolean unPreInit(Context context) {
        return true;
    }

    public static boolean useSoftWare() {
        Object obj = r;
        if (obj == null) {
            return false;
        }
        Object objA = com.tencent.smtt.utils.r.a(obj, "useSoftWare", (Class<?>[]) new Class[0], new Object[0]);
        if (objA == null) {
            objA = com.tencent.smtt.utils.r.a(r, "useSoftWare", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(a.a()));
        }
        if (objA == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }
}
