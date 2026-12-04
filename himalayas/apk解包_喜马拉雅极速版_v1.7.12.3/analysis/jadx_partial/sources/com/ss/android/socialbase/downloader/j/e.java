package com.ss.android.socialbase.downloader.j;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.a.h;
import com.ss.android.socialbase.downloader.c.aa;
import com.ss.android.socialbase.downloader.c.ab;
import com.ss.android.socialbase.downloader.c.ac;
import com.ss.android.socialbase.downloader.c.ad;
import com.ss.android.socialbase.downloader.c.ae;
import com.ss.android.socialbase.downloader.c.af;
import com.ss.android.socialbase.downloader.c.ag;
import com.ss.android.socialbase.downloader.c.g;
import com.ss.android.socialbase.downloader.c.i;
import com.ss.android.socialbase.downloader.c.j;
import com.ss.android.socialbase.downloader.c.k;
import com.ss.android.socialbase.downloader.c.m;
import com.ss.android.socialbase.downloader.c.n;
import com.ss.android.socialbase.downloader.c.o;
import com.ss.android.socialbase.downloader.c.s;
import com.ss.android.socialbase.downloader.c.t;
import com.ss.android.socialbase.downloader.c.u;
import com.ss.android.socialbase.downloader.c.v;
import com.ss.android.socialbase.downloader.c.w;
import com.ss.android.socialbase.downloader.c.x;
import com.ss.android.socialbase.downloader.c.y;
import com.ss.android.socialbase.downloader.c.z;
import com.ss.android.socialbase.downloader.downloader.r;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Handler f3325a = new Handler(Looper.getMainLooper());

    public static com.ss.android.socialbase.downloader.f.a e(final com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.f.a.AbstractBinderC0148a() { // from class: com.ss.android.socialbase.downloader.j.e.1
            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.f.c Ed() throws RemoteException {
                return dVar.Ed();
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.c.e Ee() throws RemoteException {
                return e.d(dVar.Fv());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public i hn(int i) throws RemoteException {
                return e.a(dVar.d(d.hF(i)), i != h.SUB.ordinal());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public int a(int i) throws RemoteException {
                return dVar.c(d.hF(i));
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public i bj(int i, int i2) throws RemoteException {
                return e.a(dVar.a(d.hF(i), i2), i != h.SUB.ordinal());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public y Ef() throws RemoteException {
                return e.c(dVar.Fz());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public ab Eg() throws RemoteException {
                return e.b(dVar.FA());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.c.h Eh() throws RemoteException {
                return e.b(dVar.Fs());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public com.ss.android.socialbase.downloader.c.f Ei() throws RemoteException {
                return e.b(dVar.Ft());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public j Em() throws RemoteException {
                return e.b(dVar.Fu());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public s Ej() throws RemoteException {
                return e.b(dVar.Fx());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public ad Ek() throws RemoteException {
                return e.b(dVar.Fw());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public n El() throws RemoteException {
                return e.b(dVar.Fy());
            }

            @Override // com.ss.android.socialbase.downloader.f.a
            public g En() throws RemoteException {
                return e.c(dVar.FB());
            }
        };
    }

    public static i a(final ac acVar, final boolean z) {
        if (acVar == null) {
            return null;
        }
        return new i.a() { // from class: com.ss.android.socialbase.downloader.j.e.4
            @Override // com.ss.android.socialbase.downloader.c.i
            public int a() throws RemoteException {
                return acVar.hashCode();
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void a(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.a(cVar);
                        }
                    });
                } else {
                    acVar.a(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void b(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.6
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.b(cVar);
                        }
                    });
                } else {
                    acVar.b(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void h(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.7
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.h(cVar);
                        }
                    });
                } else {
                    acVar.h(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void i(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.8
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.i(cVar);
                        }
                    });
                } else {
                    acVar.i(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void j(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.9
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.j(cVar);
                        }
                    });
                } else {
                    acVar.j(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void a(final com.ss.android.socialbase.downloader.f.c cVar, final com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.10
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.a(cVar, aVar);
                        }
                    });
                } else {
                    acVar.a(cVar, aVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void k(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.11
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.k(cVar);
                        }
                    });
                } else {
                    acVar.k(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void o(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.o(cVar);
                        }
                    });
                } else {
                    acVar.o(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void p(final com.ss.android.socialbase.downloader.f.c cVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.3
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.p(cVar);
                        }
                    });
                } else {
                    acVar.p(cVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void b(final com.ss.android.socialbase.downloader.f.c cVar, final com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.4
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.b(cVar, aVar);
                        }
                    });
                } else {
                    acVar.b(cVar, aVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.i
            public void c(final com.ss.android.socialbase.downloader.f.c cVar, final com.ss.android.socialbase.downloader.d.a aVar) throws RemoteException {
                if (z) {
                    e.f3325a.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.j.e.4.5
                        @Override // java.lang.Runnable
                        public void run() {
                            acVar.c(cVar, aVar);
                        }
                    });
                } else {
                    acVar.c(cVar, aVar);
                }
            }
        };
    }

    public static y c(final ag agVar) {
        if (agVar == null) {
            return null;
        }
        return new y.a() { // from class: com.ss.android.socialbase.downloader.j.e.16
            @Override // com.ss.android.socialbase.downloader.c.y
            public void a(int i, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) throws RemoteException {
                agVar.a(i, cVar, str, str2);
            }

            @Override // com.ss.android.socialbase.downloader.c.y
            public boolean a(boolean z) throws RemoteException {
                return agVar.a(z);
            }

            @Override // com.ss.android.socialbase.downloader.c.y
            public String a() throws RemoteException {
                return agVar.a();
            }
        };
    }

    public static ab b(final com.ss.android.socialbase.downloader.c.c cVar) {
        if (cVar == null) {
            return null;
        }
        return new ab.a() { // from class: com.ss.android.socialbase.downloader.j.e.17
            @Override // com.ss.android.socialbase.downloader.c.ab
            public boolean c(com.ss.android.socialbase.downloader.f.c cVar2) throws RemoteException {
                return cVar.c(cVar2);
            }

            @Override // com.ss.android.socialbase.downloader.c.ab
            public boolean d(com.ss.android.socialbase.downloader.f.c cVar2) throws RemoteException {
                return cVar.d(cVar2);
            }
        };
    }

    public static ad b(final r rVar) {
        if (rVar == null) {
            return null;
        }
        return new ad.a() { // from class: com.ss.android.socialbase.downloader.j.e.18
            @Override // com.ss.android.socialbase.downloader.c.ad
            public long bi(int i, int i2) throws RemoteException {
                return rVar.bi(i, i2);
            }
        };
    }

    public static s b(final z zVar) {
        if (zVar == null) {
            return null;
        }
        return new s.a() { // from class: com.ss.android.socialbase.downloader.j.e.19
            @Override // com.ss.android.socialbase.downloader.c.s
            public boolean a(com.ss.android.socialbase.downloader.c.r rVar) throws RemoteException {
                return zVar.a(e.b(rVar));
            }
        };
    }

    public static g c(final w wVar) {
        if (wVar == null) {
            return null;
        }
        return new g.a() { // from class: com.ss.android.socialbase.downloader.j.e.20
            @Override // com.ss.android.socialbase.downloader.c.g
            public Uri a(String str, String str2) throws RemoteException {
                return wVar.a(str, str2);
            }
        };
    }

    public static x b(final com.ss.android.socialbase.downloader.c.r rVar) {
        if (rVar == null) {
            return null;
        }
        return new x() { // from class: com.ss.android.socialbase.downloader.j.e.21
            @Override // com.ss.android.socialbase.downloader.c.x
            public void a(List<String> list) {
                try {
                    rVar.a(list);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.x
            public boolean a() {
                try {
                    return rVar.a();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static n b(final v vVar) {
        if (vVar == null) {
            return null;
        }
        return new n.a() { // from class: com.ss.android.socialbase.downloader.j.e.22
            @Override // com.ss.android.socialbase.downloader.c.n
            public boolean a(long j, long j2, m mVar) throws RemoteException {
                return vVar.a(j, j2, e.a(mVar));
            }
        };
    }

    public static u a(final m mVar) {
        if (mVar == null) {
            return null;
        }
        return new u() { // from class: com.ss.android.socialbase.downloader.j.e.12
            @Override // com.ss.android.socialbase.downloader.c.u
            public void a() {
                try {
                    mVar.a();
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.c.f b(final t tVar) {
        if (tVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.c.f.a() { // from class: com.ss.android.socialbase.downloader.j.e.23
            @Override // com.ss.android.socialbase.downloader.c.f
            public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) throws RemoteException {
                tVar.a(cVar, aVar, i);
            }
        };
    }

    public static j b(final ae aeVar) {
        if (aeVar == null) {
            return null;
        }
        return new j.a() { // from class: com.ss.android.socialbase.downloader.j.e.24
            @Override // com.ss.android.socialbase.downloader.c.j
            public void a(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    aeVar.a(new JSONObject(str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.j
            public String a() throws RemoteException {
                return aeVar.b();
            }

            @Override // com.ss.android.socialbase.downloader.c.j
            public int[] Dw() throws RemoteException {
                ae aeVar2 = aeVar;
                if (aeVar2 instanceof o) {
                    return ((o) aeVar2).yo();
                }
                return null;
            }
        };
    }

    public static com.ss.android.socialbase.downloader.c.e d(final com.ss.android.socialbase.downloader.downloader.i iVar) {
        if (iVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.c.e.a() { // from class: com.ss.android.socialbase.downloader.j.e.25
            @Override // com.ss.android.socialbase.downloader.c.e
            public int a(long j) throws RemoteException {
                return iVar.a(j);
            }
        };
    }

    public static com.ss.android.socialbase.downloader.c.h b(final aa aaVar) {
        if (aaVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.c.h.a() { // from class: com.ss.android.socialbase.downloader.j.e.26
            @Override // com.ss.android.socialbase.downloader.c.h
            public boolean a() throws RemoteException {
                return aaVar.a();
            }
        };
    }

    public static com.ss.android.socialbase.downloader.f.d b(com.ss.android.socialbase.downloader.f.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            com.ss.android.socialbase.downloader.f.d dVar = new com.ss.android.socialbase.downloader.f.d(aVar.Ed());
            dVar.c(a(aVar.Ee())).a(a(aVar.Ef())).a(a(aVar.Eh())).a(a(aVar.Ei())).a(a(aVar.Em())).a(a(aVar.Ej())).a(a(aVar.El())).b(a(aVar.En())).a(a(aVar.Eg())).a(a(aVar.Ek()));
            i iVarHn = aVar.hn(h.MAIN.ordinal());
            if (iVarHn != null) {
                dVar.b(iVarHn.hashCode(), a(iVarHn));
            }
            i iVarHn2 = aVar.hn(h.SUB.ordinal());
            if (iVarHn2 != null) {
                dVar.c(iVarHn2.hashCode(), a(iVarHn2));
            }
            i iVarHn3 = aVar.hn(h.NOTIFICATION.ordinal());
            if (iVarHn3 != null) {
                dVar.d(iVarHn3.hashCode(), a(iVarHn3));
            }
            a(dVar, aVar, h.MAIN);
            a(dVar, aVar, h.SUB);
            a(dVar, aVar, h.NOTIFICATION);
            return dVar;
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void a(com.ss.android.socialbase.downloader.f.d dVar, com.ss.android.socialbase.downloader.f.a aVar, h hVar) throws RemoteException {
        SparseArray<ac> sparseArray = new SparseArray<>();
        for (int i = 0; i < aVar.a(hVar.ordinal()); i++) {
            i iVarBj = aVar.bj(hVar.ordinal(), i);
            if (iVarBj != null) {
                sparseArray.put(iVarBj.a(), a(iVarBj));
            }
        }
        dVar.a(sparseArray, hVar);
    }

    public static ag a(final y yVar) {
        if (yVar == null) {
            return null;
        }
        return new ag() { // from class: com.ss.android.socialbase.downloader.j.e.27
            @Override // com.ss.android.socialbase.downloader.c.ag
            public void a(int i, com.ss.android.socialbase.downloader.f.c cVar, String str, String str2) {
                try {
                    yVar.a(i, cVar, str, str2);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ag
            public boolean a(boolean z) {
                try {
                    return yVar.a(z);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ag
            public String a() {
                try {
                    return yVar.a();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.c.c a(final ab abVar) {
        if (abVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.c.c() { // from class: com.ss.android.socialbase.downloader.j.e.28
            @Override // com.ss.android.socialbase.downloader.c.c
            public boolean c(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    return abVar.c(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.c
            public boolean d(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    return abVar.d(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.downloader.i a(final com.ss.android.socialbase.downloader.c.e eVar) {
        if (eVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.downloader.i() { // from class: com.ss.android.socialbase.downloader.j.e.29
            @Override // com.ss.android.socialbase.downloader.downloader.i
            public int a(long j) {
                try {
                    return eVar.a(j);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        };
    }

    public static t a(final com.ss.android.socialbase.downloader.c.f fVar) {
        if (fVar == null) {
            return null;
        }
        return new t() { // from class: com.ss.android.socialbase.downloader.j.e.2
            @Override // com.ss.android.socialbase.downloader.c.t
            public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, int i) {
                if (cVar == null) {
                    return;
                }
                try {
                    fVar.a(cVar, aVar, i);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static ae a(final j jVar) {
        if (jVar == null) {
            return null;
        }
        return new o() { // from class: com.ss.android.socialbase.downloader.j.e.3
            @Override // com.ss.android.socialbase.downloader.c.ae
            public void a(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    jVar.a(jSONObject.toString());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ae
            public String b() {
                try {
                    return jVar.a();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return "";
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.o
            public int[] yo() {
                try {
                    return jVar.Dw();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static z a(final s sVar) {
        if (sVar == null) {
            return null;
        }
        return new z() { // from class: com.ss.android.socialbase.downloader.j.e.5
            @Override // com.ss.android.socialbase.downloader.c.z
            public boolean a(x xVar) {
                try {
                    return sVar.a(e.b(xVar));
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.c.r b(final x xVar) {
        if (xVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.c.r.a() { // from class: com.ss.android.socialbase.downloader.j.e.6
            @Override // com.ss.android.socialbase.downloader.c.r
            public void a(List<String> list) {
                xVar.a(list);
            }

            @Override // com.ss.android.socialbase.downloader.c.r
            public boolean a() {
                return xVar.a();
            }
        };
    }

    public static af b(final k kVar) {
        if (kVar == null) {
            return null;
        }
        return new af.a() { // from class: com.ss.android.socialbase.downloader.j.e.7
            @Override // com.ss.android.socialbase.downloader.c.af
            public void a(int i, int i2) {
                kVar.a(i, i2);
            }
        };
    }

    public static k b(final af afVar) {
        if (afVar == null) {
            return null;
        }
        return new k() { // from class: com.ss.android.socialbase.downloader.j.e.8
            @Override // com.ss.android.socialbase.downloader.c.k
            public void a(int i, int i2) {
                try {
                    afVar.a(i, i2);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static v a(final n nVar) {
        if (nVar == null) {
            return null;
        }
        return new v() { // from class: com.ss.android.socialbase.downloader.j.e.9
            @Override // com.ss.android.socialbase.downloader.c.v
            public boolean a(long j, long j2, u uVar) {
                try {
                    return nVar.a(j, j2, e.a(uVar));
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static m a(final u uVar) {
        if (uVar == null) {
            return null;
        }
        return new m.a() { // from class: com.ss.android.socialbase.downloader.j.e.10
            @Override // com.ss.android.socialbase.downloader.c.m
            public void a() throws RemoteException {
                uVar.a();
            }
        };
    }

    public static r a(final ad adVar) {
        if (adVar == null) {
            return null;
        }
        return new r() { // from class: com.ss.android.socialbase.downloader.j.e.11
            @Override // com.ss.android.socialbase.downloader.downloader.r
            public long bi(int i, int i2) {
                try {
                    return adVar.bi(i, i2);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return 0L;
                }
            }
        };
    }

    public static aa a(final com.ss.android.socialbase.downloader.c.h hVar) {
        if (hVar == null) {
            return null;
        }
        return new aa() { // from class: com.ss.android.socialbase.downloader.j.e.13
            @Override // com.ss.android.socialbase.downloader.c.aa
            public boolean a() {
                try {
                    return hVar.a();
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        };
    }

    public static w a(final g gVar) {
        if (gVar == null) {
            return null;
        }
        return new w() { // from class: com.ss.android.socialbase.downloader.j.e.14
            @Override // com.ss.android.socialbase.downloader.c.w
            public Uri a(String str, String str2) {
                try {
                    return gVar.a(str, str2);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        };
    }

    public static ac a(final i iVar) {
        if (iVar == null) {
            return null;
        }
        return new ac() { // from class: com.ss.android.socialbase.downloader.j.e.15
            @Override // com.ss.android.socialbase.downloader.c.ac
            public void a(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.a(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void b(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.b(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void h(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.h(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void i(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.i(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void j(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.j(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                try {
                    iVar.a(cVar, aVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void k(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.k(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void o(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.o(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void p(com.ss.android.socialbase.downloader.f.c cVar) {
                try {
                    iVar.p(cVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void b(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                try {
                    iVar.b(cVar, aVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ss.android.socialbase.downloader.c.ac
            public void c(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                try {
                    iVar.c(cVar, aVar);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
    }
}
