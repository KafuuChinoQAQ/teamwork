package com.ss.android.downloadlib.a;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ss.android.a.a.a.l;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.downloader.c.ac;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements h, com.ss.android.downloadlib.d.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3178a = "f";
    private i bcN;
    private com.ss.android.a.a.c.e bcO;
    private com.ss.android.socialbase.downloader.f.c bcP;
    private a bcQ;
    private WeakReference<Context> d;
    private boolean j;
    private long k;
    private boolean q;
    private final com.ss.android.downloadlib.d.i bcM = new com.ss.android.downloadlib.d.i(Looper.getMainLooper(), this);
    private Map<Integer, com.ss.android.a.a.b.d> e = new ConcurrentHashMap();
    private ac bcR = new i.a(this.bcM);
    private Map<Long, com.ss.android.a.a.b.c> l = new ConcurrentHashMap();
    private long m = -1;
    private com.ss.android.a.a.b.c bcS = null;
    private com.ss.android.a.a.b.b bcT = null;
    private com.ss.android.a.a.b.a bcU = null;

    @Override // com.ss.android.downloadlib.a.h
    /* JADX INFO: renamed from: bm, reason: merged with bridge method [inline-methods] */
    public f bn(Context context) {
        if (context != null) {
            this.d = new WeakReference<>(context);
        }
        return this;
    }

    @Override // com.ss.android.downloadlib.a.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f b(int i, com.ss.android.a.a.b.d dVar) {
        if (dVar != null) {
            this.e.put(Integer.valueOf(i), dVar);
        }
        return this;
    }

    @Override // com.ss.android.downloadlib.a.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f c(com.ss.android.a.a.b.c cVar) {
        if (cVar != null) {
            this.l.put(Long.valueOf(cVar.b()), cVar);
            this.bcS = cVar;
            if (j.a(cVar)) {
                ((com.ss.android.b.a.a.c) cVar).a(3L);
            }
            CB().d(this.bcS);
        }
        return this;
    }

    @Override // com.ss.android.downloadlib.a.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f b(com.ss.android.a.a.b.a aVar) {
        this.bcU = aVar;
        CB().c(CD());
        return this;
    }

    @Override // com.ss.android.downloadlib.a.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f b(com.ss.android.a.a.b.b bVar) {
        this.bcT = bVar;
        this.q = CC().v() == 0;
        CB().c(CC());
        return this;
    }

    @Override // com.ss.android.downloadlib.a.h
    public void a() {
        this.j = true;
        n();
    }

    @Override // com.ss.android.downloadlib.a.h
    public boolean a(int i) {
        if (i == 0) {
            this.e.clear();
        } else {
            this.e.remove(Integer.valueOf(i));
        }
        if (!this.e.isEmpty()) {
            return false;
        }
        this.j = false;
        this.k = System.currentTimeMillis();
        if (this.bcP != null) {
            com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).k(this.bcP.g());
        }
        a aVar = this.bcQ;
        if (aVar != null && aVar.getStatus() != AsyncTask.Status.FINISHED) {
            this.bcQ.cancel(true);
        }
        this.bcN.a(this.bcP);
        String str = f3178a;
        StringBuilder sb = new StringBuilder();
        sb.append("onUnbind removeCallbacksAndMessages, downloadUrl:");
        com.ss.android.socialbase.downloader.f.c cVar = this.bcP;
        sb.append(cVar == null ? "" : cVar.j());
        com.ss.android.downloadlib.d.g.a(str, sb.toString(), null);
        this.bcM.removeCallbacksAndMessages(null);
        p();
        return true;
    }

    @Override // com.ss.android.downloadlib.a.h
    public void a(boolean z) {
        if (this.bcP != null) {
            if (z) {
                com.ss.android.socialbase.appdownloader.b.d dVarCY = com.ss.android.socialbase.appdownloader.c.Da().CY();
                if (dVarCY != null) {
                    dVarCY.a(this.bcP);
                }
                com.ss.android.socialbase.downloader.notification.b.FL().f(this.bcP.g());
                com.ss.android.socialbase.downloader.downloader.f.bq(com.ss.android.socialbase.downloader.downloader.b.DQ()).b(this.bcP.g());
                com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).i(this.bcP.g());
                return;
            }
            Intent intent = new Intent(k.a(), (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", this.bcP.g());
            k.a().startService(intent);
        }
    }

    @Override // com.ss.android.downloadlib.a.h
    public boolean b() {
        return this.j;
    }

    public boolean c() {
        return this.bcP != null;
    }

    @Override // com.ss.android.downloadlib.a.h
    public long d() {
        return this.k;
    }

    @Override // com.ss.android.downloadlib.a.h
    public void a(long j, int i) {
        com.ss.android.downloadlib.d.g.a(f3178a, "handleDownload id:" + j + ",actionType:" + i, null);
        if (this.bcN.c(uj(), i, this.q)) {
            return;
        }
        com.ss.android.a.a.b.c cVar = this.l.get(Long.valueOf(j));
        if (cVar != null) {
            this.bcS = cVar;
            this.m = j;
            CB().d(this.bcS);
        }
        boolean zB = b(i);
        com.ss.android.downloadlib.d.g.a(f3178a, "handleDownload mIsNormalScene:" + this.q + ",mCurrentId:" + this.m + ",interceptQuickApp:" + zB, null);
        switch (i) {
            case 1:
                if (!zB) {
                    com.ss.android.downloadlib.d.g.a(f3178a, "handleDownload id:" + j + ",tryPerformItemClick:", null);
                    c(true);
                }
                break;
            case 2:
                if (!zB) {
                    com.ss.android.downloadlib.d.g.a(f3178a, "handleDownload id:" + j + ",tryPerformButtonClick:", null);
                    b(true);
                }
                break;
        }
    }

    private boolean g() {
        return k.h() != null && k.h().optInt("quick_app_enable_switch", 0) == 0 && e.a(this.bcS) && e.c(this.bcP);
    }

    private boolean b(int i) {
        Long l = 0L;
        if (!g()) {
            return false;
        }
        int i2 = -1;
        String strA = this.bcS.Ci().a();
        switch (i) {
            case 1:
                l = 1L;
                this.bcN.a(l.longValue());
                i2 = 5;
                break;
            case 2:
                l = 2L;
                i2 = 4;
                this.bcN.a(l.longValue());
                break;
        }
        boolean zO = com.ss.android.downloadlib.d.h.O(k.a(), strA);
        if (zO) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i2;
            messageObtain.obj = Long.valueOf(this.bcS.b());
            this.bcM.sendMessageDelayed(messageObtain, e.CA().b());
            e.CA().a(i2, this.bcS, this.bcT);
        } else {
            e eVarCA = e.CA();
            com.ss.android.a.a.b.c cVar = this.bcS;
            com.ss.android.a.a.b.b bVar = this.bcT;
            eVarCA.a(false, cVar, bVar == null ? "" : bVar.A(), l.longValue());
        }
        return zO;
    }

    private void b(boolean z) {
        if (this.bcN.a(this.q) == 1) {
            if (z) {
                this.bcN.a(1L);
            }
            k.CG().a(uj(), this.bcS, CD(), CC());
            return;
        }
        d(z);
    }

    private void c(boolean z) {
        if (z) {
            this.bcN.a(1L);
        }
        e(z);
    }

    private void d(boolean z) {
        f(z);
        this.bcN.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        m();
    }

    @Override // com.ss.android.downloadlib.d.i.a
    public void a(Message message) {
        if (message == null || !this.j || this.e.isEmpty()) {
            return;
        }
        switch (message.what) {
            case 3:
                this.bcP = (com.ss.android.socialbase.downloader.f.c) message.obj;
                this.bcN.a(k.a(), message, CE(), this.e);
                break;
            case 4:
                com.ss.android.downloadlib.d.g.a(f3178a, "handleMsg QUICK_APP_BUTTON_CLICK start", null);
                if (k.CM() == null || !k.CM().a()) {
                    com.ss.android.downloadlib.d.g.a(f3178a, "handleMsg QUICK_APP_BUTTON_CLICK next", null);
                    com.ss.android.a.a.b.b bVar = this.bcT;
                    e.CA().a(false, this.bcS, bVar == null ? "" : bVar.A(), 2L);
                    b(false);
                }
                break;
            case 5:
                com.ss.android.downloadlib.d.g.a(f3178a, "handleMsg QUICK_APP_ITEM_CLICK next", null);
                if (k.CM() == null || !k.CM().a()) {
                    com.ss.android.downloadlib.d.g.a(f3178a, "handleMsg QUICK_APP_ITEM_CLICK next", null);
                    com.ss.android.a.a.b.b bVar2 = this.bcT;
                    e.CA().a(false, this.bcS, bVar2 == null ? "" : bVar2.A(), 1L);
                    c(false);
                }
                break;
        }
    }

    private i CB() {
        if (this.bcN == null) {
            this.bcN = new i();
        }
        return this.bcN;
    }

    private Context uj() {
        WeakReference<Context> weakReference = this.d;
        if (weakReference != null && weakReference.get() != null) {
            return this.d.get();
        }
        return k.a();
    }

    private com.ss.android.a.a.b.b CC() {
        com.ss.android.a.a.b.b bVar = this.bcT;
        return bVar == null ? new com.ss.android.a.a.b.e() : bVar;
    }

    private com.ss.android.a.a.b.a CD() {
        com.ss.android.a.a.b.a aVar = this.bcU;
        return aVar == null ? new com.ss.android.b.a.a.a() : aVar;
    }

    private void e(boolean z) {
        com.ss.android.downloadlib.d.g.a(f3178a, "performItemClickWithNewDownloader", null);
        if (this.bcN.d(this.bcP)) {
            com.ss.android.downloadlib.d.g.a(f3178a, "performItemClickWithNewDownloader ButtonClick", null);
            f(z);
        } else {
            com.ss.android.downloadlib.d.g.a(f3178a, "performItemClickWithNewDownloader onItemClick", null);
            k.CG().a(uj(), this.bcS, CD(), CC());
        }
    }

    private void f(boolean z) {
        com.ss.android.downloadlib.d.g.a(f3178a, "performButtonClickWithNewDownloader", null);
        com.ss.android.socialbase.downloader.f.c cVar = this.bcP;
        if (cVar == null || (cVar.q() != -3 && !com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).d(this.bcP.g()))) {
            if (z) {
                this.bcN.a(2L);
            }
            com.ss.android.downloadlib.d.g.a(f3178a, "performButtonClickWithNewDownloader not start", null);
            this.bcN.a(new l() { // from class: com.ss.android.downloadlib.a.f.1
                @Override // com.ss.android.a.a.a.l
                public void a() {
                    com.ss.android.downloadlib.d.g.a(f.f3178a, "performButtonClickWithNewDownloader start download", null);
                    f.this.h();
                }

                @Override // com.ss.android.a.a.a.l
                public void a(String str) {
                    com.ss.android.downloadlib.d.g.a(f.f3178a, "performButtonClickWithNewDownloader onDenied", null);
                }
            });
            return;
        }
        com.ss.android.downloadlib.d.g.a(f3178a, "performButtonClickWithNewDownloader continue download, status:" + this.bcP.q(), null);
        this.bcN.h(this.bcP);
        com.ss.android.socialbase.appdownloader.c.Da().b(k.a(), this.bcP.g(), this.bcP.q());
        if (this.bcP.g() != 0 && this.bcR != null) {
            com.ss.android.socialbase.downloader.downloader.f.bq(uj()).a(this.bcP.g(), this.bcR);
        }
        if (this.bcP.q() == -3) {
            this.bcN.c();
        }
    }

    private void m() {
        Iterator<com.ss.android.a.a.b.d> it = this.e.values().iterator();
        while (it.hasNext()) {
            it.next().a(this.bcS, CD());
        }
        com.ss.android.downloadlib.f.CT().a(this.bcS, CD(), CC());
        int iA = this.bcN.a(k.a(), this.bcR);
        com.ss.android.downloadlib.d.g.a(f3178a, "beginDownloadWithNewDownloader id:" + iA, null);
        if (iA != 0) {
            if (this.bcP == null) {
                if (j.e(this.bcS)) {
                    this.bcN.a((String) null, CC().z());
                } else {
                    this.bcN.c(CC().z());
                }
            }
            this.bcN.h(this.bcP);
            if (CC().y()) {
                com.ss.android.downloadlib.a.Cs().b(new com.ss.android.b.a.b.a(this.bcS, CC().z(), iA));
            }
        } else {
            com.ss.android.socialbase.downloader.f.c cVarEd = new com.ss.android.socialbase.downloader.f.c.a(this.bcS.a()).Ed();
            cVarEd.a(-1);
            a(cVarEd);
            this.bcN.i();
        }
        if (this.bcN.b(c())) {
            k.CG().a(uj(), this.bcS, CD(), CC());
            com.ss.android.downloadlib.d.g.a(f3178a, "beginDownloadWithNewDownloader onItemClick id:" + iA, null);
        }
    }

    public void e() {
        Map<Integer, com.ss.android.a.a.b.d> map = this.e;
        if (map == null || map.size() == 0) {
            return;
        }
        Iterator<com.ss.android.a.a.b.d> it = this.e.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        com.ss.android.socialbase.downloader.f.c cVar = this.bcP;
        if (cVar != null) {
            cVar.a(-4);
        }
    }

    private class a extends AsyncTask<String, Void, com.ss.android.socialbase.downloader.f.c> {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public com.ss.android.socialbase.downloader.f.c doInBackground(String... strArr) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length >= 1 && TextUtils.isEmpty(strArr[0])) {
                return null;
            }
            String str = strArr[0];
            if (f.this.bcS != null && !TextUtils.isEmpty(f.this.bcS.j())) {
                return com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).D(str, f.this.bcS.j());
            }
            return com.ss.android.socialbase.appdownloader.c.Da().Q(k.a(), str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(com.ss.android.socialbase.downloader.f.c cVar) {
            super.onPostExecute(cVar);
            if (isCancelled() || f.this.bcS == null) {
                return;
            }
            try {
                boolean zA = com.ss.android.downloadlib.d.h.e(f.this.bcS.p(), f.this.bcS.l(), f.this.bcS.m()).a();
                if (cVar == null || cVar.g() == 0 || (!zA && com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).c(cVar))) {
                    if (f.this.bcP != null) {
                        com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).k(f.this.bcP.g());
                    }
                    if (zA) {
                        if (f.this.bcP == null) {
                            f.this.bcP = new com.ss.android.socialbase.downloader.f.c.a(f.this.bcS.a()).Ed();
                            f.this.bcP.a(-3);
                        }
                        f.this.bcN.a(k.a(), f.this.bcP, f.this.CE(), f.this.e);
                    } else {
                        if (!f.this.e.isEmpty()) {
                            Iterator it = f.this.e.values().iterator();
                            while (it.hasNext()) {
                                ((com.ss.android.a.a.b.d) it.next()).a();
                            }
                        }
                        f.this.bcP = null;
                    }
                } else {
                    com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).k(cVar.g());
                    if (f.this.bcP == null || (f.this.bcP.q() != -4 && f.this.bcP.q() != -1)) {
                        f.this.bcP = cVar;
                        com.ss.android.socialbase.downloader.downloader.f.bq(k.a()).a(f.this.bcP.g(), f.this.bcR);
                    } else {
                        f.this.bcP = null;
                    }
                    f.this.bcN.a(k.a(), cVar, f.this.CE(), f.this.e);
                }
                f.this.bcN.a(f.this.CE());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = cVar;
        this.bcM.sendMessage(messageObtain);
    }

    private void n() {
        a aVar = this.bcQ;
        if (aVar != null && aVar.getStatus() != AsyncTask.Status.FINISHED) {
            this.bcQ.cancel(true);
        }
        this.bcQ = new a();
        com.ss.android.downloadlib.d.b.a(this.bcQ, this.bcS.a(), this.bcS.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ss.android.a.a.c.e CE() {
        if (this.bcO == null) {
            this.bcO = new com.ss.android.a.a.c.e();
        }
        return this.bcO;
    }

    private void p() {
        this.bcO = null;
        this.bcP = null;
        this.l.clear();
    }
}
