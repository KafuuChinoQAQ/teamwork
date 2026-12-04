package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.os.SystemClock;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private long bTA;
    private long bTB;
    private boolean bTC;
    private boolean bTD;
    private k bTE;
    private Set<com.ximalaya.ting.android.host.c.a.b> bTF;

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static final j bTI = new j();
    }

    private j() {
        this.bTC = false;
        this.bTD = false;
        this.bTF = new CopyOnWriteArraySet();
        com.ximalaya.ting.android.host.util.k.log("ListenTaskManager");
        p.RD().cU(MainApplication.getMyApplicationContext());
        com.ximalaya.ting.android.host.util.k.log("ListenTaskManager  1");
    }

    public static j Re() {
        return a.bTI;
    }

    public void cQ(Context context) {
        if (this.bTC) {
            return;
        }
        cT(context);
    }

    public long cR(Context context) {
        if (context == null) {
            context = BaseApplication.getMyApplicationContext();
        }
        if (context == null) {
            return 0L;
        }
        return q.RH().cZ(context);
    }

    public String cS(Context context) {
        if (context == null) {
            context = BaseApplication.getMyApplicationContext();
        }
        if (context == null) {
            return null;
        }
        return q.RH().cY(context);
    }

    public boolean Rf() {
        return this.bTC;
    }

    private void cT(final Context context) {
        if (!this.bTC && SystemClock.elapsedRealtime() - this.bTB >= 10000 && !this.bTD && com.ximalaya.ting.android.host.manager.h.Su().Sv()) {
            this.bTD = true;
            this.bTB = SystemClock.elapsedRealtime();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            p.RD().cU(MainApplication.getMyApplicationContext());
            CommonRequestM.getServiceTime(new com.ximalaya.ting.android.opensdk.b.c<Long>() { // from class: com.ximalaya.ting.android.host.c.j.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public void onSuccess(Long l) {
                    j.this.bTD = false;
                    if (l == null) {
                        j.this.u(-1, "数据异常");
                        return;
                    }
                    long jLongValue = l.longValue();
                    if (jLongValue <= 0) {
                        j.this.u(-1, "数据异常");
                        return;
                    }
                    j.this.bTA = jLongValue + (SystemClock.elapsedRealtime() - jElapsedRealtime);
                    j.this.bTC = true;
                    p.RD().g(context, j.this.bTA);
                    j.this.Rg();
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    j.this.bTD = false;
                    e.log("同步服务器时间===error");
                    j.this.u(i, str);
                }
            });
        }
    }

    public void a(com.ximalaya.ting.android.host.c.a.b bVar) {
        if (bVar == null) {
            return;
        }
        this.bTF.add(bVar);
        if (this.bTC) {
            bVar.RV();
        }
    }

    public void b(com.ximalaya.ting.android.host.c.a.b bVar) {
        if (bVar == null) {
            return;
        }
        this.bTF.remove(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rg() {
        e.log("服务器时长同步==成功");
        for (com.ximalaya.ting.android.host.c.a.b bVar : this.bTF) {
            if (bVar != null) {
                bVar.RV();
            }
        }
        if (this.bTE == null) {
            this.bTE = new k();
        }
        this.bTE.Rg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(int i, String str) {
        e.log("服务器时长同步==失败");
        for (com.ximalaya.ting.android.host.c.a.b bVar : this.bTF) {
            if (bVar != null) {
                bVar.RW();
            }
        }
        if (this.bTE == null) {
            this.bTE = new k();
        }
        this.bTE.u(i, str);
    }
}
