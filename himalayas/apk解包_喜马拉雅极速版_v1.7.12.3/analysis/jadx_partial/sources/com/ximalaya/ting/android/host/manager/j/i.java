package com.ximalaya.ting.android.host.manager.j;

import android.content.Context;
import com.ximalaya.ting.android.opensdk.model.track.Track;

/* JADX INFO: loaded from: classes2.dex */
public class i implements com.ximalaya.ting.android.routeservice.service.a.a {
    private Context mContext;

    @Override // com.ximalaya.ting.android.routeservice.base.IService
    public void init(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
    }

    @Override // com.ximalaya.ting.android.routeservice.service.a.a
    public String aM(long j) {
        com.ximalaya.ting.android.downloadservice.a.a.bG(this.mContext);
        Track trackAo = com.ximalaya.ting.android.downloadservice.a.c.ao(j);
        if (trackAo != null) {
            return trackAo.getDownloadedSaveFilePath();
        }
        return null;
    }
}
