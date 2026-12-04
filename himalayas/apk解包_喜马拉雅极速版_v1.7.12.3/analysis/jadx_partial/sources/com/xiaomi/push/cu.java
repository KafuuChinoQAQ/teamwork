package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.module.PushChannelRegion;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static Context f4566a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f223a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static cu f224a;
    private static String c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f226a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ct f227a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected b f228a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f229a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, cr> f230a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final long f231b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f232b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f233c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static Map<String, cq> f4567b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static boolean f225a = false;

    public interface a {
        cu a(Context context, ct ctVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    protected cu(Context context, ct ctVar, b bVar, String str) {
        this(context, ctVar, bVar, str, null, null);
    }

    protected cu(Context context, ct ctVar, b bVar, String str, String str2, String str3) {
        this.f230a = new HashMap();
        this.f229a = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        this.f226a = 0L;
        this.f231b = 15L;
        this.f233c = 0L;
        this.f232b = "isp_prov_city_country_ip";
        this.f228a = bVar;
        this.f227a = ctVar == null ? new cv(this) : ctVar;
        this.f229a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? f() : str3;
    }

    public static synchronized cu a() {
        if (f224a == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return f224a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static String m177a() {
        NetworkInfo activeNetworkInfo;
        Context context = f4566a;
        if (context == null) {
            return "unknown";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "unknown";
            }
            if (activeNetworkInfo.getType() != 1) {
                return activeNetworkInfo.getTypeName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + activeNetworkInfo.getSubtypeName();
            }
            WifiManager wifiManager = (WifiManager) f4566a.getSystemService("wifi");
            if (wifiManager == null || wifiManager.getConnectionInfo() == null) {
                return "unknown";
            }
            return "WIFI-" + wifiManager.getConnectionInfo().getSSID();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & com.umeng.commonsdk.proguard.ap.m) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private ArrayList<cq> a(ArrayList<String> arrayList) {
        boolean z;
        JSONObject jSONObject;
        m186d();
        synchronized (this.f230a) {
            m182a();
            for (String str : this.f230a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        boolean zIsEmpty = f4567b.isEmpty();
        synchronized (f4567b) {
            z = zIsEmpty;
            for (Object obj : f4567b.values().toArray()) {
                cq cqVar = (cq) obj;
                if (!cqVar.b()) {
                    f4567b.remove(cqVar.f220b);
                    z = true;
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<cq> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = as.d(f4566a) ? "wifi" : "wap";
            String strA = a(arrayList, str2, this.f229a, z);
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject2 = new JSONObject(strA);
                com.xiaomi.channel.commonutils.logger.b.b(strA);
                if ("OK".equalsIgnoreCase(jSONObject2.getString("S"))) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("R");
                    String string = jSONObject3.getString("province");
                    String string2 = jSONObject3.getString("city");
                    String string3 = jSONObject3.getString("isp");
                    String string4 = jSONObject3.getString("ip");
                    String string5 = jSONObject3.getString(com.umeng.commonsdk.proguard.e.N);
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: ip = " + string4 + " net = " + string3 + " hosts = " + jSONObject4.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m17a("no bucket found for " + str3);
                            jSONObject = jSONObject4;
                        } else {
                            cq cqVar2 = new cq(str3);
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    cqVar2.a(new cz(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject4 = jSONObject4;
                            }
                            jSONObject = jSONObject4;
                            arrayList2.set(i2, cqVar2);
                            cqVar2.g = string5;
                            cqVar2.c = string;
                            cqVar2.e = string3;
                            cqVar2.f = string4;
                            cqVar2.d = string2;
                            if (jSONObject3.has("stat-percent")) {
                                cqVar2.a(jSONObject3.getDouble("stat-percent"));
                            }
                            if (jSONObject3.has("stat-domain")) {
                                cqVar2.b(jSONObject3.getString("stat-domain"));
                            }
                            if (jSONObject3.has("ttl")) {
                                cqVar2.a(((long) jSONObject3.getInt("ttl")) * 1000);
                            }
                            m181a(cqVar2.a());
                        }
                        i2++;
                        jSONObject4 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j = jSONObject3.has("reserved-ttl") ? ((long) jSONObject3.getInt("reserved-ttl")) * 1000 : 604800000L;
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m17a("no bucket found for " + next);
                            } else {
                                cq cqVar3 = new cq(next);
                                cqVar3.a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        cqVar3.a(new cz(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                synchronized (f4567b) {
                                    if (this.f227a.a(next)) {
                                        f4567b.put(next, cqVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m17a("failed to get bucket " + e.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cq cqVar4 = arrayList2.get(i5);
            if (cqVar4 != null) {
                a(arrayList.get(i5), cqVar4);
            }
        }
        m185c();
        return arrayList2;
    }

    public static synchronized void a(Context context, ct ctVar, b bVar, String str, String str2, String str3) {
        f4566a = context.getApplicationContext();
        if (f4566a == null) {
            f4566a = context;
        }
        if (f224a == null) {
            if (f223a == null) {
                f224a = new cu(context, ctVar, bVar, str, str2, str3);
            } else {
                f224a = f223a.a(context, ctVar, bVar, str);
            }
        }
    }

    public static synchronized void a(a aVar) {
        f223a = aVar;
        f224a = null;
    }

    public static void a(String str, String str2) {
        cq cqVar = f4567b.get(str);
        synchronized (f4567b) {
            try {
                if (cqVar == null) {
                    cq cqVar2 = new cq(str);
                    cqVar2.a(604800000L);
                    cqVar2.m170a(str2);
                    f4567b.put(str, cqVar2);
                } else {
                    cqVar.m170a(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String f() {
        try {
            PackageInfo packageInfo = f4566a.getPackageManager().getPackageInfo(f4566a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        } catch (Exception unused) {
            return com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public cq m178a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public cq a(String str, boolean z) {
        cq cqVarD;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f227a.a(str)) {
            return null;
        }
        cq cqVarC = c(str);
        if (cqVarC == null || !cqVarC.b()) {
            return (z && as.b(f4566a) && (cqVarD = d(str)) != null) ? cqVarD : new cw(this, str, cqVarC);
        }
        return cqVarC;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<ar> arrayList3 = new ArrayList();
        arrayList3.add(new ap("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new ap("conpt", a(as.m102a(f4566a))));
        }
        if (z) {
            arrayList3.add(new ap("reserved", "1"));
        }
        arrayList3.add(new ap("uuid", str2));
        arrayList3.add(new ap("list", ay.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new ap("countrycode", com.xiaomi.push.service.a.a(f4566a).b()));
        cq cqVarC = c(b());
        String str3 = String.format(Locale.US, "http://%1$s/gslb/?ver=4.0", b());
        if (cqVarC == null) {
            arrayList2.add(str3);
            synchronized (f4567b) {
                cq cqVar = f4567b.get("resolver.msg.xiaomi.net");
                if (cqVar != null) {
                    Iterator<String> it = cqVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "http://%1$s/gslb/?ver=4.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = cqVarC.a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (ar arVar : arrayList3) {
                builderBuildUpon.appendQueryParameter(arVar.a(), arVar.b());
            }
            try {
                return this.f228a == null ? as.a(f4566a, new URL(builderBuildUpon.toString())) : this.f228a.a(builderBuildUpon.toString());
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m17a("network exception: " + e.getMessage());
        throw e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected JSONObject m179a() {
        JSONObject jSONObject;
        synchronized (this.f230a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            Iterator<cr> it = this.f230a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m174a());
            }
            jSONObject.put("data", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<cq> it2 = f4567b.values().iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m169a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m180a() {
        synchronized (this.f230a) {
            this.f230a.clear();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m181a(String str) {
        this.f232b = str;
    }

    public void a(String str, cq cqVar) {
        if (TextUtils.isEmpty(str) || cqVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + cqVar);
        }
        if (this.f227a.a(str)) {
            synchronized (this.f230a) {
                m182a();
                if (this.f230a.containsKey(str)) {
                    this.f230a.get(str).a(cqVar);
                } else {
                    cr crVar = new cr(str);
                    crVar.a(cqVar);
                    this.f230a.put(str, crVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m182a() {
        synchronized (this.f230a) {
            if (f225a) {
                return true;
            }
            f225a = true;
            this.f230a.clear();
            try {
                String strD = d();
                if (!TextUtils.isEmpty(strD)) {
                    m184b(strD);
                    com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                    return true;
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m17a("load bucket failure: " + th.getMessage());
            }
            return false;
        }
    }

    public cq b(String str) {
        return a(str, true);
    }

    protected String b() {
        String strA = com.xiaomi.push.service.a.a(f4566a).a();
        return (TextUtils.isEmpty(strA) || PushChannelRegion.China.name().equals(strA)) ? "resolver.msg.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m183b() {
        ArrayList<String> arrayList;
        synchronized (this.f230a) {
            m182a();
            arrayList = new ArrayList<>(this.f230a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                cr crVar = this.f230a.get(arrayList.get(size));
                if (crVar != null && crVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<cq> arrayListA = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListA.get(i) != null) {
                a(arrayList.get(i), arrayListA.get(i));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m184b(String str) {
        synchronized (this.f230a) {
            this.f230a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") != 2) {
                throw new JSONException("Bad version");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                cr crVarA = new cr().a(jSONArrayOptJSONArray.getJSONObject(i));
                this.f230a.put(crVarA.m172a(), crVarA);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                cq cqVarA = new cq("").a(jSONArrayOptJSONArray2.getJSONObject(i2));
                f4567b.put(cqVarA.f220b, cqVarA);
            }
        }
    }

    protected cq c(String str) {
        cr crVar;
        cq cqVarA;
        synchronized (this.f230a) {
            m182a();
            crVar = this.f230a.get(str);
        }
        if (crVar == null || (cqVarA = crVar.a()) == null) {
            return null;
        }
        return cqVarA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String c() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f230a) {
            for (Map.Entry<String, cr> entry : this.f230a.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":\n");
                sb.append(entry.getValue().toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m185c() {
        synchronized (this.f230a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(f4566a.openFileOutput(e(), 0)));
                String string = m179a().toString();
                if (!TextUtils.isEmpty(string)) {
                    bufferedWriter.write(string);
                }
                bufferedWriter.close();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.m17a("persist bucket failure: " + e.getMessage());
            }
        }
    }

    protected cq d(String str) {
        if (System.currentTimeMillis() - this.f233c <= this.f226a * 60 * 1000) {
            return null;
        }
        this.f233c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        cq cqVar = a(arrayList).get(0);
        if (cqVar != null) {
            this.f226a = 0L;
            return cqVar;
        }
        long j = this.f226a;
        if (j >= 15) {
            return null;
        }
        this.f226a = j + 1;
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected String d() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            File file = new File(f4566a.getFilesDir(), e());
            if (!file.isFile()) {
                y.a((Closeable) null);
                return null;
            }
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            y.a(bufferedReader);
                            return string;
                        }
                        sb.append(line);
                        th = th;
                        y.a(bufferedReader);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    com.xiaomi.channel.commonutils.logger.b.m17a("load host exception " + th.getMessage());
                    y.a(bufferedReader);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m186d() {
        String next;
        synchronized (this.f230a) {
            Iterator<cr> it = this.f230a.values().iterator();
            while (it.hasNext()) {
                it.next().a(true);
            }
            while (true) {
                boolean z = false;
                while (true) {
                    if (!z) {
                        Iterator<String> it2 = this.f230a.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (this.f230a.get(next).m173a().isEmpty()) {
                                    break;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                }
                this.f230a.remove(next);
            }
        }
    }

    protected String e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) f4566a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }
}
