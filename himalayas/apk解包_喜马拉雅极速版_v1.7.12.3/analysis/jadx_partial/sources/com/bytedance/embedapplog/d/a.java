package com.bytedance.embedapplog.d;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {
    private static final SimpleDateFormat aEo = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1223a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1224b;
    public String c;
    public String d;
    public String e;
    public String f;
    String g;

    protected abstract void a(@NonNull ContentValues contentValues);

    protected abstract void a(@NonNull JSONObject jSONObject);

    protected abstract String[] a();

    protected abstract JSONObject b();

    @NonNull
    abstract String d();

    @NonNull
    public abstract a g(@NonNull Cursor cursor);

    protected abstract a r(@NonNull JSONObject jSONObject);

    public static String a(long j) {
        return aEo.format(new Date(j));
    }

    final ContentValues b(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        a(contentValues);
        return contentValues;
    }

    final String c() {
        String[] strArrA = a();
        if (strArrA == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
        sb.append("create table if not exists ");
        sb.append(d());
        sb.append("(");
        for (int i = 0; i < strArrA.length; i += 2) {
            sb.append(strArrA[i]);
            sb.append(" ");
            sb.append(strArrA[i + 1]);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    @NonNull
    public final JSONObject uM() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", d());
            a(jSONObject);
        } catch (JSONException e) {
            com.bytedance.embedapplog.util.h.a(e);
        }
        return jSONObject;
    }

    @NonNull
    final JSONObject f() {
        try {
            this.g = a(this.f1223a);
            return b();
        } catch (JSONException e) {
            com.bytedance.embedapplog.util.h.a(e);
            return null;
        }
    }

    public static a aU(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return b.f1225a.get(jSONObject.optString("k_cls", "")).clone().r(jSONObject);
        } catch (Throwable th) {
            com.bytedance.embedapplog.util.h.a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: uN, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e) {
            com.bytedance.embedapplog.util.h.a(e);
            return null;
        }
    }

    @NonNull
    public String toString() {
        if (com.bytedance.embedapplog.util.h.f1236b) {
            String strD = d();
            if (!getClass().getSimpleName().equalsIgnoreCase(strD)) {
                strD = strD + ", " + getClass().getSimpleName();
            }
            String strSubstring = this.c;
            if (strSubstring != null) {
                int iIndexOf = strSubstring.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                if (iIndexOf >= 0) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
            } else {
                strSubstring = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            }
            return "{" + strD + ", " + h() + ", " + strSubstring + ", " + this.f1223a + "}";
        }
        return super.toString();
    }

    protected String h() {
        return "sid:" + this.c;
    }
}
