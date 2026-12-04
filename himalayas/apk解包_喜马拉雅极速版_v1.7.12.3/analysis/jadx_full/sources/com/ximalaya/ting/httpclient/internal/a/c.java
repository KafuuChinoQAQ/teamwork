package com.ximalaya.ting.httpclient.internal.a;

import android.database.Cursor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Map<String, String> l(Cursor cursor) {
        HashMap map = null;
        while (cursor.moveToNext()) {
            try {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(cursor.getString(cursor.getColumnIndex("name")), cursor.getString(cursor.getColumnIndex("value")));
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
        }
        cursor.close();
        return map;
    }
}
