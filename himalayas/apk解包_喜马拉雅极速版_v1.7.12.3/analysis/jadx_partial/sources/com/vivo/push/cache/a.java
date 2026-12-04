package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.util.o;
import com.vivo.push.util.y;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d<com.vivo.push.model.a> {
    @Override // com.vivo.push.cache.d
    protected final String a() {
        return "com.vivo.pushservice.back_up";
    }

    public a(Context context) {
        super(context);
    }

    @Override // com.vivo.push.cache.d
    public final List<com.vivo.push.model.a> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.trim().split("@#")) {
                String strTrim = str2.trim();
                String[] strArrSplit = strTrim.trim().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length >= 2) {
                    try {
                        arrayList.add(new com.vivo.push.model.a(strArrSplit[0], strTrim.substring(strArrSplit[0].length() + 1)));
                    } catch (Exception e) {
                        o.d("AppConfigSettings", "str2Clients E: " + e);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.vivo.push.cache.d
    final String b(String str) throws Exception {
        return new String(com.vivo.push.util.f.a(com.vivo.push.util.f.a(f4312a), com.vivo.push.util.f.a(f4313b), Base64.decode(str, 2)), "utf-8");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final com.vivo.push.model.a c(String str) {
        synchronized (c) {
            for (T t : this.d) {
                if (!TextUtils.isEmpty(t.a()) && t.a().equals(str)) {
                    return t;
                }
            }
            return null;
        }
    }

    public final int b() {
        com.vivo.push.model.a aVarC = c("push_mode");
        if (aVarC == null || TextUtils.isEmpty(aVarC.b())) {
            return -1;
        }
        try {
            return Integer.parseInt(aVarC.b());
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean a(int i) {
        if (i != -1) {
            return (i & 1) != 0;
        }
        return y.b("persist.sys.log.ctrl", "no").equals("yes");
    }
}
