package com.ximalaya.ting.android.firework.b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteStatement;
import com.ximalaya.ting.android.firework.model.AdShowInfo;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a brf;
    private b bre;
    private SQLiteDatabase brg;
    private final int version = 2;

    private a(Context context) {
        this.bre = new b(context, "firework.db", null, 2);
        try {
            this.brg = this.bre.getWritableDatabase();
        } catch (SQLiteFullException unused) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static a bO(Context context) {
        if (brf == null) {
            synchronized (a.class) {
                if (brf == null) {
                    brf = new a(context);
                }
            }
        }
        return brf;
    }

    public synchronized long a(AdShowInfo adShowInfo) {
        long jExecuteInsert;
        jExecuteInsert = -1;
        try {
            SQLiteStatement sQLiteStatementCompileStatement = this.brg.compileStatement("insert into firework_show_info(firework_id,show_time,res_md5,dest_url,res_type,other) values(?,?,?,?,?,?)");
            sQLiteStatementCompileStatement.bindLong(1, adShowInfo.adId);
            sQLiteStatementCompileStatement.bindLong(2, adShowInfo.showTime);
            sQLiteStatementCompileStatement.bindString(3, adShowInfo.resMd5 + "");
            sQLiteStatementCompileStatement.bindString(4, URLEncoder.encode(adShowInfo.destUrl + "", "UTF-8"));
            sQLiteStatementCompileStatement.bindLong(5, (long) adShowInfo.resType);
            sQLiteStatementCompileStatement.bindNull(6);
            jExecuteInsert = sQLiteStatementCompileStatement.executeInsert();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jExecuteInsert;
    }

    public synchronized AdShowInfo L(String str, String str2) {
        String str3;
        AdShowInfo adShowInfo = null;
        if (str == null && str2 == null) {
            return null;
        }
        if (str != null) {
            try {
                try {
                    str = URLEncoder.encode(str, "UTF-8");
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Exception unused) {
                return adShowInfo;
            }
        }
        if (str == null) {
            str3 = "select * from firework_show_info where res_md5 = '" + str2 + "' limit 1 ";
        } else if (str2 == null) {
            str3 = "select * from firework_show_info where dest_url = '" + str + "' limit 1 ";
        } else {
            str3 = "select * from firework_show_info where dest_url = '" + str + "' or res_md5 = '" + str2 + "' limit 1 ";
        }
        Cursor cursorRawQuery = this.brg.rawQuery(str3, null);
        new StringBuilder();
        if (cursorRawQuery == null) {
            return null;
        }
        AdShowInfo adShowInfo2 = new AdShowInfo();
        try {
            if (cursorRawQuery.moveToFirst()) {
                adShowInfo2.adId = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("firework_id"));
                adShowInfo2.showTime = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("show_time"));
                adShowInfo2.destUrl = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dest_url"));
                adShowInfo2.resMd5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("res_md5"));
                adShowInfo2.resType = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("res_type"));
            }
            cursorRawQuery.close();
            return adShowInfo2;
        } catch (Exception unused2) {
            adShowInfo = adShowInfo2;
            return adShowInfo;
        }
    }

    public synchronized void aq(long j) {
        this.brg.compileStatement("delete from firework_show_info where show_time <= " + j).executeUpdateDelete();
    }
}
