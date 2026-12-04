package com.ximalaya.ting.android.host.c;

import android.content.Context;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static volatile l bTJ;
    private com.ximalaya.ting.android.host.model.earn.j bTK;
    private boolean bTD = false;
    public boolean bTL = false;
    public boolean bTM = false;
    private boolean bTN = false;
    private boolean bTO = false;
    private boolean bTP = false;
    private boolean bTQ = false;
    private Set<com.ximalaya.ting.android.host.c.a.a> bTR = new CopyOnWriteArraySet();

    public static l Ri() {
        if (bTJ == null) {
            synchronized (l.class) {
                if (bTJ == null) {
                    bTJ = new l();
                }
            }
        }
        return bTJ;
    }

    public void Rj() {
        e.log("全局入口=请求setting");
        if (this.bTK == null && !this.bTD) {
            this.bTD = true;
            CommonRequestM.getGlobalFloatConfig(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.j>() { // from class: com.ximalaya.ting.android.host.c.l.1
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(com.ximalaya.ting.android.host.model.earn.j jVar) {
                    e.log("全局入口=setting请求成功");
                    l.this.bTD = false;
                    if (jVar != null && jVar.timeGoldRate > 0) {
                        l.this.bTK = jVar;
                        l.this.Rm();
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str) {
                    l.this.bTD = false;
                }
            });
        }
    }

    public void d(final com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.a> cVar) {
        HashMap map = new HashMap();
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        EncryptUtil encryptUtilBH = EncryptUtil.bH(myApplicationContext);
        map.put("currentTimeMillis", j.Re().cR(myApplicationContext) + "");
        String str = p.RD().cV(myApplicationContext) + "";
        map.put("listenTime", str);
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        String strD = encryptUtilBH.d(myApplicationContext, map);
        map.put("activtyId", "listenAward");
        map.put("nativeListenTime", str);
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strD);
        map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, "2");
        CommonRequestM.getFloatGenerateBall(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.a>() { // from class: com.ximalaya.ting.android.host.c.l.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.earn.a aVar) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onSuccess(aVar);
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str2) {
                com.ximalaya.ting.android.opensdk.b.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.onError(i, str2);
                }
            }
        });
    }

    public void Rk() {
        this.bTQ = true;
        Rl();
    }

    public void Rl() {
        if (this.bTQ && !this.bTP && com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext()) && j.Re().Rf()) {
            if (this.bTK == null) {
                Rj();
            } else {
                Rm();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rm() {
        e.log("全局入口=initNoLoginAndHasLoginConfig");
        if (this.bTD) {
            return;
        }
        this.bTD = true;
        if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
            e.log("全局入口=未登录请求21元==");
            com.ximalaya.ting.android.host.manager.l.i.a(new com.ximalaya.ting.android.host.manager.l.a.b() { // from class: com.ximalaya.ting.android.host.c.l.3
                @Override // com.ximalaya.ting.android.host.manager.l.a.b
                public void dQ(boolean z) {
                    e.log("全局入口=21元结束==" + z);
                    e.log("全局入口=init完成=");
                    l.this.bTD = false;
                    l.this.bTP = true;
                    if (z) {
                        l lVar = l.this;
                        lVar.bTL = true;
                        lVar.bTM = false;
                    } else {
                        l lVar2 = l.this;
                        lVar2.bTL = false;
                        lVar2.bTM = true;
                    }
                    for (com.ximalaya.ting.android.host.c.a.a aVar : l.this.bTR) {
                        if (aVar != null) {
                            aVar.b(null);
                        }
                    }
                }
            });
            return;
        }
        e.log("全局入口=处理已登录==");
        com.ximalaya.ting.android.host.model.earn.j jVar = this.bTK;
        if (jVar != null && !jVar.isCanOpenSync()) {
            e.log("全局入口=全局入口已经关闭了，不在展示==");
            this.bTP = true;
            this.bTL = false;
            this.bTM = false;
            for (com.ximalaya.ting.android.host.c.a.a aVar : this.bTR) {
                if (aVar != null) {
                    aVar.b(null);
                }
            }
            return;
        }
        e.log("全局入口=requestBallGenerateBall==");
        d(new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.a>() { // from class: com.ximalaya.ting.android.host.c.l.4
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.earn.a aVar2) {
                e.log("全局入口=requestBallGenerateBall=完成=");
                l.this.bTD = false;
                l.this.bTP = true;
                l lVar = l.this;
                lVar.bTL = false;
                lVar.bTM = true;
                if (aVar2 != null && aVar2.queryGoldIcon != null) {
                    l.this.bTM = aVar2.queryGoldIcon.showBall;
                }
                for (com.ximalaya.ting.android.host.c.a.a aVar3 : l.this.bTR) {
                    if (aVar3 != null) {
                        aVar3.b(aVar2);
                    }
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                l.this.bTD = false;
                e.log("全局入口=requestBallGenerateBall=失败=");
            }
        });
    }

    public boolean Rn() {
        return this.bTM;
    }

    public void dN(boolean z) {
        this.bTM = z;
    }

    public boolean Ro() {
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return false;
        }
        return this.bTL;
    }

    public void dO(boolean z) {
        this.bTN = z;
    }

    public void dP(boolean z) {
        this.bTO = z;
    }

    public void a(com.ximalaya.ting.android.host.c.a.a aVar) {
        if (aVar == null) {
            return;
        }
        e.log("全局金币=添加初始化监听");
        this.bTR.add(aVar);
    }

    public void b(com.ximalaya.ting.android.host.c.a.a aVar) {
        if (aVar == null) {
            return;
        }
        e.log("全局金币=移除初始化监听");
        this.bTR.remove(aVar);
    }

    public int Rp() {
        com.ximalaya.ting.android.host.model.earn.j jVar = this.bTK;
        if (jVar == null) {
            e.log("全局金币=获取倒计时间隔失败=0");
            return 0;
        }
        if (jVar.ballChangeInterval <= 0) {
            e.log("全局金币=获取倒计时间隔失败=0");
            return 0;
        }
        e.log("全局金币=获取倒计时间隔正确=");
        return (this.bTK.ballChangeInterval * 60000) + 2000;
    }

    public int Rq() {
        if (this.bTK.timeGoldRate <= 0) {
            e.log("全局金币=获取汇率错误=0");
            return 0;
        }
        e.log("全局金币=获取汇率正确=" + this.bTK.timeGoldRate);
        return this.bTK.timeGoldRate;
    }

    public void Rr() {
        this.bTP = false;
        this.bTL = false;
        this.bTM = false;
    }
}
