package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class bt extends bw.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4536a;

    public bt(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f4536a = "MessageInsertJob";
        this.f4536a = str2;
    }

    public static bt a(Context context, String str, hk hkVar) {
        byte[] bArrA = iq.a(hkVar);
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", hkVar.d());
        contentValues.put("messageItem", bArrA);
        contentValues.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, bk.a(context).b());
        contentValues.put("packageName", bk.a(context).m137a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new bt(str, contentValues, "a job build to insert message to db");
    }
}
