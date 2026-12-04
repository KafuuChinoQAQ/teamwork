package com.ximalaya.ting.android.host.manager.j;

import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadTaskManager;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.httputil.Config;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    public int cbh;
    public String cbi;
    public int cbj;

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected void t(Track track) {
    }

    public f(IDownloadTaskManager iDownloadTaskManager, BaseDownloadTask baseDownloadTask) {
        super(iDownloadTaskManager, baseDownloadTask);
        this.cbh = 0;
        this.cbi = "";
        this.cbj = 0;
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected void Vs() {
        super.Vs();
        this.cbh = 0;
        this.cbi = "";
        this.cbj = 0;
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    public String VB() {
        if (TextUtils.isEmpty(this.track.getVideoDownloadUrl())) {
            return null;
        }
        String strED = com.ximalaya.ting.android.downloadservice.d.eD(this.track.getVideoDownloadUrl());
        if (TextUtils.isEmpty(this.cbb)) {
            return com.ximalaya.ting.android.downloadservice.d.ac(this.context, strED);
        }
        return this.cbb + File.separator + strED;
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    public void q(Throwable th) {
        o.O("download", "method:free:handleException:" + th.toString());
        super.q(th);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:70:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected HttpURLConnection a(Config config, final String str, final boolean z, String str2, Map<String, String> map, String str3) {
        HttpURLConnection httpURLConnectionA;
        long jCurrentTimeMillis;
        Config config2;
        int i;
        String strReplaceFirst;
        int responseCode;
        try {
            Config configA = Config.a(config);
            if (configA != null) {
                try {
                    if (!configA.cKd || TextUtils.isEmpty(configA.cKe) || str3 == null || !str3.startsWith("https://")) {
                        strReplaceFirst = str3;
                    } else {
                        strReplaceFirst = str3.replaceFirst("https://", "http://");
                    }
                    try {
                        httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.e.a(strReplaceFirst, configA, "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.j.f.1
                            @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                            public void e(HttpURLConnection httpURLConnection) {
                                httpURLConnection.setRequestProperty("RANGE", str);
                                if (z) {
                                    httpURLConnection.setRequestProperty("httpdnsType", "domain");
                                }
                            }
                        });
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                responseCode = httpURLConnectionA.getResponseCode();
                                this.cbi = str3;
                                this.cbh = responseCode;
                                if (responseCode == 416) {
                                    try {
                                        com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
                                        return httpURLConnectionA;
                                    } catch (Exception e) {
                                        e = e;
                                    }
                                } else {
                                    if (responseCode < 200 && responseCode < 300) {
                                        return httpURLConnectionA;
                                    }
                                    com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
                                    if (map != null || !map.containsKey(str2)) {
                                        return httpURLConnectionA;
                                    }
                                    if (this.cbj == 2) {
                                        return httpURLConnectionA;
                                    }
                                    this.cbj++;
                                    f(httpURLConnectionA);
                                    try {
                                        return a(configA, str, z, str2, map, str3.replace(str2, map.get(str2)));
                                    } catch (Exception e2) {
                                        e = e2;
                                        config2 = configA;
                                        jCurrentTimeMillis = jCurrentTimeMillis;
                                        httpURLConnectionA = httpURLConnectionA;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            jCurrentTimeMillis = 0;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        httpURLConnectionA = null;
                        jCurrentTimeMillis = 0;
                        config2 = configA;
                        com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", e.toString());
                        if (map != null) {
                        }
                        return httpURLConnectionA;
                    }
                } catch (Exception e6) {
                    e = e6;
                    httpURLConnectionA = null;
                    jCurrentTimeMillis = 0;
                    config2 = configA;
                    com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", e.toString());
                    if (map != null) {
                    }
                    return httpURLConnectionA;
                }
                config2 = configA;
            } else {
                strReplaceFirst = str3;
                httpURLConnectionA = com.ximalaya.ting.android.opensdk.httputil.e.a(strReplaceFirst, configA, "GET", new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.j.f.1
                    @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                    public void e(HttpURLConnection httpURLConnection) {
                        httpURLConnection.setRequestProperty("RANGE", str);
                        if (z) {
                            httpURLConnection.setRequestProperty("httpdnsType", "domain");
                        }
                    }
                });
                jCurrentTimeMillis = System.currentTimeMillis();
                responseCode = httpURLConnectionA.getResponseCode();
                this.cbi = str3;
                this.cbh = responseCode;
                if (responseCode == 416) {
                    com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
                    return httpURLConnectionA;
                }
                if (responseCode < 200) {
                }
                com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", "response code is " + responseCode);
                if (map != null) {
                }
                return httpURLConnectionA;
                config2 = configA;
            }
        } catch (Exception e7) {
            e = e7;
            httpURLConnectionA = null;
            jCurrentTimeMillis = 0;
            config2 = config;
        }
        com.ximalaya.ting.android.opensdk.httputil.j.i(str3, u.cD(this.context), jCurrentTimeMillis + "", e.toString());
        if (map != null || !map.containsKey(str2) || (i = this.cbj) == 2) {
            return httpURLConnectionA;
        }
        this.cbj = i + 1;
        f(httpURLConnectionA);
        return a(config2, str, z, str2, map, str3.replace(str2, map.get(str2)));
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected boolean VA() {
        try {
            CommonRequestM.getDownloadVideoInfoSync(this.track);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.j.a
    protected void b(BufferedInputStream bufferedInputStream) throws Exception {
        int i;
        this.caW = new RandomAccessFile(this.caS.getDownloadedFileSavePath(), "rwd");
        this.caW.seek(this.caW.length());
        byte[] bArr = new byte[this.caU];
        long j = 0;
        int i2 = 0;
        while (this.caS.isRunning() && (i = bufferedInputStream.read(bArr, 0, this.caU)) != -1) {
            this.caW.write(bArr, 0, i);
            i2 += i;
            j += (long) i;
            long j2 = i2;
            this.caY = j2;
            this.caS.setDownloadedSize(this.cba + j2);
            if (100 * j >= this.caS.getDownloadTotalSize() || Vz() >= 98) {
                if (this.caS.getDownloadStatus() == 1) {
                    this.caT.getDownloadService().dispatchDownloadEvent(1, this.caS);
                    j = 0;
                }
            }
        }
        kr(i2);
    }
}
