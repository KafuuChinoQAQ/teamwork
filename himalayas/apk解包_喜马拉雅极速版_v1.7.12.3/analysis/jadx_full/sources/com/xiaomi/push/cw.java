package com.xiaomi.push;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class cw extends cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    cq f4569a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ cu f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cq f4570b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cw(cu cuVar, String str, cq cqVar) {
        super(str);
        this.f234a = cuVar;
        this.f4570b = cqVar;
        this.f4569a = this.f4570b;
        this.f220b = this.f220b;
        cq cqVar2 = this.f4570b;
        if (cqVar2 != null) {
            this.f = cqVar2.f;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.xiaomi.push.cq
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        if (this.f4569a != null) {
            arrayList.addAll(this.f4569a.a(true));
        }
        synchronized (cu.f4567b) {
            cq cqVar = cu.f4567b.get(this.f220b);
            if (cqVar != null) {
                for (String str : cqVar.a(true)) {
                    if (arrayList.indexOf(str) == -1) {
                        arrayList.add(str);
                    }
                }
                arrayList.remove(this.f220b);
                arrayList.add(this.f220b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.cq
    public synchronized void a(String str, cp cpVar) {
        if (this.f4569a != null) {
            this.f4569a.a(str, cpVar);
        }
    }

    @Override // com.xiaomi.push.cq
    public boolean b() {
        return false;
    }
}
