package com.bytedance.embedapplog.a;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.umeng.analytics.pro.q;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static a aEa;
    private static long f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f1211a;
    private final com.bytedance.embedapplog.b.i aDG;
    private final com.bytedance.embedapplog.b.h aDH;
    private com.bytedance.embedapplog.d.h aDX;
    private com.bytedance.embedapplog.d.h aDY;
    private com.bytedance.embedapplog.d.f aDZ;
    private long g;
    private int h;
    private long i = -1;
    private volatile boolean j;
    private long k;
    private int l;
    private String m;

    k(com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.b.h hVar) {
        this.aDG = iVar;
        this.aDH = hVar;
    }

    synchronized com.bytedance.embedapplog.d.f ux() {
        return this.aDZ;
    }

    synchronized Bundle c(long j, long j2) {
        Bundle bundle;
        bundle = null;
        if (this.aDH.e() && c() && j - this.g > j2) {
            bundle = new Bundle();
            bundle.putInt("session_no", this.l);
            int i = this.h + 1;
            this.h = i;
            bundle.putInt("send_times", i);
            bundle.putLong("current_duration", (j - this.g) / 1000);
            bundle.putString(q.f3968a, com.bytedance.embedapplog.d.a.a(this.i));
            this.g = j;
        }
        return bundle;
    }

    public boolean b() {
        return this.j;
    }

    boolean c() {
        return b() && this.k == 0;
    }

    private synchronized void a(com.bytedance.embedapplog.d.a aVar, ArrayList<com.bytedance.embedapplog.d.a> arrayList, boolean z) {
        long j = aVar instanceof a ? -1L : aVar.f1223a;
        this.f1211a = UUID.randomUUID().toString();
        f = this.aDH.F();
        this.i = j;
        this.j = z;
        this.k = 0L;
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("startSession, " + this.f1211a + ", hadUi:" + z + " data:" + aVar, null);
        }
        if (z) {
            Calendar calendar = Calendar.getInstance();
            String str = "" + calendar.get(1) + calendar.get(2) + calendar.get(5);
            if (TextUtils.isEmpty(this.m)) {
                this.m = this.aDH.b();
                this.l = this.aDH.c();
            }
            if (!str.equals(this.m)) {
                this.m = str;
                this.l = 1;
            } else {
                this.l++;
            }
            this.aDH.a(str, this.l);
            this.h = 0;
        }
        if (j != -1) {
            com.bytedance.embedapplog.d.f fVar = new com.bytedance.embedapplog.d.f();
            fVar.c = this.f1211a;
            fVar.f1224b = a(this.aDH);
            fVar.f1223a = this.i;
            fVar.i = this.aDG.d();
            fVar.h = this.aDG.c();
            if (this.aDH.y()) {
                fVar.e = AppLog.getAbConfigVersion();
                fVar.f = AppLog.getAbSDKVersion();
            }
            arrayList.add(fVar);
            this.aDZ = fVar;
            if (com.bytedance.embedapplog.util.h.f1236b) {
                com.bytedance.embedapplog.util.h.a("gen launch, " + fVar.c + ", hadUi:" + z, null);
            }
        }
    }

    public static boolean b(com.bytedance.embedapplog.d.a aVar) {
        if (aVar instanceof com.bytedance.embedapplog.d.h) {
            return ((com.bytedance.embedapplog.d.h) aVar).i();
        }
        return false;
    }

    boolean a(com.bytedance.embedapplog.d.a aVar, ArrayList<com.bytedance.embedapplog.d.a> arrayList) {
        boolean z = aVar instanceof com.bytedance.embedapplog.d.h;
        boolean zB = b(aVar);
        boolean z2 = true;
        if (this.i == -1) {
            a(aVar, arrayList, b(aVar));
        } else if (!this.j && zB) {
            a(aVar, arrayList, true);
        } else if ((this.k == 0 || aVar.f1223a <= this.k + this.aDH.uE()) && this.i <= aVar.f1223a + 7200000) {
            z2 = false;
        } else {
            a(aVar, arrayList, zB);
        }
        if (z) {
            com.bytedance.embedapplog.d.h hVar = (com.bytedance.embedapplog.d.h) aVar;
            if (hVar.i()) {
                this.g = aVar.f1223a;
                this.k = 0L;
                arrayList.add(aVar);
                if (TextUtils.isEmpty(hVar.i)) {
                    if (this.aDY != null && (hVar.f1223a - this.aDY.f1223a) - this.aDY.h < 500) {
                        hVar.i = this.aDY.j;
                    } else if (this.aDX != null && (hVar.f1223a - this.aDX.f1223a) - this.aDX.h < 500) {
                        hVar.i = this.aDX.j;
                    }
                }
            } else {
                Bundle bundleC = c(aVar.f1223a, 0L);
                if (bundleC != null) {
                    AppLog.onEventV3("play_session", bundleC);
                }
                this.g = 0L;
                this.k = hVar.f1223a;
                arrayList.add(aVar);
                if (hVar.j()) {
                    this.aDX = hVar;
                } else {
                    this.aDY = hVar;
                    this.aDX = null;
                }
            }
        } else if (!(aVar instanceof a)) {
            arrayList.add(aVar);
        }
        c(aVar);
        return z2;
    }

    public void c(com.bytedance.embedapplog.d.a aVar) {
        if (aVar != null) {
            aVar.d = this.aDG.f();
            aVar.c = this.f1211a;
            aVar.f1224b = a(this.aDH);
            if (this.aDH.y()) {
                aVar.e = AppLog.getAbConfigVersion();
                aVar.f = AppLog.getAbSDKVersion();
            }
        }
    }

    public static long a(com.bytedance.embedapplog.b.h hVar) {
        f++;
        long j = f;
        if (j % 1000 == 0) {
            hVar.a(j + 1000);
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a extends com.bytedance.embedapplog.d.j {
        private a() {
        }
    }

    static a uy() {
        if (aEa == null) {
            aEa = new a();
        }
        aEa.f1223a = System.currentTimeMillis();
        return aEa;
    }
}
