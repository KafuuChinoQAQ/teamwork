package com.sina.util.dnscache.c;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public String aWU;
    public String domain = "";
    public String aWP = "";
    public String aWQ = "";
    public a[] aWR = null;
    public a[] aWS = null;
    public String aWT = "";

    public static class a {
        public String ip = "";
        public String aWM = "";
        public String aWV = "";

        public String toString() {
            return "IP{ip='" + this.ip + "', ttl='" + this.aWM + "', priority='" + this.aWV + "'}";
        }
    }

    public String toString() {
        return "HttpDnsPack{domain='" + this.domain + "', device_ip='" + this.aWP + "', device_sp='" + this.aWQ + "', xmcdns=" + Arrays.toString(this.aWR) + ", defaultxmcdns=" + Arrays.toString(this.aWS) + ", localhostSp='" + this.aWT + "', rawResult='" + this.aWU + "'}";
    }
}
