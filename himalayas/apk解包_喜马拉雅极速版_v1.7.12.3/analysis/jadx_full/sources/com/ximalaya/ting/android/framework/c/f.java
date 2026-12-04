package com.ximalaya.ting.android.framework.c;

import android.content.Context;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public long bth;
    public long bti;
    public long bte = 0;
    public long downloadTime = 0;
    public long btf = 0;
    public long btg = 0;
    public float btj = 0.0f;
    public boolean btk = false;
    public boolean btl = false;
    public com.ximalaya.ting.android.player.a.a btm = new com.ximalaya.ting.android.player.a.a();

    public void a(Throwable th, long j, Context context) {
        if (th instanceof MalformedURLException) {
            this.btk = true;
            this.btl = true;
            com.ximalaya.ting.android.player.a.a aVar = this.btm;
            if (aVar != null) {
                aVar.mp("0.0");
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                this.btm.mr("dns_fail");
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
                this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } else if (th instanceof UnknownHostException) {
            this.btk = true;
            this.btl = true;
            com.ximalaya.ting.android.player.a.a aVar2 = this.btm;
            if (aVar2 != null) {
                aVar2.mp("0.0");
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                this.btm.mr("dns_fail");
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
                this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } else if (th instanceof ConnectTimeoutException) {
            this.btk = true;
            this.btl = true;
            com.ximalaya.ting.android.player.a.a aVar3 = this.btm;
            if (aVar3 != null) {
                aVar3.mp("0.0");
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                this.btm.mr("cdn_connect_timeout");
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
                this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } else if (th instanceof SocketTimeoutException) {
            this.btl = true;
            this.btk = true;
            com.ximalaya.ting.android.player.a.a aVar4 = this.btm;
            if (aVar4 != null) {
                aVar4.mp("0.0");
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                this.btm.mr("cdn_socket_timeout");
                this.btm.mq(String.valueOf(th) + com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.fB(true);
                this.btm.mk("failed");
                this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } else if (th instanceof FileNotFoundException) {
            this.btk = true;
            this.btl = true;
            com.ximalaya.ting.android.player.a.a aVar5 = this.btm;
            if (aVar5 != null) {
                aVar5.mp("0.0");
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                this.btm.mr("system_exception");
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
                this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            }
        } else if (th instanceof IOException) {
            this.btk = true;
            this.btl = true;
            com.ximalaya.ting.android.player.a.a aVar6 = this.btm;
            if (aVar6 != null) {
                if (TextUtils.isEmpty(aVar6.arb())) {
                    this.downloadTime = System.currentTimeMillis() - this.btg;
                    long j2 = this.downloadTime;
                    if (j2 != 0) {
                        this.btj = ((j + 0.0f) / 1024.0f) / ((j2 + 0.0f) / 1000.0f);
                    }
                    this.btm.mp(com.ximalaya.ting.android.player.a.d.a(this.btj, true) + "");
                    this.btm.mi(j + "");
                    this.btm.mj(this.downloadTime + "");
                }
                if (this.btm.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                if (th.getMessage() != null && (th.getMessage().contains("ENOSPC") || th.getMessage().contains("EACCES"))) {
                    this.btm.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    this.btm.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                    this.btm.mr("system_exception");
                } else {
                    this.btm.mr("cdn_io_exception");
                }
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
            }
        } else {
            this.btl = true;
            this.btk = true;
            com.ximalaya.ting.android.player.a.a aVar7 = this.btm;
            if (aVar7 != null) {
                if (aVar7.arg() <= 0.0f) {
                    this.bte = System.currentTimeMillis() - this.btf;
                    this.btm.al(com.ximalaya.ting.android.player.a.d.a(this.bte, false));
                }
                if (this.btm.arb() == null) {
                    this.downloadTime = System.currentTimeMillis() - this.btg;
                    long j3 = this.downloadTime;
                    if (j3 != 0) {
                        this.btj = ((j + 0.0f) / 1024.0f) / ((j3 + 0.0f) / 1000.0f);
                    }
                    this.btm.mp(com.ximalaya.ting.android.player.a.d.a(this.btj, true) + "");
                    this.btm.mi(j + "");
                    this.btm.mj(this.downloadTime + "");
                }
                this.btm.mr("cdn_unknown_exception");
                this.btm.mq(com.ximalaya.ting.android.player.a.d.r(th));
                this.btm.mk("failed");
            }
        }
        com.ximalaya.ting.android.player.a.a aVar8 = this.btm;
        if (aVar8 != null) {
            if (TextUtils.isEmpty(aVar8.arf())) {
                this.btm.mt(null);
            }
            if (TextUtils.isEmpty(this.btm.are())) {
                this.btm.ms("");
            }
            this.btm.setTimestamp(System.currentTimeMillis());
            if (this.btm.aqW() == null || !this.btm.aqW().contains("success")) {
                this.btm.mk("failed");
            }
            if (!this.btl) {
                if (com.ximalaya.ting.android.xmutil.f.fM(context) == com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_INVALID) {
                    return;
                }
                if (com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_WAP == com.ximalaya.ting.android.xmutil.f.fM(context) || com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_2G == com.ximalaya.ting.android.xmutil.f.fM(context) || com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_3G == com.ximalaya.ting.android.xmutil.f.fM(context)) {
                    this.bth = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("cdnNotWifiConnectTimeout", 10);
                    this.bti = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("cdnNotWifiAlertRate", 32);
                    if (this.bte > this.bth * 1000) {
                        this.btk = true;
                        this.btm.mr("cdn_connected_too_slow");
                        this.btm.mq("connected_time=" + (this.bte / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                    } else if (this.bti > this.btj) {
                        this.btk = true;
                        this.btm.mr("cdn_download_too_slow");
                        this.btm.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(this.btj, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                    }
                } else if (com.ximalaya.ting.android.xmutil.f.a.NETWORKTYPE_WIFI == com.ximalaya.ting.android.xmutil.f.fM(context)) {
                    this.bth = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("cdnWifiConnectTimeout", 2);
                    this.bti = com.ximalaya.ting.android.opensdk.util.m.fr(context).getInt("cdnWifiAlertRate", 50);
                    if (this.bte > this.bth * 1000) {
                        this.btk = true;
                        this.btm.mr("cdn_connected_too_slow");
                        this.btm.mq("connected_time=" + (this.bte / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                    } else if (this.bti > this.btj) {
                        this.btk = true;
                        this.btm.mr("cdn_download_too_slow");
                        this.btm.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(this.btj, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                    }
                }
            }
        }
        if (this.btk) {
            o.O("download", this.btm.arc());
            com.ximalaya.ting.android.opensdk.httputil.e.statDownLoadCDN(this.btm);
        }
    }

    public void M(String str, String str2) {
        this.btm.mr(str2);
        this.btm.mq(str);
        this.btm.setTimestamp(System.currentTimeMillis());
        com.ximalaya.ting.android.opensdk.httputil.e.statDownLoadCDN(this.btm);
        o.O("download", str);
        this.btm.mr("");
        this.btm.mq("");
    }
}
