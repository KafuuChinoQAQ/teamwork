package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cq {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f217a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f218a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f220b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<cz> f219a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f4562a = 0.1d;
    private String j = "s.mi1.cc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4563b = 86400000;

    public cq(String str) {
        this.f218a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f217a = System.currentTimeMillis();
        this.f219a.add(new cz(str, -1));
        this.f218a = cu.m177a();
        this.f220b = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void c(String str) {
        Iterator<cz> it = this.f219a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f236a, str)) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized cq a(JSONObject jSONObject) {
        this.f218a = jSONObject.optString("net");
        this.f4563b = jSONObject.getLong("ttl");
        this.f4562a = jSONObject.getDouble("pct");
        this.f217a = jSONObject.getLong("ts");
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString("ip");
        this.f220b = jSONObject.optString("host");
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new cz().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        }
        this.i = ay.a(new String[]{this.e, this.c, this.d, this.g, this.f}, "_");
        return this.i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m168a() {
        return a(false);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f220b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = a(true).iterator();
        while (it.hasNext()) {
            cs csVarA = cs.a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), csVarA.m176a(), csVarA.a(), url.getFile()).toString());
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int iIndexOf;
        cz[] czVarArr = new cz[this.f219a.size()];
        this.f219a.toArray(czVarArr);
        Arrays.sort(czVarArr);
        arrayList = new ArrayList<>();
        int length = czVarArr.length;
        for (int i = 0; i < length; i++) {
            cz czVar = czVarArr[i];
            String strSubstring = (z || (iIndexOf = czVar.f236a.indexOf(Constants.COLON_SEPARATOR)) == -1) ? czVar.f236a : czVar.f236a.substring(0, iIndexOf);
            arrayList.add(strSubstring);
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m169a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f218a);
        jSONObject.put("ttl", this.f4563b);
        jSONObject.put("pct", this.f4562a);
        jSONObject.put("ts", this.f217a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.c);
        jSONObject.put("cty", this.g);
        jSONObject.put("isp", this.e);
        jSONObject.put("ip", this.f);
        jSONObject.put("host", this.f220b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<cz> it = this.f219a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public void a(double d) {
        this.f4562a = d;
    }

    public void a(long j) {
        if (j > 0) {
            this.f4563b = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    synchronized void a(cz czVar) {
        c(czVar.f236a);
        this.f219a.add(czVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m170a(String str) {
        a(new cz(str));
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new cp(i, j, j2, exc));
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(String str, cp cpVar) {
        for (cz czVar : this.f219a) {
            if (TextUtils.equals(str, czVar.f236a)) {
                czVar.a(cpVar);
                break;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f219a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (i < length) {
                if (TextUtils.equals(this.f219a.get(size).f236a, strArr[i])) {
                    this.f219a.remove(size);
                    break;
                }
                i++;
            }
            size--;
        }
        int i2 = 0;
        for (cz czVar : this.f219a) {
            if (czVar.f4572a > i2) {
                i2 = czVar.f4572a;
            }
        }
        while (i < strArr.length) {
            a(new cz(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m171a() {
        return TextUtils.equals(this.f218a, cu.m177a());
    }

    public boolean a(cq cqVar) {
        return TextUtils.equals(this.f218a, cqVar.f218a);
    }

    public void b(String str) {
        this.j = str;
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f217a < this.f4563b;
    }

    boolean c() {
        long j = this.f4563b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f217a;
        return jCurrentTimeMillis - j2 > j || (jCurrentTimeMillis - j2 > this.f4563b && this.f218a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f218a);
        sb.append("\n");
        sb.append(a());
        for (cz czVar : this.f219a) {
            sb.append("\n");
            sb.append(czVar.toString());
        }
        sb.append("\n");
        return sb.toString();
    }
}
