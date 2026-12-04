package com.sina.util.dnscache.c;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public String M;
    public String N;
    public String aWH;
    public List<f> aWI = new ArrayList();
    public Map<String, Integer> aWJ = new HashMap();

    public String toString() {
        return "DomainDetail{RTT='" + this.aWH + "', M='" + this.M + "', N='" + this.N + "', IDC_GROUP=" + this.aWI + ", DNS_PROVIDER_LIST=" + this.aWJ + '}';
    }
}
