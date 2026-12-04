package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.b.j;
import com.ss.android.socialbase.appdownloader.b.k;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.t;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3211a = "c";
    private static volatile c bdM = null;
    private static boolean n = false;
    private static boolean o = false;
    private com.ss.android.socialbase.appdownloader.b.c bdN;
    private com.ss.android.socialbase.appdownloader.b.d bdO;
    private com.ss.android.socialbase.appdownloader.b.g bdP;
    private j bdQ;
    private DownloadReceiver bdR;
    private com.ss.android.socialbase.appdownloader.b.f bdS;
    private String g;
    private String l;
    private long h = 43200000;
    private long i = 43200000;
    private int j = 2;
    private int k = 2;
    private boolean p = false;
    private boolean q = false;

    public com.ss.android.socialbase.appdownloader.b.c CX() {
        return this.bdN;
    }

    public com.ss.android.socialbase.appdownloader.b.d CY() {
        return this.bdO;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.l = str;
    }

    public String c() {
        return this.l;
    }

    public com.ss.android.socialbase.appdownloader.b.f CZ() {
        return this.bdS;
    }

    public void a(boolean z) {
        this.q = z;
    }

    public boolean e() {
        return this.q;
    }

    public boolean f() {
        return this.p;
    }

    public void a(long j) {
        if (j > 0) {
            this.h = j;
        }
    }

    public void b(long j) {
        if (j > 0) {
            this.i = j;
        }
    }

    public void a(int i) {
        if (i >= 0) {
            this.j = i;
        }
    }

    public void b(int i) {
        if (i >= 0) {
            this.k = i;
        }
    }

    public long g() {
        return this.h;
    }

    public long h() {
        return this.i;
    }

    public int i() {
        return this.j;
    }

    public int j() {
        return this.k;
    }

    public String k() {
        return this.g;
    }

    private c() {
    }

    public static c Da() {
        if (bdM == null) {
            synchronized (c.class) {
                if (bdM == null) {
                    bdM = new c();
                }
            }
        }
        return bdM;
    }

    @Deprecated
    public void a(Context context, String str, com.ss.android.socialbase.appdownloader.b.c cVar, com.ss.android.socialbase.appdownloader.b.d dVar, com.ss.android.socialbase.appdownloader.b.g gVar) {
        if (cVar != null) {
            this.bdN = cVar;
        }
        if (dVar != null) {
            this.bdO = dVar;
        }
        if (gVar != null) {
            this.bdP = gVar;
        }
        if (context == null || n) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.b.a(context);
        com.ss.android.socialbase.downloader.downloader.b.a(new com.ss.android.socialbase.appdownloader.c.b());
        o();
        n = true;
    }

    private void o() {
        if (o) {
            return;
        }
        if (this.bdR == null) {
            this.bdR = new DownloadReceiver();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addAction("android.intent.action.BOOT_COMPLETED");
            intentFilter.addAction("android.ss.intent.action.DOWNLOAD_COMPLETE");
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter2.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter2.addDataScheme("package");
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter3.addDataScheme("file");
            com.ss.android.socialbase.downloader.downloader.b.DQ().registerReceiver(this.bdR, intentFilter);
            com.ss.android.socialbase.downloader.downloader.b.DQ().registerReceiver(this.bdR, intentFilter2);
            com.ss.android.socialbase.downloader.downloader.b.DQ().registerReceiver(this.bdR, intentFilter3);
            o = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean a(Context context, int i) {
        com.ss.android.socialbase.downloader.f.c cVarGV = com.ss.android.socialbase.downloader.downloader.f.bq(context).gV(i);
        if (cVarGV == null || TextUtils.isEmpty(cVarGV.k()) || TextUtils.isEmpty(cVarGV.h()) || b.a(context, cVarGV.k(), cVarGV.h())) {
            return false;
        }
        File file = new File(cVarGV.k(), cVarGV.h());
        Uri uriA = b.a(i, com.ss.android.socialbase.downloader.downloader.f.bq(context).gX(i), context, Da().c(), file);
        if (uriA == null || !file.exists()) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriA, "application/vnd.android.package-archive");
        com.ss.android.socialbase.appdownloader.b.c cVarCX = Da().CX();
        int i2 = (cVarCX == null || !(cVarCX instanceof com.ss.android.socialbase.appdownloader.b.a)) ? true : ((com.ss.android.socialbase.appdownloader.b.a) cVarCX).b() ? 268959744 : 268435456;
        if (Build.VERSION.SDK_INT >= 24) {
            i2 |= 1;
        }
        intent.addFlags(i2);
        context.startActivity(intent);
        return true;
    }

    public void b(Context context, int i, int i2) {
        try {
            switch (i2) {
                case -4:
                case -1:
                    com.ss.android.socialbase.downloader.downloader.f.bq(context).e(i);
                    break;
                case -3:
                    b.d(context, i, true);
                    break;
                case -2:
                    com.ss.android.socialbase.downloader.downloader.f.bq(context).c(i);
                    break;
                case 0:
                case 6:
                default:
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    com.ss.android.socialbase.downloader.downloader.f.bq(context).a(i);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02ba A[Catch: Throwable -> 0x02d4, TRY_LEAVE, TryCatch #1 {Throwable -> 0x02d4, blocks: (B:95:0x0291, B:97:0x0297, B:99:0x029d, B:101:0x02a7, B:103:0x02ad, B:104:0x02ba), top: B:119:0x0291 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x02ba, please report this as an issue */
    public int a(e eVar) {
        com.ss.android.socialbase.downloader.f.c cVarEd;
        boolean z;
        JSONObject jSONObject;
        if (eVar == null || eVar.b() == null) {
            return 0;
        }
        try {
            ArrayList arrayList = new ArrayList();
            List<com.ss.android.socialbase.downloader.f.e> listF = eVar.f();
            if (listF == null || listF.size() <= 0) {
                z = false;
            } else {
                z = false;
                for (com.ss.android.socialbase.downloader.f.e eVar2 : listF) {
                    if (eVar2 != null && !TextUtils.isEmpty(eVar2.a()) && !TextUtils.isEmpty(eVar2.b())) {
                        if (eVar2.a().equals("User-Agent")) {
                            z = true;
                        }
                        arrayList.add(new com.ss.android.socialbase.downloader.f.e(eVar2.a(), eVar2.b()));
                    }
                }
            }
            if (!z) {
                arrayList.add(new com.ss.android.socialbase.downloader.f.e("User-Agent", com.ss.android.socialbase.appdownloader.a.a.f3210a));
            }
            String strC = eVar.c();
            if (TextUtils.isEmpty(strC)) {
                return 0;
            }
            String strG = eVar.G();
            final String strD = eVar.d();
            if (TextUtils.isEmpty(strG)) {
                strG = b.a(strC, strD, eVar.n());
            }
            if (strG.length() > 255) {
                strG = strG.substring(strG.length() - 255);
            }
            if (TextUtils.isEmpty(strD)) {
                strD = strG;
            }
            String strN = (!strG.endsWith(".apk") || b.d(eVar.n())) ? eVar.n() : "application/vnd.android.package-archive";
            String strE = eVar.e();
            String strA = TextUtils.isEmpty(strE) ? b.a(eVar.b()) : strE;
            if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strG)) {
                int iA = com.ss.android.socialbase.downloader.downloader.b.a(strC, strA);
                boolean zF = eVar.F();
                boolean z2 = (!zF && com.ss.android.socialbase.downloader.j.d.F(strA, strG) && com.ss.android.socialbase.downloader.downloader.f.bq(eVar.b()).gV(iA) == null) ? true : zF;
                ac acVarDe = eVar.De();
                if (acVarDe == null && (eVar.g() || eVar.h())) {
                    acVarDe = eVar.Df() != null ? new g(eVar.Df()) : new g(eVar.b(), iA, strD, strA, strG, eVar.m());
                }
                t tVarDl = eVar.Dl();
                if (tVarDl == null) {
                    tVarDl = new t() { // from class: com.ss.android.socialbase.appdownloader.c.1
                        @Override // com.ss.android.socialbase.downloader.c.t
                        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) {
                            if (c.this.bdP != null) {
                                c.this.bdP.a(cVar, aVar, i);
                            }
                        }
                    };
                }
                String strM = eVar.m();
                try {
                    if (!TextUtils.isEmpty(strM)) {
                        jSONObject = new JSONObject(strM);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("auto_install_with_notification", eVar.i());
                    jSONObject.put("auto_install_without_notification", eVar.h());
                    strM = jSONObject.toString();
                } catch (Throwable unused) {
                }
                boolean z3 = eVar.g() || eVar.h();
                final com.ss.android.socialbase.downloader.f.d dVarA = com.ss.android.socialbase.downloader.downloader.f.br(eVar.b()).en(strC).el(strG).em(strD).eo(strA).co(eVar.j()).D(arrayList).a(tVarDl).hu(5).cq(z3).ep(strM).eq(strN).hw(eVar.Di()).hv(eVar.A()).b(eVar.Dd()).c(acVarDe).a(a(eVar.Dm())).cp(z2).cs(eVar.r()).ct(eVar.s()).c(eVar.Dg()).cr(eVar.o()).er(eVar.t()).es(eVar.u()).cu(eVar.v()).cv(eVar.w()).cw(eVar.x()).cx(eVar.B()).cy(eVar.C()).c(eVar.Dj()).a(eVar.Dk()).a(eVar.Dh()).cz(eVar.D()).b(eVar.Dn()).a(eVar.Do());
                if (dVarA != null) {
                    cVarEd = dVarA.Ed();
                    if (z3) {
                        try {
                            if (eVar.M() && eVar.Dc() != null && !eVar.Dc().isFinishing() && !h.a()) {
                                h.a(eVar.Dc(), new k() { // from class: com.ss.android.socialbase.appdownloader.c.2
                                    @Override // com.ss.android.socialbase.appdownloader.b.k
                                    public void a() {
                                        com.ss.android.socialbase.downloader.e.a.b(c.f3211a, "notification permission granted, start download :" + strD);
                                        dVarA.n();
                                    }

                                    @Override // com.ss.android.socialbase.appdownloader.b.k
                                    public void b() {
                                        com.ss.android.socialbase.downloader.e.a.b(c.f3211a, "notification permission denied, start download :" + strD);
                                        dVarA.n();
                                    }
                                });
                            } else {
                                com.ss.android.socialbase.downloader.e.a.b(f3211a, "notification permission need not request, start download :" + strD);
                                dVarA.n();
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } else {
                        com.ss.android.socialbase.downloader.e.a.b(f3211a, "notification permission need not request, start download :" + strD);
                        dVarA.n();
                    }
                }
                return iA;
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            cVarEd = null;
        }
        com.ss.android.socialbase.downloader.g.a.a(eVar.Dk(), cVarEd, new com.ss.android.socialbase.downloader.d.a(1003, com.ss.android.socialbase.downloader.j.d.b(th, "addDownloadTask")), 0);
        com.ss.android.socialbase.downloader.e.a.b(f3211a, String.format("add download task error:%s", th.getMessage()));
        return 0;
    }

    private ag a(final com.ss.android.socialbase.appdownloader.b.e eVar) {
        if (eVar == null) {
            return null;
        }
        return new ag() { // from class: com.ss.android.socialbase.appdownloader.c.3
            @Override // com.ss.android.socialbase.downloader.c.ag
            public void a(int i, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) {
                if (i != 1 && i != 3) {
                    switch (i) {
                        case 8:
                            eVar.a(i, cVar.z(), str, str2);
                            break;
                        case 9:
                            eVar.a(com.ss.android.socialbase.downloader.downloader.b.DQ(), str);
                            break;
                        case 10:
                            eVar.a(cVar);
                            break;
                    }
                }
                eVar.a(i, str, cVar.q(), cVar.ET());
            }

            @Override // com.ss.android.socialbase.downloader.c.ag
            public boolean a(boolean z) {
                return eVar.a(z);
            }

            @Override // com.ss.android.socialbase.downloader.c.ag
            public String a() {
                return eVar.a();
            }
        };
    }

    public com.ss.android.socialbase.downloader.f.c Q(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return null;
        }
        try {
            String strA = b.a(context);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return com.ss.android.socialbase.downloader.downloader.f.bq(context).D(str, strA);
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.e.a.b(f3211a, String.format("getAppDownloadInfo error:%s", th.getMessage()));
            return null;
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(Context context) {
        return com.ss.android.socialbase.downloader.downloader.f.bq(context).ea("application/vnd.android.package-archive");
    }

    public List<com.ss.android.socialbase.downloader.f.c> b(Context context) {
        return com.ss.android.socialbase.downloader.downloader.f.bq(context).eb("application/vnd.android.package-archive");
    }

    public j Db() {
        return this.bdQ;
    }
}
