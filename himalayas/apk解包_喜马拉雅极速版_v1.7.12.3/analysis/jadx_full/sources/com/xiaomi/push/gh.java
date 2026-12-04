package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4697a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f437a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<ga> f438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4698b;
    private String c;
    private String d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4699a = new a("internal-server-error");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f4700b = new a("forbidden");
        public static final a c = new a("bad-request");
        public static final a d = new a("conflict");
        public static final a e = new a("feature-not-implemented");
        public static final a f = new a("gone");
        public static final a g = new a("item-not-found");
        public static final a h = new a("jid-malformed");
        public static final a i = new a("not-acceptable");
        public static final a j = new a("not-allowed");
        public static final a k = new a("not-authorized");
        public static final a l = new a("payment-required");
        public static final a m = new a("recipient-unavailable");
        public static final a n = new a("redirect");
        public static final a o = new a("registration-required");
        public static final a p = new a("remote-server-error");
        public static final a q = new a("remote-server-not-found");
        public static final a r = new a("remote-server-timeout");
        public static final a s = new a("resource-constraint");
        public static final a t = new a("service-unavailable");
        public static final a u = new a("subscription-required");
        public static final a v = new a("undefined-condition");
        public static final a w = new a("unexpected-request");
        public static final a x = new a("request-timeout");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f439a;

        public a(String str) {
            this.f439a = str;
        }

        public String toString() {
            return this.f439a;
        }
    }

    public gh(int i, String str, String str2, String str3, String str4, List<ga> list) {
        this.f438a = null;
        this.f4697a = i;
        this.f437a = str;
        this.c = str2;
        this.f4698b = str3;
        this.d = str4;
        this.f438a = list;
    }

    public gh(Bundle bundle) {
        this.f438a = null;
        this.f4697a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f437a = bundle.getString("ext_err_type");
        }
        this.f4698b = bundle.getString("ext_err_cond");
        this.c = bundle.getString("ext_err_reason");
        this.d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f438a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                ga gaVarA = ga.a((Bundle) parcelable);
                if (gaVarA != null) {
                    this.f438a.add(gaVarA);
                }
            }
        }
    }

    public gh(a aVar) {
        this.f438a = null;
        a(aVar);
        this.d = null;
    }

    private void a(a aVar) {
        this.f4698b = aVar.f439a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f437a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.f4697a);
        String str2 = this.c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f4698b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<ga> list = this.f438a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            Iterator<ga> it = this.f438a.iterator();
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

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m334a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.f4697a);
        sb.append("\"");
        if (this.f437a != null) {
            sb.append(" type=\"");
            sb.append(this.f437a);
            sb.append("\"");
        }
        if (this.c != null) {
            sb.append(" reason=\"");
            sb.append(this.c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f4698b != null) {
            sb.append("<");
            sb.append(this.f4698b);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.d != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.d);
            sb.append("</text>");
        }
        Iterator<ga> it = m335a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<ga> m335a() {
        if (this.f438a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.f438a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f4698b;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.f4697a);
        sb.append(")");
        if (this.d != null) {
            sb.append(" ");
            sb.append(this.d);
        }
        return sb.toString();
    }
}
