package com.bytedance.embedapplog.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embedapplog.AppLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    private static final String[] f = {"channel", "package", "app_version"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1216a;
    private final h aDE;
    private final SharedPreferences aEi;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1217b;
    private final ArrayList<c> e = new ArrayList<>(32);
    private int h = 0;

    @NonNull
    private JSONObject d = new JSONObject();

    public i(Context context, h hVar) {
        this.f1217b = context;
        this.aDE = hVar;
        this.aEi = hVar.d();
        com.bytedance.embed_device_register.b.a(this.f1217b, this.aEi);
    }

    @Nullable
    public JSONObject a() {
        if (this.f1216a) {
            return uK();
        }
        return null;
    }

    @Nullable
    public JSONObject b() {
        JSONObject jSONObjectA = a();
        if (jSONObjectA != null) {
            try {
                String strP = com.bytedance.embed_device_register.b.p(jSONObjectA.optJSONObject("oaid"));
                if (!TextUtils.isEmpty(strP)) {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.embedapplog.util.i.c(jSONObject, jSONObjectA);
                    jSONObject.put("oaid", strP);
                    return jSONObject;
                }
            } catch (Exception e) {
                com.bytedance.embedapplog.util.h.a(e);
            }
        }
        return jSONObjectA;
    }

    @Nullable
    public <T> T c(String str, T t) {
        T t2;
        JSONObject jSONObjectUK = uK();
        if (jSONObjectUK == null || (t2 = (T) jSONObjectUK.opt(str)) == null) {
            t2 = null;
        }
        return t2 == null ? t : t2;
    }

    @NonNull
    private JSONObject uK() {
        return this.d;
    }

    public int c() {
        int iOptInt = this.f1216a ? uK().optInt("version_code", -1) : -1;
        for (int i = 0; i < 3 && iOptInt == -1; i++) {
            e();
            iOptInt = this.f1216a ? uK().optInt("version_code", -1) : -1;
        }
        return iOptInt;
    }

    public String d() {
        String strOptString = this.f1216a ? uK().optString("app_version", null) : null;
        for (int i = 0; i < 3 && strOptString == null; i++) {
            e();
            strOptString = this.f1216a ? uK().optString("app_version", null) : null;
        }
        return strOptString;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean e() {
        synchronized (this.e) {
            if (this.e.size() == 0) {
                this.e.add(new d());
                this.e.add(new f(this.f1217b));
                this.e.add(new g(this.f1217b, this.aDE));
                this.e.add(new j(this.f1217b));
                this.e.add(new k(this.f1217b));
                this.e.add(new l(this.f1217b, this.aDE));
                this.e.add(new m(this.f1217b));
                this.e.add(new o(this.f1217b));
                this.e.add(new p(this.f1217b, this.aDE));
                this.e.add(new q());
                this.e.add(new r(this.aDE));
                this.e.add(new s(this.f1217b));
                this.e.add(new t(this.f1217b));
                this.e.add(new u(this.f1217b, this.aDE));
                this.e.add(new a(this.f1217b, this.aDE));
                this.e.add(new n(this.f1217b, this.aDE));
                this.e.add(new e(this.f1217b, this.aDE));
            }
        }
        JSONObject jSONObjectUK = uK();
        JSONObject jSONObject = new JSONObject();
        com.bytedance.embedapplog.util.i.c(jSONObject, jSONObjectUK);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (c cVar : this.e) {
            if (!cVar.f1213a || cVar.c || a(cVar)) {
                try {
                    cVar.f1213a = cVar.q(jSONObject);
                } catch (SecurityException e) {
                    if (!cVar.f1214b) {
                        i++;
                        com.bytedance.embedapplog.util.h.b("loadHeader, " + this.h, e);
                        if (!cVar.f1213a && this.h > 10) {
                            cVar.f1213a = true;
                        }
                    }
                } catch (JSONException e2) {
                    com.bytedance.embedapplog.util.h.a(e2);
                }
                if (!cVar.f1213a && !cVar.f1214b) {
                    i2++;
                }
            }
            z &= cVar.f1213a || cVar.f1214b;
        }
        if (z) {
            for (String str : f) {
                z &= !TextUtils.isEmpty(jSONObject.optString(str));
            }
            String strOptString = jSONObject.optString("user_unique_id", null);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    jSONObject.put("user_unique_id", strOptString);
                } catch (JSONException unused) {
                }
            }
        }
        this.d = jSONObject;
        this.f1216a = z;
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("loadHeader, " + this.f1216a + ", " + this.h + ", " + this.d.toString(), null);
        } else {
            com.bytedance.embedapplog.util.h.d("loadHeader, " + this.f1216a + ", " + this.h, null);
        }
        if (i > 0 && i == i2) {
            this.h++;
            if (o() != 0) {
                this.h += 10;
            }
        }
        if (this.f1216a) {
            AppLog.getDataObserver().onIdLoaded(g(), j(), k());
        }
        return this.f1216a;
    }

    private boolean a(c cVar) {
        boolean z = !this.aDE.u() && cVar.d;
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("needSyncFromSub " + cVar + " " + z, null);
        }
        return z;
    }

    public void a(JSONObject jSONObject) {
        this.aDE.b(jSONObject);
        b(jSONObject);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            com.bytedance.embedapplog.util.h.b("null abconfig", null);
            return;
        }
        String strOptString = uK().optString("ab_version");
        if (!TextUtils.isEmpty(strOptString)) {
            String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            Set<String> hashSet = new HashSet<>();
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator<String> itKeys = jSONObject.keys();
            HashSet hashSet2 = new HashSet();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next instanceof String) {
                    String str2 = next;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            hashSet2.add(jSONObject.getJSONObject(str2).optString("vid"));
                        } catch (JSONException e) {
                            com.bytedance.embedapplog.util.h.a(e);
                        }
                    }
                }
            }
            hashSet.retainAll(hashSet2);
            b("ab_version", b(hashSet));
        }
    }

    private String b(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public void a(HashMap<String, Object> map) {
        JSONObject jSONObjectOptJSONObject = null;
        if (map != null && !map.isEmpty()) {
            try {
                jSONObjectOptJSONObject = uK().optJSONObject("custom");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObjectOptJSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e) {
                com.bytedance.embedapplog.util.h.a(e);
            }
        }
        if (b("custom", jSONObjectOptJSONObject)) {
            this.aDE.a(jSONObjectOptJSONObject);
        }
    }

    public String f() {
        return uK().optString("user_unique_id", "");
    }

    public String g() {
        return uK().optString("device_id", "");
    }

    public String h() {
        return uK().optString("aid", "");
    }

    public String i() {
        return uK().optString("udid", "");
    }

    public String j() {
        return uK().optString("install_id", "");
    }

    public String k() {
        return uK().optString("ssid", "");
    }

    public String l() {
        return uK().optString("user_unique_id", "");
    }

    public String m() {
        return uK().optString("clientudid", "");
    }

    public String n() {
        return uK().optString("openudid", "");
    }

    public void a(String str) {
        if (b("ab_sdk_version", str)) {
            this.aDE.a(str);
        }
    }

    public void b(String str) {
        if (b("user_agent", str)) {
            this.aDE.d(str);
        }
    }

    public void c(String str) {
        if (b("user_unique_id", str)) {
            this.aDE.b(str);
        }
    }

    private boolean b(String str, Object obj) {
        boolean z;
        Object objOpt = uK().opt(str);
        if ((obj == null || obj.equals(objOpt)) && (obj != null || objOpt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.d;
                    JSONObject jSONObject2 = new JSONObject();
                    com.bytedance.embedapplog.util.i.c(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.d = jSONObject2;
                } catch (JSONException e) {
                    com.bytedance.embedapplog.util.h.a(e);
                }
            }
            z = true;
        }
        com.bytedance.embedapplog.util.h.a("updateHeader, " + str + ", " + objOpt + ", " + obj, null);
        return z;
    }

    static void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    static boolean d(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || "unknown".equalsIgnoreCase(str) || "Null".equalsIgnoreCase(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != '0') {
                return !z;
            }
        }
        z = true;
        return !z;
    }

    public int o() {
        String strOptString = uK().optString("device_id", "");
        uK().optString("install_id", "");
        if (e(strOptString)) {
            return this.aEi.getInt("version_code", 0) == uK().optInt("version_code", -1) ? 1 : 2;
        }
        return 0;
    }

    public long p() {
        return uK().optLong("register_time", 0L);
    }

    public boolean a(JSONObject jSONObject, String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("saveRegisterInfo, " + str + ", " + str2 + ", " + str3 + ", " + jSONObject, null);
        }
        boolean zE = e(str);
        boolean zE2 = e(str2);
        try {
            boolean zE3 = e(str3);
            int i = this.aEi.getInt("version_code", 0);
            int iOptInt = uK().optInt("version_code", 0);
            SharedPreferences.Editor editorEdit = this.aEi.edit();
            if (i != iOptInt) {
                editorEdit.putInt("version_code", iOptInt);
            }
            if (zE) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                editorEdit.putLong("register_time", jCurrentTimeMillis);
                b("register_time", Long.valueOf(jCurrentTimeMillis));
            } else if (!zE) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", jSONObject);
                AppLog.onEventV3("tt_fetch_did_error", jSONObject2);
            }
            String strOptString = uK().optString("device_id", "");
            if (zE && b("device_id", str)) {
                editorEdit.putString("device_id", str);
                z = true;
            } else {
                z = false;
            }
            String strOptString2 = uK().optString("install_id", "");
            if (zE2 && b("install_id", str2)) {
                editorEdit.putString("install_id", str2);
                z = true;
            }
            String strOptString3 = uK().optString("ssid", "");
            if (zE3 && b("ssid", str3)) {
                editorEdit.putString("ssid", str3);
                z2 = true;
            } else {
                z2 = z;
            }
            AppLog.getDataObserver().onRemoteIdGet(z2, strOptString, str, strOptString2, str2, strOptString3, str3);
            editorEdit.apply();
        } catch (JSONException e) {
            com.bytedance.embedapplog.util.h.a(e);
        }
        return zE && zE2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void f(String str) {
        String strOptString = uK().optString("ab_version");
        if (!TextUtils.isEmpty(strOptString)) {
            for (String str2 : strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    if (com.bytedance.embedapplog.util.h.f1236b) {
                        com.bytedance.embedapplog.util.h.a("addExposedVid ready added " + strOptString, null);
                    }
                    return;
                }
            }
            str = strOptString + Constants.ACCEPT_TIME_SEPARATOR_SP + str;
        }
        b("ab_version", str);
        this.aDE.e(str);
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("addExposedVid " + str, null);
        }
    }

    public String q() {
        return uK().optString("ab_sdk_version", "");
    }
}
