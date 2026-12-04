package com.xiaomi.miui.pushads.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.util.Log;
import com.xiaomi.push.ce;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class j extends AsyncTask<String, Integer, Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4479a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f107a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f108a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private c f109a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ce f110a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4480b;

    public j(Context context, SharedPreferences sharedPreferences, String str, int i, String str2, c cVar) {
        this.f107a = context;
        this.f109a = cVar;
        this.f111a = str;
        this.f108a = sharedPreferences;
        this.f4480b = str2;
    }

    private int a(File file) {
        String str;
        h hVar = (h) this.f110a;
        String str2 = hVar.f4477b;
        if (str2 == null) {
            return -1;
        }
        int iA = b.a(this.f107a, file, str2, hVar);
        d.a("下载广告 imgUrl: " + str2 + " 结果： " + iA);
        if (isCancelled() || iA != 0) {
            if (isCancelled()) {
                str = "asynctask 被cancel";
            } else {
                str = "网络类型改变，中断下载: " + f.a(this.f107a) + " " + iA;
            }
            d.a(str);
        }
        return iA;
    }

    private int a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iA = a(jSONObject);
            k.a("解析参数并检查, 返回结果: " + m87a(iA));
            if (iA != 0) {
                return iA;
            }
            int iC = c(jSONObject);
            if (this.f110a != null) {
                k.a("广告获取最终结果： " + iC + " 类型: " + this.f110a.f4550a);
            }
            return iC;
        } catch (JSONException unused) {
            return -1;
        }
    }

    private int a(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.optString("status").equals("success")) {
            return -1;
        }
        int iOptInt = jSONObject.optInt("nonsense");
        if (iOptInt != 0) {
            Log.e("MIUIADSPUSH", "广告无效标志设置: " + iOptInt);
            d.a("广告无效");
            return -2;
        }
        long jOptLong = jSONObject.optLong("lastShowTime", 0L);
        l.a("expireTime: " + jOptLong + " currentTime: " + System.currentTimeMillis());
        if (jOptLong == 0 || jOptLong >= System.currentTimeMillis()) {
            return 0;
        }
        d.a("广告已经过期 lastShow: " + jOptLong + " current: " + System.currentTimeMillis());
        return -4;
    }

    private ce a(int i) {
        ce ceVar = new ce();
        switch (i) {
            case 1:
                ceVar = new a();
                break;
            case 2:
                ceVar = new h();
                break;
        }
        ceVar.d = this.f4479a;
        ceVar.h = this.f111a;
        return ceVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m87a(int i) {
        switch (i) {
            case -5:
                return "消息不匹配";
            case -4:
                return "过期";
            case -3:
                return "到达上限";
            case -2:
                return "广告失效";
            case -1:
                return "未知原因";
            case 0:
                return "成功";
            default:
                return "";
        }
    }

    private boolean a(int i, int i2) {
        synchronized (this.f108a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f108a.getLong("starttime", 0L);
            if (j == 0) {
                this.f108a.edit().putLong("starttime", jCurrentTimeMillis).commit();
                return true;
            }
            if (jCurrentTimeMillis - j > 86400000) {
                this.f108a.edit().putLong("starttime", 0L).commit();
                this.f108a.edit().putInt("notifycount", 0).commit();
                this.f108a.edit().putInt("bubblecount", 0).commit();
                return true;
            }
            if (i2 == 2) {
                if (this.f108a.getInt("notifycount", 0) < i) {
                    return true;
                }
            } else if (i2 == 1 && this.f108a.getInt("bubblecount", 0) < i * 4) {
                return true;
            }
            d.b("超过了每天接受广告的上限");
            return false;
        }
    }

    private int b(JSONObject jSONObject) {
        return jSONObject.optInt("showType");
    }

    private int c(JSONObject jSONObject) {
        boolean z;
        int iB = b(jSONObject);
        try {
            Method method = Class.forName("miui.util.NotificationFilterHelper").getMethod("canSendNotifications", Context.class, String.class);
            k.a(this.f4480b);
            z = !((Boolean) method.invoke(null, this.f107a, this.f4480b)).booleanValue();
        } catch (Exception e) {
            Log.d("NotifyAdsDownloader", "reflect errors!");
            e.printStackTrace();
            z = false;
        }
        k.a("是否禁用了通知栏广告 " + z);
        int iOptInt = jSONObject.optInt("receiveUpperBound");
        boolean zA = iOptInt > 0 ? true ^ a(iOptInt, iB) : false;
        k.a("是否达到上限 " + zA);
        try {
            if (zA || (iB == 2 && z)) {
                k.a("使用候选广告 ");
                if (jSONObject.optLong("subAdId") <= 0) {
                    k.a("没有候选广告 ");
                    return -5;
                }
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("subAdInfo"));
                int iB2 = b(jSONObject2);
                if (iB2 == 2 && z) {
                    return -6;
                }
                int iA = a(jSONObject2);
                k.a("候选广告解析参数并检查： " + iA);
                if (iA != 0) {
                    return iA;
                }
                this.f110a = a(iB2);
                this.f110a.a(jSONObject2);
            } else {
                k.a("使用主广告 ");
                this.f110a = a(iB);
                this.f110a.a(jSONObject);
            }
            return 0;
        } catch (JSONException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer doInBackground(String... strArr) {
        int iA = a(this.f111a);
        if (iA == 0) {
            if (this.f110a.f4550a == 2) {
                iA = a(this.f107a.getDir("comxiaomimiuipushadssdk", 0));
            }
            return Integer.valueOf(iA);
        }
        d.a("广告解析失败 " + iA);
        return Integer.valueOf(iA);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        if (this.f109a != null) {
            d.a("下载 post 的结果是: " + num);
            this.f109a.a(num.intValue(), this.f110a, this);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        Log.d("ADS_DOWNLOAD", "onCancelled");
    }
}
