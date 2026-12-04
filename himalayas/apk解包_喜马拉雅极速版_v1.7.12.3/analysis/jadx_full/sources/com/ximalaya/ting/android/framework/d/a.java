package com.ximalaya.ting.android.framework.d;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public List<String> bvf;
    public Map<String, String> bvg = new HashMap();
    public Map<String, String> bvh = new HashMap();
    public int ret;
    public String signature;

    public String toString() {
        return "DomainOrmIp [ret=" + this.ret + ", resolve_need=" + this.bvf + ", signature=" + this.signature + ", ips=" + this.bvg + ", domains=" + this.bvh + "]";
    }
}
