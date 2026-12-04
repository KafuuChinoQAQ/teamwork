package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.coloros.mcssdk.mode.CommandMessage;
import com.umeng.analytics.pro.q;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends a {

    @NonNull
    private String h;

    @NonNull
    private String i;

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return "event_misc";
    }

    public d(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.i = str;
        this.h = jSONObject.toString();
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "tea_event_index", "integer", q.c, "varchar", "user_unique_id", "varchar", CommandMessage.PARAMS, "varchar", "log_type", "varchar"};
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    public a g(@NonNull Cursor cursor) {
        this.f1223a = cursor.getLong(0);
        this.f1224b = cursor.getLong(1);
        this.c = cursor.getString(2);
        this.d = cursor.getString(3);
        this.h = cursor.getString(4);
        this.i = cursor.getString(5);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f1223a));
        contentValues.put("tea_event_index", Long.valueOf(this.f1224b));
        contentValues.put(q.c, this.c);
        contentValues.put("user_unique_id", this.d);
        contentValues.put(CommandMessage.PARAMS, this.h);
        contentValues.put("log_type", this.i);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        jSONObject.put("user_unique_id", this.d);
        jSONObject.put(CommandMessage.PARAMS, this.h);
        jSONObject.put("log_type", this.i);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        if (!TextUtils.isEmpty(this.d)) {
            jSONObject.put("user_unique_id", this.d);
        }
        jSONObject.put("log_type", this.i);
        try {
            JSONObject jSONObject2 = new JSONObject(this.h);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    com.bytedance.embedapplog.util.h.b("misc事件存在重复的key", null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e) {
            com.bytedance.embedapplog.util.h.c("解析 event misc 失败", e);
        }
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected a r(@NonNull JSONObject jSONObject) {
        this.f1223a = jSONObject.optLong("local_time_ms", 0L);
        this.f1224b = jSONObject.optLong("tea_event_index", 0L);
        this.c = jSONObject.optString(q.c, null);
        this.d = jSONObject.optString("user_unique_id", null);
        this.h = jSONObject.optString(CommandMessage.PARAMS, null);
        this.i = jSONObject.optString("log_type", null);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String h() {
        return "param:" + this.h + " logType:" + this.i;
    }
}
