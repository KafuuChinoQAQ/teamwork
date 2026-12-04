package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class hj implements ir<hj, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hk> f480a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f479a = new jh("ClientUploadData");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4735a = new iz("", com.umeng.commonsdk.proguard.ap.m, 1);

    public int a() {
        List<hk> list = this.f480a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hj hjVar) {
        int iA;
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m360a()).compareTo(Boolean.valueOf(hjVar.m360a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m360a() || (iA = is.a(this.f480a, hjVar.f480a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m359a() throws jd {
        if (this.f480a != null) {
            return;
        }
        throw new jd("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }

    public void a(hk hkVar) {
        if (this.f480a == null) {
            this.f480a = new ArrayList();
        }
        this.f480a.add(hkVar);
    }

    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m359a();
                return;
            }
            if (izVarMo495a.f810a == 1 && izVarMo495a.f4806a == 15) {
                ja jaVarMo496a = jcVar.mo496a();
                this.f480a = new ArrayList(jaVarMo496a.f813a);
                for (int i = 0; i < jaVarMo496a.f813a; i++) {
                    hk hkVar = new hk();
                    hkVar.a(jcVar);
                    this.f480a.add(hkVar);
                }
                jcVar.i();
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m360a() {
        return this.f480a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m361a(hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean zM360a = m360a();
        boolean zM360a2 = hjVar.m360a();
        if (zM360a || zM360a2) {
            return zM360a && zM360a2 && this.f480a.equals(hjVar.f480a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m359a();
        jcVar.a(f479a);
        if (this.f480a != null) {
            jcVar.a(f4735a);
            jcVar.a(new ja((byte) 12, this.f480a.size()));
            Iterator<hk> it = this.f480a.iterator();
            while (it.hasNext()) {
                it.next().b(jcVar);
            }
            jcVar.e();
            jcVar.b();
        }
        jcVar.c();
        jcVar.mo503a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hj)) {
            return m361a((hj) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<hk> list = this.f480a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
