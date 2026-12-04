package com.ss.android.socialbase.downloader.i;

import android.annotation.SuppressLint;
import android.os.Process;
import com.ss.android.socialbase.downloader.downloader.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3304a = "b";
    private com.ss.android.socialbase.downloader.f.b bgb;
    private final com.ss.android.socialbase.downloader.f.d bgk;
    private com.ss.android.socialbase.downloader.f.b bhi;
    private com.ss.android.socialbase.downloader.downloader.d bhj;
    private com.ss.android.socialbase.downloader.f.c bhk;
    private final e bhl;
    private com.ss.android.socialbase.downloader.h.e bhm;
    private k bhn;
    private volatile boolean j;
    private volatile boolean k;
    private boolean l;

    public b(com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.f.d dVar, e eVar) {
        this.l = false;
        this.bgb = bVar;
        this.bgk = dVar;
        if (dVar != null) {
            this.bhk = dVar.Ed();
        }
        this.bhl = eVar;
        this.bhn = com.ss.android.socialbase.downloader.downloader.b.DI();
        this.bgb.a(this);
    }

    public b(com.ss.android.socialbase.downloader.f.b bVar, com.ss.android.socialbase.downloader.f.d dVar, com.ss.android.socialbase.downloader.h.e eVar, e eVar2) {
        this(bVar, dVar, eVar2);
        this.bhm = eVar;
    }

    private String c() {
        return this.bhk.Ev();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    @SuppressLint({"DefaultLocale"})
    public void run() {
        Process.setThreadPriority(10);
        this.bhi = this.bgb;
        while (true) {
            try {
                this.bhi.a(this);
                if (!d(this.bhi)) {
                    this.bhi.a(false);
                    break;
                }
                this.bhi.a(false);
                if (e()) {
                    break;
                }
                this.bhi = this.bhl.hy(this.bhi.t());
                if (e() || this.bhi == null) {
                    break;
                }
                try {
                    Thread.sleep(50L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                com.ss.android.socialbase.downloader.f.b bVar = this.bhi;
                if (bVar != null) {
                    bVar.a(false);
                }
                d();
                this.bhl.a(this);
                throw th2;
            }
        }
        com.ss.android.socialbase.downloader.f.b bVar2 = this.bhi;
        if (bVar2 != null) {
            bVar2.a(false);
        }
        d();
        this.bhl.a(this);
    }

    public void a(long j, long j2) {
        com.ss.android.socialbase.downloader.downloader.d dVar = this.bhj;
        if (dVar == null) {
            return;
        }
        dVar.a(j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:123:0x0197 A[Catch: Throwable -> 0x01b2, a -> 0x01b4, all -> 0x01b6, TRY_LEAVE, TryCatch #2 {a -> 0x01b4, blocks: (B:84:0x0101, B:86:0x0105, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1), top: B:192:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x01e5 A[Catch: all -> 0x01b6, TRY_ENTER, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x01f4 A[Catch: all -> 0x01b6, TRY_ENTER, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x01fc A[Catch: all -> 0x01b6, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x020c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x020e A[Catch: all -> 0x01b6, TRY_ENTER, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0212 A[Catch: all -> 0x01b6, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0229  */
    /* JADX WARN: Code duplicated, block: B:182:0x0239 A[Catch: all -> 0x01b6, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:? A[ADDED_TO_REGION, Catch: Throwable -> 0x01b2, a -> 0x01b4, all -> 0x01b6, REMOVE, SYNTHETIC, TRY_LEAVE, TryCatch #2 {a -> 0x01b4, blocks: (B:84:0x0101, B:86:0x0105, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1), top: B:192:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105 A[Catch: Throwable -> 0x01b2, a -> 0x01b4, all -> 0x01b6, TRY_LEAVE, TryCatch #2 {a -> 0x01b4, blocks: (B:84:0x0101, B:86:0x0105, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1), top: B:192:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116 A[Catch: Throwable -> 0x012d, a -> 0x0134, all -> 0x01b6, TryCatch #14 {all -> 0x01b6, blocks: (B:22:0x004a, B:26:0x0054, B:30:0x005f, B:48:0x00a5, B:50:0x00a9, B:52:0x00ad, B:56:0x00b9, B:59:0x00c2, B:79:0x00f5, B:84:0x0101, B:86:0x0105, B:88:0x0109, B:91:0x0116, B:92:0x012c, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:106:0x016a, B:154:0x01da, B:158:0x01e5, B:160:0x01eb, B:163:0x01f4, B:165:0x01fc, B:167:0x0202, B:171:0x020e, B:173:0x0212, B:178:0x022b, B:182:0x0239, B:174:0x0220, B:184:0x0244, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:141:0x01bb, B:145:0x01c6, B:148:0x01cd, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1, B:68:0x00d9, B:70:0x00dd, B:72:0x00e1, B:75:0x00eb), top: B:193:0x004a, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0145 A[Catch: Throwable -> 0x01b2, a -> 0x01b4, all -> 0x01b6, TryCatch #2 {a -> 0x01b4, blocks: (B:84:0x0101, B:86:0x0105, B:97:0x0136, B:99:0x0145, B:103:0x0151, B:105:0x015b, B:94:0x012e, B:96:0x0135, B:111:0x0178, B:112:0x0186, B:121:0x0193, B:123:0x0197, B:125:0x019b, B:128:0x01a5, B:131:0x01ae, B:132:0x01b1), top: B:192:0x0101 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean d(com.ss.android.socialbase.downloader.f.b bVar) {
        com.ss.android.socialbase.downloader.f.b bVarEq;
        boolean z;
        boolean z2;
        long j;
        int i;
        int i2;
        Throwable th;
        int iB;
        long jCb;
        long j2;
        while (true) {
            if (!bVar.e() || !bVar.g() || (bVarEq = bVar.Eq()) == null || bVarEq.t() != bVar.t()) {
                bVarEq = null;
            }
            if (bVarEq != null && bVarEq.j()) {
                return true;
            }
            long jO = bVar.o();
            long jQ = bVar.q();
            long jO2 = bVar.o();
            if (bVarEq != null) {
                jO2 = bVarEq.o();
                jO = bVarEq.o();
                jQ = bVarEq.q();
            }
            try {
                try {
                    try {
                        if (e()) {
                            d();
                            return false;
                        }
                        String strC = c();
                        this.l = this.bhm != null;
                        bVar.b(this.l);
                        try {
                            try {
                                if (this.l) {
                                    i = 200;
                                } else {
                                    try {
                                        i = 200;
                                        try {
                                            this.bhm = com.ss.android.socialbase.downloader.downloader.b.a(this.bhk.o(), this.bhk.C(), strC, com.ss.android.socialbase.downloader.j.d.a(this.bhk.Eu(), this.bhk.T(), jO, jQ));
                                        } catch (com.ss.android.socialbase.downloader.d.a e) {
                                            e = e;
                                            i2 = 300;
                                            try {
                                                throw e;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                th = th;
                                                if (this.bhm != null) {
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            th = th;
                                            i2 = 300;
                                            if (this.bhm != null) {
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        i = 200;
                                    }
                                }
                                if (this.bhm != null && this.bhl != null) {
                                    try {
                                        int iB2 = this.bhm.b();
                                        if (iB2 < i || iB2 >= 300) {
                                            this.bhl.a(this.bhm);
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th.printStackTrace();
                                    }
                                }
                            } catch (Throwable th6) {
                                i = 200;
                                i2 = 300;
                                th = th6;
                            }
                        } catch (com.ss.android.socialbase.downloader.d.a e2) {
                            e = e2;
                            i = 200;
                        } catch (Throwable th7) {
                            th = th7;
                            i = 200;
                        }
                        if (e()) {
                            d();
                            return false;
                        }
                        z = false;
                        if (this.bhm != null) {
                            throw new com.ss.android.socialbase.downloader.d.a(1022, new IOException("download can't continue, chunk connection is null"));
                        }
                        if (!this.l) {
                            iB = this.bhm.b();
                            if (com.ss.android.socialbase.downloader.j.d.c(iB)) {
                                throw new com.ss.android.socialbase.downloader.d.a(1002, String.format("Http response error , code is : %s ", String.valueOf(iB)));
                            }
                        }
                        this.bhj = new com.ss.android.socialbase.downloader.downloader.d(this.bhk, this.bhm, bVar, this.bhl);
                        if (bVarEq != null) {
                            jCb = bVarEq.cb(false);
                            if (jQ != 0 || jQ < jO) {
                                j2 = jCb;
                            } else {
                                j2 = (jQ - jO) + 1;
                            }
                            this.bhj.a(bVarEq.o(), bVarEq.q(), j2);
                        }
                        this.bhj.d();
                        d();
                        return true;
                    } catch (com.ss.android.socialbase.downloader.d.a e3) {
                        e = e3;
                        z = false;
                    }
                } catch (Throwable th8) {
                    d();
                    throw th8;
                }
            } catch (Throwable th9) {
                th = th9;
                z = false;
            }
            d();
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.b bVar, long j) {
        com.ss.android.socialbase.downloader.f.b bVarEq = bVar.e() ? bVar.Eq() : bVar;
        if (bVarEq != null) {
            if (bVarEq.i()) {
                this.bhn.a(bVarEq.l(), bVarEq.b(), j);
            }
            bVarEq.b(j);
            this.bhn.a(bVarEq.l(), bVarEq.t(), bVarEq.b(), j);
            return;
        }
        if (bVar.e()) {
            this.bhn.a(bVar.l(), bVar.t(), j);
        }
    }

    private void d() {
        com.ss.android.socialbase.downloader.h.e eVar = this.bhm;
        if (eVar != null) {
            eVar.d();
            this.bhm = null;
        }
    }

    private boolean e() {
        return this.j || this.k;
    }

    public void a() {
        this.j = true;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.bhj;
        if (dVar != null) {
            dVar.b();
        }
    }

    public void b() {
        this.k = true;
        com.ss.android.socialbase.downloader.downloader.d dVar = this.bhj;
        if (dVar != null) {
            dVar.c();
        }
    }
}
