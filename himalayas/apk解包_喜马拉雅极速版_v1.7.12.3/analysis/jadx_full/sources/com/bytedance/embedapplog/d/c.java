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
public class c extends a {
    private String h;
    private String i;
    private String j;
    private String k;
    private long l;
    private long m;

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT;
    }

    public c(String str, String str2, String str3, long j, long j2, String str4) {
        this.h = str;
        this.i = str2;
        this.j = str3;
        this.l = j;
        this.m = j2;
        this.k = str4;
    }

    c() {
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "tea_event_index", "integer", q.c, "varchar", "user_unique_id", "varchar", com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, "varchar", "tag", "varchar", "value", "integer", "ext_value", "integer", CommandMessage.PARAMS, "varchar", "label", "varchar", "ab_version", "varchar", "ab_sdk_version", "varchar"};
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
        this.l = cursor.getInt(6);
        this.m = cursor.getInt(7);
        this.k = cursor.getString(8);
        this.j = cursor.getString(9);
        this.e = cursor.getString(10);
        this.f = cursor.getString(11);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f1223a));
        contentValues.put("tea_event_index", Long.valueOf(this.f1224b));
        contentValues.put(q.c, this.c);
        contentValues.put("user_unique_id", this.d);
        contentValues.put(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, this.h);
        contentValues.put("tag", this.i);
        contentValues.put("value", Long.valueOf(this.l));
        contentValues.put("ext_value", Long.valueOf(this.m));
        contentValues.put(CommandMessage.PARAMS, this.k);
        contentValues.put("label", this.j);
        contentValues.put("ab_version", this.e);
        contentValues.put("ab_sdk_version", this.f);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        jSONObject.put("user_unique_id", this.d);
        jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, this.h);
        jSONObject.put("tag", this.i);
        jSONObject.put("value", this.l);
        jSONObject.put("ext_value", this.m);
        jSONObject.put(CommandMessage.PARAMS, this.k);
        jSONObject.put("label", this.j);
        jSONObject.put("ab_version", this.e);
        jSONObject.put("ab_sdk_version", this.f);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected JSONObject b() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(this.k) ? new JSONObject(this.k) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put(q.c, this.c);
        if (!TextUtils.isEmpty(this.d)) {
            jSONObject.put("user_unique_id", this.d);
        }
        jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, this.h);
        jSONObject.put("tag", this.i);
        jSONObject.put("value", this.l);
        jSONObject.put("ext_value", this.m);
        jSONObject.put("label", this.j);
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
        this.h = jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY, null);
        this.i = jSONObject.optString("tag", null);
        this.l = jSONObject.optLong("value", 0L);
        this.m = jSONObject.optLong("ext_value", 0L);
        this.k = jSONObject.optString(CommandMessage.PARAMS, null);
        this.j = jSONObject.optString("label", null);
        this.e = jSONObject.optString("ab_version", null);
        this.f = jSONObject.optString("ab_sdk_version", null);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String h() {
        return "" + this.i + ", " + this.j;
    }

    public String i() {
        return this.i;
    }

    public String j() {
        return this.j;
    }
}
