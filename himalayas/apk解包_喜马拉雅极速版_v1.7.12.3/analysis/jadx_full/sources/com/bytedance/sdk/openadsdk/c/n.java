package com.bytedance.sdk.openadsdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.r;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n implements e<com.bytedance.sdk.openadsdk.f.b.c.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.bytedance.sdk.openadsdk.core.d f1458a = com.bytedance.sdk.openadsdk.core.d.a(f());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1459b;

    public String d() {
        return "logstats";
    }

    public n(Context context) {
        this.f1459b = context;
    }

    public Context f() {
        Context context = this.f1459b;
        return context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized List<com.bytedance.sdk.openadsdk.f.b.c.a> a() {
        LinkedList linkedList;
        try {
            linkedList = new LinkedList();
            Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(f(), d(), new String[]{"id", "value"}, null, null, null, null, null);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    try {
                        try {
                            linkedList.add(new com.bytedance.sdk.openadsdk.f.b.c.a(cursorA.getString(cursorA.getColumnIndex("id")), new JSONObject(cursorA.getString(cursorA.getColumnIndex("value")))));
                        } catch (JSONException unused) {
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
        } catch (Throwable th2) {
            throw th2;
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(com.bytedance.sdk.openadsdk.f.b.c.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", aVar.f2067a);
        contentValues.put("value", aVar.f2068b.toString());
        contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry", (Integer) 0);
        com.bytedance.sdk.openadsdk.multipro.a.a.a(f(), d(), contentValues);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<com.bytedance.sdk.openadsdk.f.b.c.a> list) {
        if (r.a(list)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<com.bytedance.sdk.openadsdk.f.b.c.a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().f2067a);
        }
        com.bytedance.sdk.openadsdk.multipro.a.a.a(f(), "DELETE FROM " + d() + " WHERE " + a("id", linkedList, 1000, true));
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(int i, long j) {
        b(i, j);
    }

    private synchronized void b(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        com.bytedance.sdk.openadsdk.multipro.a.a.a(f(), d(), "gen_time <? AND retry >?", new String[]{jCurrentTimeMillis + "", i + ""});
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<com.bytedance.sdk.openadsdk.f.b.c.a> list, int i, long j) {
        if (r.a(list)) {
            return;
        }
        try {
            b(list);
            b(i, j);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void b(List<com.bytedance.sdk.openadsdk.f.b.c.a> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<com.bytedance.sdk.openadsdk.f.b.c.a> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().f2067a);
        }
        com.bytedance.sdk.openadsdk.multipro.a.a.a(f(), "UPDATE " + d() + " SET retry = retry+1 WHERE " + a("id", linkedList, 1000, true));
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public void a(boolean z) {
        this.f1458a.a("stats_serverbusy_flag", z);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public boolean b() {
        return this.f1458a.b("stats_serverbusy_flag", false);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public int c() {
        return this.f1458a.b("stats_serverbusy_retrycount", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public void a(int i) {
        this.f1458a.a("stats_serverbusy_retrycount", i);
    }

    public static String g() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0)";
    }

    private static String a(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strA = a(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strA);
            sb.append("')");
        }
        return a(sb.toString(), str + str2 + "('')");
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
