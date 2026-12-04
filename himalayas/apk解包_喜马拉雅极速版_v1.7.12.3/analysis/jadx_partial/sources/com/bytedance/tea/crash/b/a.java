package com.bytedance.tea.crash.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.tea.crash.g.j;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a aGo;
    private com.bytedance.tea.crash.b.b.b aGp;
    private SQLiteDatabase c;

    private a() {
    }

    public static a vi() {
        if (aGo == null) {
            synchronized (a.class) {
                if (aGo == null) {
                    aGo = new a();
                }
            }
        }
        return aGo;
    }

    public void a(Context context) {
        try {
            this.c = new b(context).getWritableDatabase();
        } catch (Throwable th) {
            j.h(th);
        }
        this.aGp = new com.bytedance.tea.crash.b.b.b();
    }

    public synchronized void a(com.bytedance.tea.crash.b.a.a aVar) {
        if (this.aGp != null) {
            this.aGp.a(this.c, aVar);
        }
    }

    public synchronized boolean a(String str) {
        if (this.aGp == null) {
            return false;
        }
        return this.aGp.b(this.c, str);
    }
}
