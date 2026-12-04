package com.ss.android.socialbase.downloader.downloader;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Context f3280a;
    private static volatile r bec;
    private static volatile k bfD;
    private static volatile l bfE;
    private static volatile i bfF;
    private static volatile com.ss.android.socialbase.downloader.impls.a bfG;
    private static volatile p bfH;
    private static volatile p bfI;
    private static volatile com.ss.android.socialbase.downloader.h.f bfJ;
    private static volatile com.ss.android.socialbase.downloader.h.d bfK;
    private static volatile com.ss.android.socialbase.downloader.h.f bfL;
    private static volatile com.ss.android.socialbase.downloader.h.d bfM;
    private static volatile m bfN;
    private static volatile ExecutorService bfO;
    private static volatile ExecutorService bfP;
    private static volatile h bfQ;
    private static volatile DownloadReceiver bfR;
    private static volatile q bfS;
    private static volatile AlarmManager bfV;
    private static volatile ExecutorService o;
    private static int y;
    private static volatile List<com.ss.android.socialbase.downloader.c.k> bfT = new ArrayList();
    private static volatile boolean u = false;
    private static volatile x bfU = null;
    private static boolean x = false;
    private static final int z = Runtime.getRuntime().availableProcessors() + 1;
    private static final int A = (Runtime.getRuntime().availableProcessors() * 2) + 1;
    private static final int B = Runtime.getRuntime().availableProcessors() + 1;
    private static int aIn = 8192;
    private static volatile List<com.ss.android.socialbase.downloader.c.q> bfW = new ArrayList();
    private static volatile boolean F = false;

    private b() {
    }

    static synchronized void a(g gVar) {
        if (F) {
            Log.e("DownloadComponentManager", "component has init");
            return;
        }
        boolean z2 = u;
        if (gVar != null) {
            a(gVar.a());
            a(gVar.DS());
            a(gVar.DT());
            b(gVar.DZ());
            a(gVar.j());
            a(gVar.DU());
            a(gVar.Dy());
            a(gVar.DV());
            b(gVar.DW());
            c(gVar.DX());
            d(gVar.DY());
            if (gVar.Eb() != null) {
                bfS = gVar.Eb();
            }
            if (gVar.m() > 1024) {
                aIn = gVar.m();
            }
            a(gVar.Ea());
            if (gVar.n()) {
                u = true;
            }
        }
        if (bfD == null) {
            bfD = new com.ss.android.socialbase.downloader.impls.d();
        }
        if (bfH == null) {
            bfH = new com.ss.android.socialbase.downloader.impls.h();
        }
        if (bfI == null) {
            bfI = new com.ss.android.socialbase.downloader.impls.n();
        }
        if (bfE == null) {
            bfE = new com.ss.android.socialbase.downloader.impls.i();
        }
        if (bfG == null) {
            bfG = new com.ss.android.socialbase.downloader.impls.e();
        }
        if (bfF == null) {
            bfF = new com.ss.android.socialbase.downloader.impls.c();
        }
        if (bfQ == null) {
            bfQ = new com.ss.android.socialbase.downloader.impls.b();
        }
        if (bec == null) {
            bec = new com.ss.android.socialbase.downloader.impls.j();
        }
        if (y <= 0 || y > z) {
            y = z;
        }
        z();
        if (u && !z2 && !com.ss.android.socialbase.downloader.j.d.d()) {
            com.ss.android.socialbase.downloader.impls.l.cA(true).c();
        } else if (com.ss.android.socialbase.downloader.j.d.e()) {
            ExecutorService executorServiceDE = DE();
            if (executorServiceDE != null) {
                executorServiceDE.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Context contextDQ = b.DQ();
                        if (contextDQ != null) {
                            com.ss.android.socialbase.downloader.j.d.b(contextDQ);
                        }
                    }
                });
            }
        } else {
            Context contextDQ = DQ();
            if (contextDQ != null) {
                com.ss.android.socialbase.downloader.j.d.b(contextDQ);
            }
        }
        F = true;
    }

    private static void z() {
        if (bfR == null) {
            bfR = new DownloadReceiver();
        }
        if (x) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f3280a.registerReceiver(bfR, intentFilter);
            x = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized void a() {
        if (u) {
            return;
        }
        u = true;
        try {
            Intent intent = new Intent(DQ(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY");
            DQ().startService(intent);
            if (!com.ss.android.socialbase.downloader.j.d.d()) {
                com.ss.android.socialbase.downloader.impls.l.cA(true).c();
            }
        } catch (Throwable th) {
            u = false;
            th.printStackTrace();
        }
    }

    public static synchronized boolean b() {
        return u;
    }

    public static com.ss.android.socialbase.downloader.h.f Dx() {
        if (bfJ == null) {
            synchronized (b.class) {
                if (bfJ == null) {
                    bfJ = new com.ss.android.socialbase.downloader.impls.g();
                }
            }
        }
        return bfJ;
    }

    public static void a(com.ss.android.socialbase.downloader.c.k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (bfT) {
            bfT.add(kVar);
        }
    }

    public static List<com.ss.android.socialbase.downloader.c.k> d() {
        List<com.ss.android.socialbase.downloader.c.k> list;
        synchronized (bfT) {
            list = bfT;
        }
        return list;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(com.ss.android.socialbase.downloader.a.d dVar) {
        synchronized (bfW) {
            if (bfW == null) {
                return;
            }
            for (com.ss.android.socialbase.downloader.c.q qVar : bfW) {
                if (qVar != null) {
                    if (dVar == com.ss.android.socialbase.downloader.a.d.SYNC_START) {
                        qVar.a();
                    } else if (dVar == com.ss.android.socialbase.downloader.a.d.SYNC_SUCCESS) {
                        qVar.b();
                    }
                }
            }
            bfW.clear();
        }
    }

    public static com.ss.android.socialbase.downloader.h.d Dy() {
        if (bfK == null) {
            synchronized (b.class) {
                if (bfK == null) {
                    bfK = new com.ss.android.socialbase.downloader.impls.f();
                }
            }
        }
        return bfK;
    }

    public static com.ss.android.socialbase.downloader.h.e a(boolean z2, int i, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws com.ss.android.socialbase.downloader.d.a, IOException {
        com.ss.android.socialbase.downloader.h.f fVarDz;
        com.ss.android.socialbase.downloader.h.f fVarDx = Dx();
        if (fVarDx == null && !z2) {
            throw new com.ss.android.socialbase.downloader.d.a(1022, new IOException("download can't continue, because httpService not exist"));
        }
        com.ss.android.socialbase.downloader.h.e eVarA = null;
        try {
            e = null;
            eVarA = fVarDx.a(i, str, list);
        } catch (IOException e) {
            e = e;
        }
        if (z2 && eVarA == null && !(fVarDx instanceof com.ss.android.socialbase.downloader.impls.g) && (fVarDz = Dz()) != null) {
            eVarA = fVarDz.a(i, str, list);
        }
        if (eVarA != null || e == null) {
            return eVarA;
        }
        throw e;
    }

    public static com.ss.android.socialbase.downloader.h.c d(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws com.ss.android.socialbase.downloader.d.a, IOException {
        com.ss.android.socialbase.downloader.h.d dVarDA;
        com.ss.android.socialbase.downloader.h.d dVarDy = Dy();
        com.ss.android.socialbase.downloader.h.c cVarD = null;
        if (dVarDy != null) {
            try {
                cVarD = dVarDy.d(str, list);
                e = null;
            } catch (IOException e) {
                e = e;
            }
        } else {
            e = null;
        }
        if (cVarD == null && (dVarDA = DA()) != null) {
            cVarD = dVarDA.d(str, list);
        }
        if (cVarD != null || e == null) {
            return cVarD;
        }
        throw e;
    }

    public static com.ss.android.socialbase.downloader.h.f Dz() {
        if (bfL == null) {
            synchronized (b.class) {
                if (bfL == null) {
                    bfL = new com.ss.android.socialbase.downloader.impls.g();
                }
            }
        }
        return bfL;
    }

    public static com.ss.android.socialbase.downloader.h.d DA() {
        if (bfM == null) {
            synchronized (b.class) {
                if (bfM == null) {
                    bfM = new com.ss.android.socialbase.downloader.impls.f();
                }
            }
        }
        return bfM;
    }

    public static AlarmManager DB() {
        if (bfV == null) {
            synchronized (b.class) {
                if (bfV == null && f3280a != null) {
                    bfV = (AlarmManager) f3280a.getSystemService("alarm");
                }
            }
        }
        return bfV;
    }

    public static synchronized void a(m mVar) {
        if (mVar != null) {
            bfN = mVar;
            if (bfD instanceof com.ss.android.socialbase.downloader.impls.d) {
                ((com.ss.android.socialbase.downloader.impls.d) bfD).f();
            }
        }
    }

    private static void b(ExecutorService executorService) {
        if (executorService != null) {
            bfO = executorService;
        }
    }

    private static void c(ExecutorService executorService) {
        if (executorService != null) {
            bfP = executorService;
        }
    }

    private static void d(ExecutorService executorService) {
        if (executorService != null) {
            o = executorService;
        }
    }

    public static synchronized q DC() {
        return bfS;
    }

    public static ExecutorService DD() {
        if (bfO == null) {
            synchronized (b.class) {
                if (bfO == null) {
                    int iA = A();
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iA, iA, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.i.a("DownloadThreadPool-cpu-fixed", true));
                    try {
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    bfO = threadPoolExecutor;
                }
            }
        }
        return bfO;
    }

    public static ExecutorService DE() {
        if (bfP == null) {
            synchronized (b.class) {
                if (bfP == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(A, A, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.i.a("DownloadThreadPool-io-fixed", true));
                    try {
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    bfP = threadPoolExecutor;
                }
            }
        }
        return bfP;
    }

    public static ExecutorService DF() {
        if (o == null) {
            synchronized (b.class) {
                if (o == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(B, B, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.ss.android.socialbase.downloader.i.a("DownloadThreadPool-db-fixed", true));
                    try {
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    o = threadPoolExecutor;
                }
            }
        }
        return o;
    }

    public static x DG() {
        if (bfU == null) {
            synchronized (b.class) {
                if (bfU == null) {
                    x.a aVar = new x.a();
                    aVar.b(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).c(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).d(com.umeng.commonsdk.proguard.c.d, TimeUnit.MILLISECONDS).gB(true).a(new okhttp3.n(DE())).gA(true).aY(Collections.singletonList(y.HTTP_1_1));
                    bfU = aVar.aDl();
                }
            }
        }
        return bfU;
    }

    public static synchronized m DH() {
        return bfN;
    }

    private static void a(com.ss.android.socialbase.downloader.h.f fVar) {
        if (fVar != null) {
            bfJ = fVar;
        }
        D = bfJ != null;
    }

    private static void a(com.ss.android.socialbase.downloader.h.d dVar) {
        if (dVar != null) {
            bfK = dVar;
        }
    }

    public static k DI() {
        if (bfD == null) {
            synchronized (b.class) {
                if (bfD == null) {
                    bfD = new com.ss.android.socialbase.downloader.impls.d();
                }
            }
        }
        return bfD;
    }

    private static void a(k kVar) {
        if (kVar != null) {
            bfD = kVar;
        }
    }

    public static p DJ() {
        if (bfH == null) {
            synchronized (b.class) {
                if (bfH == null) {
                    bfH = new com.ss.android.socialbase.downloader.impls.h();
                }
            }
        }
        return bfH;
    }

    public static p DK() {
        if (bfI == null) {
            synchronized (b.class) {
                if (bfI == null) {
                    bfI = new com.ss.android.socialbase.downloader.impls.n();
                }
            }
        }
        return bfI;
    }

    public static l DL() {
        if (bfE == null) {
            synchronized (b.class) {
                if (bfE == null) {
                    bfE = new com.ss.android.socialbase.downloader.impls.i();
                }
            }
        }
        return bfE;
    }

    public static com.ss.android.socialbase.downloader.impls.a DM() {
        if (bfG == null) {
            synchronized (b.class) {
                if (bfG == null) {
                    bfG = new com.ss.android.socialbase.downloader.impls.e();
                }
            }
        }
        return bfG;
    }

    private static void a(l lVar) {
        if (lVar != null) {
            bfE = lVar;
        }
    }

    private static int A() {
        int i = y;
        if (i <= 0 || i > z) {
            y = z;
        }
        return y;
    }

    private static void a(int i) {
        if (i > 0) {
            y = i;
        }
    }

    public static synchronized int t() {
        return aIn;
    }

    public static i DN() {
        if (bfF == null) {
            synchronized (b.class) {
                if (bfF == null) {
                    bfF = new com.ss.android.socialbase.downloader.impls.c();
                }
            }
        }
        return bfF;
    }

    private static void b(i iVar) {
        if (iVar != null) {
            bfF = iVar;
        }
    }

    public static h DO() {
        if (bfQ == null) {
            synchronized (b.class) {
                if (bfQ == null) {
                    bfQ = new com.ss.android.socialbase.downloader.impls.b();
                }
            }
        }
        return bfQ;
    }

    private static void a(h hVar) {
        if (hVar != null) {
            bfQ = hVar;
        }
    }

    public static r DP() {
        if (bec == null) {
            synchronized (b.class) {
                if (bec == null) {
                    bec = new com.ss.android.socialbase.downloader.impls.j();
                }
            }
        }
        return bec;
    }

    public static synchronized Context DQ() {
        return f3280a;
    }

    public static synchronized void a(Context context) {
        if (context != null) {
            if (f3280a == null) {
                f3280a = context.getApplicationContext();
            }
        }
    }

    public static int s(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return 0;
        }
        return a(cVar.j(), cVar.k());
    }

    public static int a(String str, String str2) {
        l lVarDL = DL();
        if (lVarDL == null) {
            return 0;
        }
        return lVarDL.a(str, str2);
    }

    public static synchronized boolean y() {
        return D;
    }
}
