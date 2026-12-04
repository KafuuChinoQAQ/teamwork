package com.bytedance.tea.crash.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.tea.crash.g.i;
import com.bytedance.tea.crash.g.j;
import com.bytedance.tea.crash.g.l;
import com.bytedance.tea.crash.h;
import com.umeng.commonsdk.proguard.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f2370a = {"version_code", "manifest_version_code", "aid", "update_version_code"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2371b;
    private JSONObject c = new JSONObject();

    public b(Context context) {
        this.f2371b = context;
    }

    public static b av(Context context) {
        b bVar = new b(context);
        JSONObject jSONObjectA = bVar.a();
        bVar.a(jSONObjectA);
        bVar.c(jSONObjectA);
        bVar.d(jSONObjectA);
        bVar.e(jSONObjectA);
        bVar.f(jSONObjectA);
        bVar.u(jSONObjectA);
        bVar.b(jSONObjectA);
        return bVar;
    }

    @SuppressLint({"MissingPermission"})
    private void a(JSONObject jSONObject) {
        int i;
        try {
            PackageInfo packageInfo = this.f2371b.getPackageManager().getPackageInfo(this.f2371b.getPackageName(), 0);
            if (packageInfo.applicationInfo != null && (i = packageInfo.applicationInfo.labelRes) > 0) {
                jSONObject.put(e.r, this.f2371b.getString(i));
            }
            jSONObject.put("sdk_version", 22128);
            jSONObject.put("sdk_version_name", "2.2.1-alpha.28");
            jSONObject.put(e.w, "Android");
            jSONObject.put(e.x, c());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put(e.E, Build.BRAND);
            jSONObject.put(e.G, Build.MANUFACTURER);
            jSONObject.put("cpu_abi", b());
        } catch (Exception unused) {
        }
    }

    private String b() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
                for (int i = 0; i < Build.SUPPORTED_ABIS.length; i++) {
                    sb.append(Build.SUPPORTED_ABIS[i]);
                    if (i != Build.SUPPORTED_ABIS.length - 1) {
                        sb.append(", ");
                    }
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            return TextUtils.isEmpty(sb.toString()) ? "unknown" : sb.toString();
        } catch (Exception e) {
            j.h(e);
            return "unknown";
        }
    }

    private void b(JSONObject jSONObject) {
        Map<String, Object> mapB;
        Object obj;
        com.bytedance.tea.crash.e.a aVarVv = h.vv();
        if (aVarVv == null || jSONObject == null || (mapB = aVarVv.b()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : mapB.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = mapB.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            j.h(e);
        }
    }

    private String c() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    private void c(JSONObject jSONObject) {
        String str;
        try {
            DisplayMetrics displayMetrics = this.f2371b.getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            if (i == 120) {
                str = "ldpi";
            } else if (i != 240) {
                str = i != 320 ? "mdpi" : "xhdpi";
            } else {
                str = "hdpi";
            }
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
            jSONObject.put(e.y, displayMetrics.heightPixels + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        try {
            String language = this.f2371b.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(e.M, language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put("region", country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put(e.L, rawOffset);
        } catch (Exception unused) {
        }
    }

    private void e(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.bytedance.tea.crash.g.c.c()) {
                sb.append("MIUI-");
            } else if (com.bytedance.tea.crash.g.c.d()) {
                sb.append("FLYME-");
            } else {
                String strA = com.bytedance.tea.crash.g.c.a();
                if (com.bytedance.tea.crash.g.c.a(strA)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put("rom_version", l.a());
        } catch (Throwable unused) {
        }
    }

    private void f(JSONObject jSONObject) {
        try {
            jSONObject.put(e.P, i.a(this.f2371b));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void u(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f2371b.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put(e.O, networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JSONObject a(Map<String, Object> map) {
        try {
            if (map == null) {
                return this.c;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!this.c.has(entry.getKey())) {
                    this.c.put(entry.getKey(), entry.getValue());
                }
            }
            for (String str : f2370a) {
                if (map.containsKey(str)) {
                    try {
                        this.c.put(str, Integer.parseInt((String) map.get(str)));
                    } catch (Exception unused) {
                        this.c.put(str, map.get(str));
                    }
                }
            }
            if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
                this.c.put("manifest_version_code", Integer.parseInt((String) map.get("version_code")));
            }
            if (map.containsKey("iid")) {
                this.c.put("udid", map.get("iid"));
                this.c.remove("iid");
            }
        } catch (Throwable unused2) {
        }
        return this.c;
    }

    public JSONObject aY(String str) {
        try {
            this.c.put("device_id", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this.c;
    }

    public JSONObject b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.c.put("user_id", str);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this.c;
    }

    public JSONObject a() {
        return this.c;
    }
}
