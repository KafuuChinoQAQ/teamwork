package com.ximalaya.ting.android.opensdk.httputil.util.freeflow;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class FreeFlowReadSPContentProvider extends ContentProvider {
    public static final Uri cKB = Uri.parse("content://com.ximalaya.ting.lite.freeflowreadsp");

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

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
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3 = strArr2[0];
        String str4 = strArr2[1];
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_value"});
        Object[] objArr = new Object[1];
        switch (str3) {
            case "string":
                objArr[0] = m.fr(getContext()).getString(str4);
                break;
            case "int":
                objArr[0] = Integer.valueOf(m.fr(getContext()).getInt(str4, 0));
                break;
            case "boolean":
                objArr[0] = Integer.valueOf(m.fr(getContext()).getBoolean(str4) ? 1 : 0);
                break;
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }
}
