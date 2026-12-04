package com.a.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.umeng.analytics.pro.q;
import com.xiaomi.account.openauth.XiaomiOAuthConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1035b;
    private long c;

    public e(Context context, int i, long j) {
        this.f1034a = context;
        this.f1035b = i;
        this.c = j;
    }

    private static void a(SharedPreferences sharedPreferences, long j) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strValueOf = String.valueOf(j);
        editorEdit.remove(q.c);
        editorEdit.remove("refer_id");
        editorEdit.putString(q.c, strValueOf);
        editorEdit.putString("refer_id", "");
        editorEdit.putLong("end_millis", j);
        editorEdit.commit();
    }

    private void b(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("last_millis", this.c);
        editorEdit.commit();
    }

    private void c(SharedPreferences sharedPreferences) {
        String string;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        Context context = this.f1034a;
        StringBuffer stringBuffer = new StringBuffer("");
        SharedPreferences sharedPreferencesC = com.a.a.b.a.c.C(context, "sessioncontext");
        String string2 = sharedPreferencesC.getString(q.c, "");
        if ("".equals(string2)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(jCurrentTimeMillis);
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            editorEdit.putString(q.c, strValueOf);
            editorEdit.putLong("end_millis", jCurrentTimeMillis);
            editorEdit.commit();
            string2 = strValueOf;
        }
        String string3 = sharedPreferencesC.getString("refer_id", "");
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            com.a.a.b.a.a.h();
            string = null;
        } else {
            stringBuffer.append(com.a.a.b.a.a.aK(context)[0]);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(telephonyManager.getNetworkOperatorName().replace(',', '&'));
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(string2);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(string3);
            string = stringBuffer.toString();
        }
        if (string != null) {
            try {
                if (sharedPreferences.getString("activities", "").trim().length() > 0) {
                    String[] strArrSplit = sharedPreferences.getString("activities", "").split(";");
                    JSONArray jSONArray = new JSONArray();
                    for (String str : strArrSplit) {
                        jSONArray.put(str);
                    }
                    jSONObject.put(com.ximalaya.ting.android.host.manager.a.b.TAG, jSONArray);
                    z = false;
                } else {
                    z = true;
                }
                if (sharedPreferences.getString(com.umeng.analytics.pro.b.ao, "").trim().length() > 0) {
                    String[] strArrSplit2 = sharedPreferences.getString(com.umeng.analytics.pro.b.ao, "").split(";");
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str2 : strArrSplit2) {
                        jSONArray2.put(str2);
                    }
                    jSONObject.put("e", jSONArray2);
                    z = false;
                }
                jSONObject.put("h", string);
                jSONObject.put("type", "termination");
                Handler handlerAe = com.a.a.b.a.a.Ae();
                if (handlerAe != null) {
                    handlerAe.post(new d(this.f1034a, jSONObject, z));
                }
                com.a.a.b.a.a.h();
            } catch (JSONException e) {
                Log.e("HiAnalytics", "onTerminate: JSONException.", e);
                e.printStackTrace();
            }
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putString("activities", "");
        editorEdit2.remove(com.umeng.analytics.pro.b.ao);
        editorEdit2.commit();
    }

    private boolean d(SharedPreferences sharedPreferences) {
        return this.c - sharedPreferences.getLong("last_millis", -1L) > com.a.a.b.a.a.Ab().longValue() * 1000;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesC;
        try {
            Context context = this.f1034a;
            long j = this.c;
            SharedPreferences sharedPreferencesC2 = com.a.a.b.a.c.C(context, "sessioncontext");
            if (!"".equals(sharedPreferencesC2.getString(q.c, "")) && j - sharedPreferencesC2.getLong("end_millis", 0L) <= com.a.a.b.a.a.Ad().longValue() * 1000) {
                SharedPreferences.Editor editorEdit = sharedPreferencesC2.edit();
                editorEdit.putLong("end_millis", j);
                editorEdit.commit();
            } else {
                a(sharedPreferencesC2, j);
            }
            if (this.f1035b != 0) {
                if (this.f1035b != 1) {
                    if (this.f1035b != 2 || (sharedPreferencesC = com.a.a.b.a.c.C(this.f1034a, XiaomiOAuthConstants.EXTRA_STATE_2)) == null) {
                        return;
                    }
                    c(sharedPreferencesC);
                    return;
                }
                Context context2 = this.f1034a;
                this.f1034a = context2;
                SharedPreferences sharedPreferencesC3 = com.a.a.b.a.c.C(context2, XiaomiOAuthConstants.EXTRA_STATE_2);
                if (sharedPreferencesC3 == null || !d(sharedPreferencesC3)) {
                    return;
                }
                c(sharedPreferencesC3);
                b(sharedPreferencesC3);
                return;
            }
            Context context3 = this.f1034a;
            if (this.f1034a != context3) {
                com.a.a.b.a.a.h();
                return;
            }
            this.f1034a = context3;
            SharedPreferences sharedPreferencesC4 = com.a.a.b.a.c.C(context3, XiaomiOAuthConstants.EXTRA_STATE_2);
            if (sharedPreferencesC4 != null) {
                long j2 = sharedPreferencesC4.getLong("last_millis", -1L);
                if (j2 == -1) {
                    com.a.a.b.a.a.h();
                } else {
                    long j3 = this.c - j2;
                    long j4 = sharedPreferencesC4.getLong("duration", 0L);
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesC4.edit();
                    String string = sharedPreferencesC4.getString("activities", "");
                    String name = context3.getClass().getName();
                    if (!"".equals(string)) {
                        string = String.valueOf(string) + ";";
                    }
                    String str = String.valueOf(string) + name + Constants.ACCEPT_TIME_SEPARATOR_SP + new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.US).format(new Date(j2)) + Constants.ACCEPT_TIME_SEPARATOR_SP + (j3 / 1000);
                    editorEdit2.remove("activities");
                    editorEdit2.putString("activities", str);
                    editorEdit2.putLong("duration", j4 + j3);
                    editorEdit2.commit();
                }
                if (d(sharedPreferencesC4)) {
                    c(sharedPreferencesC4);
                    b(sharedPreferencesC4);
                } else if (com.a.a.b.a.a.d(context3)) {
                    c(sharedPreferencesC4);
                    b(sharedPreferencesC4);
                }
            }
        } catch (Exception e) {
            e.getMessage();
            com.a.a.b.a.a.h();
            e.printStackTrace();
        }
    }
}
