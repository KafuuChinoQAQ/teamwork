package com.bytedance.sdk.openadsdk.h;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f2193a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f2194b = new HashSet();
    private final ArrayList<a> c;
    private final int d;
    private int e;
    private int f;
    private final int g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    l(List<String> list) {
        int iIntValue;
        this.e = -1;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        this.d = list.size();
        this.c = new ArrayList<>(this.d);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            a aVar = new a(str);
            if (f2193a.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(aVar);
            } else if (f2194b.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(aVar);
            } else {
                this.c.add(aVar);
            }
        }
        if (arrayList != null) {
            this.c.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.c.addAll(arrayList2);
        }
        Integer num = e.i;
        if (num == null || num.intValue() <= 0) {
            iIntValue = this.d >= 2 ? 1 : 2;
        } else {
            iIntValue = num.intValue();
        }
        this.g = iIntValue;
    }

    l(String str) {
        this.e = -1;
        this.c = new ArrayList<>(1);
        this.c.add(new a(str));
        this.d = 1;
        this.g = 1;
    }

    boolean a() {
        return this.f < this.g;
    }

    a b() {
        if (!a()) {
            throw new NoSuchElementException();
        }
        int i = this.e + 1;
        if (i >= this.d - 1) {
            this.e = -1;
            this.f++;
        } else {
            this.e = i;
        }
        a aVar = this.c.get(i);
        aVar.f2196b = (this.f * this.d) + this.e;
        return aVar;
    }

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2196b;

        a(String str) {
            this.f2195a = str;
        }

        void a() {
            l.f2193a.add(this.f2195a);
        }

        void b() {
            l.f2194b.add(this.f2195a);
        }

        public String toString() {
            return this.f2195a;
        }
    }
}
