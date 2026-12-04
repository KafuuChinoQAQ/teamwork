package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class dw extends dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f4598a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f4599b = "";

    public dw(Context context, int i) {
        super(context, i);
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length <= 10) {
            return str2;
        }
        int length = strArrSplit.length;
        while (true) {
            length--;
            if (length < strArrSplit.length - 10) {
                return str;
            }
            str = str + strArrSplit[length];
        }
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public int mo127a() {
        return 12;
    }

    @Override // com.xiaomi.push.dx
    public hi a() {
        return hi.BroadcastAction;
    }

    @Override // com.xiaomi.push.dx
    /* JADX INFO: renamed from: a */
    public String mo198a() {
        String str = "";
        if (!TextUtils.isEmpty(f4598a)) {
            str = "" + a(dq.f265a, f4598a);
            f4598a = "";
        }
        if (TextUtils.isEmpty(f4599b)) {
            return str;
        }
        String str2 = str + a(dq.f4595b, f4599b);
        f4599b = "";
        return str2;
    }
}
