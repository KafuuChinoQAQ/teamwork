package com.ximalaya.ting.android.host.manager.statistic;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i extends c {
    i(Looper looper, Track track) {
        super(looper);
        this.cRa.setId(track.getDataId());
        if (track.getAlbum() != null) {
            this.cRa.setAlbumId(track.getAlbum().getAlbumId());
        }
        if (31 == track.getPlaySource()) {
            this.cRa.setOneKeyChannelId(track.getChannelId());
        }
    }

    i(Looper looper, com.ximalaya.ting.android.opensdk.model.history.a aVar) {
        super(looper);
        this.cRa = aVar;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void Yl() {
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource(this.cRa.getXmUploadPlayResource());
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmTid(this.cRa.getTid());
    }

    /* JADX WARN: Code duplicated, block: B:55:0x02cb A[Catch: NumberFormatException -> 0x02ec, TryCatch #1 {NumberFormatException -> 0x02ec, blocks: (B:35:0x0201, B:37:0x0207, B:39:0x0213, B:41:0x021b, B:43:0x0221, B:45:0x022b, B:47:0x0233, B:49:0x0248, B:50:0x0266, B:52:0x026e, B:53:0x028d, B:54:0x02ac, B:55:0x02cb, B:57:0x02d1, B:58:0x02d5), top: B:82:0x0201 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x02d1 A[Catch: NumberFormatException -> 0x02ec, TryCatch #1 {NumberFormatException -> 0x02ec, blocks: (B:35:0x0201, B:37:0x0207, B:39:0x0213, B:41:0x021b, B:43:0x0221, B:45:0x022b, B:47:0x0233, B:49:0x0248, B:50:0x0266, B:52:0x026e, B:53:0x028d, B:54:0x02ac, B:55:0x02cb, B:57:0x02d1, B:58:0x02d5), top: B:82:0x0201 }] */
    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.player.e.d
    @SuppressLint({"MissingPermission"})
    public Map<String, String> getParams() {
        if (this.cRa.getConnect_type() == 1) {
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (!defaultAdapter.isEnabled() || defaultAdapter.getProfileConnectionState(2) != 2) {
                    this.cRa.setConnectType(0);
                    this.cRa.setConnectDevice(0);
                    this.cRa.setConnectDeviceName(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, String.valueOf(this.cRa.getId()));
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, String.valueOf(this.cRa.getAlbumId()));
        com.ximalaya.ting.android.routeservice.service.c.c cVar = (com.ximalaya.ting.android.routeservice.service.c.c) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.c.c.class);
        if (cVar != null) {
            com.ximalaya.ting.android.xmutil.d.d("HistoryManagerForPlay", " sendData set direction = " + cVar.au(this.cRa.getAlbumId()));
            map.put("direction", String.valueOf(cVar.au(this.cRa.getAlbumId())));
        }
        map.put("recSrc", this.cRa.getRecSrc());
        map.put("recTrack", this.cRa.getRecTrack());
        if (this.cRa.getRecTrack() == null) {
            com.ximalaya.ting.android.xmutil.d.d(getClass().getSimpleName(), "mXmPlayRecord.getRecTrack()==null true");
        }
        if (this.cRa.getRecTrack() != null && (this.cRa.getRecTrack().equals(com.ximalaya.ting.android.opensdk.a.b.cJC) || com.ximalaya.ting.android.opensdk.a.b.cJD.equals(this.cRa.getRecTrack()))) {
            map.put("withoutHistory", "true");
            map.put(com.ximalaya.ting.android.host.xdcs.a.b.CHANNEL_ID, this.cRa.getOneKeyChannelId() + "");
        }
        map.put("playType", String.valueOf(this.cRa.getPlayType()));
        map.put("connectType", String.valueOf(this.cRa.getConnect_type()));
        map.put("connectDevice", String.valueOf(this.cRa.getConnect_device()));
        map.put("connectDeviceName", this.cRa.getConnect_deviceName());
        map.put("startedAt", String.valueOf(this.cRa.getStartTime()));
        if (this.cRa.getEndTime() == 0) {
            map.put("endedAt", String.valueOf(System.currentTimeMillis()));
        } else {
            map.put("endedAt", String.valueOf(this.cRa.getEndTime()));
        }
        map.put("duration", String.valueOf(this.cRa.getDuration()));
        map.put("listenedDuration", String.valueOf(this.cRa.getListenedDuration()));
        map.put("breakSecond", String.valueOf(this.cRa.getBreakSecond()));
        map.put("playUrl", this.cRa.getTrack_url());
        map.put("sendDataTime", String.valueOf(System.currentTimeMillis()));
        map.put("blockCount", String.valueOf(this.cRa.getBlockCount()));
        map.put("blockDuration", String.valueOf(this.cRa.getBlockDuration()));
        map.put("playSource", String.valueOf(this.cRa.getPlaySource()));
        String string = BaseApplication.getMyApplicationContext() != null ? m.fr(BaseApplication.getMyApplicationContext()).getString("downloadedSize") : null;
        if (string != null) {
            try {
                if (Long.valueOf(string) != null && Long.valueOf(string).longValue() == 0 && this.cRa.getDuration() > 0) {
                    String strAmT = XmPlayerService.anZ() != null ? XmPlayerService.anZ().amT() : null;
                    if (strAmT != null) {
                        if (strAmT.contains("m3u8")) {
                            int iIndexOf = strAmT.indexOf("m3u8");
                            String strSubstring = strAmT.substring(iIndexOf - 3, iIndexOf - 1);
                            if ("24".equals(strSubstring)) {
                                map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
                            }
                            if ("64".equals(strSubstring)) {
                                map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 7800));
                            }
                        } else {
                            map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
                        }
                    } else {
                        map.put(com.umeng.analytics.pro.b.E, "" + (this.cRa.getDuration() * 2600));
                    }
                } else {
                    if (TextUtils.isEmpty(string)) {
                        string = String.valueOf(0);
                    }
                    map.put(com.umeng.analytics.pro.b.E, "" + string);
                }
            } catch (NumberFormatException unused) {
                if (TextUtils.isEmpty(string)) {
                    string = String.valueOf(0);
                }
                map.put(com.umeng.analytics.pro.b.E, string);
            }
        } else {
            if (TextUtils.isEmpty(string)) {
                string = String.valueOf(0);
            }
            map.put(com.umeng.analytics.pro.b.E, "" + string);
        }
        if (!l.c(this.cRa.getSwitchInSecs())) {
            StringBuilder sb = new StringBuilder();
            Iterator<Integer> it = this.cRa.getSwitchInSecs().iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            map.put("switchInSecs", sb.substring(0, sb.length() - 1));
        }
        if (!l.c(this.cRa.getSwitchOutSecs())) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<Integer> it2 = this.cRa.getSwitchOutSecs().iterator();
            while (it2.hasNext()) {
                sb2.append(it2.next().intValue());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            map.put("switchOutSecs", sb2.substring(0, sb2.length() - 1));
        }
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, this.cRd.poll());
        map.put("playApp", "1");
        map.put("isAutoNext", this.cRa.getNextType() + "");
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yj() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adR();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yk() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adS();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        if (this.mParams != null) {
            C(this.mParams);
        }
        if (com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext())) {
            o.O("playstatisRequest", i + str);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void C(Map<String, String> map) {
        try {
            Object objA = l.a(map, (Class<?>) com.ximalaya.ting.android.host.model.s.b.class);
            if (objA instanceof com.ximalaya.ting.android.host.model.s.b) {
                if (!TextUtils.isEmpty(com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getPlayOffLineXmPlayResourceCookie())) {
                    ((com.ximalaya.ting.android.host.model.s.b) objA).setPlayResource(com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getPlayOffLineXmPlayResourceCookie());
                }
                com.ximalaya.ting.android.opensdk.util.b bVar = new com.ximalaya.ting.android.opensdk.util.b(BaseApplication.getMyApplicationContext(), "off_line_play_statistic");
                String string = bVar.getString("off_line_play_statistic_upload");
                Gson gsonYU = new com.google.gson.f().yS().yU();
                if (TextUtils.isEmpty(string)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add((com.ximalaya.ting.android.host.model.s.b) objA);
                    bVar.av("off_line_play_statistic_upload", gsonYU.toJson(arrayList, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.statistic.i.1
                    }.getType()));
                } else {
                    List arrayList2 = (List) gsonYU.fromJson(string, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.statistic.i.2
                    }.getType());
                    if (!l.c(arrayList2)) {
                        arrayList2.add((com.ximalaya.ting.android.host.model.s.b) objA);
                    } else {
                        arrayList2 = new ArrayList();
                        arrayList2.add((com.ximalaya.ting.android.host.model.s.b) objA);
                    }
                    bVar.av("off_line_play_statistic_upload", gsonYU.toJson(arrayList2, new com.google.gson.c.a<List<com.ximalaya.ting.android.host.model.s.b>>() { // from class: com.ximalaya.ting.android.host.manager.statistic.i.3
                    }.getType()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
