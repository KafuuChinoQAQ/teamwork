package com.ximalaya.ting.android.host.util.database;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.google.gson.Gson;
import com.ximalaya.ting.android.opensdk.model.album.Album;

/* JADX INFO: loaded from: classes2.dex */
public class TingSharedDataContentProvider extends ContentProvider {
    public static final Uri coO = Uri.parse("content://com.ximalaya.ting.lite.host.util.TingSharedDataContentProvider");
    public static final Uri coP = Uri.withAppendedPath(coO, "sharedpreferences");
    ContentResolver coQ;
    private com.ximalaya.ting.android.framework.c.a coR;

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.coQ = getContext().getContentResolver();
        this.coR = com.ximalaya.ting.android.framework.c.a.bY(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Album album;
        if (str == null) {
            return new b(getContext(), "ting_data", strArr);
        }
        try {
            album = (Album) new Gson().fromJson(str, Album.class);
        } catch (Exception e) {
            e.printStackTrace();
            album = null;
        }
        if (album != null && this.coR.c(album)) {
            return new b(getContext(), "ting_data", strArr);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return uri.toString();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Album album;
        try {
            album = (Album) new Gson().fromJson((String) contentValues.get("album"), Album.class);
        } catch (Exception e) {
            e.printStackTrace();
            album = null;
        }
        if (album == null) {
            return null;
        }
        this.coR.b(album);
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Album album;
        try {
            album = (Album) new Gson().fromJson(str, Album.class);
        } catch (Exception e) {
            e.printStackTrace();
            album = null;
        }
        if (album == null) {
            return 0;
        }
        this.coR.a(album);
        return 0;
    }
}
