package com.xiaomi.push;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class gf extends gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4690a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f433a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4691b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public gf(Bundle bundle) {
        super(bundle);
        this.f434a = b.available;
        this.f4691b = null;
        this.f4690a = Integer.MIN_VALUE;
        this.f433a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f434a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f4691b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f4690a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f433a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public gf(b bVar) {
        this.f434a = b.available;
        this.f4691b = null;
        this.f4690a = Integer.MIN_VALUE;
        this.f433a = null;
        a(bVar);
    }

    @Override // com.xiaomi.push.gd
    public Bundle a() {
        Bundle bundleA = super.a();
        b bVar = this.f434a;
        if (bVar != null) {
            bundleA.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f4691b;
        if (str != null) {
            bundleA.putString("ext_pres_status", str);
        }
        int i = this.f4690a;
        if (i != Integer.MIN_VALUE) {
            bundleA.putInt("ext_pres_prio", i);
        }
        a aVar = this.f433a;
        if (aVar != null && aVar != a.available) {
            bundleA.putString("ext_pres_mode", this.f433a.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.gd
    /* JADX INFO: renamed from: a */
    public String mo330a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(go.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(go.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(go.a(k()));
            sb.append("\"");
        }
        if (this.f434a != null) {
            sb.append(" type=\"");
            sb.append(this.f434a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f4691b != null) {
            sb.append("<status>");
            sb.append(go.a(this.f4691b));
            sb.append("</status>");
        }
        if (this.f4690a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f4690a);
            sb.append("</priority>");
        }
        a aVar = this.f433a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f433a);
            sb.append("</show>");
        }
        sb.append(o());
        gh ghVarA = a();
        if (ghVarA != null) {
            sb.append(ghVarA.m334a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.f4690a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a aVar) {
        this.f433a = aVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f434a = bVar;
    }

    public void a(String str) {
        this.f4691b = str;
    }
}
