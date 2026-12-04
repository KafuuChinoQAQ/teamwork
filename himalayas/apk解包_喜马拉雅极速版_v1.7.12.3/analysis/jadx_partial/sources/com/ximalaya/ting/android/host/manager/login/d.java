package com.ximalaya.ting.android.host.manager.login;

import android.content.Context;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static volatile d ceV;
    private IConfigureCenter.ConfigFetchCallback ccE;

    private d() {
    }

    public static d XA() {
        if (ceV == null) {
            synchronized (d.class) {
                if (ceV == null) {
                    ceV = new d();
                }
            }
        }
        return ceV;
    }

    public void dJ(final Context context) {
        e.log("initQuickLoginInitApplication初始化");
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            e.log("已经登录不发起--initQuickLoginInitApplication");
            return;
        }
        if (!com.ximalaya.ting.android.host.util.a.l.eu(context)) {
            e.log("没有sim不发起--initQuickLoginInitApplication");
            return;
        }
        com.ximalaya.ting.android.configurecenter.d dVarHu = com.ximalaya.ting.android.configurecenter.d.Hu();
        e.log("获取配置中心---");
        try {
            dVarHu.getBool("ximalaya_lite", "oneKeyLogin");
            e.log("配置中心获取成功---");
            f.dK(context);
        } catch (Exception unused) {
            e.log("配置中心获取失败--注册监听--");
            if (this.ccE == null) {
                this.ccE = new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.login.d.1
                    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                    public void onUpdateSuccess() {
                        e.log("配置中心更新成功---onUpdateSuccess===");
                        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(d.this.ccE);
                        f.dK(context);
                    }

                    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                    public void onRequestError() {
                        e.log("配置中心更新失败---onUpdateSuccess===");
                        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(d.this.ccE);
                    }
                };
                com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(this.ccE);
            }
        }
    }

    public void release() {
        e.log("配置中心更新失败---release释放监听===");
        if (this.ccE != null) {
            com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(this.ccE);
        }
    }
}
