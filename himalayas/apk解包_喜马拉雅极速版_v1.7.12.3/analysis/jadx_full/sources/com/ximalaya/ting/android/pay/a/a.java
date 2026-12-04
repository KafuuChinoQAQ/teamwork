package com.ximalaya.ting.android.pay.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String cTA;
    private String cTz;
    private String result;

    public a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(";")) {
            if (str2.startsWith("resultStatus")) {
                this.cTz = aW(str2, "resultStatus");
            }
            if (str2.startsWith("result")) {
                this.result = aW(str2, "result");
            }
            if (str2.startsWith("memo")) {
                this.cTA = aW(str2, "memo");
            }
        }
    }

    public String toString() {
        return "resultStatus={" + this.cTz + "};memo={" + this.cTA + "};result={" + this.result + "}";
    }

    private String aW(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    public String apV() {
        return this.cTz;
    }

    public String apW() {
        return this.cTA;
    }

    public String getResult() {
        return this.result;
    }
}
