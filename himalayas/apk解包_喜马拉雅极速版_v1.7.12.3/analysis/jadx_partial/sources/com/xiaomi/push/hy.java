package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class hy implements ir<hy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f601a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f602a = new BitSet(2);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f603b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final jh f600a = new jh("XmPushActionCheckClientInfo");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iz f4764a = new iz("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final iz f4765b = new iz("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(hy hyVar) {
        int iA;
        int iA2;
        if (!getClass().equals(hyVar.getClass())) {
            return getClass().getName().compareTo(hyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m412a()).compareTo(Boolean.valueOf(hyVar.m412a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m412a() && (iA2 = is.a(this.f601a, hyVar.f601a)) != 0) {
            return iA2;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(hyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!b() || (iA = is.a(this.f603b, hyVar.f603b)) == 0) {
            return 0;
        }
        return iA;
    }

    public hy a(int i) {
        this.f601a = i;
        a(true);
        return this;
    }

    public void a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    @Override // com.xiaomi.push.ir
    public void a(jc jcVar) throws jd {
        jcVar.mo499a();
        while (true) {
            iz izVarMo495a = jcVar.mo495a();
            if (izVarMo495a.f4806a == 0) {
                jcVar.f();
                if (!m412a()) {
                    throw new jd("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
                }
                if (b()) {
                    a();
                    return;
                }
                throw new jd("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
            }
            switch (izVarMo495a.f810a) {
                case 1:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f601a = jcVar.mo493a();
                        a(true);
                    }
                    break;
                case 2:
                    if (izVarMo495a.f4806a != 8) {
                        jf.a(jcVar, izVarMo495a.f4806a);
                    } else {
                        this.f603b = jcVar.mo493a();
                        b(true);
                    }
                    break;
                default:
                    jf.a(jcVar, izVarMo495a.f4806a);
                    break;
            }
            jcVar.g();
        }
    }

    public void a(boolean z) {
        this.f602a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m412a() {
        return this.f602a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m413a(hy hyVar) {
        return hyVar != null && this.f601a == hyVar.f601a && this.f603b == hyVar.f603b;
    }

    public hy b(int i) {
        this.f603b = i;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.ir
    public void b(jc jcVar) {
        a();
        jcVar.a(f600a);
        jcVar.a(f4764a);
        jcVar.mo504a(this.f601a);
        jcVar.b();
        jcVar.a(f4765b);
        jcVar.mo504a(this.f603b);
        jcVar.b();
        jcVar.c();
        jcVar.mo503a();
    }

    public void b(boolean z) {
        this.f602a.set(1, z);
    }

    public boolean b() {
        return this.f602a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof hy)) {
            return m413a((hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f601a + ", pluginConfigVersion:" + this.f603b + ")";
    }
}
