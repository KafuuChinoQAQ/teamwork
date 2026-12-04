package com.sina.util.dnscache;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import okhttp3.ac;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static ArrayList<String> aVx = new ArrayList<>();
    public static String aVy = "";
    public static String aVz = "";
    private e aUT;
    public boolean aVA = true;
    private f aVf;

    b(f fVar, e eVar) {
        this.aVf = fVar;
        this.aUT = eVar;
    }

    public void aP(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = a.Ag().getSharedPreferences()) == null) {
            return;
        }
        Process.setThreadPriority(10);
        String string = sharedPreferences.getString("dnscache_checked_ip", "");
        if (!TextUtils.isEmpty(string)) {
            com.sina.util.dnscache.net.a.Av().cA(string);
        }
        try {
            String string2 = sharedPreferences.getString("ConfigText", "");
            if (TextUtils.isEmpty(string2)) {
                if (f(context, "default", "")) {
                    a.Ag().Ak();
                    return;
                }
                return;
            }
            com.sina.util.dnscache.c.a aVar = (com.sina.util.dnscache.c.a) new Gson().fromJson(string2, com.sina.util.dnscache.c.a.class);
            if (aVar != null && !TextUtils.isEmpty(aVar.VERSION)) {
                if (f(context, aVar.VERSION, string2)) {
                    a.Ag().Ak();
                    return;
                }
                return;
            }
            if (f(context, "default", "")) {
                a.Ag().Ak();
            }
        } catch (Exception unused) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("ConfigText", "");
            if (editorEdit.commit() && this.aVA) {
                this.aVA = false;
                aP(context);
            }
        }
    }

    private synchronized void a(com.sina.util.dnscache.c.a aVar) {
        if (aVar != null) {
            if (cj(aVar.aWo)) {
                com.sina.util.dnscache.b.a.aVW = Integer.valueOf(aVar.aWo).intValue();
            }
            if (cj(aVar.aWD)) {
                a.Ag().Aj().D(Integer.valueOf(aVar.aWD).intValue());
            }
            if (cj(aVar.aWm)) {
                com.sina.util.dnscache.e.c.aXI = Integer.valueOf(aVar.aWm).intValue();
            }
            if (cj(aVar.aWp)) {
                com.sina.util.dnscache.a.a.Ar().F(Integer.valueOf(aVar.aWp).intValue());
            }
            if (cj(aVar.aWw)) {
                com.sina.util.dnscache.d.c.aXA = Float.valueOf(aVar.aWw).floatValue();
            }
            if (cj(aVar.aWx)) {
                com.sina.util.dnscache.d.c.aXB = Float.valueOf(aVar.aWx).floatValue();
            }
            if (cj(aVar.aWy)) {
                com.sina.util.dnscache.d.c.aXC = Float.valueOf(aVar.aWy).floatValue();
            }
            if (cj(aVar.aWz)) {
                com.sina.util.dnscache.d.c.aXD = Float.valueOf(aVar.aWz).floatValue();
            }
            if (cj(aVar.aWA)) {
                com.sina.util.dnscache.d.c.aXE = Float.valueOf(aVar.aWA).floatValue();
            }
            if (cj(aVar.aWF)) {
                com.sina.util.dnscache.b.a.aVY = Integer.valueOf(aVar.aWF).intValue();
            }
            if (cj(aVar.aWi)) {
                com.sina.util.dnscache.b.a.aVZ = Integer.valueOf(aVar.aWi).intValue();
            }
            a.Ag().bo(aVar.aWl.equals("1"));
            com.sina.util.dnscache.b.a.aVV = "1".equals(aVar.aWE);
            com.sina.util.dnscache.b.a.aWa = "1".equals(aVar.aWG);
            com.sina.util.dnscache.b.a.aVP = aVar.aWq.equals("1");
            com.sina.util.dnscache.b.a.aVQ = aVar.aWs.equals("1");
            com.sina.util.dnscache.b.a.aVR = aVar.aWj.equals("1");
            com.sina.util.dnscache.b.a.aVT = aVar.aVT;
            com.sina.util.dnscache.b.a.aVU = aVar.aVU;
            com.sina.util.dnscache.d.d.aXG = aVar.aWv.equals("1");
            aVx.clear();
            com.sina.util.dnscache.b.a.aVS.clear();
            a.Ag().Ai().m(aVar.aWC);
            aVx.addAll(aVar.aWB);
            com.sina.util.dnscache.b.a.aVS.addAll(aVar.aWr);
        }
    }

    private boolean f(Context context, String str, String str2) {
        String str3 = System.currentTimeMillis() + "";
        for (String str4 : a.Ag().s(str, str3)) {
            a.Ag().ci(g.cl(str4));
            try {
                ac acVarC = com.sina.util.dnscache.net.c.Aw().c(str4, null);
                if (acVarC != null && acVarC.isSuccessful()) {
                    String strString = acVarC.aDE().string();
                    if (TextUtils.isEmpty(strString)) {
                        continue;
                    } else {
                        JSONObject jSONObject = new JSONObject(strString);
                        String strOptString = jSONObject.optString("rtn_code");
                        String strOptString2 = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.a.cIf);
                        String strOptString3 = jSONObject.optString("rtn_data");
                        if (!str3.equals(strOptString2)) {
                            continue;
                        } else {
                            if ("304".equals(strOptString)) {
                                g(context, str2, str4);
                                return true;
                            }
                            if ("200".equals(strOptString)) {
                                String strCq = g.cq(strOptString3);
                                if (!TextUtils.isEmpty(strCq)) {
                                    g(context, strCq, str4);
                                    return true;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                com.ximalaya.ting.android.xmutil.d.i("DNSCacheConfig", "init error " + e);
            }
        }
        return false;
    }

    public void g(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        a((com.sina.util.dnscache.c.a) new Gson().fromJson(str, com.sina.util.dnscache.c.a.class));
        if (a.isMainProcess) {
            sharedPreferences = context.getSharedPreferences("HttpDNSConstantsJson_main", 0);
        } else {
            sharedPreferences = context.getSharedPreferences("HttpDNSConstantsJson_player", 0);
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("ConfigText", str);
        editorEdit.apply();
    }

    private static boolean cj(String str) {
        return !TextUtils.isEmpty(str) && str.matches("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
    }
}
