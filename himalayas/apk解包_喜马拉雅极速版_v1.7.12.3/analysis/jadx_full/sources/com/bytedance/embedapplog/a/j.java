package com.bytedance.embedapplog.a;

import android.content.Context;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class j extends c {
    private static final long[] aDQ = {60000};
    private final com.bytedance.embedapplog.b.h aDE;
    private final com.bytedance.embedapplog.b.i aDU;
    private final com.bytedance.embedapplog.d.b aDW;
    private long f;
    private long g;

    @Override // com.bytedance.embedapplog.a.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.a.c
    String e() {
        return com.umeng.commonsdk.proguard.e.ap;
    }

    j(Context context, com.bytedance.embedapplog.d.b bVar, com.bytedance.embedapplog.b.h hVar, com.bytedance.embedapplog.b.i iVar) {
        super(context);
        this.aDW = bVar;
        this.aDE = hVar;
        this.aDU = iVar;
    }

    @Override // com.bytedance.embedapplog.a.c
    long b() {
        long jUF = this.aDE.uF();
        long j = 60000;
        if (jUF <= 60000 && jUF > 0) {
            j = jUF;
        }
        aDQ[0] = j;
        return this.f + j;
    }

    @Override // com.bytedance.embedapplog.a.c
    long[] uu() {
        return aDQ;
    }

    @Override // com.bytedance.embedapplog.a.c
    public boolean d() {
        com.bytedance.embedapplog.d.f fVarUx;
        if (System.currentTimeMillis() > this.g + this.aDE.uF()) {
            JSONObject jSONObjectB = this.aDU.b();
            k kVarUw = e.uw();
            if (kVarUw != null && jSONObjectB != null && (fVarUx = kVarUw.ux()) != null) {
                this.aDW.a(jSONObjectB, fVarUx, kVarUw.b());
                this.g = System.currentTimeMillis();
            }
        }
        ArrayList<com.bytedance.embedapplog.d.g> arrayListA = this.aDW.a();
        ArrayList<com.bytedance.embedapplog.d.g> arrayList = new ArrayList<>(arrayListA.size());
        ArrayList<com.bytedance.embedapplog.d.g> arrayList2 = new ArrayList<>(arrayListA.size());
        this.aDW.a(this.f1206a, this.aDU.a());
        this.aDW.a(this.f1206a);
        String[] strArrC = com.bytedance.embedapplog.c.b.c(this.f1206a, this.aDU.a());
        for (com.bytedance.embedapplog.d.g gVar : arrayListA) {
            int iA = com.bytedance.embedapplog.c.a.a(strArrC, gVar.h, this.aDE);
            if (iA == 200) {
                arrayList.add(gVar);
            } else {
                gVar.j = iA;
                arrayList2.add(gVar);
            }
        }
        if (arrayList.size() > 0 || arrayList2.size() > 0) {
            this.aDW.e(arrayList, arrayList2);
        }
        com.bytedance.embedapplog.util.h.d(e() + arrayList.size() + " " + arrayListA.size(), null);
        if (arrayList.size() != arrayListA.size()) {
            return false;
        }
        this.f = System.currentTimeMillis();
        return true;
    }
}
