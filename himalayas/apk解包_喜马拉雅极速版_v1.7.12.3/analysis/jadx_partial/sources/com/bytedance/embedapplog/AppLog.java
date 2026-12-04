package com.bytedance.embedapplog;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_device_register.b;
import com.bytedance.embedapplog.a.e;
import com.bytedance.embedapplog.b.h;
import com.bytedance.embedapplog.b.i;
import com.bytedance.embedapplog.d.c;
import com.bytedance.embedapplog.d.d;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.bytedance.embedapplog.util.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AppLog {
    public static final String UMENG_CATEGORY = "umeng";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile h aDA = null;
    private static volatile IExtraParams aDC = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f1201b = true;
    private static boolean c = false;

    @SuppressLint({"StaticFieldLeak"})
    public static i sDevice;
    public static IAppParam sIAppParam;
    private static a aDB = new a();
    public static ConcurrentHashMap<String, String> sCustomNetParams = new ConcurrentHashMap<>(4);

    private static <T> T a(Object obj, T t) {
        if (obj == null) {
            obj = (T) null;
        }
        return obj == null ? t : (T) obj;
    }

    public static boolean getEncryptAndCompress() {
        return true;
    }

    public static void setEncryptAndCompress(boolean z) {
    }

    private AppLog() {
        com.bytedance.embedapplog.util.h.a(null);
    }

    public static void init(@NonNull Context context, @NonNull InitConfig initConfig) {
        if (!com.bytedance.embedapplog.util.h.f1236b && Looper.myLooper() != Looper.getMainLooper()) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException("Wrong thread!"));
        } else if (aDA != null) {
            com.bytedance.embedapplog.util.h.a(new RuntimeException("Init Twice!"));
            return;
        }
        Application application = (Application) context.getApplicationContext();
        e eVarUv = e.uv();
        h hVar = new h(application, initConfig);
        i iVar = new i(application, hVar);
        eVarUv.a(application, hVar, iVar, new com.bytedance.embedapplog.collector.a(initConfig.getPicker()));
        aDA = hVar;
        sDevice = iVar;
        com.bytedance.embedapplog.util.h.d("Inited", null);
    }

    public static void flush() throws Throwable {
        e.a();
    }

    public static void setUserUniqueID(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.c(str);
        }
    }

    public static ConcurrentHashMap<String, String> getCustomNetParams() {
        return sCustomNetParams;
    }

    public static void setCustomNetParams(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            sCustomNetParams.remove(str);
        } else {
            sCustomNetParams.put(str, str2);
        }
    }

    public static IExtraParams getExtraParams() {
        return aDC;
    }

    public static void setExtraParams(IExtraParams iExtraParams) {
        if (aDC != null || iExtraParams == null) {
            return;
        }
        aDC = iExtraParams;
    }

    public static IAppParam getIAppParam() {
        return sIAppParam;
    }

    public static void setIAppParam(IAppParam iAppParam) {
        sIAppParam = iAppParam;
    }

    public static void setHeaderInfo(HashMap<String, Object> map) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.a(map);
        }
    }

    public static void setAbSDKVersion(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.a(str);
        }
    }

    public static String getAbSDKVersion() {
        i iVar = sDevice;
        if (iVar != null) {
            return iVar.q();
        }
        return null;
    }

    @Nullable
    public static <T> T getAbConfig(String str, T t) {
        if (aDA == null) {
            return null;
        }
        JSONObject jSONObjectAT = aDA.aT(str);
        if (jSONObjectAT == null) {
            return t;
        }
        String strOptString = jSONObjectAT.optString("vid");
        Object objOpt = jSONObjectAT.opt("val");
        sDevice.f(strOptString);
        return (T) a(objOpt, t);
    }

    @Nullable
    public static JSONObject getAbConfig() {
        if (aDA != null) {
            return aDA.uD();
        }
        return null;
    }

    @Nullable
    public static String getAbConfigVersion() {
        if (aDA != null) {
            return aDA.w();
        }
        return null;
    }

    public static String getAid() {
        i iVar = sDevice;
        return iVar != null ? iVar.h() : "";
    }

    public static <T> T getHeaderValue(String str, T t) {
        i iVar = sDevice;
        if (iVar != null) {
            return (T) iVar.c(str, t);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public static byte[] toEncryptByte(String str) throws Throwable {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                try {
                    if (getEncryptAndCompress()) {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes("UTF-8"));
                            gZIPOutputStream = gZIPOutputStream2;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e) {
                                    com.bytedance.embedapplog.util.h.a(e);
                                }
                            }
                            throw th;
                        }
                    } else {
                        byteArrayOutputStream.write(str.getBytes("UTF-8"));
                    }
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            com.bytedance.embedapplog.util.h.a(e2);
        }
        byteArray = byteArrayOutputStream.toByteArray();
        if (getEncryptAndCompress()) {
            return TTEncryptUtils.a(byteArray, byteArray.length);
        }
        return byteArray;
    }

    public void setUserAgent(String str) {
        i iVar = sDevice;
        if (iVar != null) {
            iVar.b(str);
        }
    }

    public static void onEvent(@NonNull String str, @NonNull String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            if (com.bytedance.embedapplog.util.h.f1236b) {
                com.bytedance.embedapplog.util.h.a("category or label is empty", null);
            }
            e.a(new com.bytedance.embedapplog.d.i("" + str2 + str3, "2", 1));
            return;
        }
        e.a(new c(str, str2, str3, j, j2, jSONObject != null ? jSONObject.toString() : null));
    }

    public static void onEvent(String str, String str2, String str3, long j, long j2) {
        onEvent(str, str2, str3, j, j2, null);
    }

    public static void onEvent(String str, String str2) {
        onEvent(UMENG_CATEGORY, str, str2, 0L, 0L, null);
    }

    public static void onEvent(String str) {
        onEvent(UMENG_CATEGORY, str, null, 0L, 0L, null);
    }

    public static void onEventV3(@NonNull String str, @Nullable JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            com.bytedance.embedapplog.util.h.a("eventName is empty", null);
            e.a(new com.bytedance.embedapplog.d.i("", "2", 1));
        }
        e.a(new com.bytedance.embedapplog.d.e(str, false, jSONObject != null ? jSONObject.toString() : null));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    public static void onEventV3(@NonNull String str, @Nullable Bundle bundle) {
        JSONObject jSONObject;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject.put(str2, bundle.get(str2));
                        }
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.embedapplog.util.h.a(th);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        onEventV3(str, jSONObject);
    }

    public static void onInternalEventV3(@NonNull String str, @Nullable JSONObject jSONObject, @Nullable String str2, @Nullable String str3, @NonNull String str4) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            com.bytedance.embedapplog.util.h.b("both second appid and second app name is empty, return", null);
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str5 = "second_app_" + str;
        try {
            jSONObject.put("params_for_special", "second_app");
            jSONObject.put("second_appid", str2);
            jSONObject.put("second_appname", str3);
            jSONObject.put("product_type", str4);
        } catch (Throwable th) {
            com.bytedance.embedapplog.util.h.a(th);
        }
        e.a(new com.bytedance.embedapplog.d.e(str5, false, jSONObject.toString()));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    public static void onInternalEventV3(@NonNull String str, @Nullable Bundle bundle, @Nullable String str2, @Nullable String str3, @NonNull String str4) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            com.bytedance.embedapplog.util.h.b("both second appid and second app name is empty, return", null);
            return;
        }
        String str5 = "second_app_" + str;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    try {
                        for (String str6 : bundle.keySet()) {
                            jSONObject.put(str6, bundle.get(str6));
                        }
                        jSONObject.put("params_for_special", "second_app");
                        jSONObject.put("second_appid", str2);
                        jSONObject.put("second_appname", str3);
                        jSONObject.put("product_type", str4);
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.embedapplog.util.h.a(th);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        onEventV3(str5, jSONObject);
    }

    public static void onMiscEvent(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            com.bytedance.embedapplog.util.h.b("call onEventData with invalid params, return", null);
            return;
        }
        try {
            e.a(new d(str, jSONObject));
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.c("call onEventData get exception: ", e);
        }
    }

    public static void setEnableLog(boolean z) {
        com.bytedance.embedapplog.util.h.f1236b = z;
    }

    public static void setAutoActiveState(boolean z) {
        f1201b = z;
    }

    public static boolean getAutoActiveState() {
        return f1201b;
    }

    public static boolean manualActivate() {
        if (sDevice != null) {
            return e.uv().e();
        }
        return false;
    }

    public static String getDid() {
        i iVar = sDevice;
        return iVar != null ? iVar.g() : "";
    }

    public static String getUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.i() : "";
    }

    public static String getIid() {
        i iVar = sDevice;
        return iVar != null ? iVar.j() : "";
    }

    public static String getSsid() {
        i iVar = sDevice;
        return iVar != null ? iVar.k() : "";
    }

    public static String getUserUniqueID() {
        i iVar = sDevice;
        return iVar != null ? iVar.l() : "";
    }

    public static String getClientUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.m() : "";
    }

    public static String getOpenUdid() {
        i iVar = sDevice;
        return iVar != null ? iVar.n() : "";
    }

    public static void addDataObserver(IDataObserver iDataObserver) {
        aDB.a(iDataObserver);
    }

    public static void removeDataObserver(IDataObserver iDataObserver) {
        aDB.b(iDataObserver);
    }

    public static IDataObserver getDataObserver() {
        return aDB;
    }

    public static int getSuccRate() {
        if (aDA != null) {
            return aDA.l();
        }
        return 0;
    }

    @AnyThread
    public static void setOaidObserver(@Nullable IOaidObserver iOaidObserver) {
        b.a(iOaidObserver);
    }
}
