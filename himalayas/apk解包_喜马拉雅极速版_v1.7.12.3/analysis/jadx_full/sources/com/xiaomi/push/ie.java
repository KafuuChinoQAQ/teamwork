package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ie implements ir<ie, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<hp> f644a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f643a = new jh("XmPushActionNormalConfig");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4776a = new iz("", com.umeng.commonsdk.proguard.ap.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ie ieVar) {
        int iA;
        if (!getClass().equals(ieVar.getClass())) {
            return getClass().getName().compareTo(ieVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m441a()).compareTo(Boolean.valueOf(ieVar.m441a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m441a() || (iA = is.a(this.f644a, ieVar.f644a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<hp> a() {
        return this.f644a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m440a() throws jd {
        if (this.f644a != null) {
            return;
        }
        throw new jd("Required field 'normalConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                m440a();
                return;
            }
            if (izVarMo495a.f810a == 1 && izVarMo495a.f4806a == 15) {
                ja jaVarMo496a = jcVar.mo496a();
                this.f644a = new ArrayList(jaVarMo496a.f813a);
                for (int i = 0; i < jaVarMo496a.f813a; i++) {
                    hp hpVar = new hp();
                    hpVar.a(jcVar);
                    this.f644a.add(hpVar);
                }
                jcVar.i();
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m441a() {
        return this.f644a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m442a(ie ieVar) {
        if (ieVar == null) {
            return false;
        }
        boolean zM441a = m441a();
        boolean zM441a2 = ieVar.m441a();
        if (zM441a || zM441a2) {
            return zM441a && zM441a2 && this.f644a.equals(ieVar.f644a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        m440a();
        jcVar.a(f643a);
        if (this.f644a != null) {
            jcVar.a(f4776a);
            jcVar.a(new ja((byte) 12, this.f644a.size()));
            Iterator<hp> it = this.f644a.iterator();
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
        if (obj != null && (obj instanceof ie)) {
            return m442a((ie) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<hp> list = this.f644a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
