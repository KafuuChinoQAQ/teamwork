package com.ximalaya.ting.android.opensdk.model.xdcs;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public List<d> events = new ArrayList();
    public String nonce;
    public long sendTime;
    public String signature;

    public static e createXdcsRecord(List<d> list) {
        e eVar = new e();
        if (list != null) {
            eVar.events = new ArrayList(list);
        }
        eVar.sendTime = System.currentTimeMillis();
        return eVar;
    }
}
