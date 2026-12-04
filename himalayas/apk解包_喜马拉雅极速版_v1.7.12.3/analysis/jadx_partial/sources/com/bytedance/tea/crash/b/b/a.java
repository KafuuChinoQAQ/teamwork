package com.bytedance.tea.crash.b.b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.tea.crash.g.j;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f2367a = "_id";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f2368b;

    protected abstract ContentValues aH(T t);

    protected abstract HashMap<String, String> vj();

    protected a(String str) {
        this.f2368b = str;
    }

    public void a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.f2368b);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> mapVj = vj();
            if (mapVj != null) {
                for (String str : mapVj.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(mapVj.get(str));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.f2368b, null, aH(t));
        } catch (Exception e) {
            j.h(e);
        }
    }
}
