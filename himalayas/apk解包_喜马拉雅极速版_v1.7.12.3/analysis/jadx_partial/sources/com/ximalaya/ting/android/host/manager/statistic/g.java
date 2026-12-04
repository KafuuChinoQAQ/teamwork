package com.ximalaya.ting.android.host.manager.statistic;

import android.os.Looper;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g extends c {
    g(Looper looper, Track track) {
        super(looper);
        if (PlayableModel.KIND_SCHEDULE.equals(track.getKind())) {
            this.cRa.setId(track.getRadioId());
        } else if (PlayableModel.KIND_RADIO.equals(track.getKind())) {
            this.cRa.setId(track.getDataId());
        }
    }

    g(Looper looper, com.ximalaya.ting.android.opensdk.model.history.a aVar) {
        super(looper);
        this.cRa = aVar;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void Yl() {
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource(this.cRa.getXmUploadPlayResource());
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmTid(this.cRa.getTid());
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.player.e.d
    public Map<String, String> getParams() {
        HashMap map = new HashMap();
        map.put("radioId", String.valueOf(this.cRa.getId()));
        map.put("programScheduleId", String.valueOf(this.cRa.getProgramScheduleId()));
        map.put("programId", String.valueOf(this.cRa.getProgramId()));
        map.put("startedAt", String.valueOf(this.cRa.getStartTime()));
        map.put("endedAt", String.valueOf(this.cRa.getEndTime()));
        map.put("duration", String.valueOf(this.cRa.getDuration()));
        map.put("breakSecond", String.valueOf(this.cRa.getStartedPosition()));
        map.put("playUrl", this.cRa.getTrack_url());
        String strAmT = XmPlayerService.anZ() != null ? XmPlayerService.anZ().amT() : null;
        if (strAmT != null) {
            if (strAmT.contains("m3u8")) {
                int iIndexOf = strAmT.indexOf("m3u8");
                String strSubstring = strAmT.substring(iIndexOf - 3, iIndexOf - 1);
                if (strSubstring.equals("24")) {
                    map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
                }
                if (strSubstring.equals("64")) {
                    map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 7800));
                }
            } else {
                map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
            }
        } else {
            map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
        }
        map.put("blockCount", String.valueOf(this.cRa.getBlockCount()));
        map.put("blockDuration", String.valueOf(this.cRa.getBlockDuration()));
        map.put("playSource", String.valueOf(this.cRa.getPlaySource()));
        map.put("sendDataTime", String.valueOf(System.currentTimeMillis()));
        map.put("playApp", "1");
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yj() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adX();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yk() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adY();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        if (com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext())) {
            o.O("playstatisRequest", i + str);
        }
    }
}
