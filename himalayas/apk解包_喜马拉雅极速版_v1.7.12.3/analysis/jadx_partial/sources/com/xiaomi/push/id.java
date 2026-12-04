package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class id implements ir<id, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hr> f642a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f641a = new jh("XmPushActionCustomConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4775a = new iz("", com.umeng.commonsdk.proguard.ap.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(id idVar) {
        int iA;
        if (!getClass().equals(idVar.getClass())) {
            return getClass().getName().compareTo(idVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m438a()).compareTo(Boolean.valueOf(idVar.m438a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m438a() || (iA = is.a(this.f642a, idVar.f642a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<hr> a() {
        return this.f642a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m437a() throws jd {
        if (this.f642a != null) {
            return;
        }
        throw new jd("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m437a();
                return;
            }
            if (izVarMo495a.f810a == 1 && izVarMo495a.f4806a == 15) {
                ja jaVarMo496a = jcVar.mo496a();
                this.f642a = new ArrayList(jaVarMo496a.f813a);
                for (int i = 0; i < jaVarMo496a.f813a; i++) {
                    hr hrVar = new hr();
                    hrVar.a(jcVar);
                    this.f642a.add(hrVar);
                }
                jcVar.i();
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m438a() {
        return this.f642a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m439a(id idVar) {
        if (idVar == null) {
            return false;
        }
        boolean zM438a = m438a();
        boolean zM438a2 = idVar.m438a();
        if (zM438a || zM438a2) {
            return zM438a && zM438a2 && this.f642a.equals(idVar.f642a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m437a();
        jcVar.a(f641a);
        if (this.f642a != null) {
            jcVar.a(f4775a);
            jcVar.a(new ja((byte) 12, this.f642a.size()));
            Iterator<hr> it = this.f642a.iterator();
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
        if (obj != null && (obj instanceof id)) {
            return m439a((id) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<hr> list = this.f642a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
