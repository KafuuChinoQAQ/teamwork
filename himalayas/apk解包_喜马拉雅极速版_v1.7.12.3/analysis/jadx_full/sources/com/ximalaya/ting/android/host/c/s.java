package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class s {
    private static volatile s bUH = null;
    public static int bUI = 600000;
    public static int bUJ = 120000;
    public static int bUK = 120000;
    public static int bUL = 180;
    private boolean bUM = false;
    private boolean bUN = false;
    private boolean bUO = false;
    private boolean bTD = false;
    private int bUP = 0;
    private int bUQ = -1;
    private com.ximalaya.ting.android.host.model.earn.j bTW = null;
    private boolean bEl = false;
    private Runnable bUR = new Runnable() { // from class: com.ximalaya.ting.android.host.c.s.1
        @Override // java.lang.Runnable
        public void run() {
            if (s.this.bUM) {
                return;
            }
            e.log("触发常规同步任务----开始");
            Context myApplicationContext = BaseApplication.getMyApplicationContext();
            if (myApplicationContext == null) {
                return;
            }
            if (!com.ximalaya.ting.android.framework.g.b.cr(myApplicationContext)) {
                e.log("触发常规同步任务----app不在前台--return");
            } else {
                e.log("触发常规同步任务----app在前太--发起");
                s.this.kg(0);
            }
        }
    };
    private Runnable bUS = new Runnable() { // from class: com.ximalaya.ting.android.host.c.s.2
        @Override // java.lang.Runnable
        public void run() {
            if (s.this.bUN) {
                return;
            }
            e.log("触发1分钟检测任务----开始---");
            Context myApplicationContext = BaseApplication.getMyApplicationContext();
            if (myApplicationContext == null) {
                return;
            }
            if (!com.ximalaya.ting.android.framework.g.b.cr(myApplicationContext)) {
                e.log("触发1分钟检测任务----app不在前台---return");
                e.log("此时在后台，重新开始计时操作----111");
                s sVar = s.this;
                sVar.c(sVar.bUS, s.bUK);
                return;
            }
            e.log("触发1分钟检测任务----app在前台");
            if (((long) p.RD().cV(myApplicationContext)) - s.this.bUV >= s.bUL) {
                e.log("触发1分钟检测任务----当前收听时长已经超过1分钟，发起请求了==");
                s.this.kg(0);
            } else {
                e.log("此时在前天，收听时长还不够，重新设置定时操作----111");
                s sVar2 = s.this;
                sVar2.c(sVar2.bUS, s.bUK);
            }
        }
    };
    private Runnable bUT = new Runnable() { // from class: com.ximalaya.ting.android.host.c.s.3
        @Override // java.lang.Runnable
        public void run() {
            if (s.this.bUO) {
                return;
            }
            e.log("error-触发1分钟检测任务----开始---");
            Context myApplicationContext = BaseApplication.getMyApplicationContext();
            if (myApplicationContext == null) {
                return;
            }
            if (!com.ximalaya.ting.android.framework.g.b.cr(myApplicationContext)) {
                e.log("error-触发1分钟检测任务----app不在前台---return");
                e.log("error-此时在后台，重新开始计时操作----111");
                s sVar = s.this;
                sVar.c(sVar.bUT, s.bUJ);
                return;
            }
            e.log("error-触发1分钟检测任务--app在前台--重新发起请求");
            s.this.kg(0);
        }
    };
    private long bUU = 0;
    private long bUV = -1;

    private s() {
    }

    public static s RO() {
        if (bUH == null) {
            synchronized (s.class) {
                if (bUH == null) {
                    bUH = new s();
                }
            }
        }
        return bUH;
    }

    public void RP() {
        e.log("收听奖励进行初始化，之后可以发起请求了===");
        this.bEl = true;
        kg(7);
    }

    public void kg(int i) {
        a(i, (com.ximalaya.ting.android.host.model.earn.p) null);
    }

    public void a(final int i, final com.ximalaya.ting.android.host.model.earn.p pVar) {
        if (this.bEl && RT()) {
            if (RU()) {
                b(i, pVar);
            } else {
                CommonRequestM.getListeneRewardConfig(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.j>() { // from class: com.ximalaya.ting.android.host.c.s.4
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(com.ximalaya.ting.android.host.model.earn.j jVar) {
                        if (jVar == null) {
                            s.this.b(i, pVar);
                            return;
                        }
                        s.this.bTW = jVar;
                        if (s.this.RT()) {
                            s.this.b(i, pVar);
                        } else {
                            s.this.RS();
                        }
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i2, String str) {
                        s.this.b(i, pVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, com.ximalaya.ting.android.host.model.earn.p pVar) {
        switch (i) {
            case 1:
                RQ();
                break;
            case 2:
                if (RR()) {
                    RQ();
                }
                break;
            case 3:
                if (this.bUP == 1 && com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext())) {
                    RQ();
                    break;
                }
                break;
            case 4:
                RQ();
                break;
            case 5:
            case 8:
            default:
                RQ();
                break;
            case 6:
                RQ();
                break;
            case 7:
                RQ();
                break;
            case 9:
                int i2 = pVar != null ? pVar.bottomTabCheckId : -1;
                if (this.bUQ == com.ximalaya.ting.android.host.manager.x.a.cjk && i2 != com.ximalaya.ting.android.host.manager.x.a.cjk) {
                    RQ();
                    this.bUQ = i2;
                } else {
                    if (this.bUQ != com.ximalaya.ting.android.host.manager.x.a.cjk && i2 != com.ximalaya.ting.android.host.manager.x.a.cjk && this.bUQ != i2) {
                        e.log("tab在非福利页面发生切换");
                    }
                    this.bUQ = i2;
                }
                break;
        }
    }

    private void RQ() {
        if (this.bTD) {
            return;
        }
        if (!j.Re().Rf()) {
            w(-1, "数据异常");
            return;
        }
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            RS();
            return;
        }
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return;
        }
        if (!com.ximalaya.ting.android.xmutil.f.fN(myApplicationContext)) {
            this.bUP = 1;
            RS();
            return;
        }
        this.bTD = true;
        this.bUP = 0;
        this.bUV = -1L;
        RS();
        HashMap map = new HashMap();
        map.put("currentTimeMillis", j.Re().cR(myApplicationContext) + "");
        String str = p.RD().cV(myApplicationContext) + "";
        map.put("listenTime", str);
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        String strD = EncryptUtil.bH(myApplicationContext).d(myApplicationContext, map);
        map.put("activtyId", "listenAward");
        map.put("nativeListenTime", str);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strD);
        CommonRequestM.syncTotalListenTime(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.r>() { // from class: com.ximalaya.ting.android.host.c.s.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.earn.r rVar) {
                s.this.bTD = false;
                s.this.a(rVar);
                s.this.b(rVar);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                s.this.bTD = false;
                s.this.w(i, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0142  */
    public void a(com.ximalaya.ting.android.host.model.earn.r rVar) {
        Context myApplicationContext;
        long j;
        boolean z;
        if (rVar == null || (myApplicationContext = BaseApplication.getMyApplicationContext()) == null) {
            return;
        }
        q qVarRH = q.RH();
        String strCY = qVarRH.cY(myApplicationContext);
        if (TextUtils.isEmpty(strCY)) {
            return;
        }
        try {
            j = Long.parseLong(rVar.currentTimeMillis);
        } catch (Exception unused) {
            j = 0;
        }
        if (j == 0) {
            return;
        }
        String strAE = qVarRH.aE(j);
        if (TextUtils.isEmpty(strAE)) {
            return;
        }
        if (!strCY.equals(strAE)) {
            d.QV().c(p.RD().cV(myApplicationContext) + "", rVar.totalListenTime + "", j.Re().cR(myApplicationContext), rVar.currentTimeMillis);
            return;
        }
        int iCV = p.RD().cV(myApplicationContext);
        if (rVar.totalListenTime <= iCV) {
            e.log("小于本地时长，不符合条件不做合并");
            return;
        }
        HashMap map = new HashMap();
        map.put("listenTime", rVar.totalListenTime + "");
        map.put("currentTimeMillis", rVar.currentTimeMillis);
        map.put(Oauth2AccessToken.KEY_UID, rVar.uid + "");
        String strD = EncryptUtil.bH(myApplicationContext).d(myApplicationContext, map);
        e.log("校验签名操作-----");
        if (TextUtils.isEmpty(strD)) {
            e.log("合并操作，签名校验失败");
            return;
        }
        if (!strD.equals(rVar.signature)) {
            e.log("合并操作，签名校验失败");
            return;
        }
        int i = rVar.totalListenTime - iCV;
        e.log("需要合并到本地的时长为===" + i);
        q.RH().e(myApplicationContext, i, false);
        long jHp = hp(strAE);
        long jCR = j.Re().cR(myApplicationContext);
        if (jHp > 0) {
            long j2 = jCR - jHp;
            e.log("今天时间=" + j2);
            if (rVar.totalListenTime * 1000 > j2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        d.QV().a(iCV + "", rVar.totalListenTime + "", jCR, rVar.currentTimeMillis, z);
    }

    public long hp(String str) {
        try {
            Date date = new SimpleDateFormat("yyyyMMdd").parse(str);
            if (date == null) {
                return 0L;
            }
            return date.getTime();
        } catch (Exception unused) {
            return 0L;
        }
    }

    private boolean RR() {
        long jCR = j.Re().cR(BaseApplication.getMyApplicationContext());
        int iCV = p.RD().cV(BaseApplication.getMyApplicationContext());
        e.log("10分钟检测:" + jCR + "  生成：" + this.bUU + "   差：" + (jCR - this.bUU));
        StringBuilder sb = new StringBuilder();
        sb.append("1分钟收听检测:");
        sb.append(iCV);
        sb.append("  记录：");
        sb.append(this.bUV);
        sb.append("  差：");
        long j = (long) iCV;
        sb.append(j - this.bUV);
        e.log(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("检测是上次生成超过10分钟====");
        sb2.append(jCR - this.bUU > ((long) bUI));
        e.log(sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append("检测是上次收听超过1分钟====");
        sb3.append(j - this.bUV > ((long) bUL));
        e.log(sb3.toString());
        if (this.bUV == -1) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("切换到前台====，正常情况--");
            sb4.append(jCR - this.bUU > ((long) bUI));
            e.log(sb4.toString());
            return jCR - this.bUU > ((long) bUI);
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("切换到前台=用户一直没有任何收听的情况===，");
        sb5.append(jCR - this.bUU > ((long) bUI) && j - this.bUV > ((long) bUL));
        e.log(sb5.toString());
        return jCR - this.bUU > ((long) bUI) && j - this.bUV > ((long) bUL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.ximalaya.ting.android.host.model.earn.r rVar) {
        if (rVar == null) {
            w(-1, "数据异常");
            return;
        }
        this.bUU = rVar.lastTimeMillis;
        long jCR = j.Re().cR(BaseApplication.getMyApplicationContext());
        long j = rVar.lastTimeMillis + ((long) bUI);
        e.log("上次产生气泡时间:" + this.bUV + "  气泡个数:" + rVar.isCanCreateCoin);
        e.log("当前时间:" + jCR + "  下次时间：" + j);
        o.RB().dR(rVar.isCanCreateCoin);
        if (rVar.isCanCreateCoin) {
            e.log("气泡个数大于了---");
            RS();
            return;
        }
        if (jCR < j) {
            long j2 = (j - jCR) + 5000;
            long j3 = j2 >= 10000 ? j2 : 10000L;
            e.log("设置" + (j3 / 1000) + "后再次同步");
            this.bUP = 3;
            c(this.bUR, j3);
            return;
        }
        this.bUP = 4;
        this.bUV = p.RD().cV(BaseApplication.getMyApplicationContext());
        e.log("设置1分钟后再次检测，没有任何可以领取的，记录领取时长：" + this.bUV + "");
        c(this.bUS, (long) bUK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i, String str) {
        e.log("同步失败，设置下次请求时间为60s");
        this.bUP = 2;
        c(this.bUT, bUJ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RS() {
        this.bUM = true;
        this.bUN = true;
        this.bUO = true;
        com.ximalaya.ting.android.host.manager.p.a.removeCallbacks(this.bUR);
        com.ximalaya.ting.android.host.manager.p.a.removeCallbacks(this.bUS);
        com.ximalaya.ting.android.host.manager.p.a.removeCallbacks(this.bUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Runnable runnable, long j) {
        RS();
        if (runnable == this.bUR) {
            this.bUM = false;
        } else if (runnable == this.bUS) {
            this.bUN = false;
        } else if (runnable == this.bUT) {
            this.bUO = false;
        }
        com.ximalaya.ting.android.host.manager.p.a.d(runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean RT() {
        if (this.bTW == null) {
            e.log("isSyncOpen===null===");
            return true;
        }
        e.log("isSyncOpen===不null===" + this.bTW.isCanOpenSync());
        return this.bTW.isCanOpenSync();
    }

    private boolean RU() {
        return this.bTW != null;
    }

    public void release() {
        RS();
    }
}
