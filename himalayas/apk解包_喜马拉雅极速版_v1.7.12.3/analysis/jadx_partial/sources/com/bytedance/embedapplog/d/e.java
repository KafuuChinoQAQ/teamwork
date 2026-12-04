package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.coloros.mcssdk.mode.CommandMessage;
import com.umeng.analytics.pro.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e extends a {
    protected String h;
    private boolean i;
    private String j;

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return "eventv3";
    }

    protected void i() {
    }

    public e(String str, boolean z, String str2) {
        this.j = str;
        this.i = z;
        this.h = str2;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "tea_event_index", "integer", q.c, "varchar", "user_unique_id", "varchar", com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, "varchar", CommandMessage.PARAMS, "varchar", "is_bav", "integer", "ab_version", "varchar", "ab_sdk_version", "varchar"};
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    public a g(@NonNull Cursor cursor) {
        this.f1223a = cursor.getLong(0);
        this.f1224b = cursor.getLong(1);
        this.c = cursor.getString(2);
        this.d = cursor.getString(3);
        this.j = cursor.getString(4);
        this.h = cursor.getString(5);
        this.i = cursor.getInt(6) == 1;
        this.e = cursor.getString(7);
        this.f = cursor.getString(8);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f1223a));
        contentValues.put("tea_event_index", Long.valueOf(this.f1224b));
        contentValues.put(q.c, this.c);
        contentValues.put("user_unique_id", this.d);
        contentValues.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.j);
        if (this.i && this.h == null) {
            try {
                i();
            } catch (JSONException e) {
                com.bytedance.embedapplog.util.h.a(e);
            }
        }
        contentValues.put(CommandMessage.PARAMS, this.h);
        contentValues.put("is_bav", Integer.valueOf(this.i ? 1 : 0));
        contentValues.put("ab_version", this.e);
        contentValues.put("ab_sdk_version", this.f);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        jSONObject.put("user_unique_id", this.d);
        jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.j);
        if (this.i && this.h == null) {
            i();
        }
        jSONObject.put(CommandMessage.PARAMS, this.h);
        jSONObject.put("is_bav", this.i);
        jSONObject.put("ab_version", this.e);
        jSONObject.put("ab_sdk_version", this.f);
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
        jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, this.j);
        if (this.i) {
            jSONObject.put("is_bav", 1);
        }
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put(CommandMessage.PARAMS, new JSONObject(this.h));
        }
        jSONObject.put("datetime", this.g);
        if (!TextUtils.isEmpty(this.e)) {
            jSONObject.put("ab_version", this.e);
        }
        if (!TextUtils.isEmpty(this.f)) {
            jSONObject.put("ab_sdk_version", this.f);
        }
        return jSONObject;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected a r(@NonNull JSONObject jSONObject) {
        this.f1223a = jSONObject.optLong("local_time_ms", 0L);
        this.f1224b = jSONObject.optLong("tea_event_index", 0L);
        this.c = jSONObject.optString(q.c, null);
        this.d = jSONObject.optString("user_unique_id", null);
        this.j = jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, null);
        this.h = jSONObject.optString(CommandMessage.PARAMS, null);
        this.i = jSONObject.optBoolean("is_bav", false);
        this.e = jSONObject.optString("ab_version", null);
        this.f = jSONObject.optString("ab_sdk_version", null);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String h() {
        return this.j;
    }

    public String j() {
        return this.j;
    }
}
