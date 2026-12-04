package com.ximalaya.ting.android.host.util.database;

import android.content.Context;
import android.content.SharedPreferences;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static c coL;
    private static String coN;
    private SharedPreferences coM;

    public static c ex(Context context) {
        LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
        String str = "xm_preference";
        if (loginInfoModelNewSL != null) {
            str = loginInfoModelNewSL.getUid() + "";
        }
        return aE(context, str);
    }

    public static c aE(Context context, String str) {
        coN = str;
        if (context == null) {
            context = BaseApplication.getMyApplicationContext();
        }
        if (coL == null) {
            synchronized (c.class) {
                coL = new c(context.getApplicationContext());
            }
        }
        return coL;
    }

    private c(Context context) {
        this.coM = context.getSharedPreferences("user_data", 0);
    }

    public String getString(String str) {
        String string;
        synchronized (this.coM) {
            string = this.coM.getString(str + coN, "");
        }
        return string;
    }

    public void jW(String str) {
        this.coM.edit().remove(str + coN).apply();
    }

    public Map<String, ?> getAll() {
        Map<String, ?> all;
        synchronized (this.coM) {
            all = this.coM.getAll();
        }
        return all;
    }
}
