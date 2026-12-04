package com.chuanglan.shanyan_sdk.e;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.xmtrace.model.Event;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t {
    private static volatile t aJO;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2477b;
    private String c;

    private void a(String str, String str2, String str3, boolean z, long j, long j2) {
        String str4;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            String str5 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.f2477b, com.ximalaya.ting.android.hybridview.e.a.a.cIc, "");
            String str6 = (String) com.chuanglan.shanyan_sdk.c.q.b(this.f2477b, "accountFlag", "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ap", str5);
            jSONObject.put("tk", str2);
            jSONObject.put("au", str3);
            jSONObject.put("dd", com.chuanglan.shanyan_sdk.c.q.b(this.f2477b, "DID", ""));
            jSONObject.put("ud", com.chuanglan.shanyan_sdk.c.q.b(this.f2477b, "uuid", ""));
            jSONObject.put("vs", "2.3.0.0");
            String strA = com.chuanglan.shanyan_sdk.c.b.a(this.c);
            String strEncodeToString = Base64.encodeToString(com.chuanglan.shanyan_sdk.c.b.a(jSONObject.toString().getBytes("utf-8"), strA.substring(0, 16), strA.substring(16)), 11);
            JSONObject jSONObject2 = new JSONObject();
            if (com.chuanglan.shanyan_sdk.c.f.b(str6) && "1".equals(str6)) {
                str4 = "A" + str + str5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strEncodeToString;
            } else {
                str4 = "A" + str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strEncodeToString;
            }
            jSONObject2.put("token", str4);
            if (z) {
                b();
            }
            r.wN().a(1000, jSONObject2.toString(), str2, jUptimeMillis, j, j2);
        } catch (Exception e) {
            e.printStackTrace();
            if (z) {
                b();
            }
            r.wN().a(1014, "getMobileNum()" + e.toString(), 3, "1014", e.getClass().getName(), jUptimeMillis, j, j2);
        }
    }

    private void b() {
        if (ShanYanOneKeyActivity.f2490a == null || ShanYanOneKeyActivity.f2490a.get() == null) {
            return;
        }
        ShanYanOneKeyActivity.f2490a.get().finish();
    }

    public static t wP() {
        if (aJO == null) {
            synchronized (r.class) {
                if (aJO == null) {
                    aJO = new t();
                }
            }
        }
        return aJO;
    }

    public void a(Context context, String str) {
        this.f2477b = context;
        this.c = str;
    }

    public void a(String str, String str2, boolean z, long j, long j2) {
        a(Event.VALUE_TYPE_SOURCE_MODULE, str, str2, z, j, j2);
    }
}
