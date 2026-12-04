package com.ximalaya.ting.android.host.contentProvider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class SaveValueOnPlayProcessToSPContentProvider extends ContentProvider {
    public static final Uri bGt = Uri.parse("content://com.ximalaya.ting.lite.savevalueonplayprocesstospcontentprovider");

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        if (strArr != null) {
            m.fr(getContext()).jW(strArr[0]);
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return MulitProcessOperatingSPContentProvider.a(getContext(), contentValues);
    }
}
