package com.sina.util.dnscache.c;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public long id = -1;
    public long aWX = -1;
    public String ip = "";
    public int port = -1;
    public String aWL = "";
    public String aWM = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aWV = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aWY = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aWZ = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aXa = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aXb = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String aXc = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public float aXd = 0.0f;

    public String toString() {
        return ((((((((((((("*\n-- 服务器id = " + this.id + "\n") + "-- 服务器ip = " + this.ip + "\n") + "-- 域名ID索引 = " + this.aWX + "\n") + "-- 服务器端口 = " + this.port + "\n") + "-- 运营商 = " + this.aWL + "\n") + "-- 过期时间 = " + this.aWM + "\n") + "-- 优先级 = " + this.aWV + "\n") + "-- 访问ip服务器的往返时延 = " + this.aWY + "\n") + "-- 历史成功次数 = " + this.aWZ + "\n") + "-- 历史错误次数 = " + this.aXa + "\n") + "-- 最后一次访问成功时间 = " + com.sina.util.dnscache.g.cm(this.aXb) + "\n") + "-- 最后一次访问失败时间 = " + com.sina.util.dnscache.g.cm(this.aXc) + "\n") + "-- 系统对服务器的评分 = " + this.aXd + "\n") + "\n";
    }
}
