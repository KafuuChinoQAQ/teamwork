package com.ximalaya.ting.android.host.manager.q;

import android.content.Context;
import com.ximalaya.ting.android.opensdk.model.history.HistoryModel;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.ximalaya.ting.android.routeservice.service.c.a {
    private Context mContext;

    private b() {
    }

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        this.mContext = context;
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.a
    public void el(boolean z) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).el(z);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.a
    public void ek(boolean z) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).ek(z);
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.c.a
    public void c(HistoryModel historyModel) {
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.mContext)) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).c(historyModel);
        }
    }
}
