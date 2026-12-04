package com.ximalaya.ting.android.host.manager.statistic;

import android.os.Looper;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    a(Looper looper, Track track) {
        super(looper);
        this.cRa.setId(track.getDataId());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.player.e.d
    public Map<String, String> getParams() {
        HashMap map = new HashMap();
        map.put("activityLiveId", String.valueOf(this.cRa.getActivityId()));
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yj() {
        return com.ximalaya.ting.android.host.util.b.e.aad().aed();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yk() {
        return com.ximalaya.ting.android.host.util.b.e.aad().aee();
    }
}
