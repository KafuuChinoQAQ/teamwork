package com.ximalaya.ting.android.host.manager.y;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.opensdk.util.m;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static String cjv = "sp_key_host_fuli_tab_obtain_cash_tag";

    public static void Yw() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return;
        }
        String strWj = Wj();
        if (TextUtils.isEmpty(strWj)) {
            return;
        }
        m.fr(myApplicationContext).av(cjv, strWj);
    }

    public static boolean Yx() {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        String string = m.fr(myApplicationContext).getString(cjv);
        return TextUtils.isEmpty(string) || !string.equals(Wj());
    }

    public static String Wj() {
        try {
            return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        } catch (Exception unused) {
            return "";
        }
    }
}
