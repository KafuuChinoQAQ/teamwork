package com.ximalaya.ting.android.hybridview;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class aa extends z {
    private String cFO;

    public aa(long j, String str) {
        super(j, str);
        this.cFO = null;
    }

    public aa(String str) {
        super(0L, "success");
        this.cFO = null;
        this.cFO = str;
    }

    public String aju() {
        if (!TextUtils.isEmpty(this.cFO)) {
            return this.cFO;
        }
        return toString();
    }

    public static aa kv(String str) {
        return new aa(str);
    }
}
