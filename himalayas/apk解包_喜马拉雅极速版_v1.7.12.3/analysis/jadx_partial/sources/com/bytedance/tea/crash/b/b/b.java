package com.bytedance.tea.crash.b.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.tea.crash.g.j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends a<com.bytedance.tea.crash.b.a.a> {
    public b() {
        super("duplicatelog");
    }

    public boolean b(SQLiteDatabase sQLiteDatabase, String str) {
        int count;
        if (sQLiteDatabase == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Cursor cursorQuery = sQLiteDatabase.query(this.f2368b, null, "path=?", new String[]{str}, null, null, null);
            count = cursorQuery.getCount();
            try {
                cursorQuery.close();
            } catch (Exception e) {
                e = e;
                j.h(e);
            }
        } catch (Exception e2) {
            e = e2;
            count = 0;
        }
        return count > 0;
    }

    @Override // com.bytedance.tea.crash.b.b.a
    public void a(SQLiteDatabase sQLiteDatabase, com.bytedance.tea.crash.b.a.a aVar) {
        if (aVar == null || b(sQLiteDatabase, aVar.f2365a)) {
            return;
        }
        super.a(sQLiteDatabase, aVar);
        try {
            sQLiteDatabase.execSQL("delete from " + this.f2368b + " where _id in (select _id from " + this.f2368b + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e) {
            j.h(e);
        }
    }

    @Override // com.bytedance.tea.crash.b.b.a
    protected HashMap<String, String> vj() {
        HashMap<String, String> map = new HashMap<>();
        map.put("path", "TEXT");
        map.put("insert_time", "INTEGER");
        map.put("ext1", "TEXT");
        map.put("ext2", "TEXT");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.tea.crash.b.b.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentValues aH(com.bytedance.tea.crash.b.a.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", aVar.f2365a);
        contentValues.put("insert_time", Long.valueOf(aVar.f2366b));
        return contentValues;
    }
}
