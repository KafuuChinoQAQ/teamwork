package com.ximalaya.ting.android.host.manager.statistic;

import android.bluetooth.BluetoothAdapter;
import android.os.Looper;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerService;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c {
    d(Looper looper, Track track) {
        super(looper);
        this.cRa.setId(track.getDataId());
        this.cRa.setLiveRoomId(track.getLiveRoomId());
        if (track.getAnnouncer() != null) {
            this.cRa.setAnchorId(track.getAnnouncer().getAnnouncerId());
        }
    }

    d(Looper looper, com.ximalaya.ting.android.opensdk.model.history.a aVar) {
        super(looper);
        this.cRa = aVar;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected void Yl() {
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmPlayResource(this.cRa.getXmUploadPlayResource());
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmTid(this.cRa.getTid());
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01e2 A[Catch: NumberFormatException -> 0x0203, TryCatch #1 {NumberFormatException -> 0x0203, blocks: (B:22:0x0118, B:24:0x011e, B:26:0x012a, B:28:0x0132, B:30:0x0138, B:32:0x0142, B:34:0x014a, B:36:0x015f, B:37:0x017d, B:39:0x0185, B:40:0x01a4, B:41:0x01c3, B:42:0x01e2, B:44:0x01e8, B:45:0x01ec), top: B:57:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x01e8 A[Catch: NumberFormatException -> 0x0203, TryCatch #1 {NumberFormatException -> 0x0203, blocks: (B:22:0x0118, B:24:0x011e, B:26:0x012a, B:28:0x0132, B:30:0x0138, B:32:0x0142, B:34:0x014a, B:36:0x015f, B:37:0x017d, B:39:0x0185, B:40:0x01a4, B:41:0x01c3, B:42:0x01e2, B:44:0x01e8, B:45:0x01ec), top: B:57:0x0118 }] */
    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.player.e.d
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
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.LIVE_ID, String.valueOf(this.cRa.getId()));
        map.put("roomId", String.valueOf(this.cRa.getLiveRoomId()));
        map.put(com.ximalaya.ting.android.host.xdcs.a.b.ANCHORID, String.valueOf(this.cRa.getAnchorId()));
        map.put("startedAt", String.valueOf(this.cRa.getStartTime()));
        if (this.cRa.getEndTime() == 0) {
            map.put("endedAt", String.valueOf(System.currentTimeMillis()));
        } else {
            map.put("endedAt", String.valueOf(this.cRa.getEndTime()));
        }
        map.put("duration", String.valueOf(this.cRa.getDuration()));
        map.put("breakSecond", String.valueOf(this.cRa.getStartedPosition() / 1000));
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
        if (Yn()) {
            map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, this.cRd.poll());
        }
        return map;
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yj() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adT();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a
    protected String Yk() {
        return com.ximalaya.ting.android.host.util.b.e.aad().adU();
    }

    @Override // com.ximalaya.ting.android.opensdk.player.e.a, com.ximalaya.ting.android.opensdk.b.c
    public void onError(int i, String str) {
        if (com.ximalaya.ting.android.xmutil.f.fN(BaseApplication.getMyApplicationContext())) {
            o.O("playstatisRequest", i + str);
        }
    }
}
