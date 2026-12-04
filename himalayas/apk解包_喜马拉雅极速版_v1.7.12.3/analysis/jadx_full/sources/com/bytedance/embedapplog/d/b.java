package com.bytedance.embedapplog.d;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.a.k;
import com.umeng.analytics.pro.q;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final HashMap<String, com.bytedance.embedapplog.d.a> f1225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f1226b;
    private static String c = "SELECT * FROM " + i.h + " WHERE event_name =?  AND monitor_status=?";
    private static String d = "UPDATE " + i.h + " SET monitor_num =? WHERE event_name =? AND monitor_status =?";
    private static String e;
    private static String f;
    private final com.bytedance.embedapplog.b.i aDN;
    private final com.bytedance.embedapplog.b.h aEp;
    private final a aEq;

    private String a(com.bytedance.embedapplog.d.a aVar, String str, int i) {
        return "SELECT * FROM " + aVar.d() + " WHERE " + q.c + "='" + str + "' ORDER BY local_time_ms LIMIT " + i;
    }

    private String a(com.bytedance.embedapplog.d.a aVar, String str, long j) {
        return "DELETE FROM " + aVar.d() + " WHERE " + q.c + "='" + str + "' AND local_time_ms<=" + j;
    }

    private String c(long j, int i) {
        return "UPDATE pack SET _fail=" + i + " WHERE local_time_ms=" + j;
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ");
        sb.append(i.h);
        sb.append(" WHERE ");
        sb.append("date");
        sb.append("<? ORDER BY ");
        sb.append("local_time_ms");
        sb.append(" LIMIT ?");
        e = sb.toString();
        f = "DELETE FROM " + i.h + " WHERE local_time_ms <= ?";
        f1225a = new HashMap<>();
        a(new h());
        a(new c());
        a(new e(null, false, null));
        a(new f());
        a(new j());
        a(new g());
        a(new d("", new JSONObject()));
        a(new i());
    }

    public b(Application application, com.bytedance.embedapplog.b.i iVar, com.bytedance.embedapplog.b.h hVar) {
        this.aEq = new a(application, "bd_embed_tea_agent.db", null, 29);
        this.aDN = iVar;
        this.aEp = hVar;
    }

    private static void a(com.bytedance.embedapplog.d.a aVar) {
        f1225a.put(aVar.d(), aVar);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0070 A[Catch: all -> 0x019e, Exception -> 0x01a3, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x01a3, all -> 0x019e, blocks: (B:4:0x003d, B:13:0x0070, B:17:0x007c, B:21:0x0088), top: B:138:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0172 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b A[Catch: all -> 0x0198, Exception -> 0x019b, TRY_LEAVE, TryCatch #16 {Exception -> 0x019b, all -> 0x0198, blocks: (B:47:0x0108, B:49:0x010b), top: B:134:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0132 A[Catch: all -> 0x017d, Exception -> 0x0180, TRY_ENTER, TryCatch #17 {Exception -> 0x0180, all -> 0x017d, blocks: (B:51:0x0118, B:64:0x013e, B:60:0x0132, B:62:0x0136), top: B:132:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0136 A[Catch: all -> 0x017d, Exception -> 0x0180, TryCatch #17 {Exception -> 0x0180, all -> 0x017d, blocks: (B:51:0x0118, B:64:0x013e, B:60:0x0132, B:62:0x0136), top: B:132:0x0118 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(JSONObject jSONObject, f fVar, boolean z) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        ?? r15;
        com.bytedance.embedapplog.d.a[] aVarArr;
        ContentValues contentValuesB;
        g gVar;
        String str;
        String str2;
        SQLiteDatabase sQLiteDatabase3;
        g gVar2;
        f fVar2;
        boolean z2;
        e eVar = (e) f1225a.get("eventv3");
        c cVar = (c) f1225a.get(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
        d dVar = (d) f1225a.get("event_misc");
        g gVar3 = (g) f1225a.get("pack");
        ContentValues contentValues = new ContentValues();
        SQLiteDatabase sQLiteDatabase4 = null;
        try {
            SQLiteDatabase writableDatabase = this.aEq.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                com.bytedance.embedapplog.d.a[] aVarArr2 = {cVar, eVar, dVar};
                JSONArray[] jSONArrayArr = new JSONArray[3];
                int iA = a(aVarArr2, 0, writableDatabase, fVar.c, jSONArrayArr);
                if (jSONArrayArr[0] == null) {
                    if (jSONArrayArr[1] != null) {
                        sQLiteDatabase = writableDatabase;
                        str = null;
                        gVar = gVar3;
                        r15 = 1;
                        contentValuesB = contentValues;
                        aVarArr = aVarArr2;
                    } else {
                        sQLiteDatabase = writableDatabase;
                        str = null;
                        gVar = gVar3;
                        r15 = 1;
                        contentValuesB = contentValues;
                        aVarArr = aVarArr2;
                    }
                    while (iA < aVarArr.length) {
                        str2 = str;
                        sQLiteDatabase3 = sQLiteDatabase;
                        gVar2 = gVar;
                        iA = a(aVarArr, iA, sQLiteDatabase3, fVar.c, jSONArrayArr);
                        if (jSONArrayArr[0] != 0) {
                            if (jSONArrayArr[0].length() <= 0) {
                                if (jSONArrayArr[r15] != 0) {
                                }
                                str = str2;
                                contentValuesB = contentValuesB;
                                aVarArr = aVarArr;
                                gVar = gVar2;
                                r15 = 1;
                                sQLiteDatabase = sQLiteDatabase3;
                            }
                            sQLiteDatabase2 = sQLiteDatabase3;
                            str = str2;
                            ContentValues contentValues2 = contentValuesB;
                            com.bytedance.embedapplog.d.a[] aVarArr3 = aVarArr;
                            gVar2.a(System.currentTimeMillis(), jSONObject, null, null, null, jSONArrayArr[0], jSONArrayArr[r15], jSONArrayArr[2]);
                            contentValuesB = gVar2.b(contentValues2);
                            sQLiteDatabase2.insert("pack", str, contentValuesB);
                            sQLiteDatabase = sQLiteDatabase2;
                            aVarArr = aVarArr3;
                            gVar = gVar2;
                            r15 = 1;
                        } else {
                            if (jSONArrayArr[r15] != 0) {
                            }
                            str = str2;
                            contentValuesB = contentValuesB;
                            aVarArr = aVarArr;
                            gVar = gVar2;
                            r15 = 1;
                            sQLiteDatabase = sQLiteDatabase3;
                        }
                    }
                    sQLiteDatabase2 = sQLiteDatabase;
                    sQLiteDatabase2.setTransactionSuccessful();
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                    return true;
                }
                try {
                    if (jSONArrayArr[0].length() <= 0) {
                        if ((jSONArrayArr[1] != null || jSONArrayArr[1].length() <= 0) && ((jSONArrayArr[2] == null || jSONArrayArr[2].length() <= 0) && !a(fVar, z))) {
                            sQLiteDatabase = writableDatabase;
                            str = null;
                            gVar = gVar3;
                            r15 = 1;
                            contentValuesB = contentValues;
                            aVarArr = aVarArr2;
                        } else {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (a(fVar, z)) {
                                    fVar2 = fVar;
                                } else {
                                    fVar2 = null;
                                }
                                sQLiteDatabase = writableDatabase;
                                str = null;
                                gVar = gVar3;
                                try {
                                    gVar3.a(jCurrentTimeMillis, jSONObject, fVar2, null, null, jSONArrayArr[0], jSONArrayArr[1], jSONArrayArr[2]);
                                    ContentValues contentValuesB2 = gVar.b(contentValues);
                                    sQLiteDatabase.insert("pack", null, contentValuesB2);
                                    if (com.bytedance.embedapplog.util.h.f1236b || !a(fVar, z)) {
                                        z2 = true;
                                    } else {
                                        com.bytedance.embedapplog.util.h.a("send launch, " + fVar.c + ", hadUI:" + z, null);
                                        z2 = true;
                                    }
                                    fVar.k = z2;
                                    contentValuesB = contentValuesB2;
                                    aVarArr = aVarArr2;
                                    r15 = z2;
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteDatabase4 = sQLiteDatabase;
                                    try {
                                        com.bytedance.embedapplog.util.h.a(e);
                                        if (sQLiteDatabase4 != null) {
                                            try {
                                                sQLiteDatabase4.endTransaction();
                                            } catch (Exception e3) {
                                                com.bytedance.embedapplog.util.h.a(e3);
                                            }
                                        }
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteDatabase = sQLiteDatabase4;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    if (sQLiteDatabase != null) {
                                        try {
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        } catch (Exception e4) {
                                            com.bytedance.embedapplog.util.h.a(e4);
                                            throw th;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                sQLiteDatabase = writableDatabase;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteDatabase = writableDatabase;
                            }
                        }
                        while (iA < aVarArr.length) {
                            try {
                                str2 = str;
                                sQLiteDatabase3 = sQLiteDatabase;
                                gVar2 = gVar;
                                try {
                                    iA = a(aVarArr, iA, sQLiteDatabase3, fVar.c, jSONArrayArr);
                                    if (jSONArrayArr[0] != 0) {
                                        try {
                                            if (jSONArrayArr[0].length() <= 0) {
                                                if (jSONArrayArr[r15] != 0 || jSONArrayArr[r15].length() <= 0) {
                                                    str = str2;
                                                    contentValuesB = contentValuesB;
                                                    aVarArr = aVarArr;
                                                    gVar = gVar2;
                                                    r15 = 1;
                                                    sQLiteDatabase = sQLiteDatabase3;
                                                }
                                            }
                                            sQLiteDatabase2 = sQLiteDatabase3;
                                            str = str2;
                                            ContentValues contentValues3 = contentValuesB;
                                            com.bytedance.embedapplog.d.a[] aVarArr4 = aVarArr;
                                            try {
                                                gVar2.a(System.currentTimeMillis(), jSONObject, null, null, null, jSONArrayArr[0], jSONArrayArr[r15], jSONArrayArr[2]);
                                                contentValuesB = gVar2.b(contentValues3);
                                                sQLiteDatabase2.insert("pack", str, contentValuesB);
                                                sQLiteDatabase = sQLiteDatabase2;
                                                aVarArr = aVarArr4;
                                                gVar = gVar2;
                                                r15 = 1;
                                            } catch (Exception e6) {
                                                e = e6;
                                                sQLiteDatabase4 = sQLiteDatabase2;
                                                com.bytedance.embedapplog.util.h.a(e);
                                                if (sQLiteDatabase4 != null) {
                                                    sQLiteDatabase4.endTransaction();
                                                }
                                                return false;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteDatabase = sQLiteDatabase2;
                                                th = th;
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.endTransaction();
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            sQLiteDatabase4 = sQLiteDatabase3;
                                            com.bytedance.embedapplog.util.h.a(e);
                                            if (sQLiteDatabase4 != null) {
                                                sQLiteDatabase4.endTransaction();
                                            }
                                            return false;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteDatabase = sQLiteDatabase3;
                                        }
                                    } else {
                                        if (jSONArrayArr[r15] != 0) {
                                        }
                                        str = str2;
                                        contentValuesB = contentValuesB;
                                        aVarArr = aVarArr;
                                        gVar = gVar2;
                                        r15 = 1;
                                        sQLiteDatabase = sQLiteDatabase3;
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    sQLiteDatabase2 = sQLiteDatabase3;
                                    sQLiteDatabase4 = sQLiteDatabase2;
                                    com.bytedance.embedapplog.util.h.a(e);
                                    if (sQLiteDatabase4 != null) {
                                        sQLiteDatabase4.endTransaction();
                                    }
                                    return false;
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteDatabase2 = sQLiteDatabase3;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    th = th;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteDatabase2 = sQLiteDatabase;
                            } catch (Throwable th8) {
                                th = th8;
                                th = th;
                            }
                        }
                        sQLiteDatabase2 = sQLiteDatabase;
                        sQLiteDatabase2.setTransactionSuccessful();
                        if (sQLiteDatabase2 != null) {
                            try {
                                sQLiteDatabase2.endTransaction();
                            } catch (Exception e10) {
                                com.bytedance.embedapplog.util.h.a(e10);
                            }
                        }
                        return true;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (a(fVar, z)) {
                        fVar2 = fVar;
                    } else {
                        fVar2 = null;
                    }
                    sQLiteDatabase = writableDatabase;
                    str = null;
                    gVar = gVar3;
                    gVar3.a(jCurrentTimeMillis2, jSONObject, fVar2, null, null, jSONArrayArr[0], jSONArrayArr[1], jSONArrayArr[2]);
                    ContentValues contentValuesB3 = gVar.b(contentValues);
                    sQLiteDatabase.insert("pack", null, contentValuesB3);
                    if (com.bytedance.embedapplog.util.h.f1236b) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    fVar.k = z2;
                    contentValuesB = contentValuesB3;
                    aVarArr = aVarArr2;
                    r15 = z2;
                    while (iA < aVarArr.length) {
                        str2 = str;
                        sQLiteDatabase3 = sQLiteDatabase;
                        gVar2 = gVar;
                        iA = a(aVarArr, iA, sQLiteDatabase3, fVar.c, jSONArrayArr);
                        if (jSONArrayArr[0] != 0) {
                            if (jSONArrayArr[0].length() <= 0) {
                                if (jSONArrayArr[r15] != 0) {
                                }
                                str = str2;
                                contentValuesB = contentValuesB;
                                aVarArr = aVarArr;
                                gVar = gVar2;
                                r15 = 1;
                                sQLiteDatabase = sQLiteDatabase3;
                            }
                            sQLiteDatabase2 = sQLiteDatabase3;
                            str = str2;
                            ContentValues contentValues4 = contentValuesB;
                            com.bytedance.embedapplog.d.a[] aVarArr5 = aVarArr;
                            gVar2.a(System.currentTimeMillis(), jSONObject, null, null, null, jSONArrayArr[0], jSONArrayArr[r15], jSONArrayArr[2]);
                            contentValuesB = gVar2.b(contentValues4);
                            sQLiteDatabase2.insert("pack", str, contentValuesB);
                            sQLiteDatabase = sQLiteDatabase2;
                            aVarArr = aVarArr5;
                            gVar = gVar2;
                            r15 = 1;
                        } else {
                            if (jSONArrayArr[r15] != 0) {
                            }
                            str = str2;
                            contentValuesB = contentValuesB;
                            aVarArr = aVarArr;
                            gVar = gVar2;
                            r15 = 1;
                            sQLiteDatabase = sQLiteDatabase3;
                        }
                    }
                    sQLiteDatabase2 = sQLiteDatabase;
                    sQLiteDatabase2.setTransactionSuccessful();
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.endTransaction();
                    }
                    return true;
                } catch (Exception e11) {
                    e = e11;
                    sQLiteDatabase4 = writableDatabase;
                    com.bytedance.embedapplog.util.h.a(e);
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.endTransaction();
                    }
                    return false;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteDatabase = writableDatabase;
                }
            } catch (Exception e12) {
                e = e12;
                sQLiteDatabase2 = writableDatabase;
            } catch (Throwable th10) {
                th = th10;
                sQLiteDatabase2 = writableDatabase;
            }
        } catch (Exception e13) {
            e = e13;
        } catch (Throwable th11) {
            th = th11;
            sQLiteDatabase = null;
        }
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
        throw th;
    }

    private boolean a(f fVar, boolean z) {
        return !fVar.k && z;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0264  */
    /* JADX WARN: Code duplicated, block: B:121:0x0279  */
    /* JADX WARN: Code duplicated, block: B:131:0x0269 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x027e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6 A[Catch: all -> 0x023d, Exception -> 0x0243, TRY_ENTER, TryCatch #14 {Exception -> 0x0243, all -> 0x023d, blocks: (B:6:0x0076, B:8:0x007d, B:11:0x008e, B:22:0x00ce, B:28:0x00db, B:34:0x00e8, B:21:0x00b6), top: B:151:0x0076 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean q(JSONObject jSONObject) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        JSONObject jSONObject2;
        g gVar;
        String str;
        f fVar = (f) f1225a.get("launch");
        j jVar = (j) f1225a.get("terminate");
        h hVar = (h) f1225a.get("page");
        e eVar = (e) f1225a.get("eventv3");
        c cVar = (c) f1225a.get(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
        d dVar = (d) f1225a.get("event_misc");
        g gVar2 = (g) f1225a.get("pack");
        ContentValues contentValues = new ContentValues();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase writableDatabase = this.aEq.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM launch ORDER BY local_time_ms DESC LIMIT 5", null);
                JSONObject jSONObject3 = jSONObject;
                ContentValues contentValuesB = contentValues;
                long j = Long.MIN_VALUE;
                long j2 = Long.MAX_VALUE;
                while (cursorRawQuery.moveToNext()) {
                    try {
                        fVar.g(cursorRawQuery);
                        if (!TextUtils.equals(fVar.c, com.bytedance.embedapplog.a.e.c())) {
                            if (TextUtils.equals(fVar.i, this.aDN.d())) {
                                try {
                                    if (fVar.h != this.aDN.c()) {
                                        JSONObject jSONObject4 = new JSONObject();
                                        com.bytedance.embedapplog.util.i.c(jSONObject4, jSONObject3);
                                        jSONObject4.put("app_version", fVar.i);
                                        jSONObject4.put("version_code", fVar.h);
                                        jSONObject2 = jSONObject4;
                                    } else {
                                        jSONObject2 = jSONObject3;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    cursor2 = cursorRawQuery;
                                    sQLiteDatabase = writableDatabase;
                                    try {
                                        com.bytedance.embedapplog.util.h.a(e);
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            try {
                                                sQLiteDatabase.endTransaction();
                                            } catch (Exception e3) {
                                                com.bytedance.embedapplog.util.h.a(e3);
                                            }
                                        }
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursor2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            try {
                                                sQLiteDatabase.endTransaction();
                                                throw th;
                                            } catch (Exception e4) {
                                                com.bytedance.embedapplog.util.h.a(e4);
                                                throw th;
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase = writableDatabase;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                        throw th;
                                    }
                                    throw th;
                                }
                            } else {
                                JSONObject jSONObject5 = new JSONObject();
                                com.bytedance.embedapplog.util.i.c(jSONObject5, jSONObject3);
                                jSONObject5.put("app_version", fVar.i);
                                jSONObject5.put("version_code", fVar.h);
                                jSONObject2 = jSONObject5;
                            }
                            long j3 = fVar.f1223a < j2 ? fVar.f1223a : j2;
                            long j4 = fVar.f1223a > j ? fVar.f1223a : j;
                            JSONArray jSONArrayA = a(fVar, jVar, hVar, writableDatabase);
                            com.bytedance.embedapplog.d.a[] aVarArr = {cVar, eVar, dVar};
                            JSONArray[] jSONArrayArr = new JSONArray[3];
                            int iA = a(aVarArr, 0, writableDatabase, fVar.c, jSONArrayArr);
                            if (jSONArrayA.length() > 0) {
                                try {
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase = writableDatabase;
                                    gVar = gVar2;
                                    try {
                                        try {
                                            gVar2.a(fVar.f1223a, jSONObject2, null, jVar, jSONArrayA, jSONArrayArr[0], jSONArrayArr[1], jSONArrayArr[2]);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            sQLiteDatabase = sQLiteDatabase;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.endTransaction();
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        sQLiteDatabase = sQLiteDatabase;
                                        cursor2 = cursor;
                                        com.bytedance.embedapplog.util.h.a(e);
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        return false;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase = writableDatabase;
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase = writableDatabase;
                                }
                            } else {
                                cursor = cursorRawQuery;
                                sQLiteDatabase = writableDatabase;
                                gVar = gVar2;
                                fVar.j = true;
                                gVar.a(fVar.f1223a, jSONObject2, fVar, null, null, jSONArrayArr[0], jSONArrayArr[1], jSONArrayArr[2]);
                            }
                            try {
                                if (com.bytedance.embedapplog.util.h.f1236b) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("packer launch, ");
                                    sb.append(jSONArrayA.length() <= 0);
                                    sb.append(", sid:");
                                    sb.append(fVar.c);
                                    str = null;
                                    com.bytedance.embedapplog.util.h.a(sb.toString(), null);
                                } else {
                                    str = null;
                                }
                                ContentValues contentValuesB2 = gVar.b(contentValuesB);
                                sQLiteDatabase.insert("pack", str, contentValuesB2);
                                int iA2 = iA;
                                contentValuesB = contentValuesB2;
                                while (iA2 < aVarArr.length) {
                                    sQLiteDatabase = sQLiteDatabase;
                                    gVar = gVar;
                                    try {
                                        iA2 = a(aVarArr, iA2, sQLiteDatabase, fVar.c, jSONArrayArr);
                                        if (jSONArrayArr[0] != null || jSONArrayArr[1] != null || jSONArrayArr[2] != null) {
                                            gVar.a(fVar.f1223a, jSONObject2, null, null, null, jSONArrayArr[0], jSONArrayArr[1], jSONArrayArr[2]);
                                            contentValuesB = gVar.b(contentValuesB);
                                            sQLiteDatabase.insert("pack", str, contentValuesB);
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        cursor2 = cursor;
                                        com.bytedance.embedapplog.util.h.a(e);
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        return false;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        th = th;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                }
                                writableDatabase = sQLiteDatabase;
                                gVar2 = gVar;
                                jSONObject3 = jSONObject2;
                                j2 = j3;
                                j = j4;
                                cursorRawQuery = cursor;
                                hVar = hVar;
                                jVar = jVar;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLiteDatabase = sQLiteDatabase;
                                th = th;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.endTransaction();
                                    throw th;
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e8) {
                        e = e8;
                        cursor = cursorRawQuery;
                        sQLiteDatabase = writableDatabase;
                    } catch (Throwable th8) {
                        th = th8;
                        cursor = cursorRawQuery;
                        sQLiteDatabase = writableDatabase;
                    }
                }
                cursor = cursorRawQuery;
                sQLiteDatabase = writableDatabase;
                if (j2 != Long.MAX_VALUE && j != Long.MIN_VALUE) {
                    sQLiteDatabase.execSQL("DELETE FROM launch WHERE local_time_ms>=? AND local_time_ms<=?", new String[]{String.valueOf(j2), String.valueOf(j)});
                }
                sQLiteDatabase.setTransactionSuccessful();
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e9) {
                        com.bytedance.embedapplog.util.h.a(e9);
                    }
                }
                return true;
            } catch (Exception e10) {
                e = e10;
                sQLiteDatabase = writableDatabase;
            } catch (Throwable th9) {
                sQLiteDatabase = writableDatabase;
                th = th9;
                cursor = null;
            }
        } catch (Exception e11) {
            e = e11;
            sQLiteDatabase = null;
        } catch (Throwable th10) {
            th = th10;
            sQLiteDatabase = null;
            cursor = null;
        }
    }

    public void a(Context context, JSONObject jSONObject) throws Throwable {
        if (com.bytedance.embedapplog.util.g.d()) {
            g gVar = (g) f1225a.get("pack");
            long jA = a(jSONObject, gVar);
            if (jA > 0) {
                if (a(context, gVar)) {
                    a(jA);
                    return;
                }
                if (com.bytedance.embedapplog.util.h.f1236b) {
                    com.bytedance.embedapplog.util.h.a("s succ:fail", null);
                }
                com.bytedance.embedapplog.util.g.b();
                return;
            }
            com.bytedance.embedapplog.util.g.e();
        }
    }

    public void a(Context context) {
        if (f1226b > 0) {
            g gVar = new g();
            int i = f1226b;
            e eVar = new e("bav2b_monitor", true, new i("db_monitor", "db_fail", i).f().toString());
            if (com.bytedance.embedapplog.a.e.uw() != null) {
                com.bytedance.embedapplog.a.e.uw().c(eVar);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(eVar.f());
            gVar.a(System.currentTimeMillis(), this.aDN.a(), null, null, null, null, jSONArray, null);
            if (a(context, gVar)) {
                f1226b -= i;
            }
        }
    }

    private void a(long j) {
        if (j > 0) {
            com.bytedance.embedapplog.util.h.a("d succ:maxTs =" + j, null);
            this.aEq.getWritableDatabase().execSQL(f, new String[]{String.valueOf(j)});
        }
    }

    private boolean a(Context context, g gVar) {
        return com.bytedance.embedapplog.c.a.a(new String[]{com.bytedance.embedapplog.c.b.d(context, this.aDN.a())}, AppLog.toEncryptByte(gVar.f().toString()), this.aEp) == 200;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private long a(JSONObject jSONObject, g gVar) throws Throwable {
        long j;
        Throwable th;
        SQLiteDatabase writableDatabase;
        i iVar = (i) f1225a.get(i.h);
        JSONArray jSONArray = new JSONArray();
        SQLiteDatabase sQLiteDatabase = null;
        e eVar = new e("bav2b_monitor", true, null);
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        try {
            try {
                writableDatabase = this.aEq.getWritableDatabase();
                try {
                    try {
                        writableDatabase.beginTransaction();
                        Cursor cursorRawQuery = writableDatabase.rawQuery(e, new String[]{String.valueOf(com.bytedance.embedapplog.util.g.a()), String.valueOf(200)});
                        j = 0;
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                iVar.g(cursorRawQuery);
                                JSONObject jSONObjectF = iVar.f();
                                eVar.h = jSONObjectF.toString();
                                if (com.bytedance.embedapplog.a.e.uw() != null) {
                                    com.bytedance.embedapplog.a.e.uw().c(eVar);
                                }
                                if (iVar.f1223a > j) {
                                    j = iVar.f1223a;
                                }
                                sb.append(jSONObjectF.toString());
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                jSONArray.put(eVar.f());
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteDatabase = writableDatabase;
                                com.bytedance.embedapplog.util.h.a(e);
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Exception e3) {
                                        com.bytedance.embedapplog.util.h.a(e3);
                                    }
                                }
                                return j;
                            }
                        }
                        sb.append("]");
                        cursorRawQuery.close();
                        if (com.bytedance.embedapplog.util.h.f1236b) {
                            com.bytedance.embedapplog.util.h.a("p succ:" + sb.toString(), null);
                        }
                        gVar.a(System.currentTimeMillis(), jSONObject, null, null, null, null, jSONArray, null);
                        writableDatabase.setTransactionSuccessful();
                        if (writableDatabase != null) {
                            try {
                                writableDatabase.endTransaction();
                            } catch (Exception e4) {
                                com.bytedance.embedapplog.util.h.a(e4);
                            }
                        }
                        return j;
                    } catch (Exception e5) {
                        e = e5;
                        j = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                            throw th;
                        } catch (Exception e6) {
                            com.bytedance.embedapplog.util.h.a(e6);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                writableDatabase = sQLiteDatabase;
            }
        } catch (Exception e7) {
            e = e7;
            j = 0;
        }
    }

    private int a(com.bytedance.embedapplog.d.a[] aVarArr, int i, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr) {
        int i2 = 0;
        while (i2 < i) {
            jSONArrayArr[i2] = null;
            i2++;
        }
        int length = 200;
        while (length > 0 && i2 < aVarArr.length) {
            jSONArrayArr[i2] = a(sQLiteDatabase, aVarArr[i2], str, length);
            length -= jSONArrayArr[i2].length();
            if (length > 0) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private JSONArray a(SQLiteDatabase sQLiteDatabase, com.bytedance.embedapplog.d.a aVar, String str, int i) throws Throwable {
        Cursor cursorRawQuery;
        long j;
        JSONArray jSONArray = new JSONArray();
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(a(aVar, str, i), null);
            j = 0;
            while (cursorRawQuery.moveToNext()) {
                try {
                    try {
                        aVar.g(cursorRawQuery);
                        if (com.bytedance.embedapplog.util.h.f1236b) {
                            com.bytedance.embedapplog.util.h.a("queryEvnetInner, " + str + ", " + aVar, null);
                        }
                        jSONArray.put(aVar.f());
                        if (aVar.f1223a > j) {
                            j = aVar.f1223a;
                        }
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.embedapplog.util.h.a(th);
                        if (cursorRawQuery != null) {
                        }
                        com.bytedance.embedapplog.util.h.a("queryEvent, " + aVar + ", " + jSONArray.length() + ", " + j, null);
                        return jSONArray;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (j > 0) {
                sQLiteDatabase.execSQL(a(aVar, str, j));
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        com.bytedance.embedapplog.util.h.a("queryEvent, " + aVar + ", " + jSONArray.length() + ", " + j, null);
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x009e, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private JSONArray a(f fVar, j jVar, h hVar, SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        boolean z = false;
        String[] strArr = {fVar.c};
        JSONArray jSONArray = new JSONArray();
        long j = 0;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM page WHERE session_id=? LIMIT 500", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    try {
                        hVar.g(cursorRawQuery);
                        if (com.bytedance.embedapplog.util.h.f1236b) {
                            com.bytedance.embedapplog.util.h.a("queryPageInner, " + strArr + ", " + hVar, null);
                        }
                        if (hVar.i()) {
                            jSONArray.put(hVar.f());
                        } else {
                            j += hVar.h;
                        }
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.embedapplog.util.h.a(th);
                        if (cursorRawQuery != null) {
                        }
                        if (jSONArray.length() > 0) {
                            if (j <= 1000) {
                                j = 1000;
                            }
                            jVar.h = j;
                            jVar.c = fVar.c;
                            jVar.f1223a = fVar.f1223a;
                            jVar.i = (fVar.f1223a + j) / 1000;
                            jVar.f1224b = k.a(this.aEp);
                            jVar.e = fVar.e;
                            jVar.f = fVar.f;
                        }
                        if (com.bytedance.embedapplog.util.h.f1236b) {
                            com.bytedance.embedapplog.util.h.a("queryPage, " + jVar + ", " + jSONArray.length(), null);
                        }
                        return jSONArray;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            }
            if (z) {
                sQLiteDatabase.execSQL("DELETE FROM page WHERE session_id=?", strArr);
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        if (jSONArray.length() > 0) {
            if (j <= 1000) {
                j = 1000;
            }
            jVar.h = j;
            jVar.c = fVar.c;
            jVar.f1223a = fVar.f1223a;
            jVar.i = (fVar.f1223a + j) / 1000;
            jVar.f1224b = k.a(this.aEp);
            jVar.e = fVar.e;
            jVar.f = fVar.f;
        }
        if (com.bytedance.embedapplog.util.h.f1236b) {
            com.bytedance.embedapplog.util.h.a("queryPage, " + jVar + ", " + jSONArray.length(), null);
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r3
      0x003e: PHI (r3v4 android.database.Cursor) = (r3v3 android.database.Cursor), (r3v10 android.database.Cursor) binds: [B:17:0x003c, B:8:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @NonNull
    public ArrayList<g> a() throws Throwable {
        Cursor cursorRawQuery;
        ArrayList<g> arrayList = new ArrayList<>();
        g gVar = (g) f1225a.get("pack");
        Cursor cursor = null;
        try {
            try {
                cursorRawQuery = this.aEq.getWritableDatabase().rawQuery("SELECT * FROM pack ORDER BY local_time_ms DESC,_full DESC LIMIT 2", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        gVar = (g) gVar.clone();
                        gVar.g(cursorRawQuery);
                        arrayList.add(gVar);
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.embedapplog.util.h.a(th);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        com.bytedance.embedapplog.util.h.a("queryPack, " + arrayList.size() + ", " + arrayList, null);
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void e(ArrayList<g> arrayList, ArrayList<g> arrayList2) {
        SQLiteDatabase writableDatabase = null;
        com.bytedance.embedapplog.util.h.a("setResult, " + arrayList + ", " + arrayList2, null);
        HashMap<String, Integer> map = new HashMap<>();
        HashMap map2 = new HashMap();
        HashMap<String, Integer> map3 = new HashMap<>();
        HashMap<String, Integer> map4 = new HashMap<>();
        HashMap<String, Integer> map5 = new HashMap<>();
        if (arrayList != null && arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i).i == 0) {
                    a(arrayList.get(i), map, true);
                } else {
                    a(arrayList.get(i), map4, false);
                }
            }
        }
        Iterator<g> it = arrayList2.iterator();
        while (it.hasNext()) {
            try {
                try {
                    g next = it.next();
                    if (next.i == 0) {
                        HashMap<String, Integer> map6 = (HashMap) map2.get(Integer.valueOf(next.j));
                        if (map6 == null) {
                            map6 = new HashMap<>();
                            map2.put(Integer.valueOf(next.j), map6);
                        }
                        a(next, map6, false);
                    } else if (next.i + 1 > 5) {
                        a(next, map3, false);
                        arrayList.add(next);
                        it.remove();
                    } else {
                        a(next, map5, false);
                    }
                } catch (Throwable th) {
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                            throw th;
                        } catch (Exception e2) {
                            com.bytedance.embedapplog.util.h.a(e2);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                com.bytedance.embedapplog.util.h.a(e3);
                return;
            }
        }
        try {
            writableDatabase = this.aEq.getWritableDatabase();
            writableDatabase.beginTransaction();
            Iterator<g> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                writableDatabase.execSQL("DELETE FROM pack WHERE local_time_ms=?", new String[]{String.valueOf(it2.next().f1223a)});
            }
            for (g gVar : arrayList2) {
                long j = gVar.f1223a;
                int i2 = gVar.i + 1;
                gVar.i = i2;
                writableDatabase.execSQL(c(j, i2));
            }
            for (Integer num : map2.keySet()) {
                a((HashMap<String, Integer>) map2.get(num), writableDatabase, String.valueOf(num));
            }
            a(map, writableDatabase, "success");
            a(map4, writableDatabase, "retry_success");
            a(map3, writableDatabase, "13");
            a(map5, writableDatabase, "22");
            writableDatabase.setTransactionSuccessful();
            if (writableDatabase != null) {
                writableDatabase.endTransaction();
            }
        } catch (Throwable th2) {
            com.bytedance.embedapplog.util.h.a(th2);
            if (writableDatabase != null) {
                writableDatabase.endTransaction();
            }
        }
    }

    private void a(g gVar, HashMap<String, Integer> map, boolean z) {
        int iRandom;
        try {
            JSONObject jSONObject = new JSONObject(gVar.i());
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("launch");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("terminate");
            if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null && z && (iRandom = ((int) (Math.random() * 100.0d)) + 1) > AppLog.getSuccRate()) {
                if (com.bytedance.embedapplog.util.h.f1236b) {
                    com.bytedance.embedapplog.util.h.a("drop event,succ rate:" + AppLog.getSuccRate() + ",random num:" + iRandom, null);
                    return;
                }
                return;
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                map.put("launch", Integer.valueOf(jSONArrayOptJSONArray.length()));
            }
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                map.put("terminate", Integer.valueOf(jSONArrayOptJSONArray2.length()));
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("log_data");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                map.put("log_data", Integer.valueOf(jSONArrayOptJSONArray3.length()));
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray4.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray4.getJSONObject(i);
                    String str = "" + jSONObject2.optString("tag") + jSONObject2.optString("label");
                    Integer num = map.get(str);
                    map.put(str, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                }
            }
            JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("event_v3");
            if (jSONArrayOptJSONArray5 == null || jSONArrayOptJSONArray5.length() <= 0) {
                return;
            }
            for (int i2 = 0; i2 < jSONArrayOptJSONArray5.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray5.getJSONObject(i2).optString(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT);
                Integer num2 = map.get(strOptString);
                map.put(strOptString, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void a(HashMap<String, Integer> map, SQLiteDatabase sQLiteDatabase, String str) {
        if (map == null || map.size() == 0 || !com.bytedance.embedapplog.util.g.c()) {
            return;
        }
        ContentValues contentValuesB = null;
        for (String str2 : map.keySet()) {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(c, new String[]{str2, str});
            Integer num = map.get(str2);
            if (com.bytedance.embedapplog.util.h.f1236b) {
                com.bytedance.embedapplog.util.h.a("i succ:" + str2 + " r:" + str + " count:" + num + " date:" + com.bytedance.embedapplog.util.g.a(), null);
            }
            if (cursorRawQuery.moveToNext()) {
                sQLiteDatabase.execSQL(d, new String[]{String.valueOf(cursorRawQuery.getInt(8) + num.intValue()), str2, str});
            } else {
                i iVar = new i(str2, str, num.intValue());
                String strD = iVar.d();
                contentValuesB = iVar.b(contentValuesB);
                sQLiteDatabase.insert(strD, null, contentValuesB);
            }
            cursorRawQuery.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(@NonNull ArrayList<com.bytedance.embedapplog.d.a> arrayList) throws Throwable {
        Throwable th;
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = "save, " + arrayList.toString();
        com.bytedance.embedapplog.util.h.a(sQLiteDatabase, null);
        try {
            try {
                try {
                    writableDatabase = this.aEq.getWritableDatabase();
                    try {
                        writableDatabase.beginTransaction();
                        ContentValues contentValuesB = null;
                        for (com.bytedance.embedapplog.d.a aVar : arrayList) {
                            String strD = aVar.d();
                            contentValuesB = aVar.b(contentValuesB);
                            writableDatabase.insert(strD, null, contentValuesB);
                        }
                        writableDatabase.setTransactionSuccessful();
                        if (writableDatabase != null) {
                            writableDatabase.endTransaction();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        f1226b += arrayList.size();
                        com.bytedance.embedapplog.util.h.a(th);
                        if (writableDatabase != null) {
                            writableDatabase.endTransaction();
                        }
                    }
                } catch (Throwable th3) {
                    com.bytedance.embedapplog.util.h.a(th3);
                }
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabase = 0;
                if (sQLiteDatabase != 0) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th5) {
                        com.bytedance.embedapplog.util.h.a(th5);
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private static class a extends SQLiteOpenHelper {
        a(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(context, str, cursorFactory, i);
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                try {
                    try {
                        sQLiteDatabase.beginTransaction();
                        Iterator<com.bytedance.embedapplog.d.a> it = b.f1225a.values().iterator();
                        while (it.hasNext()) {
                            String strC = it.next().c();
                            if (strC != null) {
                                sQLiteDatabase.execSQL(strC);
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th) {
                        com.bytedance.embedapplog.util.h.a(th);
                        sQLiteDatabase.endTransaction();
                    }
                } catch (Throwable th2) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e) {
                        com.bytedance.embedapplog.util.h.a(e);
                    }
                    throw th2;
                }
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            com.bytedance.embedapplog.util.h.d("onUpgrade, " + i + ", " + i2, null);
            try {
                try {
                    try {
                        sQLiteDatabase.beginTransaction();
                        Iterator<com.bytedance.embedapplog.d.a> it = b.f1225a.values().iterator();
                        while (it.hasNext()) {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().d());
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Exception e) {
                            com.bytedance.embedapplog.util.h.a(e);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    com.bytedance.embedapplog.util.h.c("", th2);
                    sQLiteDatabase.endTransaction();
                }
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
            onCreate(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }
    }
}
