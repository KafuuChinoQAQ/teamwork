package com.ss.android.socialbase.downloader.b;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.ss.android.socialbase.downloader.j.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3248b;
    private final SQLiteDatabase bfm;
    private SQLiteStatement bfw;
    private SQLiteStatement bfx;
    private final String[] c;
    private final String[] d;
    private SQLiteStatement e;

    public d(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, String[] strArr2) {
        this.bfm = sQLiteDatabase;
        this.f3248b = str;
        this.c = strArr;
        this.d = strArr2;
    }

    public SQLiteStatement Dt() {
        if (this.e == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.bfm.compileStatement(f.b("INSERT INTO ", this.f3248b, this.c));
            synchronized (this) {
                if (this.e == null) {
                    this.e = sQLiteStatementCompileStatement;
                }
            }
            if (this.e != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.e;
    }

    public SQLiteStatement Du() {
        if (this.bfx == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.bfm.compileStatement(f.c(this.f3248b, this.d));
            synchronized (this) {
                if (this.bfx == null) {
                    this.bfx = sQLiteStatementCompileStatement;
                }
            }
            if (this.bfx != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.bfx;
    }

    public SQLiteStatement Dv() {
        if (this.bfw == null) {
            SQLiteStatement sQLiteStatementCompileStatement = this.bfm.compileStatement(f.a(this.f3248b, this.c, this.d));
            synchronized (this) {
                if (this.bfw == null) {
                    this.bfw = sQLiteStatementCompileStatement;
                }
            }
            if (this.bfw != sQLiteStatementCompileStatement) {
                sQLiteStatementCompileStatement.close();
            }
        }
        return this.bfw;
    }
}
