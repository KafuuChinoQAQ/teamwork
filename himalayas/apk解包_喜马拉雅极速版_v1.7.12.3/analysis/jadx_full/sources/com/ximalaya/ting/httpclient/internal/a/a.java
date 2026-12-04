package com.ximalaya.ting.httpclient.internal.a;

import android.database.Cursor;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final String ddb = "CREATE TABLE request (id INTEGER PRIMARY KEY, " + TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL + " TEXT, response_code INTEGER, response_body TEXT, response_headers TEXT, update_time TEXT)";
    private Map<String, String> cdJ;
    private Map<String, String> cdK;
    private String dbX;
    private Map<String, String> ddc;
    private long ddd;
    private int id;
    private int responseCode;
    private String url;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a k(Cursor cursor) {
        try {
            if (cursor.moveToFirst()) {
                a aVar = new a();
                aVar.id = cursor.getInt(cursor.getColumnIndex("id"));
                aVar.url = cursor.getString(cursor.getColumnIndex(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                aVar.responseCode = cursor.getInt(cursor.getColumnIndex("response_code"));
                aVar.dbX = cursor.getString(cursor.getColumnIndex("response_body"));
                aVar.ddd = cursor.getLong(cursor.getColumnIndex("update_time"));
                String string = cursor.getString(cursor.getColumnIndex("response_headers"));
                if (!TextUtils.isEmpty(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String string2 = jSONObject.getString(next);
                            if (aVar.cdK == null) {
                                aVar.cdK = new HashMap();
                            }
                            aVar.cdK.put(next, string2);
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                cursor.close();
                return aVar;
            }
            cursor.close();
            return null;
        } catch (Throwable th) {
            cursor.close();
            throw th;
        }
    }

    public int getId() {
        return this.id;
    }

    public String getUrl() {
        return this.url;
    }

    public Map<String, String> getRequestParams() {
        return this.ddc;
    }

    public Map<String, String> getRequestHeaders() {
        return this.cdJ;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String atB() {
        return this.dbX;
    }

    public Map<String, String> getResponseHeaders() {
        return this.cdK;
    }

    public long atC() {
        return this.ddd;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setResponseCode(int i) {
        this.responseCode = i;
    }

    public void mT(String str) {
        this.dbX = str;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.cdK = map;
    }

    public void bu(long j) {
        this.ddd = j;
    }

    public void U(Map<String, ?> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        if (this.ddc == null) {
            this.ddc = new HashMap();
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            this.ddc.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
    }

    public void V(Map<String, ?> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        if (this.cdJ == null) {
            this.cdJ = new HashMap();
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            this.cdJ.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
    }

    public int atD() {
        String str = this.url;
        int length = str != null ? str.getBytes().length + 4 : 4;
        Map<String, String> map = this.ddc;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                length = length + entry.getKey().getBytes().length + entry.getValue().getBytes().length;
            }
        }
        Map<String, String> map2 = this.cdJ;
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                length = length + entry2.getKey().getBytes().length + entry2.getValue().getBytes().length;
            }
        }
        int length2 = length + 4;
        String str2 = this.dbX;
        if (str2 != null) {
            length2 += str2.getBytes().length;
        }
        Map<String, String> map3 = this.cdK;
        if (map3 != null) {
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                length2 = length2 + entry3.getKey().getBytes().length + entry3.getValue().getBytes().length;
            }
        }
        return length2 + 8;
    }
}
