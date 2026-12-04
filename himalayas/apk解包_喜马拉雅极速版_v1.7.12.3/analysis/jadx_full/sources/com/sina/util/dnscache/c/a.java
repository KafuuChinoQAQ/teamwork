package com.sina.util.dnscache.c;

import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public String VERSION = "default";
    public String aWi = Event.VALUE_TYPE_SOURCE_MODULE;
    public String aWj = "";
    public String aVU = "";
    public String aWk = "50";
    public String aWl = "";
    public String aWm = "3600000";
    public String aWn = "3600000";
    public String aWo = "3600000";
    public String aWp = "3600000";
    public String aWq = "";
    public ArrayList<String> aWr = new ArrayList<>();
    public String aWs = "";
    public String aVT = "";
    public String aWt = null;
    public String aWu = null;
    public String aWv = "";
    public String aWw = "30";
    public String aWx = "60";
    public String aWy = "10";
    public String aWz = "10";
    public String aWA = "10";
    public ArrayList<String> aWB = new ArrayList<>();
    public Map<String, b> aWC = new HashMap();
    public String aWD = "300000";
    public String aWE = "1";
    public String aWF = "1";
    public String aWG = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;

    public String toString() {
        return "ConfigDetail{VERSION='" + this.VERSION + "', DOMAIN_MAX_IP_NUMBER=" + this.aWi + ", IS_UDPDNS_SERVER='" + this.aWj + "', UDPDNS_SERVER_API='" + this.aVU + "', HTTPDNS_LOG_SAMPLE_RATE='" + this.aWk + "', HTTPDNS_SWITCH='" + this.aWl + "', SCHEDULE_SPEED_INTERVAL='" + this.aWm + "', SCHEDULE_LOG_INTERVAL='" + this.aWn + "', SCHEDULE_TIMER_INTERVAL='" + this.aWo + "', IP_OVERDUE_DELAY='" + this.aWp + "', IS_MY_HTTP_SERVER='" + this.aWq + "', HTTPDNS_SERVER_API=" + this.aWr + ", IS_DNSPOD_SERVER='" + this.aWs + "', DNSPOD_SERVER_API='" + this.aVT + "', DNSPOD_ID='" + this.aWt + "', DNSPOD_KEY='" + this.aWu + "', IS_SORT='" + this.aWv + "', SPEEDTEST_PLUGIN_NUM='" + this.aWw + "', PRIORITY_PLUGIN_NUM='" + this.aWx + "', SUCCESSNUM_PLUGIN_NUM='" + this.aWy + "', ERRNUM_PLUGIN_NUM='" + this.aWz + "', SUCCESSTIME_PLUGIN_NUM='" + this.aWA + "', DOMAIN_SUPPORT_LIST=" + this.aWB + ", DOMAIN_DETAILS=" + this.aWC + ", IP_CHECK_RETRY_INTERVAL='" + this.aWD + "'}";
    }
}
