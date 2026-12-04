package com.ximalaya.ting.android.host.contentProvider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.opensdk.util.m;

/* JADX INFO: loaded from: classes2.dex */
public class DatabaseProvider extends ContentProvider {
    private static UriMatcher bGm = new UriMatcher(-1);
    String bGn;
    public Context context = BaseApplication.getMyApplicationContext();

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    static {
        bGm.addURI("com.ximalaya.ting.lite.contentProvider.DatabaseProvider", "username", 0);
        bGm.addURI("com.ximalaya.ting.lite.contentProvider.DatabaseProvider", Oauth2AccessToken.KEY_UID, 1);
        bGm.addURI("com.ximalaya.ting.lite.contentProvider.DatabaseProvider", "ssocode", 2);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        m mVarFr = m.fr(this.context);
        switch (bGm.match(uri)) {
            case 0:
                this.bGn = mVarFr.getString("account");
                break;
            case 1:
                this.bGn = c.SH().SL().getUid() + "";
                break;
            case 2:
                this.bGn = mVarFr.getString("loginforesult_new");
                break;
        }
        return this.bGn;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        bGm.match(uri);
        return null;
    }
}
