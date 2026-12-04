package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.coloros.mcssdk.mode.CommandMessage;
import com.umeng.analytics.pro.q;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h extends a {
    public long h;
    public String i;
    public String j;
    public int k;

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    String d() {
        return "page";
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String[] a() {
        return new String[]{"local_time_ms", "integer", "tea_event_index", "integer", q.c, "varchar", "user_unique_id", "varchar", "page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer"};
    }

    @Override // com.bytedance.embedapplog.d.a
    @NonNull
    public a g(@NonNull Cursor cursor) {
        this.f1223a = cursor.getLong(0);
        this.f1224b = cursor.getLong(1);
        this.c = cursor.getString(2);
        this.d = cursor.getString(3);
        this.j = cursor.getString(4);
        this.i = cursor.getString(5);
        this.h = cursor.getLong(6);
        this.k = cursor.getInt(7);
        return this;
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f1223a));
        contentValues.put("tea_event_index", Long.valueOf(this.f1224b));
        contentValues.put(q.c, this.c);
        contentValues.put("user_unique_id", this.d);
        contentValues.put("page_key", this.j);
        contentValues.put("refer_page_key", this.i);
        contentValues.put("duration", Long.valueOf(this.h));
        contentValues.put("is_back", Integer.valueOf(this.k));
    }

    @Override // com.bytedance.embedapplog.d.a
    protected void a(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("page_key", this.j);
        jSONObject.put("refer_page_key", this.i);
        jSONObject.put("duration", this.h);
        jSONObject.put("local_time_ms", this.f1223a);
        jSONObject.put(q.c, this.c);
        jSONObject.put("tea_event_index", this.f1224b);
        jSONObject.put("is_back", this.k);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected a r(@NonNull JSONObject jSONObject) {
        this.f1223a = jSONObject.optLong("local_time_ms", 0L);
        this.f1224b = jSONObject.optLong("tea_event_index", 0L);
        this.c = jSONObject.optString(q.c, null);
        this.j = jSONObject.optString("page_key", null);
        this.i = jSONObject.optString("refer_page_key", null);
        this.h = jSONObject.optLong("duration", 0L);
        this.k = jSONObject.optInt("is_back", 0);
        return this;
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
        jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, "bav2b_page");
        jSONObject.put("is_bav", 1);
        jSONObject.put(CommandMessage.PARAMS, k());
        jSONObject.put("datetime", this.g);
        return jSONObject;
    }

    private JSONObject k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_key", this.j);
        jSONObject.put("refer_page_key", this.i);
        jSONObject.put("is_back", this.k);
        return jSONObject;
    }

    public boolean i() {
        return this.h == -1;
    }

    public boolean j() {
        return this.j.contains(Constants.COLON_SEPARATOR);
    }

    @Override // com.bytedance.embedapplog.d.a
    protected String h() {
        return super.h() + " name:" + this.j + " duration:" + this.h;
    }
}
