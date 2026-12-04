package com.cmcm.cmgame.f.a;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.Fragment;
import com.cmcm.cmgame.f.g;
import com.google.gson.Gson;
import com.google.gson.l;
import com.google.gson.o;
import com.google.gson.t;

/* JADX INFO: loaded from: classes.dex */
public final class b<DataBean> implements com.cmcm.cmgame.f.a.a {
    private final Class<DataBean> aDw;
    private a.b.a.b<? super Integer, ? super Exception, a.e> aOA;
    private a.b.a.a<a.e> aOB;
    private a.b.a.a<a.e> aOC;
    private a.b.a.b<? super DataBean, ? super Boolean, a.e> aOz;
    private final Handler e;
    private final Object g;

    public b(Class<DataBean> cls, Object obj) {
        a.b.b.c.i(cls, "clazz");
        a.b.b.c.i(obj, "host");
        this.aDw = cls;
        this.g = obj;
        this.e = new Handler(Looper.getMainLooper());
        Object obj2 = this.g;
        if ((obj2 instanceof Activity) || (obj2 instanceof Fragment) || (obj2 instanceof g.a)) {
            g.aOT.a(this.g, this);
        } else {
            new RuntimeException("Host just can be Activity、Fragment or NaturalLife.");
        }
    }

    @Override // com.cmcm.cmgame.f.a.a
    public void a() {
        this.e.post(new a());
    }

    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a.b.a.a aVar = b.this.aOB;
                if (aVar != null) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
    @Override // com.cmcm.cmgame.f.a.a
    public void a(String str, boolean z, a.b.a.a<a.e> aVar, a.b.a.a<String> aVar2, boolean z2) {
        a.b.b.e.a aVar3;
        a.b.b.e.b bVar;
        a.b.b.c.i(str, "responseBody");
        a.b.b.c.i(aVar, "writeCache");
        a.b.b.c.i(aVar2, "readCache");
        a.b.b.e.a aVar4 = new a.b.b.e.a();
        aVar4.dGB = true;
        a.b.b.e.b bVar2 = new a.b.b.e.b();
        bVar2.dGC = str;
        a.b.b.e.a aVar5 = new a.b.b.e.a();
        aVar5.dGB = z;
        while (aVar4.dGB) {
            aVar4.dGB = false;
            try {
                Gson gson = new Gson();
                com.cmcm.cmgame.f.b.a respCommon = ((com.cmcm.cmgame.f.b.b) gson.fromJson((String) bVar2.dGC, com.cmcm.cmgame.f.b.b.class)).getRespCommon();
                if (respCommon == null) {
                    aVar3 = aVar5;
                    bVar = bVar2;
                } else if (respCommon.getRet() == 0) {
                    if (a.b.b.c.m(this.aDw, com.cmcm.cmgame.f.b.class)) {
                        try {
                            a.b.b.e.a aVar6 = aVar5;
                            bVar = bVar2;
                            try {
                                this.e.post(new d(com.cmcm.cmgame.f.c.a(this.aDw), this, aVar5, gson, bVar2, aVar, z2, aVar2, aVar4));
                                aVar3 = aVar6;
                            } catch (Exception e2) {
                                e = e2;
                                aVar3 = aVar6;
                                if (!(e instanceof o)) {
                                    a(-104, e);
                                } else {
                                    a(-100, e);
                                }
                                aVar5 = aVar3;
                                bVar2 = bVar;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            bVar = bVar2;
                            aVar3 = aVar5;
                        }
                    } else {
                        a.b.b.e.a aVar7 = aVar5;
                        bVar = bVar2;
                        this.e.post(new e(gson.fromJson((String) bVar.dGC, (Class) this.aDw), this, aVar7, gson, bVar, aVar, z2, aVar2, aVar4));
                        aVar3 = aVar7;
                    }
                    try {
                        if (!aVar3.dGB) {
                            aVar.invoke();
                        }
                    } catch (Exception e4) {
                        e = e4;
                        if (!(e instanceof o)) {
                            a(-104, e);
                        } else {
                            a(-100, e);
                        }
                    }
                } else {
                    aVar3 = aVar5;
                    bVar = bVar2;
                    if (z2 && a.a.a.d(com.cmcm.cmgame.f.d.aON.yo(), respCommon.getRet())) {
                        bVar.dGC = aVar2.invoke();
                        if (((String) bVar.dGC).length() > 0) {
                            try {
                                aVar3.dGB = true;
                                aVar4.dGB = true;
                            } catch (Exception e5) {
                                e = e5;
                                if (!(e instanceof o) || (e instanceof l) || (e instanceof t)) {
                                    a(-104, e);
                                } else {
                                    a(-100, e);
                                }
                            }
                        }
                    } else {
                        a(respCommon.getRet(), new Exception(respCommon.getMsg()));
                    }
                }
            } catch (Exception e6) {
                e = e6;
                aVar3 = aVar5;
                bVar = bVar2;
            }
            aVar5 = aVar3;
            bVar2 = bVar;
        }
    }

    static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2570a;
        final /* synthetic */ b aOF;
        final /* synthetic */ a.b.b.e.a aOG;
        final /* synthetic */ Gson aOH;
        final /* synthetic */ a.b.b.e.b aOI;
        final /* synthetic */ a.b.a.a aOJ;
        final /* synthetic */ a.b.a.a aOK;
        final /* synthetic */ a.b.b.e.a aOL;
        final /* synthetic */ boolean g;

        d(Object obj, b bVar, a.b.b.e.a aVar, Gson gson, a.b.b.e.b bVar2, a.b.a.a aVar2, boolean z, a.b.a.a aVar3, a.b.b.e.a aVar4) {
            this.f2570a = obj;
            this.aOF = bVar;
            this.aOG = aVar;
            this.aOH = gson;
            this.aOI = bVar2;
            this.aOJ = aVar2;
            this.g = z;
            this.aOK = aVar3;
            this.aOL = aVar4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a.b.a.b bVar = this.aOF.aOz;
                if (bVar != null) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2571a;
        final /* synthetic */ b aOF;
        final /* synthetic */ a.b.b.e.a aOG;
        final /* synthetic */ Gson aOH;
        final /* synthetic */ a.b.b.e.b aOI;
        final /* synthetic */ a.b.a.a aOJ;
        final /* synthetic */ a.b.a.a aOK;
        final /* synthetic */ a.b.b.e.a aOL;
        final /* synthetic */ boolean g;

        e(Object obj, b bVar, a.b.b.e.a aVar, Gson gson, a.b.b.e.b bVar2, a.b.a.a aVar2, boolean z, a.b.a.a aVar3, a.b.b.e.a aVar4) {
            this.f2571a = obj;
            this.aOF = bVar;
            this.aOG = aVar;
            this.aOH = gson;
            this.aOI = bVar2;
            this.aOJ = aVar2;
            this.g = z;
            this.aOK = aVar3;
            this.aOL = aVar4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a.b.a.b bVar = this.aOF.aOz;
                if (bVar != null) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.cmcm.cmgame.f.a.a
    public void a(int i, Exception exc) {
        a.b.b.c.i(exc, "exception");
        this.e.post(new RunnableC0092b(i, exc));
    }

    /* JADX INFO: renamed from: com.cmcm.cmgame.f.a.b$b, reason: collision with other inner class name */
    static final class RunnableC0092b implements Runnable {
        final /* synthetic */ Exception aOE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2569b;

        RunnableC0092b(int i, Exception exc) {
            this.f2569b = i;
            this.aOE = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                a.b.a.b bVar = b.this.aOA;
                if (bVar != null) {
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.cmcm.cmgame.f.a.a
    public void b() {
        this.e.post(new c());
    }

    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                try {
                    a.b.a.a aVar = b.this.aOC;
                    if (aVar != null) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                g.aOT.b(b.this.g, b.this);
            }
        }
    }

    @Override // com.cmcm.cmgame.f.a.a
    public void c() {
        com.cmcm.cmgame.e.a.f fVar = (a.b.a.b<? super DataBean, ? super Boolean, a.e>) ((a.b.a.b) null);
        this.aOz = fVar;
        this.aOA = fVar;
        a.b.a.a<a.e> aVar = (a.b.a.a) null;
        this.aOB = aVar;
        this.aOC = aVar;
    }

    public final b<DataBean> a(a.b.a.b<? super DataBean, ? super Boolean, a.e> bVar) {
        a.b.b.c.i(bVar, "listener");
        this.aOz = bVar;
        return this;
    }

    public final b<DataBean> b(a.b.a.b<? super Integer, ? super Exception, a.e> bVar) {
        a.b.b.c.i(bVar, "listener");
        this.aOA = bVar;
        return this;
    }
}
