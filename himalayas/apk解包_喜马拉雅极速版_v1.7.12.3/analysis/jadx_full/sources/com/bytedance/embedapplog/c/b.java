package com.bytedance.embedapplog.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.IAppParam;
import com.bytedance.embedapplog.util.d;
import com.bytedance.embedapplog.util.h;
import com.bytedance.embedapplog.util.i;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.umeng.commonsdk.proguard.e;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f1220a = {"ab_version", e.E, e.M, "os_api", e.y, "google_aid", "build_serial", e.O, "install_id", "package", "app_version", "device_model", "udid", "density_dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f1221b = {"ab_version", e.E, e.M, "os_api", e.y, "google_aid", "build_serial", e.O, "iid", ConstantCucc.APP_NAME, "version_name", e.af, "uuid", "dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};

    public static String a(Context context, JSONObject jSONObject, String str, boolean z, IAppParam iAppParam) {
        HashMap<String, String> appSSIDs;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap map = new HashMap(f1220a.length + 10);
        int i = 0;
        while (true) {
            String[] strArr = f1220a;
            if (i >= strArr.length) {
                break;
            }
            String strOptString = jSONObject.optString(strArr[i], null);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(f1221b[i], strOptString);
            }
            i++;
        }
        if (iAppParam != null) {
            try {
                appSSIDs = iAppParam.getAppSSIDs(context);
            } catch (Exception e) {
                h.a(e);
            }
        } else {
            appSSIDs = null;
        }
        if (i.b(context) && appSSIDs != null) {
            map.putAll(appSSIDs);
        }
        try {
            HashMap<String, String> extraParams = AppLog.getExtraParams() == null ? null : AppLog.getExtraParams().getExtraParams();
            if (extraParams != null) {
                map.putAll(extraParams);
            }
        } catch (Exception e2) {
            h.a(e2);
        }
        if (AppLog.sCustomNetParams.size() > 0) {
            map.putAll(AppLog.sCustomNetParams);
        }
        if (z) {
            map.put("ssmix", e.al);
        }
        String strC = d.c(context);
        if (!TextUtils.isEmpty(strC)) {
            map.put("ac", strC);
        }
        String str2 = (String) AppLog.getHeaderValue("tweaked_channel", "");
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) AppLog.getHeaderValue("channel", "");
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("channel", str2);
        }
        String strOptString2 = jSONObject.optString(e.x, null);
        if (strOptString2 != null && strOptString2.length() > 10) {
            strOptString2 = strOptString2.substring(0, 10);
        }
        map.put(e.x, strOptString2);
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put("device_platform", "android");
        int iIntValue = ((Integer) AppLog.getHeaderValue("version_code", -1)).intValue();
        if (iIntValue != -1) {
            map.put("version_code", String.valueOf(iIntValue));
        }
        int iIntValue2 = ((Integer) AppLog.getHeaderValue("manifest_version_code", -1)).intValue();
        if (iIntValue2 != -1) {
            map.put("manifest_version_code", String.valueOf(iIntValue2));
        }
        int iIntValue3 = ((Integer) AppLog.getHeaderValue("update_version_code", -1)).intValue();
        if (iIntValue3 != -1) {
            map.put("update_version_code", String.valueOf(iIntValue3));
        }
        String strP = com.bytedance.embed_device_register.b.p(jSONObject.optJSONObject("oaid"));
        if (!TextUtils.isEmpty(strP)) {
            map.put("oaid", strP);
        }
        String strOptString3 = jSONObject.optString("cdid");
        if (!TextUtils.isEmpty(strOptString3)) {
            map.put("cdid", strOptString3);
        }
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.indexOf(63) >= 0 ? '&' : '?');
        return i.a(sb.toString(), map, "UTF-8");
    }

    public static String[] c(Context context, JSONObject jSONObject) {
        String[] strArr = new String[a.uL().getSendHeadersUris().length];
        String str = AppLog.getEncryptAndCompress() ? "/service/2/app_log/?tt_data=a" : "/service/2/app_log/?";
        for (int i = 0; i < a.uL().getSendHeadersUris().length; i++) {
            strArr[i] = a(context, jSONObject, a.uL().getSendHeadersUris()[i] + str, true, AppLog.getIAppParam());
            strArr[i] = a.c(strArr[i], a.f1219b);
        }
        return strArr;
    }

    public static String d(Context context, JSONObject jSONObject) {
        return a(context, jSONObject, a.uL().getSuccRateUri() + (AppLog.getEncryptAndCompress() ? "/service/2/app_log/?tt_data=a" : "/service/2/app_log/?"), true, AppLog.getIAppParam());
    }
}
