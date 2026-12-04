package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f1950a;
    private LruCache<String, p> c = new LruCache<String, p>(524288) { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.c.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, p pVar) {
            int length = 0;
            if (pVar != null) {
                if (!TextUtils.isEmpty(pVar.b())) {
                    try {
                        length = 0 + pVar.b().getBytes().length;
                    } catch (Throwable unused) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.c())) {
                    try {
                        length += pVar.c().getBytes().length;
                    } catch (Throwable unused2) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.a())) {
                    try {
                        length += pVar.a().getBytes().length;
                    } catch (Throwable unused3) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.d())) {
                    try {
                        length += pVar.d().getBytes().length;
                    } catch (Throwable unused4) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.f())) {
                    try {
                        length += pVar.f().getBytes().length;
                    } catch (Throwable unused5) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.e())) {
                    try {
                        length += pVar.e().getBytes().length;
                    } catch (Throwable unused6) {
                    }
                }
            }
            return length > 0 ? length : super.sizeOf(str, pVar);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f1951b = Collections.synchronizedSet(new HashSet());

    public static c a() {
        if (f1950a == null) {
            synchronized (c.class) {
                if (f1950a == null) {
                    f1950a = new c();
                }
            }
        }
        return f1950a;
    }

    private c() {
    }

    p a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        p pVar = this.c.get(String.valueOf(str));
        if (pVar != null) {
            return pVar;
        }
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", null, "id=?", new String[]{str}, null, null, null);
        if (cursorA != null) {
            try {
                if (cursorA.moveToNext()) {
                    String string = cursorA.getString(cursorA.getColumnIndex("rit"));
                    String string2 = cursorA.getString(cursorA.getColumnIndex("id"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex("md5"));
                    String string4 = cursorA.getString(cursorA.getColumnIndex(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                    p pVarF = new p().a(string).b(string2).c(string3).d(string4).e(cursorA.getString(cursorA.getColumnIndex("data"))).f(cursorA.getString(cursorA.getColumnIndex(com.ximalaya.ting.android.hybridview.e.a.cHK)));
                    this.c.put(string2, pVarF);
                    this.f1951b.add(string2);
                    return pVarF;
                }
            } finally {
                if (cursorA != null) {
                    cursorA.close();
                }
            }
        }
        return null;
    }

    List<p> b() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", null, null, null, null, null, null);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    String string = cursorA.getString(cursorA.getColumnIndex("rit"));
                    String string2 = cursorA.getString(cursorA.getColumnIndex("id"));
                    String string3 = cursorA.getString(cursorA.getColumnIndex("md5"));
                    String string4 = cursorA.getString(cursorA.getColumnIndex(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
                    arrayList.add(new p().a(string).b(string2).c(string3).d(string4).e(cursorA.getString(cursorA.getColumnIndex("data"))).f(cursorA.getString(cursorA.getColumnIndex(com.ximalaya.ting.android.hybridview.e.a.cHK))));
                    this.c.put(string2, (p) arrayList.get(arrayList.size() - 1));
                    this.f1951b.add(string2);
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
        return arrayList;
    }

    void a(p pVar) {
        if (TextUtils.isEmpty(pVar.b())) {
            return;
        }
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", null, "id=?", new String[]{pVar.b()}, null, null, null);
        boolean z = cursorA != null && cursorA.getCount() > 0;
        if (cursorA != null) {
            try {
                cursorA.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", pVar.a());
        contentValues.put("id", pVar.b());
        contentValues.put("md5", pVar.c());
        contentValues.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, pVar.d());
        contentValues.put("data", pVar.e());
        contentValues.put(com.ximalaya.ting.android.hybridview.e.a.cHK, pVar.f());
        if (z) {
            com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", contentValues, "id=?", new String[]{pVar.b()});
        } else {
            com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", contentValues);
        }
        this.c.put(pVar.b(), pVar);
        this.f1951b.add(pVar.b());
    }

    void a(Set<String> set) {
        if (set == null || set.isEmpty() || !d()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f1951b) {
            if (!set.contains(str)) {
                arrayList.add(str);
            }
        }
        String[] strArr = new String[0];
        if (arrayList.size() > 0) {
            com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), "template_diff", "id=?", (String[]) arrayList.toArray(strArr));
        }
    }

    private boolean d() {
        Long lValueOf;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            lValueOf = Long.valueOf(com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_template_delete", "delete_time", 0L));
        } else {
            lValueOf = Long.valueOf(e().getLong("delete_time", 0L));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lValueOf.longValue() < 604800000) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_template_delete", "delete_time", Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        e().edit().putLong("delete_time", jCurrentTimeMillis);
        return true;
    }

    private SharedPreferences e() {
        return n.a().getSharedPreferences("sp_template_delete", 0);
    }

    public static String c() {
        return "CREATE TABLE IF NOT EXISTS template_diff (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ," + TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL + " TEXT , data TEXT , " + com.ximalaya.ting.android.hybridview.e.a.cHK + " TEXT)";
    }
}
