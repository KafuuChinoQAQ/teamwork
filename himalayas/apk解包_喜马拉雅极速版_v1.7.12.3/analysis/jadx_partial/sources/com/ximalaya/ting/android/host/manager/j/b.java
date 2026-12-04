package com.ximalaya.ting.android.host.manager.j;

import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.httputil.m;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.player.MediadataCrytoUtil;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    public b(IDownloadTaskManager iDownloadTaskManager, BaseDownloadTask baseDownloadTask) {
        super(iDownloadTaskManager, baseDownloadTask);
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    public void q(Throwable th) {
        com.ximalaya.ting.android.routeservice.service.f.b bVar = (com.ximalaya.ting.android.routeservice.service.f.b) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.f.b.class);
        if (bVar != null) {
            bVar.O("download", "method:charge:handleException:" + th.toString());
        }
        super.q(th);
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected HttpURLConnection a(Config config, final String str, boolean z, String str2, Map<String, String> map, String str3) throws Exception {
        HttpURLConnection httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.e.a(this.track.getDownloadUrl(), Config.a(config), "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.j.b.1
            @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
            public void e(HttpURLConnection httpURLConnection) {
                httpURLConnection.setRequestProperty("RANGE", str);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            int responseCode = httpURLConnectionA.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                com.ximalaya.ting.android.opensdk.httputil.j.i(this.track.getDownloadUrl(), u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
            }
        } catch (IOException e) {
            com.ximalaya.ting.android.opensdk.httputil.j.i(this.track.getDownloadUrl(), u.cD(this.context), jCurrentTimeMillis + "", e.toString());
        }
        return httpURLConnectionA;
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected boolean VA() {
        HashMap map = new HashMap();
        map.put("track_id", String.valueOf(this.track.getDataId()));
        try {
            this.track.setDownloadUrl(CommonRequestM.getChargeDownloadUrl(map, this.track));
            if (!this.track.isAuthorized()) {
                com.ximalaya.ting.android.framework.g.g.fz("没有权限下载");
                return false;
            }
            try {
                if (map.containsKey("totalLength")) {
                    this.caZ = Long.parseLong((String) map.get("totalLength"));
                }
                if (map.containsKey("highestQualityLevel")) {
                    this.track.setHighestQualityLevel(Integer.parseInt((String) map.get("highestQualityLevel")));
                    if (map.containsKey("downloadQualityLevel")) {
                        this.track.setDownloadQualityLevel(Integer.parseInt((String) map.get("downloadQualityLevel")));
                        if (map.containsKey("authorizedType")) {
                            this.track.setAuthorizedType(Integer.parseInt((String) map.get("authorizedType")));
                        }
                        if (!TextUtils.isEmpty(this.track.getDownloadUrl())) {
                            return true;
                        }
                        com.ximalaya.ting.android.framework.g.g.fz("获取付费地址错误");
                        this.caV.M("exceptionStr=获取付费地址错误trackStr=" + this.track.toString(), "cdn_unknown_exception");
                        Vv();
                        return false;
                    }
                    com.ximalaya.ting.android.framework.g.g.fy("获取付费下载地址出错：downloadQualityLevel");
                    return false;
                }
                com.ximalaya.ting.android.framework.g.g.fy("获取付费下载地址出错：highestQualityLevel");
                return false;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            if (e2 instanceof m) {
                m mVar = (m) e2;
                if (mVar.getErrorCode() == -1) {
                    com.ximalaya.ting.android.framework.g.g.fz("服务端异常");
                    this.caV.M("exceptionStr=" + mVar.getErrorMessage() + "trackStr=" + this.track.toString(), "cdn_unknown_exception");
                    Vv();
                } else if (mVar.getErrorCode() == 726) {
                    com.ximalaya.ting.android.framework.g.g.fz("请购买该声音");
                    this.caV.M("exceptionStr=" + mVar.getErrorMessage() + "trackStr=" + this.track.toString(), "cdn_unknown_exception");
                    Vv();
                } else if (mVar.getErrorCode() == 998) {
                    com.ximalaya.ting.android.framework.g.g.fz(mVar.getErrorMessage());
                    this.caV.M("exceptionStr=" + mVar.getErrorMessage() + "trackStr=" + this.track.toString(), "cdn_unknown_exception");
                    Vv();
                }
            } else {
                this.caV.M("exceptionStr=" + e2.getMessage() + "trackStr=" + this.track.toString(), "cdn_unknown_exception");
                Vv();
            }
            return false;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected void t(Track track) {
        boolean z = !TextUtils.isEmpty(track.getDownloadedSaveFilePath()) && track.getDownloadedSaveFilePath().endsWith(".xm");
        if (track.getChargeFileSize() > 0) {
            z = true;
        }
        if (!TextUtils.isEmpty(track.getDownloadUrl()) && !track.getDownloadUrl().contains("buy_key")) {
            z = true;
        }
        if (z) {
            com.ximalaya.ting.android.downloadservice.d.f(track);
            track.setDownloadedSaveFilePath("");
            track.setDownloadedSize(0L);
            com.ximalaya.ting.android.downloadservice.d.d(track);
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    public String VB() {
        if (TextUtils.isEmpty(this.track.getDownloadUrl())) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(com.ximalaya.ting.android.downloadservice.d.eD(this.track.getDownloadUrl()));
        stringBuffer.append(".x2m");
        if (TextUtils.isEmpty(this.cbb)) {
            return com.ximalaya.ting.android.downloadservice.d.ac(this.context, stringBuffer.toString());
        }
        return this.cbb + File.separator + stringBuffer.toString();
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected void b(BufferedInputStream bufferedInputStream) throws Exception {
        int i;
        boolean z;
        int i2;
        this.caW = new RandomAccessFile(this.track.getDownloadedSaveFilePath(), "rwd");
        this.caW.seek(this.caW.length());
        byte[] bArr = new byte[this.caU];
        int i3 = -1;
        long j = 0;
        if (this.track.getDownloadedSize() == 0) {
            byte[] bArrU = new byte[MediadataCrytoUtil.cUI];
            int i4 = 0;
            while (i4 < MediadataCrytoUtil.cUI && (i2 = bufferedInputStream.read(bArrU, i4, bArrU.length - i4)) != -1) {
                i4 += i2;
            }
            if (i4 == MediadataCrytoUtil.cUI) {
                bArrU = MediadataCrytoUtil.aqy().u(bArrU);
                z = false;
            } else {
                z = true;
            }
            this.caW.write(bArrU, 0, i4);
            i = i4 + 0;
            this.track.setDownloadedSize(i);
            this.caT.getDownloadService().dispatchDownloadEvent(1, this.caS);
        } else {
            i = 0;
            z = false;
        }
        while (!z && this.caS.isRunning()) {
            int i5 = bufferedInputStream.read(bArr, 0, this.caU);
            if (i5 == i3) {
                break;
            }
            this.caW.write(bArr, 0, i5);
            i += i5;
            j += (long) i5;
            long j2 = i;
            this.caY = j2;
            this.track.setDownloadedSize(this.cba + j2);
            if ((100 * j >= this.track.getDownloadSize() || Vz() >= 98) && this.track.getDownloadStatus() == 1) {
                this.caT.getDownloadService().dispatchDownloadEvent(1, this.caS);
                i3 = -1;
                j = 0;
            } else {
                i3 = -1;
            }
        }
        kr(i);
        VC();
    }

    private void VC() {
        if (this.caZ == 0 || this.track.getDownloadSize() == this.caZ) {
            return;
        }
        o.O("ChargeDownloadsizeNotEqualTrackInfoSize", "[getDownloadedSize=" + this.track.getDownloadedSize() + "]!=[getDownloadSizeFromRick=" + this.caZ + "][responseSize=" + this.track.getDownloadSize() + "]trackStr=" + this.track.toString());
    }
}
