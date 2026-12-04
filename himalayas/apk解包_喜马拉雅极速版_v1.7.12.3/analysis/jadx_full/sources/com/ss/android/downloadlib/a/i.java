package com.ss.android.downloadlib.a;

import android.content.ContentValues;
import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.ss.android.a.a.a.l;
import com.ss.android.socialbase.downloader.c.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class i implements com.ss.android.downloadlib.d.i.a {
    private com.ss.android.a.a.b.b bcE;
    private com.ss.android.a.a.b.a bcF;
    private com.ss.android.a.a.b.c bcW;
    private com.ss.android.a.a.c.b bcX;
    private b bcZ;
    private int e;
    private boolean f = false;
    private final com.ss.android.downloadlib.d.i bcY = new com.ss.android.downloadlib.d.i(Looper.getMainLooper(), this);

    public interface b {
        void a(com.ss.android.socialbase.downloader.f.c cVar);
    }

    i() {
    }

    void d(com.ss.android.a.a.b.c cVar) {
        this.bcW = cVar;
        this.bcX = cVar.Cg();
    }

    void c(com.ss.android.a.a.b.b bVar) {
        this.bcE = bVar;
    }

    void c(com.ss.android.a.a.b.a aVar) {
        this.bcF = aVar;
        this.e = aVar.a();
    }

    void a(com.ss.android.socialbase.downloader.f.c cVar) {
        this.f = false;
        b bVar = this.bcZ;
        if (bVar != null) {
            bVar.a(cVar);
            this.bcZ = null;
        }
    }

    boolean c(Context context, int i, boolean z) {
        return (j.a(this.e) && a(context, i)) || (!z && j.c(this.e) && a(context));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean a(Context context, int i) {
        if (context == null) {
            return false;
        }
        com.ss.android.a.a.c.b bVar = this.bcX;
        String strB = bVar == null ? "" : bVar.b();
        try {
            if (a(i) && !TextUtils.isEmpty(this.bcW.p())) {
                com.ss.android.downloadlib.d.h.e(context, this.bcW.p());
            } else {
                com.ss.android.downloadlib.d.h.a(context, strB, this.bcW);
            }
        } catch (com.ss.android.downloadlib.a.b.a e) {
            switch (e.a()) {
                case 1:
                    j();
                    k.CG().a(context, this.bcW, this.bcF, this.bcE, e.c());
                    return true;
                case 2:
                    h();
                    k.CG().a(context, this.bcW, this.bcF, this.bcE, e.c());
                    return true;
                case 3:
                    a(2L);
                    a(true, e.b(), this.bcW.c(), e.c());
                    k.CG().a(context, this.bcW, this.bcF, this.bcE, e.c());
                    com.ss.android.downloadlib.a.a.Ct().a(this.bcW.b(), this.bcW.c(), this.bcW.o(), this.bcW.d(), this.bcW.p());
                    return true;
                case 4:
                    a(false, e.b(), this.bcW.c(), e.c());
                    break;
            }
        }
        return false;
    }

    private boolean a(Context context) {
        com.ss.android.a.a.c.b bVar;
        if (context == null || (bVar = this.bcX) == null) {
            return false;
        }
        String strB = bVar.b();
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        try {
            com.ss.android.downloadlib.d.h.i(context, strB, this.bcW.p());
        } catch (com.ss.android.downloadlib.a.b.a e) {
            switch (e.a()) {
                case 1:
                    j();
                    k.CG().a(context, this.bcW, this.bcF, this.bcE, e.c());
                    return true;
            }
        }
        return false;
    }

    private boolean a(int i) {
        if (com.ss.android.downloadlib.d.h.a(this.bcW)) {
            return false;
        }
        return (this.bcF.b() == 2 && i == 2) || this.bcF.b() == 3;
    }

    boolean a() {
        return com.ss.android.downloadlib.d.h.a(this.bcW) && !j.a(this.e);
    }

    public int a(boolean z) {
        return (a() && z) ? 1 : 0;
    }

    void b() {
        if (!j.b(this.e) || this.bcX == null) {
            return;
        }
        com.ss.android.a.a.c.b bVar = new com.ss.android.a.a.c.b();
        bVar.a(this.bcW.b());
        bVar.b(this.bcW.c());
        bVar.b(this.bcX.b());
        bVar.d(this.bcW.o());
        com.ss.android.downloadlib.a.a.Ct().a(this.bcW.p(), bVar);
        m();
    }

    boolean b(boolean z) {
        com.ss.android.a.a.b.a aVar;
        return (z || (aVar = this.bcF) == null || aVar.b() != 1) ? false : true;
    }

    private boolean n() {
        return o() && p();
    }

    private boolean o() {
        com.ss.android.a.a.b.c cVar = this.bcW;
        return (cVar == null || TextUtils.isEmpty(cVar.d()) || TextUtils.isEmpty(this.bcW.a())) ? false : true;
    }

    private boolean p() {
        com.ss.android.a.a.b.a aVar = this.bcF;
        return aVar != null && aVar.d();
    }

    void a(final l lVar) {
        com.ss.android.a.a.b.c cVar = this.bcW;
        if (cVar != null && !TextUtils.isEmpty(cVar.j()) && this.bcW.j().startsWith(Environment.getDataDirectory().getAbsolutePath())) {
            lVar.a();
        } else {
            b(new l() { // from class: com.ss.android.downloadlib.a.i.1
                @Override // com.ss.android.a.a.a.l
                public void a() {
                    lVar.a();
                }

                @Override // com.ss.android.a.a.a.l
                public void a(String str) {
                    k.CH().a(k.a(), "您已禁止使用存储权限，请授权后再下载", null, 1);
                    i.this.k();
                    lVar.a(str);
                }
            });
        }
    }

    private void b(final l lVar) {
        if (!com.ss.android.downloadlib.d.e.b("android.permission.WRITE_EXTERNAL_STORAGE")) {
            com.ss.android.downloadlib.a.b.Cv().Cw().a(this.bcW.a(), this.bcE, this.bcF);
            com.ss.android.downloadlib.d.e.a(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new com.ss.android.downloadlib.d.e.a() { // from class: com.ss.android.downloadlib.a.i.2
                @Override // com.ss.android.downloadlib.d.e.a
                public void a() {
                    i.this.q();
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a();
                    }
                }

                @Override // com.ss.android.downloadlib.d.e.a
                public void a(String str) {
                    i.this.q();
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a(str);
                    }
                }
            });
        } else if (lVar != null) {
            lVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (TextUtils.equals(this.bcW.a(), com.ss.android.downloadlib.a.b.Cv().Cw().f3162a)) {
            c(com.ss.android.downloadlib.a.b.Cv().Cw().bcE);
            c(com.ss.android.downloadlib.a.b.Cv().Cw().bcF);
        }
        com.ss.android.downloadlib.a.b.Cv().Cw().a();
    }

    void a(Context context, Message message, com.ss.android.a.a.c.e eVar, Map<Integer, com.ss.android.a.a.b.d> map) {
        b bVar;
        if (message == null || map == null || map.isEmpty() || message.what != 3) {
            return;
        }
        com.ss.android.socialbase.downloader.f.c cVar = (com.ss.android.socialbase.downloader.f.c) message.obj;
        eVar.a(cVar);
        int iA = com.ss.android.socialbase.appdownloader.b.a(cVar.q());
        int iQ = 0;
        if (cVar.ED() > 0) {
            iQ = (int) ((cVar.Q() * 100) / cVar.ED());
            if (iA == 1 && (bVar = this.bcZ) != null) {
                bVar.a(cVar);
                this.bcZ = null;
            }
        }
        for (com.ss.android.a.a.b.d dVar : map.values()) {
            switch (iA) {
                case 1:
                    dVar.a(eVar, iQ);
                    break;
                case 2:
                    dVar.b(eVar, iQ);
                    break;
                case 3:
                    if (cVar == null) {
                        return;
                    }
                    if (cVar.q() == -4) {
                        dVar.a();
                    } else if (cVar.q() == -1) {
                        dVar.a(eVar);
                    } else if (cVar.q() == -3) {
                        if (com.ss.android.downloadlib.d.h.a(this.bcW)) {
                            dVar.b(eVar);
                        } else {
                            com.ss.android.a.a.b.a aVar = this.bcF;
                            if (aVar != null && aVar.c()) {
                                com.ss.android.downloadlib.a.a.a.Cu().a(cVar.g(), this.bcW.b(), this.bcW.c(), this.bcW.p(), this.bcW.d(), this.bcW.o(), cVar.n());
                            }
                            dVar.c(eVar);
                        }
                    }
                    break;
            }
        }
    }

    void a(com.ss.android.a.a.c.e eVar) {
        if (this.bcW.n() && j.a(this.bcW)) {
            if (!this.f) {
                j.a(k.m(), "file_status", true, this.bcW.b(), this.bcW.o(), (eVar == null || !com.ss.android.downloadlib.d.h.b(eVar.e)) ? 2L : 1L, 2, this.bcE.z());
                this.f = true;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("ext_value", Long.valueOf(this.bcW.c()));
            contentValues.put("force_update", (Integer) 1);
            com.ss.android.downloadlib.a.Cs();
            com.ss.android.downloadlib.a.b(String.valueOf(this.bcW.b()), contentValues);
        }
    }

    void c() {
        if (!j.a(this.bcW) || com.ss.android.downloadlib.d.h.a(this.bcW)) {
            return;
        }
        com.ss.android.downloadlib.a.b.Cv().a(this.bcW.p(), this.bcW.b());
    }

    void a(long j) {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.w()) {
            return;
        }
        String strL = this.bcE.l();
        if (TextUtils.isEmpty(strL)) {
            strL = com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK;
        }
        j.a(strL, j, this.bcW, this.bcE);
    }

    void a(String str, boolean z) {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.bcE.e();
        }
        String strM = this.bcE.m();
        JSONObject jSONObject = new JSONObject();
        if (k.CF() != null) {
            com.ss.android.a.a.c.d.a aVar = new com.ss.android.a.a.c.d.a();
            if (TextUtils.isEmpty(str)) {
                str = this.bcE.a();
            }
            com.ss.android.a.a.c.d.a aVarDk = aVar.dk(str);
            if (TextUtils.isEmpty(strM)) {
                strM = "click_start";
            }
            com.ss.android.a.a.c.d dVarCn = aVarDk.dl(strM).by(this.bcW.n()).O(this.bcW.b()).dm(this.bcW.o()).P(this.bcW.c()).w(jSONObject).gt(1).aV(this.bcE.Ce()).bx(z).Cn();
            if (z) {
                k.CF().a(dVarCn);
            } else {
                k.CF().b(dVarCn);
            }
        }
    }

    void c(final boolean z) {
        if (this.bcZ == null) {
            this.bcZ = new b() { // from class: com.ss.android.downloadlib.a.i.3
                @Override // com.ss.android.downloadlib.a.i.b
                public void a(com.ss.android.socialbase.downloader.f.c cVar) {
                    if (i.this.bcE == null || !i.this.bcE.x() || k.CF() == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    a(cVar, jSONObject);
                    String strE = i.this.bcE.e();
                    String strM = i.this.bcE.m();
                    com.ss.android.a.a.c.d.a aVar = new com.ss.android.a.a.c.d.a();
                    if (TextUtils.isEmpty(strE)) {
                        strE = i.this.bcE.a();
                    }
                    com.ss.android.a.a.c.d.a aVarDk = aVar.dk(strE);
                    if (TextUtils.isEmpty(strM)) {
                        strM = "click_start";
                    }
                    com.ss.android.a.a.c.d dVarCn = aVarDk.dl(strM).by(i.this.bcW.n()).O(i.this.bcW.b()).dm(i.this.bcW.o()).P(i.this.bcW.c()).w(jSONObject).gt(1).aV(i.this.bcE != null ? i.this.bcE.Ce() : null).bx(z).Cn();
                    if (z) {
                        k.CF().a(dVarCn);
                    } else {
                        k.CF().b(dVarCn);
                    }
                }

                private void a(com.ss.android.socialbase.downloader.f.c cVar, JSONObject jSONObject) {
                    try {
                        JSONObject jSONObjectS = i.this.bcW.s();
                        if (jSONObjectS != null) {
                            com.ss.android.downloadlib.d.h.d(jSONObjectS, jSONObject);
                        }
                        if (cVar != null && i.this.bcW.n()) {
                            jSONObject.put("total_bytes", cVar.ED());
                            jSONObject.put("chunk_count", cVar.Fr());
                            jSONObject.put("download_url", cVar.j());
                            jSONObject.put(ConstantCucc.APP_NAME, cVar.i());
                            jSONObject.put("network_quality", cVar.EE());
                            jSONObject.put("is_using_new", 1);
                            return;
                        }
                        jSONObject.put("is_using_new", 2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            };
        }
    }

    void d() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strF = this.bcE.f();
        String strN = this.bcE.n();
        if (TextUtils.isEmpty(strF)) {
            strF = this.bcE.a();
        }
        if (TextUtils.isEmpty(strN)) {
            strN = "click_pause";
        }
        j.a(strF, strN, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void e() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strG = this.bcE.g();
        String strO = this.bcE.o();
        if (TextUtils.isEmpty(strG)) {
            strG = this.bcE.a();
        }
        if (TextUtils.isEmpty(strO)) {
            strO = "click_continue";
        }
        j.a(strG, strO, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void f() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strH = this.bcE.h();
        String strP = this.bcE.p();
        if (TextUtils.isEmpty(strH)) {
            strH = this.bcE.a();
        }
        if (TextUtils.isEmpty(strP)) {
            strP = "click_install";
        }
        j.a(strH, strP, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void g() {
        if (this.bcY == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        this.bcY.sendMessageDelayed(messageObtain, 1200L);
    }

    void h() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strI = this.bcE.i();
        String strQ = this.bcE.q();
        if (TextUtils.isEmpty(strI)) {
            strI = this.bcE.a();
        }
        if (TextUtils.isEmpty(strQ)) {
            strQ = "click_open";
        }
        j.a(strI, strQ, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void i() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strC = this.bcE.c();
        String strT = this.bcE.t();
        if (TextUtils.isEmpty(strC)) {
            strC = "embeded_ad";
        }
        if (TextUtils.isEmpty(strT)) {
            strT = "download_failed";
        }
        j.a(strC, strT, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void j() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strJ = this.bcE.j();
        String strR = this.bcE.r();
        if (TextUtils.isEmpty(strJ)) {
            strJ = this.bcE.a();
        }
        if (TextUtils.isEmpty(strR)) {
            strR = "open";
        }
        j.a(strJ, strR, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void k() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        String strK = this.bcE.k();
        String strS = this.bcE.s();
        if (TextUtils.isEmpty(strK)) {
            strK = this.bcE.a();
        }
        if (TextUtils.isEmpty(strS)) {
            strS = "storage_deny";
        }
        j.a(strK, strS, this.bcE.Ce(), this.bcE.z(), this.bcW);
    }

    void l() {
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        j.a(this.bcW, this.bcE);
    }

    void a(boolean z, long j, long j2, String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.ss.android.a.a.b.b bVar = this.bcE;
        if (bVar == null || !bVar.x()) {
            return;
        }
        try {
            if (this.bcW.s() == null) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = new JSONObject(this.bcW.s().toString());
            }
            jSONObject = jSONObject2;
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("app_package", str);
                jSONObject.put("status", j);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        j.a(this.bcE.a(), z ? "click_open_market_success" : "click_open_market_failed", true, this.bcW.b(), this.bcW.o(), j2, jSONObject, 1, this.bcE.z());
    }

    boolean d(com.ss.android.socialbase.downloader.f.c cVar) {
        return e(cVar) || f(cVar);
    }

    private boolean e(com.ss.android.socialbase.downloader.f.c cVar) {
        com.ss.android.a.a.b.c cVar2;
        return (!g(cVar) || (cVar2 = this.bcW) == null || com.ss.android.downloadlib.d.h.a(cVar2)) ? false : true;
    }

    private boolean f(com.ss.android.socialbase.downloader.f.c cVar) {
        return g(cVar) && j.a(this.e);
    }

    private boolean g(com.ss.android.socialbase.downloader.f.c cVar) {
        return cVar != null && cVar.q() == -3;
    }

    int a(Context context, ac acVar) {
        if (context == null) {
            return 0;
        }
        Map<String, String> mapCf = this.bcW.Cf();
        ArrayList arrayList = new ArrayList();
        if (mapCf != null) {
            for (Map.Entry<String, String> entry : mapCf.entrySet()) {
                if (entry != null) {
                    arrayList.add(new com.ss.android.socialbase.downloader.f.e(entry.getKey(), entry.getValue()));
                }
            }
        }
        String strValueOf = String.valueOf(this.bcW.b());
        long jC = this.bcW.c();
        String strO = this.bcW.o();
        com.ss.android.a.a.b.a aVar = this.bcF;
        int iA = j.a(this.bcW.g(), n(), this.bcW.s(), new com.ss.android.socialbase.appdownloader.e(context, this.bcW.a()).dT(this.bcW.d()).dW(com.ss.android.downloadlib.d.c.a(strValueOf, jC, 0, strO, aVar != null && aVar.c(), this.bcW.s(), null, null)).dX(this.bcW.e()).B(arrayList).bO(this.bcW.h()).bQ(this.bcW.i()).dV(this.bcW.j()).a(acVar).dX("application/vnd.android.package-archive").bY(this.bcW.k()).a(this.bcW.Cj()).bP(this.bcW.v()).dY(this.bcW.p()).gA(1000).gB(100).bV(true).bW(true).bU(k.h().optInt("need_retry_delay", 0) == 1).bX(k.h().optInt("need_reuse_runnable", 0) == 1).a(new com.ss.android.socialbase.downloader.downloader.i() { // from class: com.ss.android.downloadlib.a.i.4
            @Override // com.ss.android.socialbase.downloader.downloader.i
            public int a(long j) {
                return 1;
            }
        }));
        l();
        return iA;
    }

    void h(com.ss.android.socialbase.downloader.f.c cVar) {
        if (this.bcW == null || cVar == null || cVar.g() == 0) {
            return;
        }
        int iQ = cVar.q();
        switch (iQ) {
            case -4:
            case -1:
                if (j.e(this.bcW)) {
                    a((String) null, this.bcE.z());
                } else {
                    c(this.bcE.z());
                }
                com.ss.android.a.a.b.b bVar = this.bcE;
                if (bVar != null && bVar.y()) {
                    com.ss.android.downloadlib.a.Cs().b(new com.ss.android.b.a.b.a(this.bcW, this.bcE.z(), cVar.g()));
                }
                break;
            case -3:
                if (com.ss.android.downloadlib.d.h.a(this.bcW)) {
                    h();
                } else {
                    f();
                    g();
                }
                break;
            case -2:
                e();
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                d();
                break;
        }
        if (iQ == -1 || iQ == -4) {
            a(2L);
        } else if (j.a(this.bcW)) {
            a(2L);
        }
    }

    void a(Context context, com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.a.a.c.e eVar, Map<Integer, com.ss.android.a.a.b.d> map) {
        int iQ;
        if (map.isEmpty()) {
            return;
        }
        if (cVar == null || eVar == null) {
            Iterator<com.ss.android.a.a.b.d> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            return;
        }
        try {
            iQ = cVar.ED() > 0 ? (int) ((cVar.Q() * 100) / cVar.ED()) : 0;
        } catch (Exception e) {
            e.printStackTrace();
            iQ = 0;
        }
        int i = iQ >= 0 ? iQ : 0;
        eVar.a(cVar);
        for (com.ss.android.a.a.b.d dVar : map.values()) {
            switch (cVar.q()) {
                case -4:
                    if (com.ss.android.downloadlib.d.h.a(this.bcW)) {
                        eVar.f3131b = -3;
                        dVar.b(eVar);
                    } else {
                        dVar.a();
                    }
                    break;
                case -3:
                    if (com.ss.android.downloadlib.d.h.a(this.bcW)) {
                        dVar.b(eVar);
                    } else {
                        dVar.c(eVar);
                    }
                    break;
                case -2:
                    dVar.b(eVar, i);
                    break;
                case -1:
                    dVar.a(eVar);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    dVar.a(eVar, i);
                    break;
            }
        }
    }

    @Override // com.ss.android.downloadlib.d.i.a
    public void a(Message message) {
        com.ss.android.a.a.b.b bVar;
        com.ss.android.a.a.a.a aVarCM;
        if (message.what == 1 && (bVar = this.bcE) != null && bVar.x() && (aVarCM = k.CM()) != null && aVarCM.a()) {
            com.ss.android.downloadlib.a.Cs().a(this.bcE, this.bcW);
        }
    }

    static class a extends com.ss.android.socialbase.downloader.c.l {
        private com.ss.android.downloadlib.d.i bdc;

        a(com.ss.android.downloadlib.d.i iVar) {
            this.bdc = iVar;
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void a(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void b(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void h(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void i(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void j(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
            l(cVar);
        }

        @Override // com.ss.android.socialbase.downloader.c.l, com.ss.android.socialbase.downloader.c.ac
        public void k(com.ss.android.socialbase.downloader.f.c cVar) {
            l(cVar);
        }

        private void l(com.ss.android.socialbase.downloader.f.c cVar) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = cVar;
            this.bdc.sendMessage(messageObtain);
        }
    }

    public void m() {
        try {
            if (this.bcW != null && this.bcE != null) {
                j.a(this.bcE.a(), "deeplink_url_true", this.bcW.n(), this.bcW.b(), this.bcW.o(), this.bcW.c(), 1, this.bcE.z());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
