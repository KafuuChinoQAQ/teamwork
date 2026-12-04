package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class hz implements ir<hz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<ho> f605a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f604a = new jh("XmPushActionCollectData");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4766a = new iz("", com.umeng.commonsdk.proguard.ap.m, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hz hzVar) {
        int iA;
        if (!getClass().equals(hzVar.getClass())) {
            return getClass().getName().compareTo(hzVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m414a()).compareTo(Boolean.valueOf(hzVar.m414a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m414a() || (iA = is.a(this.f605a, hzVar.f605a)) == 0) {
            return 0;
        }
        return iA;
    }

    public hz a(List<ho> list) {
        this.f605a = list;
        return this;
    }

    public void a() throws jd {
        if (this.f605a != null) {
            return;
        }
        throw new jd("Required field 'dataCollectionItems' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                a();
                return;
            }
            if (izVarMo495a.f810a == 1 && izVarMo495a.f4806a == 15) {
                ja jaVarMo496a = jcVar.mo496a();
                this.f605a = new ArrayList(jaVarMo496a.f813a);
                for (int i = 0; i < jaVarMo496a.f813a; i++) {
                    ho hoVar = new ho();
                    hoVar.a(jcVar);
                    this.f605a.add(hoVar);
                }
                jcVar.i();
            } else {
                jf.a(jcVar, izVarMo495a.f4806a);
            }
            jcVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m414a() {
        return this.f605a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m415a(hz hzVar) {
        if (hzVar == null) {
            return false;
        }
        boolean zM414a = m414a();
        boolean zM414a2 = hzVar.m414a();
        if (zM414a || zM414a2) {
            return zM414a && zM414a2 && this.f605a.equals(hzVar.f605a);
        }
        return true;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) throws jd {
        a();
        jcVar.a(f604a);
        if (this.f605a != null) {
            jcVar.a(f4766a);
            jcVar.a(new ja((byte) 12, this.f605a.size()));
            Iterator<ho> it = this.f605a.iterator();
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
        if (obj != null && (obj instanceof hz)) {
            return m415a((hz) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<ho> list = this.f605a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
