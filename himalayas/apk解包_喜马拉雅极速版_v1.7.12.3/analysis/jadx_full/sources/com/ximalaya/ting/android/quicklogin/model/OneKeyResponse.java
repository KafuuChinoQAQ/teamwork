package com.ximalaya.ting.android.quicklogin.model;

import com.ximalaya.ting.android.quicklogin.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class OneKeyResponse implements a {
    private String token;

    @Override // com.ximalaya.ting.android.quicklogin.a
    public Map<String, String> getRequestParams() {
        HashMap map = new HashMap();
        map.put("token", this.token);
        return map;
    }
}
