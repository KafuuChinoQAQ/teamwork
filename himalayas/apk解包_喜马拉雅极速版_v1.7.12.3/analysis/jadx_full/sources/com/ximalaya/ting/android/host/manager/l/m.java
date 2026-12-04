package com.ximalaya.ting.android.host.manager.l;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.c.p;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static String ccH = "one_yuan_enable_";
    private static volatile m ccI;
    public int ccJ = -1;
    public long ccK = -1;
    public long ccL = -1;
    public int ccM = 0;
    public int ccN = -1;
    public boolean ccO = false;

    private m() {
    }

    public static m Wp() {
        if (ccI == null) {
            synchronized (m.class) {
                if (ccI == null) {
                    ccI = new m();
                }
            }
        }
        return ccI;
    }

    public void init() {
        this.ccO = true;
    }

    public void Wq() {
        Context myApplicationContext;
        if (this.ccO && this.ccM < 3 && (myApplicationContext = BaseApplication.getMyApplicationContext()) != null) {
            com.ximalaya.ting.android.host.c.e.log("1元提现:请求检测");
            if (!com.ximalaya.ting.android.framework.g.b.cr(myApplicationContext)) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:后台不发起请求");
                return;
            }
            if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:未登录，不发起请求");
                return;
            }
            if (com.ximalaya.ting.android.opensdk.util.m.fr(myApplicationContext).getBoolean(ccH + com.ximalaya.ting.android.host.manager.a.c.getUid(), false)) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:不符合条件，或者已经弹过弹框");
                return;
            }
            if (this.ccK > 0) {
                if (SystemClock.elapsedRealtime() - this.ccK < (com.ximalaya.ting.android.opensdk.a.b.isDebug ? 1 : 5) * 60000) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求间隔小于5分钟，不发起请求");
                    return;
                }
            }
            if (this.ccL > 0 && SystemClock.elapsedRealtime() - this.ccL < 60000) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:1分钟内，不发检测");
                return;
            }
            int iCV = p.RD().cV(myApplicationContext);
            int i = this.ccJ;
            if (i > 0 && iCV < i * 60) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:本地收听时长小于，服务任务的" + this.ccJ + "分钟，不发起请求");
                this.ccL = SystemClock.elapsedRealtime();
                return;
            }
            if (this.ccN > 0 && iCV >= this.ccJ * 60) {
                com.ximalaya.ting.android.host.c.e.log("尝试完成1元体现任务" + this.ccJ + "分钟，不发起请求");
                Wr();
                return;
            }
            Ws();
        }
    }

    public void Wr() {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.host.c.e.log("1元提现:网络异常不发请求");
            return;
        }
        com.ximalaya.ting.android.host.c.e.log("1元提现:尝试完成1元体现任务");
        HashMap map = new HashMap();
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        EncryptUtil encryptUtilBH = EncryptUtil.bH(myApplicationContext);
        String str = com.ximalaya.ting.android.host.c.j.Re().cR(myApplicationContext) + "";
        map.put("currentTimeMillis", str);
        String str2 = p.RD().cV(myApplicationContext) + "";
        map.put("listenTime", str2);
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        String strD = encryptUtilBH.d(myApplicationContext, map);
        com.google.gson.n nVar = new com.google.gson.n();
        com.google.gson.h hVar = new com.google.gson.h();
        hVar.a(Integer.valueOf(this.ccN));
        nVar.a("taskIds", hVar);
        com.google.gson.n nVar2 = new com.google.gson.n();
        nVar2.r(com.ximalaya.ting.android.hybridview.e.a.a.cIe, strD);
        nVar2.a(Oauth2AccessToken.KEY_UID, Long.valueOf(com.ximalaya.ting.android.host.manager.a.c.getUid()));
        nVar2.r("listenTime", str2);
        nVar2.r("currentTimeMillis", str);
        nVar.r("content", nVar2.toString());
        CommonRequestM.requestOneYuanFinish(nVar, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.l.m.1
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str3) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:任务完成请求==success");
                m.this.Ws();
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str3) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:任务完成请求==error");
                m.this.Ws();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ws() {
        if (!com.ximalaya.ting.android.host.util.c.c.eB(BaseApplication.getMyApplicationContext())) {
            com.ximalaya.ting.android.host.c.e.log("1元提现:网络异常不发请求");
            return;
        }
        HashMap map = new HashMap();
        com.ximalaya.ting.android.host.c.e.log("1元提现:开始发起请求");
        this.ccM++;
        CommonRequestM.requestOneYuanExtractMoney(map, new com.ximalaya.ting.android.opensdk.b.c<com.ximalaya.ting.android.host.model.earn.l>() { // from class: com.ximalaya.ting.android.host.manager.l.m.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(com.ximalaya.ting.android.host.model.earn.l lVar) {
                if (lVar == null) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求失败=数据异常");
                    m.this.ccK = SystemClock.elapsedRealtime();
                    return;
                }
                m.this.ccJ = lVar.listenTime + 1;
                m.this.ccN = lVar.taskId;
                com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功=" + m.this.ccJ);
                if (!lVar.hasTask) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==没有任务，保存，之后不再发起请求");
                    com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(m.ccH + com.ximalaya.ting.android.host.manager.a.c.getUid(), true);
                    return;
                }
                if (!lVar.withdrawEnable) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==有任务，但是还没完成");
                    return;
                }
                if (!com.ximalaya.ting.android.framework.g.b.cr(BaseApplication.getMyApplicationContext())) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==可以弹框，后台不发起弹框");
                    return;
                }
                com.ximalaya.ting.android.host.model.earn.c cVar = new com.ximalaya.ting.android.host.model.earn.c(2);
                cVar.linkUrl = lVar.jumpUrl;
                cVar.imageUrl = k.Wn();
                if (TextUtils.isEmpty(cVar.linkUrl) || TextUtils.isEmpty(cVar.imageUrl)) {
                    com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==url或者image为null，不进行弹框");
                } else {
                    h.a(cVar, new com.ximalaya.ting.android.host.manager.l.a.c() { // from class: com.ximalaya.ting.android.host.manager.l.m.2.1
                        @Override // com.ximalaya.ting.android.host.manager.l.a.c
                        public void Wu() {
                            com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==可以弹框，弹框失败");
                        }

                        @Override // com.ximalaya.ting.android.host.manager.l.a.c
                        public void Wv() {
                            com.ximalaya.ting.android.host.c.e.log("1元提现:请求成功==弹出1元体现弹框，弹出成功");
                            com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).j(m.ccH + com.ximalaya.ting.android.host.manager.a.c.getUid(), true);
                        }
                    });
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                com.ximalaya.ting.android.host.c.e.log("1元提现:请求失败");
                m.this.ccK = SystemClock.elapsedRealtime();
            }
        });
    }

    public static void Wt() {
        com.ximalaya.ting.android.opensdk.util.m.fr(BaseApplication.getMyApplicationContext()).jW(ccH + com.ximalaya.ting.android.host.manager.a.c.getUid());
    }
}
