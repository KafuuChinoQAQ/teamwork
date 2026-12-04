package com.bytedance.sdk.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.a.d.p;
import com.vivo.push.util.VivoPushException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class f implements c {
    private static f aFf;
    private e aFg;
    private Context e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1259b = 0;
    private boolean d = false;
    private int g = 0;
    private long h = 0;
    private int i = 0;
    private HashMap<String, Integer> aFh = new HashMap<>();
    private HashMap<String, Integer> aFi = new HashMap<>();
    private int l = 0;
    private HashMap<String, Integer> aFj = new HashMap<>();
    private HashMap<String, Integer> aFk = new HashMap<>();
    private boolean o = true;
    private Map<String, Integer> aFl = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Handler f1258a = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.a.c.f.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 10000) {
                return;
            }
            f.this.a(message.arg1 != 0);
        }
    };

    private boolean a(int i) {
        return i >= 200 && i < 400;
    }

    public static synchronized f uW() {
        if (aFf == null) {
            aFf = new f();
        }
        return aFf;
    }

    private f() {
    }

    public void b() {
        this.aFl.clear();
    }

    public synchronized void a(Context context, boolean z) {
        if (!this.d) {
            this.e = context;
            this.o = z;
            this.aFg = new e(context, z);
            if (z) {
                f();
            }
            com.bytedance.sdk.a.e.d.b("TNCManager", "initTnc, isMainProc: " + z + " probeCmd: " + this.g + " probeVersion: " + this.h);
            this.d = true;
        }
    }

    private void f() {
        SharedPreferences sharedPreferences = this.e.getSharedPreferences("ttnet_tnc_config", 0);
        this.g = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.h = sharedPreferences.getLong("tnc_probe_version", 0L);
    }

    public d uV() {
        e eVar = this.aFg;
        if (eVar != null) {
            return eVar.uV();
        }
        return null;
    }

    public Map<String, String> uX() {
        d dVarUV = uV();
        if (dVarUV != null) {
            return dVarUV.d;
        }
        return null;
    }

    public e uY() {
        return this.aFg;
    }

    public String a(String str) {
        String protocol;
        if (TextUtils.isEmpty(str) || str.contains("/network/get_network") || str.contains("/get_domains/v4") || str.contains("/ies/speed")) {
            return str;
        }
        String host = null;
        try {
            URL url = new URL(str);
            protocol = url.getProtocol();
            try {
                host = url.getHost();
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            protocol = null;
        }
        if (TextUtils.isEmpty(protocol) || (!("http".equals(protocol) || "https".equals(protocol)) || TextUtils.isEmpty(host))) {
            return str;
        }
        if (d(host)) {
            com.bytedance.sdk.a.e.d.b("TNCManager", "handleHostMapping, TNC host faild num over limit: " + host);
            return str;
        }
        Map<String, String> mapUX = uX();
        if (mapUX == null || !mapUX.containsKey(host)) {
            com.bytedance.sdk.a.e.d.b("TNCManager", "handleHostMapping, nomatch: " + host);
            return str;
        }
        String str2 = mapUX.get(host);
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        com.bytedance.sdk.a.e.d.b("TNCManager", "handleHostMapping, match, origin: " + str);
        String str3 = protocol + "://" + host;
        String str4 = protocol + "://" + str2;
        if (str.startsWith(str3)) {
            str = str.replaceFirst(str3, str4);
        }
        com.bytedance.sdk.a.e.d.b("TNCManager", "handleHostMapping, target: " + str);
        return str;
    }

    @Override // com.bytedance.sdk.a.c.c
    public synchronized void a(com.bytedance.sdk.a.d.c cVar, p pVar) {
        if (cVar == null || pVar == null) {
            return;
        }
        if (this.o) {
            if (com.bytedance.sdk.a.e.f.a(this.e)) {
                URL url = null;
                try {
                    url = new URL(cVar.getUrl());
                } catch (Exception unused) {
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String ipAddrStr = cVar.getIpAddrStr();
                int i = (int) pVar.h;
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(ipAddrStr)) {
                        return;
                    }
                    com.bytedance.sdk.a.e.d.b("TNCManager", "onResponse, url: " + protocol + "://" + host + "#" + ipAddrStr + "#" + i);
                    d dVarUV = uV();
                    if (dVarUV != null && dVarUV.f1256b) {
                        a(pVar, host);
                    }
                    if (dVarUV == null) {
                        return;
                    }
                    com.bytedance.sdk.a.e.d.b("TNCManager", "onResponse, url matched: " + protocol + "://" + host + "#" + ipAddrStr + "#" + i + " " + this.i + "#" + this.aFh.size() + "#" + this.aFi.size() + " " + this.l + "#" + this.aFj.size() + "#" + this.aFk.size());
                    if (i > 0) {
                        if (a(i)) {
                            if (this.i > 0 || this.l > 0) {
                                g();
                            }
                            c(host);
                        } else if (!b(i)) {
                            this.l++;
                            this.aFj.put(path, 0);
                            this.aFk.put(ipAddrStr, 0);
                            if (this.l >= dVarUV.h && this.aFj.size() >= dVarUV.i && this.aFk.size() >= dVarUV.j) {
                                com.bytedance.sdk.a.e.d.b("TNCManager", "onResponse, url doUpdate: " + protocol + "://" + host + "#" + ipAddrStr + "#" + i);
                                a(false, 0L);
                                g();
                            }
                            b(host);
                        }
                    }
                }
            }
        }
    }

    private void b(String str) {
        Map<String, String> mapUX;
        if (TextUtils.isEmpty(str) || (mapUX = uX()) == null || !mapUX.containsValue(str)) {
            return;
        }
        if (this.aFl.get(str) == null) {
            this.aFl.put(str, 1);
        } else {
            this.aFl.put(str, Integer.valueOf(this.aFl.get(str).intValue() + 1));
        }
    }

    private void c(String str) {
        if (!TextUtils.isEmpty(str) && this.aFl.containsKey(str)) {
            this.aFl.put(str, 0);
        }
    }

    private boolean d(String str) {
        Map<String, String> mapUX = uX();
        if (mapUX == null) {
            return false;
        }
        String str2 = mapUX.get(str);
        if (TextUtils.isEmpty(str2) || this.aFl.get(str2) == null || this.aFl.get(str2).intValue() < 3) {
            return false;
        }
        com.bytedance.sdk.a.e.d.b("TNCManager", "handleHostMapping, TNC host faild num over limit: " + str);
        return true;
    }

    @Override // com.bytedance.sdk.a.c.c
    public synchronized void a(com.bytedance.sdk.a.d.c cVar, Exception exc) {
        if (cVar == null || exc == null) {
            return;
        }
        if (this.o) {
            if (com.bytedance.sdk.a.e.f.a(this.e)) {
                URL url = null;
                try {
                    url = new URL(cVar.getUrl());
                } catch (Exception unused) {
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String ipAddrStr = cVar.getIpAddrStr();
                String strF = f(exc);
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    d dVarUV = uV();
                    if (dVarUV == null) {
                        return;
                    }
                    com.bytedance.sdk.a.e.d.b("TNCManager", "onError, url matched: " + protocol + "://" + host + "#" + ipAddrStr + "#" + strF + " " + this.i + "#" + this.aFh.size() + "#" + this.aFi.size() + " " + this.l + "#" + this.aFj.size() + "#" + this.aFk.size());
                    this.i = this.i + 1;
                    this.aFh.put(path, 0);
                    this.aFi.put(ipAddrStr, 0);
                    if (this.i >= dVarUV.e && this.aFh.size() >= dVarUV.f && this.aFi.size() >= dVarUV.g) {
                        com.bytedance.sdk.a.e.d.b("TNCManager", "onError, url doUpate: " + protocol + "://" + host + "#" + ipAddrStr);
                        a(false, 0L);
                        g();
                    }
                    b(host);
                }
            }
        }
    }

    private void a(p pVar, String str) {
        int i;
        long j;
        d dVarUV;
        if (pVar != null && this.o) {
            String strA = pVar.a("tt-idc-switch", (String) null);
            if (TextUtils.isEmpty(strA)) {
                com.bytedance.sdk.a.e.d.b("TNCManager", "handleTncProbe, no probeProto, " + str);
                return;
            }
            String[] strArrSplit = strA.split("@");
            if (strArrSplit == null || strArrSplit.length != 2) {
                com.bytedance.sdk.a.e.d.b("TNCManager", "handleTncProbe, probeProto err, " + str);
                return;
            }
            try {
                i = Integer.parseInt(strArrSplit[0]);
                try {
                    j = Long.parseLong(strArrSplit[1]);
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                    com.bytedance.sdk.a.e.d.b("TNCManager", "handleTncProbe, probeProto except, " + str);
                    j = 0L;
                }
            } catch (Throwable th2) {
                th = th2;
                i = 0;
            }
            com.bytedance.sdk.a.e.d.b("TNCManager", "handleTncProbe, local: " + this.g + "@" + this.h + " svr: " + i + "@" + j + " " + str);
            if (j <= this.h) {
                return;
            }
            this.g = i;
            this.h = j;
            this.e.getSharedPreferences("ttnet_tnc_config", 0).edit().putInt("tnc_probe_cmd", i).putLong("tnc_probe_version", j).apply();
            if (this.g != 10000 || (dVarUV = uV()) == null) {
                return;
            }
            long jNextInt = dVarUV.l > 0 ? ((long) new Random(System.currentTimeMillis()).nextInt(dVarUV.l)) * 1000 : 0L;
            com.bytedance.sdk.a.e.d.b("TNCManager", "handleTncProbe, updateConfig delay: " + jNextInt + " " + str);
            a(true, jNextInt);
        }
    }

    private void a(boolean z, long j) {
        if (this.f1258a.hasMessages(VivoPushException.REASON_CODE_ACCESS)) {
            return;
        }
        Message messageObtainMessage = this.f1258a.obtainMessage();
        messageObtainMessage.what = VivoPushException.REASON_CODE_ACCESS;
        messageObtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.f1258a.sendMessageDelayed(messageObtainMessage, j);
        } else {
            this.f1258a.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        d dVarUV = uV();
        if (dVarUV == null) {
            return;
        }
        com.bytedance.sdk.a.e.d.b("TNCManager", "doUpdateRemote, " + z);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.f1259b + (((long) dVarUV.k) * 1000) > jElapsedRealtime) {
            com.bytedance.sdk.a.e.d.b("TNCManager", "doUpdateRemote, time limit");
        } else {
            this.f1259b = jElapsedRealtime;
            com.bytedance.sdk.a.a.a.at(this.e).b(com.bytedance.sdk.a.e.f.a(this.e));
        }
    }

    private void g() {
        com.bytedance.sdk.a.e.d.b("TNCManager", "resetTNCControlState");
        this.i = 0;
        this.aFh.clear();
        this.aFi.clear();
        this.l = 0;
        this.aFj.clear();
        this.aFk.clear();
    }

    private String f(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().toLowerCase();
    }

    private boolean b(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        d dVarUV = uV();
        if (dVarUV == null || TextUtils.isEmpty(dVarUV.m)) {
            return false;
        }
        String str = dVarUV.m;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(i);
        return str.contains(sb.toString());
    }
}
