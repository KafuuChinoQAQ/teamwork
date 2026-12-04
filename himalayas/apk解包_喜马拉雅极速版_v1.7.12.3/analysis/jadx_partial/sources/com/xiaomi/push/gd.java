package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f4688a;
    private static String c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gh f430a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<ga> f431a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, Object> f432a;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static final String f428a = Locale.getDefault().getLanguage().toLowerCase();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f4689b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final DateFormat f429a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

    static {
        f429a.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = go.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        f4688a = 0L;
    }

    public gd() {
        this.d = f4689b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f431a = new CopyOnWriteArrayList();
        this.f432a = new HashMap();
        this.f430a = null;
    }

    public gd(Bundle bundle) {
        this.d = f4689b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f431a = new CopyOnWriteArrayList();
        this.f432a = new HashMap();
        this.f430a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f431a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                ga gaVarA = ga.a((Bundle) parcelable);
                if (gaVarA != null) {
                    this.f431a.add(gaVarA);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f430a = new gh(bundle2);
        }
    }

    public static synchronized String i() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(c);
        long j = f4688a;
        f4688a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public static String q() {
        return f428a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("ext_pkt_id", this.e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        gh ghVar = this.f430a;
        if (ghVar != null) {
            bundle.putBundle("ext_ERROR", ghVar.a());
        }
        List<ga> list = this.f431a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            Iterator<ga> it = this.f431a.iterator();
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    public ga a(String str) {
        return a(str, null);
    }

    public ga a(String str, String str2) {
        for (ga gaVar : this.f431a) {
            if (str2 == null || str2.equals(gaVar.b())) {
                if (str.equals(gaVar.m327a())) {
                    return gaVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public gh m331a() {
        return this.f430a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Object m332a(String str) {
        if (this.f432a == null) {
            return null;
        }
        return this.f432a.get(str);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo330a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<ga> m333a() {
        if (this.f431a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f431a));
    }

    public void a(ga gaVar) {
        this.f431a.add(gaVar);
    }

    public void a(gh ghVar) {
        this.f430a = ghVar;
    }

    public synchronized Collection<String> b() {
        if (this.f432a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f432a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        gd gdVar = (gd) obj;
        gh ghVar = this.f430a;
        if (ghVar == null ? gdVar.f430a != null : !ghVar.equals(gdVar.f430a)) {
            return false;
        }
        String str = this.g;
        if (str == null ? gdVar.g != null : !str.equals(gdVar.g)) {
            return false;
        }
        if (!this.f431a.equals(gdVar.f431a)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null ? gdVar.e != null : !str2.equals(gdVar.e)) {
            return false;
        }
        String str3 = this.h;
        if (str3 == null ? gdVar.h != null : !str3.equals(gdVar.h)) {
            return false;
        }
        Map<String, Object> map = this.f432a;
        if (map == null ? gdVar.f432a != null : !map.equals(gdVar.f432a)) {
            return false;
        }
        String str4 = this.f;
        if (str4 == null ? gdVar.f != null : !str4.equals(gdVar.f)) {
            return false;
        }
        String str5 = this.d;
        if (str5 != null) {
            if (str5.equals(gdVar.d)) {
                return true;
            }
        } else if (gdVar.d == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int iHashCode5 = (((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f431a.hashCode()) * 31) + this.f432a.hashCode()) * 31;
        gh ghVar = this.f430a;
        return iHashCode5 + (ghVar != null ? ghVar.hashCode() : 0);
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e)) {
            return null;
        }
        if (this.e == null) {
            this.e = i();
        }
        return this.e;
    }

    public String k() {
        return this.h;
    }

    public void k(String str) {
        this.e = str;
    }

    public String l() {
        return this.f;
    }

    public void l(String str) {
        this.h = str;
    }

    public String m() {
        return this.g;
    }

    public void m(String str) {
        this.f = str;
    }

    public String n() {
        return this.i;
    }

    public void n(String str) {
        this.g = str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    protected synchronized String o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e;
        String str;
        sb = new StringBuilder();
        Iterator<ga> it = m333a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        if (this.f432a != null && !this.f432a.isEmpty()) {
            sb.append("<properties xmlns=\"http://www.jivesoftware.com/xmlns/xmpp/properties\">");
            for (String str2 : b()) {
                Object objM332a = m332a(str2);
                sb.append("<property>");
                sb.append("<name>");
                sb.append(go.a(str2));
                sb.append("</name>");
                sb.append("<value type=\"");
                if (objM332a instanceof Integer) {
                    sb.append("integer\">");
                    sb.append(objM332a);
                    str = "</value>";
                } else if (objM332a instanceof Long) {
                    sb.append("long\">");
                    sb.append(objM332a);
                    str = "</value>";
                } else if (objM332a instanceof Float) {
                    sb.append("float\">");
                    sb.append(objM332a);
                    str = "</value>";
                } else if (objM332a instanceof Double) {
                    sb.append("double\">");
                    sb.append(objM332a);
                    str = "</value>";
                } else if (objM332a instanceof Boolean) {
                    sb.append("boolean\">");
                    sb.append(objM332a);
                    str = "</value>";
                } else {
                    if (objM332a instanceof String) {
                        sb.append("string\">");
                        sb.append(go.a((String) objM332a));
                        str = "</value>";
                    } else {
                        try {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    try {
                                        try {
                                            objectOutputStream.writeObject(objM332a);
                                            sb.append("java-object\">");
                                            sb.append(go.a(byteArrayOutputStream.toByteArray()));
                                            sb.append("</value>");
                                            try {
                                                objectOutputStream.close();
                                            } catch (Exception unused) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            if (objectOutputStream != null) {
                                                try {
                                                    objectOutputStream.close();
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            if (byteArrayOutputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (Exception unused3) {
                                                throw th;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (objectOutputStream != null) {
                                            try {
                                                objectOutputStream.close();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        sb.append("</property>");
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    objectOutputStream = null;
                                    e = e;
                                    e.printStackTrace();
                                    if (objectOutputStream != null) {
                                        objectOutputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    sb.append("</property>");
                                } catch (Throwable th2) {
                                    th = th2;
                                    objectOutputStream = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                byteArrayOutputStream = null;
                                objectOutputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayOutputStream = null;
                                objectOutputStream = null;
                            }
                            byteArrayOutputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    sb.append("</property>");
                }
                sb.append(str);
                sb.append("</property>");
            }
            sb.append("</properties>");
        }
        return sb.toString();
    }

    public void o(String str) {
        this.i = str;
    }

    public String p() {
        return this.d;
    }
}
