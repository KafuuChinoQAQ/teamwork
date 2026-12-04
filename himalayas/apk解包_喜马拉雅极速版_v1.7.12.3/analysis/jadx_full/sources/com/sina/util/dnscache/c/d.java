package com.sina.util.dnscache.c;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public boolean aWO;
    public long id = -1;
    public String domain = "";
    public String aWL = "";
    public String aWM = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public String time = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
    public ArrayList<g> aWN = null;

    public String toString() {
        String str = (((("域名ID = " + this.id + "\n") + "域名 = " + this.domain + "\n") + "运营商ID = " + this.aWL + "\n") + "域名过期时间： = " + this.aWM + "\n") + "域名最后查询时间：" + com.sina.util.dnscache.g.cm(this.time) + "\n";
        try {
            if (this.aWN != null && this.aWN.size() > 0) {
                for (int i = 0; i < this.aWN.size(); i++) {
                    if (this.aWN.get(i) != null) {
                        str = (str + "--") + this.aWN.get(i).toString();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str + "------------------------------------------------------\n\n";
    }
}
