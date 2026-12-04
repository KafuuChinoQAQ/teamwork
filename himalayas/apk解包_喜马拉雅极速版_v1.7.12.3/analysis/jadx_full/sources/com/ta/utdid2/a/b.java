package com.ta.utdid2.a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ta.utdid2.b.a.d;
import com.ta.utdid2.b.a.f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.apache.http.client.methods.HttpPost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static final String TAG = "com.ta.utdid2.a.b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f3336a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f3a = new Object();
    private Context mContext;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.ut.device.a f3337a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f4a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        HttpPost f5a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f6b;
        String c;
        String d;

        public a(HttpPost httpPost) {
            this.f4a = "";
            this.d = "";
            this.f5a = httpPost;
        }

        public a(HttpPost httpPost, com.ut.device.a aVar, String str, String str2, String str3) {
            this.f4a = "";
            this.d = "";
            this.f5a = httpPost;
            this.f3337a = aVar;
            this.f6b = str;
            this.c = str2;
            this.d = str3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:65:0x006b, code lost:
        
            android.util.Log.e(com.ta.utdid2.a.b.TAG, r0.toString());
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.b.a.run():void");
        }

        public String b() {
            return this.f4a;
        }
    }

    public static synchronized b a(Context context) {
        if (f3336a == null) {
            f3336a = new b(context);
        }
        return f3336a;
    }

    public b(Context context) {
        this.mContext = context;
    }

    public void a(String str, String str2, String str3, String str4, com.ut.device.a aVar) {
        String strB = b(str, str2, str3, str4);
        if (d.e) {
            Log.d(TAG, "url:" + strB + "; len:" + strB.length());
        }
        new a(new HttpPost(strB), aVar, str4, str, str2).start();
    }

    public String a(String str, String str2, String str3, String str4) {
        String strB = b(str, str2, str3, str4);
        int i = f.b(this.mContext) ? 3000 : 1000;
        if (d.e) {
            Log.d(TAG, "url:" + strB + "; timeout:" + i);
        }
        a aVar = new a(new HttpPost(strB));
        aVar.start();
        try {
            synchronized (this.f3a) {
                this.f3a.wait(i);
            }
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
        String strB2 = aVar.b();
        if (d.e) {
            Log.d(TAG, "mLine:" + strB2);
        }
        return a(strB2, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("data")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if (!jSONObject2.has(com.ximalaya.ting.android.hybridview.e.a.ACTION) || !jSONObject2.has("aid")) {
                    return str2;
                }
                String string = jSONObject2.getString(com.ximalaya.ting.android.hybridview.e.a.ACTION);
                return (string.equalsIgnoreCase("new") || string.equalsIgnoreCase("changed")) ? jSONObject2.getString("aid") : str2;
            }
            if (!jSONObject.has("isError") || !jSONObject.has("status")) {
                return str2;
            }
            String string2 = jSONObject.getString("isError");
            String string3 = jSONObject.getString("status");
            if (!string2.equalsIgnoreCase("true")) {
                return str2;
            }
            if (!string3.equalsIgnoreCase("404") && !string3.equalsIgnoreCase("401")) {
                return str2;
            }
            if (d.e) {
                Log.d(TAG, "remove the AID, status:" + string3);
            }
            return "";
        } catch (JSONException e) {
            Log.e(TAG, e.toString());
            return str2;
        } catch (Exception e2) {
            Log.e(TAG, e2.toString());
            return str2;
        }
    }

    private static String b(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        try {
            str3 = URLEncoder.encode(str3, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        sb.append("http://hydra.alibaba.com/");
        sb.append(str);
        sb.append("/get_aid/");
        sb.append("?");
        sb.append("auth[token]=");
        sb.append(str2);
        sb.append("&type=");
        sb.append("utdid");
        sb.append("&id=");
        sb.append(str3);
        sb.append("&aid=");
        sb.append(str4);
        return sb.toString();
    }
}
