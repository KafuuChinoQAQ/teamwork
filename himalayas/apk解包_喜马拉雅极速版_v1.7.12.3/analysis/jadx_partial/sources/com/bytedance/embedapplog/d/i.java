package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.AppLog;
import com.umeng.analytics.pro.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i extends a {
    static String h = "succEvent";
    private long aEy;
    public int i;
    private String j;
    private int k;
    private String l;
    private int m;

    i() {
    }

    public i(String str, String str2, int i) {
        this.k = 1;
        this.i = AppLog.getSuccRate();
        this.j = str;
        this.l = str2;
        this.m = i;
        this.aEy = com.bytedance.embedapplog.util.g.a();
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "tea_event_index", "integer", q.c, "varchar", "user_unique_id", "varchar", "event_name", "varchar", "is_monitor", "integer", "bav_monitor_rate", "integer", "monitor_status", "varchar", "monitor_num", "integer", "date", "integer"};
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    public a g(@NonNull Cursor cursor) {
        this.f1223a = cursor.getLong(0);
        this.f1224b = cursor.getLong(1);
        this.c = cursor.getString(2);
        this.d = cursor.getString(3);
        this.j = cursor.getString(4);
        this.k = cursor.getInt(5);
        this.i = cursor.getInt(6);
        this.l = cursor.getString(7);
        this.m = cursor.getInt(8);
        this.aEy = cursor.getLong(9);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f1223a));
        contentValues.put("tea_event_index", Long.valueOf(this.f1224b));
        contentValues.put(q.c, this.c);
        contentValues.put("user_unique_id", this.d);
        contentValues.put("event_name", this.j);
        contentValues.put("is_monitor", Integer.valueOf(this.k));
        contentValues.put("bav_monitor_rate", Integer.valueOf(this.i));
        contentValues.put("monitor_status", this.l);
        contentValues.put("monitor_num", Integer.valueOf(this.m));
        contentValues.put("date", Long.valueOf(this.aEy));
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        jSONObject.put("user_unique_id", this.d);
        jSONObject.put("event_name", this.j);
        jSONObject.put("is_monitor", this.k);
        jSONObject.put("bav_monitor_rate", this.i);
        jSONObject.put("monitor_status", this.l);
        jSONObject.put("monitor_num", this.m);
        jSONObject.put("date", this.aEy);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", this.j);
        jSONObject.put("is_monitor", this.k);
        jSONObject.put("bav_monitor_rate", this.i);
        jSONObject.put("monitor_status", this.l);
        jSONObject.put("monitor_num", this.m);
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected a r(@NonNull JSONObject jSONObject) {
        this.f1223a = jSONObject.optLong("local_time_ms", 0L);
        this.f1224b = jSONObject.optLong("tea_event_index", 0L);
        this.c = jSONObject.optString(q.c, null);
        this.d = jSONObject.optString("user_unique_id", null);
        this.j = jSONObject.optString("event_name", null);
        this.k = jSONObject.optInt("is_monitor", 0);
        this.i = jSONObject.optInt("bav_monitor_rate", 0);
        this.l = jSONObject.optString("monitor_status", null);
        this.m = jSONObject.optInt("monitor_num", 0);
        this.aEy = jSONObject.optLong("date", 0L);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return h;
    }
}
