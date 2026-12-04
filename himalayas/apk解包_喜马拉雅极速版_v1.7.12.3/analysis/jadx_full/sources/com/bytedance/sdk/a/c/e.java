package com.bytedance.sdk.a.c;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1257a;
    private d aFe = new d();
    private boolean c;

    public e(Context context, boolean z) {
        this.c = true;
        this.f1257a = context;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(JSONObject jSONObject) {
        if (!this.c) {
            com.bytedance.sdk.a.e.d.b("TNCConfigHandler", "handleConfigChanged: no mainProc");
            return;
        }
        f.uW().b();
        try {
            try {
                boolean z = jSONObject.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
                JSONObject jSONObject2 = null;
                if (com.bytedance.sdk.a.a.b() && z && jSONArrayOptJSONArray != null) {
                    ArrayList<JSONObject> arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject3 = ((JSONObject) jSONArrayOptJSONArray.get(i)).getJSONObject("param");
                        if (jSONObject3.optString("service_name", "").equals("idc_selection")) {
                            arrayList.add(jSONObject3.getJSONObject("strategy_info"));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        jSONObject2 = new JSONObject();
                        for (JSONObject jSONObject4 : arrayList) {
                            Iterator<String> itKeys = jSONObject4.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObject2.put(next, jSONObject4.getString(next));
                            }
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tnc_config");
                if (jSONObjectOptJSONObject == null && jSONObject2 == null) {
                    com.bytedance.sdk.a.e.d.a("TNCConfigHandler", " tnc host_replace_map config is null");
                } else if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
                } else if (jSONObject2 != null) {
                    jSONObjectOptJSONObject.put("host_replace_map", jSONObject2);
                }
                d dVarS = s(jSONObjectOptJSONObject);
                StringBuilder sb = new StringBuilder();
                sb.append("handleConfigChanged, newConfig: ");
                sb.append(dVarS == null ? "null" : dVarS.toString());
                com.bytedance.sdk.a.e.d.b("TNCConfigHandler", sb.toString());
                if (dVarS == null) {
                    synchronized (d) {
                        this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).edit().putString("tnc_config_str", "").apply();
                        com.bytedance.sdk.a.e.e.a(this.f1257a, 1, "");
                    }
                    return;
                } else {
                    this.aFe = dVarS;
                    String string = jSONObjectOptJSONObject.toString();
                    synchronized (d) {
                        this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).edit().putString("tnc_config_str", string).apply();
                        com.bytedance.sdk.a.e.e.a(this.f1257a, 1, string);
                    }
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                this.aFe = new d();
                synchronized (d) {
                    this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.a.e.e.a(this.f1257a, 1, "");
                    return;
                }
            }
        } catch (Throwable th2) {
            synchronized (d) {
                this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).edit().putString("tnc_config_str", "").apply();
                com.bytedance.sdk.a.e.e.a(this.f1257a, 1, "");
                throw th2;
            }
        }
        synchronized (d) {
            this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).edit().putString("tnc_config_str", "").apply();
            com.bytedance.sdk.a.e.e.a(this.f1257a, 1, "");
            throw th2;
        }
    }

    public void a() {
        if (this.c) {
            String string = this.f1257a.getSharedPreferences("ttnet_tnc_config", 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                com.bytedance.sdk.a.e.d.b("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                d dVarS = s(new JSONObject(string));
                if (dVarS != null) {
                    this.aFe = dVarS;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("loadLocalConfig: ");
                sb.append(dVarS == null ? "null" : dVarS.toString());
                com.bytedance.sdk.a.e.d.b("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.a.e.d.b("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }

    public void b() {
        try {
            String strA = com.bytedance.sdk.a.e.e.a(this.f1257a, 1);
            if (TextUtils.isEmpty(strA)) {
                com.bytedance.sdk.a.e.d.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            d dVarS = s(new JSONObject(strA));
            StringBuilder sb = new StringBuilder();
            sb.append("loadLocalConfigForOtherProcess, config: ");
            sb.append(dVarS == null ? "null" : dVarS.toString());
            com.bytedance.sdk.a.e.d.b("TNCConfigHandler", sb.toString());
            if (dVarS != null) {
                this.aFe = dVarS;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.a.e.d.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    public d uV() {
        return this.aFe;
    }

    private d s(JSONObject jSONObject) {
        try {
            d dVar = new d();
            if (jSONObject.has("local_enable")) {
                dVar.f1255a = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                dVar.f1256b = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap map = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, 0);
                        }
                    }
                }
                dVar.c = map;
            } else {
                dVar.c = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap map2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            map2.put(next, string2);
                        }
                    }
                }
                dVar.d = map2;
            } else {
                dVar.d = null;
            }
            dVar.e = jSONObject.optInt("req_to_cnt", dVar.e);
            dVar.f = jSONObject.optInt("req_to_api_cnt", dVar.f);
            dVar.g = jSONObject.optInt("req_to_ip_cnt", dVar.g);
            dVar.h = jSONObject.optInt("req_err_cnt", dVar.h);
            dVar.i = jSONObject.optInt("req_err_api_cnt", dVar.i);
            dVar.j = jSONObject.optInt("req_err_ip_cnt", dVar.j);
            dVar.k = jSONObject.optInt("update_interval", dVar.k);
            dVar.l = jSONObject.optInt("update_random_range", dVar.l);
            dVar.m = jSONObject.optString("http_code_black", dVar.m);
            return dVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
