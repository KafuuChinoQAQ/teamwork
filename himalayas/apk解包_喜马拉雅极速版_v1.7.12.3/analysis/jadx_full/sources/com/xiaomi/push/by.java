package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
class by implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f4546a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bw.a f195a;

    by(bw.a aVar, Context context) {
        this.f195a = aVar;
        this.f4546a = context;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 A[Catch: Exception -> 0x002f, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:9:0x001e, B:10:0x0021, B:12:0x0027), top: B:40:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0042 A[Catch: Exception -> 0x004a, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {Exception -> 0x004a, blocks: (B:21:0x0039, B:22:0x003c, B:24:0x0042), top: B:43:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[Catch: Exception -> 0x0069, FINALLY_INSNS, TRY_LEAVE, TryCatch #3 {Exception -> 0x0069, blocks: (B:31:0x0058, B:32:0x005b, B:34:0x0061), top: B:45:0x0058 }] */
    @Override // java.lang.Runnable
    public void run() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = this.f195a.a();
            if (sQLiteDatabaseA != null && sQLiteDatabaseA.isOpen()) {
                sQLiteDatabaseA.beginTransaction();
                this.f195a.a(this.f4546a, sQLiteDatabaseA);
                sQLiteDatabaseA.setTransactionSuccessful();
            }
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f195a.f186a != null) {
                    }
                } catch (Exception e) {
                    e = e;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            } else if (this.f195a.f186a != null) {
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f195a.f186a != null) {
                    }
                } catch (Exception e3) {
                    e = e3;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            } else if (this.f195a.f186a != null) {
            }
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                    if (this.f195a.f186a != null) {
                        this.f195a.f186a.close();
                    }
                } catch (Exception e4) {
                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                    this.f195a.a(this.f4546a);
                }
            } else if (this.f195a.f186a != null) {
                this.f195a.f186a.close();
            }
            this.f195a.a(this.f4546a);
        }
    }
}
