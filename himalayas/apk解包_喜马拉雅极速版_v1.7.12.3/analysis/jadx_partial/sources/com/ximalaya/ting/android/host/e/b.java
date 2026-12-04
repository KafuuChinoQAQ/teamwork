package com.ximalaya.ting.android.host.e;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final Map<String, a> ckL = new HashMap();
    private static b ckM;
    private a ckN;

    static {
        a aVar = new a();
        aVar.ckK = "华为";
        ckL.put("yz-huawei-lite", aVar);
    }

    private b(Context context) {
        String channelInApk = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(context);
        if (TextUtils.isEmpty(channelInApk)) {
            return;
        }
        this.ckN = ckL.get(channelInApk);
    }

    public static b dS(Context context) {
        if (ckM == null) {
            synchronized (b.class) {
                if (ckM == null) {
                    ckM = new b(context);
                }
            }
        }
        return ckM;
    }

    public a YV() {
        return this.ckN;
    }
}
