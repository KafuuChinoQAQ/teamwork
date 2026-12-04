package com.xiaomi.push;

import android.os.Bundle;
import com.coloros.mcssdk.mode.CommandMessage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class gb extends gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f4683a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, String> f425a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4684a = new a("get");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f4685b = new a("set");
        public static final a c = new a("result");
        public static final a d = new a("error");
        public static final a e = new a(CommandMessage.COMMAND);

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f426a;

        private a(String str) {
            this.f426a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            if (f4684a.toString().equals(lowerCase)) {
                return f4684a;
            }
            if (f4685b.toString().equals(lowerCase)) {
                return f4685b;
            }
            if (d.toString().equals(lowerCase)) {
                return d;
            }
            if (c.toString().equals(lowerCase)) {
                return c;
            }
            if (e.toString().equals(lowerCase)) {
                return e;
            }
            return null;
        }

        public String toString() {
            return this.f426a;
        }
    }

    public gb() {
        this.f4683a = a.f4684a;
        this.f425a = new HashMap();
    }

    public gb(Bundle bundle) {
        super(bundle);
        this.f4683a = a.f4684a;
        this.f425a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f4683a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.gd
    public Bundle a() {
        Bundle bundleA = super.a();
        a aVar = this.f4683a;
        if (aVar != null) {
            bundleA.putString("ext_iq_type", aVar.toString());
        }
        return bundleA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m329a() {
        return this.f4683a;
    }

    @Override // com.xiaomi.push.gd
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo330a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(go.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(go.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(go.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f425a.entrySet()) {
            sb.append(go.a(entry.getKey()));
            sb.append("=\"");
            sb.append(go.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f4683a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m329a());
            str = "\">";
        }
        sb.append(str);
        String strB = b();
        if (strB != null) {
            sb.append(strB);
        }
        sb.append(o());
        gh ghVarA = a();
        if (ghVarA != null) {
            sb.append(ghVarA.m334a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.f4684a;
        }
        this.f4683a = aVar;
    }

    public synchronized void a(Map<String, String> map) {
        this.f425a.putAll(map);
    }

    public String b() {
        return null;
    }
}
