package com.tencent.a.b.a;

import com.tencent.a.a.a.b;
import com.tencent.a.a.a.d;
import com.tencent.a.a.a.e;
import com.tencent.a.a.a.f;
import com.tencent.a.a.a.g;
import com.tencent.a.a.a.h;
import com.tencent.a.a.a.i;
import com.tencent.a.a.a.l;
import com.tencent.a.a.a.o;
import com.tencent.a.a.a.q;
import com.tencent.a.a.a.s;
import com.tencent.a.a.a.u;
import com.tencent.a.a.a.v;
import com.tencent.a.a.a.w;
import com.tencent.a.b.a.a.a.j;
import com.tencent.a.b.a.a.a.k;
import com.tencent.a.b.a.a.a.m;
import com.tencent.a.b.a.a.a.n;
import com.tencent.a.b.a.a.a.p;
import com.tencent.a.b.a.c.c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private final i bmT;
    private final i bmU;
    private final com.tencent.a.b.a.b.a bmV;
    private final c bmW;
    private com.tencent.a.b.a.a.a.i<u> bmX;
    private com.tencent.a.b.a.a.a.i<Integer> bmY;
    private com.tencent.a.b.a.a.a.i<s> bmZ;
    private com.tencent.a.b.a.a.a.i<o> bna;
    private com.tencent.a.b.a.a.a.i<q> bnb;
    private com.tencent.a.b.a.a.a.i<f> bnc;
    private com.tencent.a.b.a.a.a.i<w> bnd;
    private com.tencent.a.b.a.a.a.i<com.tencent.a.a.a.c> bne;
    private com.tencent.a.b.a.a.a.i<b> bnf;
    private com.tencent.a.b.a.a.a.i<e> bng;
    private com.tencent.a.b.a.a.a.i<g> bnh;
    private com.tencent.a.b.a.a.a.i<h> bni;
    private com.tencent.a.b.a.a.a.i<com.tencent.a.a.a.a> bnj;
    private com.tencent.a.b.a.a.a.i<l> bnk;
    private com.tencent.a.b.a.a.a.i<d> bnl;

    public a(InputStream inputStream, InputStream inputStream2) throws IOException {
        this(new i(inputStream), new com.tencent.a.b.a.b.a(inputStream2));
    }

    public a(i iVar, com.tencent.a.b.a.b.a aVar) {
        this.bmT = iVar;
        this.bmV = aVar;
        this.bmU = new i(aVar.GT());
        this.bmW = new c();
    }

    public void c(OutputStream outputStream) throws IOException {
        byte[] bArrCB = this.bmT.cB(false);
        if (bArrCB == null) {
            throw new IOException("failed to compute old dex's signature.");
        }
        com.tencent.a.b.a.b.a aVar = this.bmV;
        if (aVar == null) {
            throw new IllegalArgumentException("patch file is null.");
        }
        byte[] bArrGS = aVar.GS();
        if (com.tencent.a.a.a.b.c.d(bArrCB, bArrGS) != 0) {
            throw new IOException(String.format("old dex signature mismatch! expected: %s, actual: %s", Arrays.toString(bArrCB), Arrays.toString(bArrGS)));
        }
        v vVarGe = this.bmU.Ge();
        vVarGe.blU.bmv = 0;
        vVarGe.blU.size = 1;
        vVarGe.bmb.size = 1;
        vVarGe.blV.bmv = this.bmV.GU();
        vVarGe.blW.bmv = this.bmV.GV();
        vVarGe.bmc.bmv = this.bmV.Hb();
        vVarGe.blX.bmv = this.bmV.GW();
        vVarGe.blY.bmv = this.bmV.GX();
        vVarGe.blZ.bmv = this.bmV.GY();
        vVarGe.bma.bmv = this.bmV.GZ();
        vVarGe.bmb.bmv = this.bmV.Ha();
        vVarGe.bmh.bmv = this.bmV.Hg();
        vVarGe.bmj.bmv = this.bmV.Hi();
        vVarGe.bme.bmv = this.bmV.Hd();
        vVarGe.bmd.bmv = this.bmV.Hc();
        vVarGe.bml.bmv = this.bmV.Hk();
        vVarGe.bmk.bmv = this.bmV.Hj();
        vVarGe.bmi.bmv = this.bmV.Hh();
        vVarGe.bmg.bmv = this.bmV.Hf();
        vVarGe.bmf.bmv = this.bmV.He();
        vVarGe.bmo = this.bmV.GT();
        Arrays.sort(vVarGe.bmm);
        vVarGe.GG();
        this.bmX = new n(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bmY = new com.tencent.a.b.a.a.a.o(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bmZ = new com.tencent.a.b.a.a.a.l(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bna = new j(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnb = new k(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnc = new com.tencent.a.b.a.a.a.f(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnd = new p(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bne = new com.tencent.a.b.a.a.a.b(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnf = new com.tencent.a.b.a.a.a.c(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bng = new com.tencent.a.b.a.a.a.e(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnh = new com.tencent.a.b.a.a.a.g(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bni = new com.tencent.a.b.a.a.a.h(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnj = new com.tencent.a.b.a.a.a.a(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnk = new m(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bnl = new com.tencent.a.b.a.a.a.d(this.bmV, this.bmT, this.bmU, this.bmW);
        this.bmX.execute();
        this.bmY.execute();
        this.bnd.execute();
        this.bmZ.execute();
        this.bna.execute();
        this.bnb.execute();
        this.bnj.execute();
        this.bnf.execute();
        this.bne.execute();
        this.bnl.execute();
        this.bni.execute();
        this.bnh.execute();
        this.bng.execute();
        this.bnk.execute();
        this.bnc.execute();
        vVarGe.c(this.bmU.hK(vVarGe.blU.bmv));
        vVarGe.d(this.bmU.hK(vVarGe.bmb.bmv));
        this.bmU.Gg();
        this.bmU.writeTo(outputStream);
    }

    public void w(File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
            try {
                c(bufferedOutputStream2);
                com.tencent.a.b.b.a.aY(bufferedOutputStream2);
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                com.tencent.a.b.b.a.aY(bufferedOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
