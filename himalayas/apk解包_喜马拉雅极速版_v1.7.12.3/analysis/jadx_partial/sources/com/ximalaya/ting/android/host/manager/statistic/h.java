package com.ximalaya.ting.android.host.manager.statistic;

import android.os.Looper;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class h extends c {
    h(Looper looper, Track track) {
        super(looper);
        this.cRa.setId(track.getDataId());
        if (track.getAlbum() != null) {
            this.cRa.setAlbumId(track.getAlbum().getAlbumId());
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.player.e.d
    public Map<String, String> getParams() {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, String.valueOf(this.cRa.getId()));
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, this.cRd.poll());
        if (this.cRa.getAlbumId() > 0) {
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.cRa.getAlbumId()));
        }
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yj() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adO();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yk() {
        if (this.cRa.getAlbumId() > 0) {
            return com.ximalaya.ting.android.host.util.b.e.aad().adQ();
        }
        return com.ximalaya.ting.android.host.util.b.e.aad().adP();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        if (!com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext()) || i == 604) {
            return;
        }
        o.O("trackCountNonceExpire", " code:" + i + " message:" + str);
    }
}
