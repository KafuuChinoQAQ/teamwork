package com.ximalaya.ting.android.host.manager.l;

import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static volatile l ccD;
    private IConfigureCenter.ConfigFetchCallback ccE;

    public interface a {
        void MK();

        void ML();
    }

    private l() {
    }

    public static l Wo() {
        if (ccD == null) {
            synchronized (l.class) {
                if (ccD == null) {
                    ccD = new l();
                }
            }
        }
        return ccD;
    }

    public void a(final a aVar) {
        try {
            com.ximalaya.ting.android.host.c.e.log("开始获取配置中心数据====");
            com.ximalaya.ting.android.configurecenter.d dVarHu = com.ximalaya.ting.android.configurecenter.d.Hu();
            com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "loginReward");
            com.ximalaya.ting.android.host.c.e.log("获取配置中心成功字段====loginReward");
            dVarHu.getBool("ximalaya_lite", "userPortraitSwitch");
            com.ximalaya.ting.android.host.c.e.log("获取配置中心成功字段====userPortraitSwitch");
            if (aVar != null) {
                com.ximalaya.ting.android.host.c.e.log("获取成功了====发起回调");
                aVar.MK();
            }
        } catch (Exception e) {
            if (this.ccE == null) {
                this.ccE = new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.l.l.1
                    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                    public void onUpdateSuccess() {
                        com.ximalaya.ting.android.host.c.e.log("配置中心数据的领钱数据=======11===" + com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "loginReward", "-1"));
                        com.ximalaya.ting.android.host.c.e.log("配置中心监听到了回调===onUpdateSuccess");
                        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(l.this.ccE);
                        com.ximalaya.ting.android.host.c.e.log("配置中心监听到了回调===onUpdateSuccess+fan注册+回调");
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.MK();
                        }
                    }

                    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                    public void onRequestError() {
                        com.ximalaya.ting.android.host.c.e.log("配置中心监听到了回调===onRequestError");
                        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(l.this.ccE);
                        com.ximalaya.ting.android.host.c.e.log("配置中心监听到了回调===onRequestError===回调了");
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.ML();
                        }
                    }
                };
                com.ximalaya.ting.android.host.c.e.log("获取配置中心数据错误，没有获取到数据，注册监听==" + e);
                com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(this.ccE);
                com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.l.l.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.ximalaya.ting.android.host.c.e.log("注册3秒未释放监听，此处进行释放");
                        if (l.this.ccE != null) {
                            com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(l.this.ccE);
                        }
                    }
                }, 10000L);
            }
        }
    }

    public void release() {
        com.ximalaya.ting.android.host.c.e.log("release释放监听");
        if (this.ccE != null) {
            com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(this.ccE);
        }
    }
}
