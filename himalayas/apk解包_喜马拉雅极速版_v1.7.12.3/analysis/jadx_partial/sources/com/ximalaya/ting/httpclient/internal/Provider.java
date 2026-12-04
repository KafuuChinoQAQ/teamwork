package com.ximalaya.ting.httpclient.internal;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class Provider extends ContentProvider {
    private static final UriMatcher dcW = new UriMatcher(-1);
    static Uri dcX;
    static Uri dcY;
    static Uri dcZ;
    private SQLiteDatabase dda;

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    public static void init(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".com.ximalaya.ting.httpclient";
        dcX = Uri.parse("content://" + str + "/request");
        dcY = Uri.parse("content://" + str + "/param");
        dcZ = Uri.parse("content://" + str + "/header");
        dcW.addURI(str, "request", 0);
        dcW.addURI(str, "param", 1);
        dcW.addURI(str, "header", 2);
    }

    private String v(Uri uri) {
        switch (dcW.match(uri)) {
            case 0:
                return "request";
            case 1:
                return "param";
            case 2:
                return "header";
            default:
                return null;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.dda = new a(getContext()).getWritableDatabase();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this.dda.query(v(uri), strArr, str, strArr2, null, null, str2);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return ContentUris.withAppendedId(uri, this.dda.insert(v(uri), null, contentValues));
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.dda.delete(v(uri), str, strArr);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return this.dda.update(v(uri), contentValues, str, strArr);
    }

    static class a extends SQLiteOpenHelper {
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }

        public a(Context context) {
            super(context, "http_client_cache", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(com.ximalaya.ting.httpclient.internal.a.a.ddb);
            sQLiteDatabase.execSQL("CREATE TABLE param (id INTEGER PRIMARY KEY, request_id INTEGER, name TEXT, value TEXT)");
            sQLiteDatabase.execSQL("CREATE TABLE header (id INTEGER PRIMARY KEY, request_id INTEGER, name TEXT, value TEXT)");
        }
    }
}
