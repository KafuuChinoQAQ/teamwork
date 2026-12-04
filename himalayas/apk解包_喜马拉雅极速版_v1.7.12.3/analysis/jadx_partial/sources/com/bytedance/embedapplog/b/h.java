package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.embedapplog.InitConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1215a;
    private final InitConfig aEd;
    private final SharedPreferences aEe;
    private final SharedPreferences aEf;
    private volatile JSONObject aEg;
    private volatile JSONObject aEh;
    private final SharedPreferences c;
    private volatile HashSet<Integer> h;

    public long F() {
        return 10000L;
    }

    public void a(long j) {
    }

    public void a(HashSet<String> hashSet, HashSet<String> hashSet2) {
    }

    public boolean d(ArrayList<com.bytedance.embedapplog.d.a> arrayList) {
        return true;
    }

    String uo() {
        return null;
    }

    public h(Context context, InitConfig initConfig) {
        this.f1215a = context;
        this.aEd = initConfig;
        this.aEf = this.f1215a.getSharedPreferences("embed_applog_stats", 0);
        this.c = this.f1215a.getSharedPreferences("embed_header_custom", 0);
        this.aEe = this.f1215a.getSharedPreferences("embed_last_sp_session", 0);
    }

    String a() {
        return this.aEd.getAliyunUdid();
    }

    public String b() {
        return this.aEe.getString("session_last_day", "");
    }

    public void a(String str, int i) {
        this.aEe.edit().putString("session_last_day", str).putInt("session_order", i).apply();
    }

    public int c() {
        return this.aEe.getInt("session_order", 0);
    }

    public SharedPreferences d() {
        return this.aEf;
    }

    public boolean e() {
        return this.aEd.isPlayEnable();
    }

    public JSONObject f() {
        return this.aEh;
    }

    public void a(JSONObject jSONObject, boolean z, String str) {
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("setConfig, " + jSONObject.toString(), null);
        }
        this.aEh = jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.aEf.edit();
        long jOptInt = jSONObject.optInt("session_interval", 0);
        if (jOptInt > 0 && jOptInt <= 604800) {
            editorEdit.putLong("session_interval", jOptInt * 1000);
        } else {
            editorEdit.remove("session_interval");
        }
        long jOptInt2 = jSONObject.optInt("batch_event_interval", 0);
        if (jOptInt2 > 0 && jOptInt2 <= 604800) {
            editorEdit.putLong("batch_event_interval", jOptInt2 * 1000);
        } else {
            editorEdit.remove("batch_event_interval");
        }
        int iOptInt = jSONObject.optInt("send_launch_timely", 0);
        if (iOptInt > 0 && iOptInt <= 604800) {
            editorEdit.putInt("send_launch_timely", iOptInt);
        } else {
            editorEdit.remove("send_launch_timely");
        }
        long jOptInt3 = jSONObject.optInt("abtest_fetch_interval", 0);
        if (jOptInt3 > 20 && jOptInt3 <= 604800) {
            editorEdit.putLong("abtest_fetch_interval", jOptInt3 * 1000);
        } else {
            editorEdit.remove("abtest_fetch_interval");
        }
        boolean zOptBoolean = jSONObject.optBoolean("bav_log_collect", true);
        if (zOptBoolean) {
            editorEdit.putBoolean("bav_log_collect", true);
        } else {
            editorEdit.remove("bav_log_collect");
        }
        com.bytedance.embedapplog.util.h.f1235a = zOptBoolean;
        if (jSONObject.optBoolean("bav_ab_config", false)) {
            editorEdit.putBoolean("bav_ab_config", true);
        } else {
            editorEdit.remove("bav_ab_config");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fingerprint_codes");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            editorEdit.putString("fingerprint_codes", jSONArrayOptJSONArray.toString());
        } else {
            editorEdit.remove("fingerprint_codes");
        }
        this.h = null;
        int iOptInt2 = jSONObject.optInt("bav_monitor_rate", 0);
        if (iOptInt2 > 0 && iOptInt2 <= 100) {
            editorEdit.putInt("bav_monitor_rate", iOptInt2);
            com.bytedance.embedapplog.util.g.a(true);
        } else {
            editorEdit.remove("bav_monitor_rate");
            com.bytedance.embedapplog.util.g.a(false);
        }
        if (z) {
            editorEdit.putLong("send_fingerprint_time", jCurrentTimeMillis);
        }
        if (!TextUtils.isEmpty(str)) {
            editorEdit.putString("last_wifi_bssid", str);
            editorEdit.putLong("last_check_bssid_time", jCurrentTimeMillis);
        }
        editorEdit.putLong("app_log_last_config_time", jCurrentTimeMillis);
        editorEdit.apply();
    }

    public long g() {
        return this.aEf.getLong("app_log_last_config_time", 0L);
    }

    public HashSet<Integer> uz() {
        HashSet<Integer> hashSet = this.h;
        if (hashSet == null) {
            try {
                JSONArray jSONArray = new JSONArray(this.aEf.getString("fingerprint_codes", "[]"));
                int length = jSONArray.length();
                HashSet<Integer> hashSet2 = new HashSet<>(length);
                for (int i = 0; i < length; i++) {
                    int i2 = jSONArray.getInt(i);
                    if (i2 > 0) {
                        hashSet2.add(Integer.valueOf(i2));
                    }
                }
                hashSet = hashSet2;
            } catch (Throwable th) {
                com.bytedance.embedapplog.util.h.a(th);
                hashSet = new HashSet<>();
            }
            this.h = hashSet;
        }
        return hashSet;
    }

    public Long uA() {
        if (uz().size() > 0) {
            return Long.valueOf(this.aEf.getLong("send_fingerprint_time", 0L));
        }
        return null;
    }

    public String j() {
        return this.aEf.getString("last_wifi_bssid", null);
    }

    public Long uB() {
        if (uz().contains(6)) {
            return Long.valueOf(this.aEf.getLong("last_check_bssid_time", 0L));
        }
        return null;
    }

    public int l() {
        return this.aEf.getInt("bav_monitor_rate", 0);
    }

    public String m() {
        return this.aEd.getAid();
    }

    String n() {
        return this.aEd.getChannel();
    }

    String o() {
        return this.aEd.getGoogleAid();
    }

    String p() {
        return this.aEd.getLanguage();
    }

    String q() {
        return this.aEd.getRegion();
    }

    void a(JSONObject jSONObject) {
        this.c.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
    }

    String r() {
        return this.c.getString("header_custom_info", null);
    }

    void a(String str) {
        this.c.edit().putString("ab_sdk_version", str).apply();
    }

    String s() {
        return this.c.getString("ab_sdk_version", "");
    }

    void b(String str) {
        this.c.edit().putString("user_unique_id", str).apply();
    }

    String t() {
        return this.c.getString("user_unique_id", null);
    }

    public boolean u() {
        if (this.aEd.getProcess() == 0) {
            this.aEd.setProcess(!com.bytedance.embedapplog.util.i.a(this.f1215a).contains(Constants.COLON_SEPARATOR));
        }
        return this.aEd.getProcess() == 1;
    }

    public long uC() {
        return this.aEf.getLong("abtest_fetch_interval", 0L);
    }

    void b(JSONObject jSONObject) {
        com.bytedance.embedapplog.util.h.a("setAbConfig, " + jSONObject.toString(), null);
        this.c.edit().putString("ab_configure", jSONObject.toString()).apply();
        this.aEg = null;
    }

    public String w() {
        if (!TextUtils.isEmpty(this.aEd.getAbVersion())) {
            return this.aEd.getAbVersion();
        }
        return this.c.getString("ab_version", null);
    }

    public JSONObject uD() {
        JSONObject jSONObject = this.aEg;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    if (y()) {
                        jSONObject = new JSONObject(this.c.getString("ab_configure", ""));
                    }
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.aEg = jSONObject;
            }
        }
        return jSONObject;
    }

    public JSONObject aT(String str) {
        return uD().optJSONObject(str);
    }

    public boolean y() {
        return this.aEf.getBoolean("bav_ab_config", false);
    }

    public boolean z() {
        return this.aEf.getBoolean("bav_log_collect", false);
    }

    public long uE() {
        return this.aEf.getLong("session_interval", com.umeng.commonsdk.proguard.c.d);
    }

    public long uF() {
        return this.aEf.getLong("batch_event_interval", com.umeng.commonsdk.proguard.c.d);
    }

    String D() {
        return this.aEd.getReleaseBuild();
    }

    @Nullable
    String uG() {
        return this.aEf.getString("user_agent", null);
    }

    void d(String str) {
        this.aEf.edit().putString("user_agent", str).apply();
    }

    public String G() {
        return this.aEd.getAppName();
    }

    public int H() {
        return this.aEd.getVersionCode();
    }

    public int I() {
        return this.aEd.getUpdateVersionCode();
    }

    public int J() {
        return this.aEd.getManifestVersionCode();
    }

    public String uH() {
        return this.aEd.getVersion();
    }

    public String L() {
        return this.aEd.getTweakedChannel();
    }

    public String M() {
        return this.aEd.getAbClient();
    }

    public String N() {
        return this.aEd.getAbGroup();
    }

    public String O() {
        return this.aEd.getAbFeature();
    }

    public String P() {
        return this.aEd.getVersionMinor();
    }

    public String uI() {
        return this.aEd.getAppImei() == null ? "" : this.aEd.getAppImei();
    }

    public boolean R() {
        return this.aEd.isMacEnable();
    }

    public boolean S() {
        return this.aEd.isImeiEnable();
    }

    public void e(String str) {
        this.c.edit().putString("ab_version", str).apply();
    }

    public CharSequence uJ() {
        return this.aEd.getZiJieCloudPkg();
    }
}
