package com.bytedance.embedapplog.a;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.embedapplog.AppLog;
import com.ximalaya.ting.android.firework.model.FireworkData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class d extends c {
    private static final Pattern aDI = Pattern.compile("[^+0-9]");
    private final com.bytedance.embedapplog.b.i aDG;
    private final com.bytedance.embedapplog.b.h aDH;
    private int d;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return com.ximalaya.ting.lite.main.model.album.h.HAS_NEW_FOCUS_AB;
    }

    d(Context context, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.b.h hVar) {
        super(context);
        this.d = 1;
        this.aDG = iVar;
        this.aDH = hVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        long jG = this.aDH.g() + 21600000;
        Long lUA = this.aDH.uA();
        if (lUA == null) {
            return jG;
        }
        if (lUA.longValue() == 0) {
            return 0L;
        }
        Long lUB = this.aDH.uB();
        if (lUB == null) {
            return jG;
        }
        long jLongValue = lUB.longValue() + FireworkData.GLOBAL_INTERVAL;
        return jLongValue < jG ? jLongValue : jG;
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        return i.aDS;
    }

    @Override // com.bytedance.embedapplog.a.c
    public boolean d() throws Throwable {
        String strOptString;
        boolean z;
        int i;
        JSONObject jSONObjectA = this.aDG.a();
        if (this.aDG.o() != 0 && jSONObjectA != null) {
            Long lUA = this.aDH.uA();
            String str = null;
            if (lUA != null) {
                if (lUA.longValue() == 0) {
                    strOptString = null;
                    z = true;
                } else {
                    Long lUB = this.aDH.uB();
                    if (lUB == null || System.currentTimeMillis() < lUB.longValue() + FireworkData.GLOBAL_INTERVAL) {
                        strOptString = null;
                    } else {
                        String strB = com.bytedance.embedapplog.util.d.b(this.f1206a);
                        if (strB == null || strB.equals(this.aDH.j())) {
                            strOptString = strB;
                        } else {
                            strOptString = strB;
                            z = true;
                        }
                    }
                    z = false;
                }
                if (z) {
                    JSONObject jSONObjectB = b(strOptString);
                    String strP = p(jSONObjectB);
                    if (TextUtils.isEmpty(strP)) {
                        strOptString = null;
                        str = strP;
                        z = false;
                    } else {
                        strOptString = jSONObjectB.optString("wifi_bssid", null);
                        str = strP;
                    }
                }
            } else {
                strOptString = null;
                z = false;
            }
            long jG = this.aDH.g() + 21600000;
            if (z || jG <= System.currentTimeMillis()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("magic_tag", "ss_app_log");
                jSONObject.put("header", jSONObjectA);
                jSONObject.put("_gen_time", System.currentTimeMillis());
                jSONObject.put("fingerprint", str);
                JSONObject jSONObjectG = com.bytedance.embedapplog.c.a.g(com.bytedance.embedapplog.c.a.c(com.bytedance.embedapplog.c.b.a(this.f1206a, this.aDG.a(), com.bytedance.embedapplog.c.a.uL().getSettingUri(), true, AppLog.getIAppParam()), com.bytedance.embedapplog.c.a.c), jSONObject);
                AppLog.getDataObserver().onRemoteConfigGet(!com.bytedance.embedapplog.util.i.b(jSONObjectG, this.aDH.f()), jSONObjectG);
                if (jSONObjectG != null) {
                    long size = this.aDH.uz().size();
                    this.aDH.a(jSONObjectG, z, strOptString);
                    if (this.aDH.uz().size() <= size || (i = this.d) <= 0) {
                        return true;
                    }
                    this.d = i - 1;
                    return d();
                }
            }
        }
        return false;
    }

    private static String p(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        return a(jSONObject.toString());
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes[i] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject b(String str) {
        TelephonyManager telephonyManager;
        JSONObject jSONObject = new JSONObject();
        HashSet<Integer> hashSetUz = this.aDH.uz();
        if (hashSetUz.isEmpty()) {
            return null;
        }
        try {
            telephonyManager = (TelephonyManager) this.f1206a.getSystemService("phone");
        } catch (Throwable unused) {
            telephonyManager = null;
        }
        if (telephonyManager == null) {
            return null;
        }
        if (hashSetUz.contains(1) && jSONObject.isNull("m_phone_number") && com.bytedance.embedapplog.util.e.a("m_phone_number")) {
            try {
                String strA = a(telephonyManager);
                if (strA != null && strA.length() > 0) {
                    jSONObject.put("m_phone_number", strA);
                }
            } catch (Throwable th) {
                try {
                    jSONObject.put("no_m_phone", th.getClass().getName());
                } catch (Exception unused2) {
                }
            }
            try {
                String strD = com.bytedance.embedapplog.util.e.d(telephonyManager);
                if (strD != null && strD.length() > 0) {
                    jSONObject.put("raw_phone_number", strD);
                } else {
                    jSONObject.put("no_raw_phone", "empty");
                }
            } catch (Throwable th2) {
                try {
                    jSONObject.put("no_raw_phone", th2.getClass().getName());
                } catch (Exception unused3) {
                }
            }
        }
        if (hashSetUz.contains(2) && jSONObject.isNull("sim_serial") && com.bytedance.embedapplog.util.e.a("sim_serial")) {
            try {
                String strB = com.bytedance.embedapplog.util.e.b(telephonyManager);
                if (strB != null && strB.length() > 0 && strB.length() < 30) {
                    jSONObject.put("sim_serial", strB);
                }
            } catch (Throwable unused4) {
            }
        }
        if (hashSetUz.contains(3) && jSONObject.isNull("subscribe_id") && com.bytedance.embedapplog.util.e.a("subscribe_id")) {
            try {
                String strC = com.bytedance.embedapplog.util.e.c(telephonyManager);
                if (strC != null && strC.length() > 0 && strC.length() < 30) {
                    jSONObject.put("subscribe_id", strC);
                }
            } catch (Throwable unused5) {
            }
        }
        if (hashSetUz.contains(4) && jSONObject.isNull("sim_op") && com.bytedance.embedapplog.util.e.a("sim_op")) {
            try {
                String simOperator = telephonyManager.getSimOperator();
                if (simOperator != null && simOperator.length() > 0 && simOperator.length() < 30) {
                    jSONObject.put("sim_op", simOperator);
                }
            } catch (Throwable unused6) {
            }
        }
        if (hashSetUz.contains(4) && jSONObject.isNull("net_op") && com.bytedance.embedapplog.util.e.a("net_op")) {
            try {
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.length() > 0 && networkOperator.length() < 30) {
                    jSONObject.put("net_op", networkOperator);
                }
            } catch (Throwable unused7) {
            }
        }
        if (hashSetUz.contains(4) && jSONObject.isNull("phone_type") && com.bytedance.embedapplog.util.e.a("phone_type")) {
            try {
                jSONObject.put("phone_type", telephonyManager.getPhoneType());
            } catch (Exception unused8) {
            }
        }
        if (hashSetUz.contains(4) && jSONObject.isNull("net_type") && com.bytedance.embedapplog.util.e.a("net_type")) {
            try {
                jSONObject.put("net_type", telephonyManager.getNetworkType());
            } catch (Exception unused9) {
            }
        }
        if (hashSetUz.contains(6) && com.bytedance.embedapplog.util.e.a("wifi_bssid")) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = com.bytedance.embedapplog.util.d.b(this.f1206a);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("wifi_bssid", str);
                }
            } catch (Exception unused10) {
            }
        }
        return jSONObject;
    }

    private static String a(TelephonyManager telephonyManager) {
        String strD = com.bytedance.embedapplog.util.e.d(telephonyManager);
        if (TextUtils.isEmpty(strD)) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create(Pattern.compile("^(\\+86)?(1\\d{10})$"), "$2"));
        return !TextUtils.isEmpty(b(strD, arrayList)) ? com.bytedance.embedapplog.util.f.a(strD) : "";
    }

    private static String b(String str, List<Pair<Pattern, String>> list) {
        if (list == null || list.size() == 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        String strReplaceAll = aDI.matcher(str).replaceAll("");
        for (Pair<Pattern, String> pair : list) {
            Matcher matcher = ((Pattern) pair.first).matcher(strReplaceAll);
            if (matcher.matches()) {
                return matcher.replaceAll((String) pair.second);
            }
        }
        return null;
    }
}
