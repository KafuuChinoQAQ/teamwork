package com.a.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1031b;
    private String c;
    private long d;

    public b(Context context, String str, String str2, long j) {
        this.f1030a = context;
        this.f1031b = str.replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "^");
        this.c = str2.replace(Constants.ACCEPT_TIME_SEPARATOR_SP, "^");
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            SharedPreferences sharedPreferencesC = com.a.a.b.a.c.C(this.f1030a, XiaomiOAuthConstants.EXTRA_STATE_2);
            if (sharedPreferencesC == null) {
                com.a.a.b.a.a.h();
                return;
            }
            String string = sharedPreferencesC.getString(com.umeng.analytics.pro.b.ao, "");
            if (!"".equals(string)) {
                string = String.valueOf(string) + ";";
            }
            String str = String.valueOf(string) + this.f1031b + Constants.ACCEPT_TIME_SEPARATOR_SP + this.c + Constants.ACCEPT_TIME_SEPARATOR_SP + new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.US).format(new Date(this.d));
            if (str.split(";").length <= com.a.a.b.a.a.d()) {
                SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
                editorEdit.remove(com.umeng.analytics.pro.b.ao);
                editorEdit.putString(com.umeng.analytics.pro.b.ao, str);
                editorEdit.commit();
                com.a.a.b.a.a.h();
            }
            if (com.a.a.b.a.a.d(this.f1030a)) {
                if (!com.a.a.b.a.a.e()) {
                    sharedPreferencesC.edit().remove(com.umeng.analytics.pro.b.ao).commit();
                } else {
                    com.a.a.b.a.a.h();
                    a.aL(this.f1030a);
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.a.a.b.a.a.h();
            e.printStackTrace();
        }
    }
}
