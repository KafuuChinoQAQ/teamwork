package com.bytedance.sdk.openadsdk.f.b;

import android.content.Context;
import android.database.Cursor;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2063b;
    private AtomicBoolean c = new AtomicBoolean(false);

    public static b a() {
        if (f2062a == null) {
            synchronized (b.class) {
                if (f2062a == null) {
                    f2062a = new b();
                }
            }
        }
        return f2062a;
    }

    private b() {
        b();
    }

    public void b() {
        if (this.c.get() || n.a() == null) {
            return;
        }
        this.f2063b = n.a();
        this.c.set(true);
    }

    public synchronized void c() {
        if (!this.c.get()) {
            b();
        } else {
            try {
                com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2063b, "logstats", "retry >=?", new String[]{String.valueOf(5)});
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized List<c.a> d() {
        try {
            LinkedList linkedList = new LinkedList();
            if (!this.c.get()) {
                b();
                return linkedList;
            }
            Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2063b, "logstats", new String[]{"id", "value"}, "retry <?", new String[]{String.valueOf(5)}, null, null, null);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    try {
                        try {
                            linkedList.add(new c.a(cursorA.getString(cursorA.getColumnIndex("id")), new JSONObject(cursorA.getString(cursorA.getColumnIndex("value")))));
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        throw th;
                    }
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            }
            return linkedList;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
