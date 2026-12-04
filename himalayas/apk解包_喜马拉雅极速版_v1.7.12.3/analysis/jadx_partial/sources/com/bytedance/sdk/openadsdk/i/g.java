package com.bytedance.sdk.openadsdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2208a;

    public g(Context context) {
        this.f2208a = context;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized List<e> a() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        Cursor cursorA = com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2208a, "trackurl", null, null, null, null, null, null);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    linkedList.add(new e(cursorA.getString(cursorA.getColumnIndex("id")), cursorA.getString(cursorA.getColumnIndex(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)), cursorA.getInt(cursorA.getColumnIndex("replaceholder")) > 0, cursorA.getInt(cursorA.getColumnIndex("retry"))));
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
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void a(e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", eVar.a());
        contentValues.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, eVar.b());
        contentValues.put("replaceholder", Integer.valueOf(eVar.c() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(eVar.d()));
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2208a, "trackurl", contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void b(e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", eVar.a());
        contentValues.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, eVar.b());
        contentValues.put("replaceholder", Integer.valueOf(eVar.c() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(eVar.d()));
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2208a, "trackurl", contentValues, "id=?", new String[]{eVar.a()});
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void c(e eVar) {
        com.bytedance.sdk.openadsdk.multipro.a.a.a(this.f2208a, "trackurl", "id=?", new String[]{eVar.a()});
    }

    public static String b() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE," + TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL + " TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }
}
