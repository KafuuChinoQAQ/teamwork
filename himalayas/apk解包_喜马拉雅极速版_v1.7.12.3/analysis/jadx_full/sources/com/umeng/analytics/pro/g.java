package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.MobclickAgent;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3941a = 2049;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3942b = 2050;
    private static final int c = 1000;
    private static Context d = null;
    private static String e = null;
    private static final String f = "umeng+";
    private static final String g = "ek__id";
    private static final String h = "ek_key";
    private List<String> i;
    private List<Integer> j;
    private String k;
    private List<String> l;

    public enum a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f3945a = new g();

        private b() {
        }
    }

    private g() {
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = null;
        this.l = new ArrayList();
    }

    public static g a(Context context) {
        g gVar = b.f3945a;
        if (d == null && context != null) {
            d = context.getApplicationContext();
            gVar.k();
        }
        return gVar;
    }

    private void k() {
        synchronized (this) {
            l();
            this.i.clear();
            this.l.clear();
            this.j.clear();
        }
    }

    public void a() {
        this.i.clear();
    }

    public void b() {
        this.l.clear();
    }

    public boolean c() {
        return this.l.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x009a, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
    
        r1.endTransaction();
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(org.json.JSONArray r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.g.a(org.json.JSONArray):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r1 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r1.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004e, code lost:
    
        if (r1 != null) goto L17;
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r5, java.lang.String r6, int r7) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            com.umeng.analytics.pro.e r1 = com.umeng.analytics.pro.e.a(r1)     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            android.database.sqlite.SQLiteDatabase r1 = r1.a()     // Catch: java.lang.Throwable -> L55 java.lang.Throwable -> L58 android.database.sqlite.SQLiteDatabaseCorruptException -> L68
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r3 = "__i"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = r4.c(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            if (r6 != 0) goto L4b
            java.lang.String r6 = "__a"
            r2.put(r6, r5)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__t"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__av"
            android.content.Context r6 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.getAppVersionName(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__vc"
            android.content.Context r6 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r6 = com.umeng.commonsdk.utils.UMUtils.getAppVersionCode(r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            java.lang.String r5 = "__er"
            r1.insert(r5, r0, r2)     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
        L4b:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L51 android.database.sqlite.SQLiteDatabaseCorruptException -> L53 java.lang.Throwable -> L59
            if (r1 == 0) goto L5e
            goto L5b
        L51:
            r5 = move-exception
            goto L75
        L53:
            r0 = r1
            goto L68
        L55:
            r5 = move-exception
            r1 = r0
            goto L75
        L58:
            r1 = r0
        L59:
            if (r1 == 0) goto L5e
        L5b:
            r1.endTransaction()     // Catch: java.lang.Throwable -> L5e
        L5e:
            android.content.Context r5 = com.umeng.analytics.pro.g.d
            com.umeng.analytics.pro.e r5 = com.umeng.analytics.pro.e.a(r5)
            r5.b()
            goto L73
        L68:
            android.content.Context r5 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L55
            com.umeng.analytics.pro.f.a(r5)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L5e
            r0.endTransaction()     // Catch: java.lang.Throwable -> L5e
            goto L5e
        L73:
            r5 = 0
            return r5
        L75:
            if (r1 == 0) goto L7a
            r1.endTransaction()     // Catch: java.lang.Throwable -> L7a
        L7a:
            android.content.Context r6 = com.umeng.analytics.pro.g.d
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.e.a(r6)
            r6.b()
            throw r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.g.a(java.lang.String, java.lang.String, int):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0082 A[Catch: all -> 0x0071, ExcHandler: SQLiteDatabaseCorruptException -> 0x0082, PHI: r0
      0x0082: PHI (r0v2 android.database.sqlite.SQLiteDatabase) = (r0v0 android.database.sqlite.SQLiteDatabase), (r0v9 android.database.sqlite.SQLiteDatabase) binds: [B:34:0x0001, B:41:?] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0071, SQLiteDatabaseCorruptException -> 0x0082, SQLiteDatabaseCorruptException -> 0x0082, Throwable -> 0x0073, blocks: (B:3:0x0001, B:10:0x002c, B:11:0x0038, B:13:0x003b, B:14:0x006b, B:22:0x0082), top: B:34:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0075 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0
      0x0075: PHI (r0v6 android.database.sqlite.SQLiteDatabase) = 
      (r0v1 android.database.sqlite.SQLiteDatabase)
      (r0v2 android.database.sqlite.SQLiteDatabase)
      (r0v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:19:0x0073, B:23:0x0087, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void d() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            String strC = q.a().c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            for (String str : new String[]{"", "-1"}) {
                sQLiteDatabaseA.execSQL("update __et set __i=\"" + strC + "\" where __i=\"" + str + "\"");
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r2 != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (r2 != 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        r2.endTransaction();
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.umeng.analytics.pro.g] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r6, org.json.JSONObject r7, com.umeng.analytics.pro.g.a r8) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            r1 = 0
            android.content.Context r2 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89 android.database.sqlite.SQLiteDatabaseCorruptException -> L99
            com.umeng.analytics.pro.e r2 = com.umeng.analytics.pro.e.a(r2)     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89 android.database.sqlite.SQLiteDatabaseCorruptException -> L99
            android.database.sqlite.SQLiteDatabase r2 = r2.a()     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89 android.database.sqlite.SQLiteDatabaseCorruptException -> L99
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            com.umeng.analytics.pro.g$a r3 = com.umeng.analytics.pro.g.a.BEGIN     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r3) goto L51
            java.lang.String r8 = "__e"
            java.lang.Object r7 = r7.opt(r8)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            long r7 = r7.longValue()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            r3.<init>()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r4 = "__ii"
            r3.put(r4, r6)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r6 = "__e"
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r6 = "__av"
            android.content.Context r7 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r7 = com.umeng.commonsdk.utils.UMUtils.getAppVersionName(r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r6 = "__vc"
            android.content.Context r7 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r7 = com.umeng.commonsdk.utils.UMUtils.getAppVersionCode(r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            java.lang.String r6 = "__sd"
            r2.insert(r6, r1, r3)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            goto L7c
        L51:
            com.umeng.analytics.pro.g$a r1 = com.umeng.analytics.pro.g.a.INSTANTSESSIONBEGIN     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r1) goto L59
            r5.b(r6, r7, r2)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            goto L7c
        L59:
            com.umeng.analytics.pro.g$a r1 = com.umeng.analytics.pro.g.a.END     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r1) goto L61
            r5.a(r6, r7, r2)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            goto L7c
        L61:
            com.umeng.analytics.pro.g$a r1 = com.umeng.analytics.pro.g.a.PAGE     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r1) goto L6b
            java.lang.String r8 = "__a"
            r5.a(r6, r7, r2, r8)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            goto L7c
        L6b:
            com.umeng.analytics.pro.g$a r1 = com.umeng.analytics.pro.g.a.AUTOPAGE     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r1) goto L75
            java.lang.String r8 = "__b"
            r5.a(r6, r7, r2, r8)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            goto L7c
        L75:
            com.umeng.analytics.pro.g$a r1 = com.umeng.analytics.pro.g.a.NEWSESSION     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r8 != r1) goto L7c
            r5.c(r6, r7, r2)     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
        L7c:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L82 android.database.sqlite.SQLiteDatabaseCorruptException -> L84 java.lang.Throwable -> L8a
            if (r2 == 0) goto L8f
            goto L8c
        L82:
            r6 = move-exception
            goto La5
        L84:
            r1 = r2
            goto L99
        L86:
            r6 = move-exception
            r2 = r1
            goto La5
        L89:
            r2 = r1
        L8a:
            if (r2 == 0) goto L8f
        L8c:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L8f
        L8f:
            android.content.Context r6 = com.umeng.analytics.pro.g.d
            com.umeng.analytics.pro.e r6 = com.umeng.analytics.pro.e.a(r6)
            r6.b()
            goto La4
        L99:
            android.content.Context r6 = com.umeng.analytics.pro.g.d     // Catch: java.lang.Throwable -> L86
            com.umeng.analytics.pro.f.a(r6)     // Catch: java.lang.Throwable -> L86
            if (r1 == 0) goto L8f
            r1.endTransaction()     // Catch: java.lang.Throwable -> L8f
            goto L8f
        La4:
            return r0
        La5:
            if (r2 == 0) goto Laa
            r2.endTransaction()     // Catch: java.lang.Throwable -> Laa
        Laa:
            android.content.Context r7 = com.umeng.analytics.pro.g.d
            com.umeng.analytics.pro.e r7 = com.umeng.analytics.pro.e.a(r7)
            r7.b()
            throw r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.g.a(java.lang.String, org.json.JSONObject, com.umeng.analytics.pro.g$a):boolean");
    }

    private void a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long jLongValue = ((Long) jSONObject.opt(c.d.a.g)).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strC = "";
            String strC2 = "";
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                strC = c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strC2 = c(jSONObjectOptJSONObject2.toString());
            }
            sQLiteDatabase.execSQL("update __sd set __f=\"" + jLongValue + "\", __sp=\"" + strC + "\", __pp=\"" + strC2 + "\" where __ii=\"" + str + "\"");
        } catch (Throwable unused) {
        }
    }

    private void b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long jLongValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strC = "";
            String strC2 = "";
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                strC = c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strC2 = c(jSONObjectOptJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(jLongValue));
            contentValues.put("__sp", strC);
            contentValues.put("__pp", strC2);
            contentValues.put("__av", UMGlobalContext.getInstance().getAppVersion());
            contentValues.put("__vc", UMUtils.getAppVersionCode(d));
            sQLiteDatabase.insert(c.C0169c.f3925a, null, contentValues);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c A[Catch: Exception -> 0x004f, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:16:0x0047, B:18:0x004c), top: B:31:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[Catch: Exception -> 0x0064, PHI: r1 r3
      0x0061: PHI (r1v4 long) = (r1v1 long), (r1v7 long) binds: [B:24:0x005f, B:9:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r3v4 android.database.sqlite.SQLiteDatabase) = (r3v3 android.database.sqlite.SQLiteDatabase), (r3v7 android.database.sqlite.SQLiteDatabase) binds: [B:24:0x005f, B:9:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {Exception -> 0x0064, blocks: (B:8:0x003b, B:25:0x0061, B:23:0x005c), top: B:33:0x0019 }] */
    public long a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        String str2 = "select __f from __sd where __ii=\"" + str + "\"";
        Cursor cursorRawQuery = null;
        long j = 0;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    cursorRawQuery = sQLiteDatabaseA.rawQuery(str2, null);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.moveToFirst();
                        j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(c.d.a.g));
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                } catch (Exception unused) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                        } catch (Exception unused2) {
                            e.a(d).b();
                            throw th;
                        }
                    } else if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                    e.a(d).b();
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            sQLiteDatabaseA = null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseA = null;
        }
        e.a(d).b();
        return j;
    }

    private void c(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        String strD = null;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(c.d.a.e);
            if (jSONObjectOptJSONObject != null) {
                cursorRawQuery = sQLiteDatabase.rawQuery("select __d from __sd where __ii=\"" + str + "\"", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            strD = d(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(c.d.a.e)));
                        } catch (Throwable unused) {
                            if (cursorRawQuery == null) {
                                return;
                            }
                        }
                    }
                }
            } else {
                cursorRawQuery = null;
            }
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(strD)) {
                    jSONArray = new JSONArray(strD);
                }
                jSONArray.put(jSONObjectOptJSONObject);
                String strC = c(jSONArray.toString());
                if (!TextUtils.isEmpty(strC)) {
                    sQLiteDatabase.execSQL("update  __sd set __d=\"" + strC + "\" where __ii=\"" + str + "\"");
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(c.d.a.d);
            if (jSONObjectOptJSONObject2 != null) {
                String strC2 = c(jSONObjectOptJSONObject2.toString());
                if (!TextUtils.isEmpty(strC2)) {
                    sQLiteDatabase.execSQL("update  __sd set __c=\"" + strC2 + "\" where __ii=\"" + str + "\"");
                }
            }
            sQLiteDatabase.execSQL("update  __sd set __f=\"" + String.valueOf(jSONObject.optLong(c.d.a.g)) + "\" where __ii=\"" + str + "\"");
            if (cursorRawQuery == null) {
                return;
            }
        } catch (Throwable th) {
            th = th;
            cursorRawQuery = null;
        }
        cursorRawQuery.close();
    }

    private void a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws Throwable {
        Cursor cursorRawQuery;
        JSONArray jSONArrayOptJSONArray;
        String strD = null;
        try {
            if ("__a".equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("__a");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else if (c.d.a.c.equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray(c.d.a.c);
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else {
                jSONArrayOptJSONArray = null;
            }
            cursorRawQuery = sQLiteDatabase.rawQuery("select " + str2 + " from " + c.d.f3930a + " where __ii=\"" + str + "\"", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    try {
                        strD = d(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(str2)));
                    } catch (Throwable th) {
                        th = th;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (!TextUtils.isEmpty(strD)) {
                jSONArray = new JSONArray(strD);
            }
            if (jSONArray.length() > 1000) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return;
                }
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        jSONArray.put(jSONObject2);
                    }
                } catch (JSONException unused) {
                }
            }
            String strC = c(jSONArray.toString());
            if (!TextUtils.isEmpty(strC)) {
                sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strC + "\" where __ii=\"" + str + "\"");
            }
            if (cursorRawQuery == null) {
                return;
            }
            cursorRawQuery.close();
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
    }

    public boolean e() {
        return this.i.isEmpty();
    }

    public JSONObject a(boolean z) throws Throwable {
        a();
        this.j.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            a(jSONObject, z);
            b(jSONObject, (String) null);
            a(jSONObject, (String) null);
        } else {
            String strA = a(jSONObject, z);
            if (!TextUtils.isEmpty(strA)) {
                b(jSONObject, strA);
                a(jSONObject, strA);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[EXC_TOP_SPLITTER, PHI: r0 r3
      0x009a: PHI (r0v11 ??) = (r0v10 ??), (r0v14 ??) binds: [B:32:0x0098, B:39:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r3v3 org.json.JSONObject) = (r3v2 org.json.JSONObject), (r3v5 org.json.JSONObject) binds: [B:32:0x0098, B:39:0x00b3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public JSONObject f() throws Throwable {
        JSONObject jSONObject;
        ?? IsEmpty = this.l.isEmpty();
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        cursor = null;
        try {
            if (IsEmpty != 0) {
                return null;
            }
            try {
                IsEmpty = e.a(d).a();
                try {
                    IsEmpty.beginTransaction();
                    Cursor cursorRawQuery = IsEmpty.rawQuery("select *  from __is where __ii=\"" + this.l.get(0) + "\"", null);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__av"));
                                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__vc"));
                                        jSONObject.put("__av", string);
                                        jSONObject.put("__vc", string2);
                                        jSONObject2 = jSONObject;
                                    } catch (SQLiteDatabaseCorruptException unused) {
                                        cursor = cursorRawQuery;
                                        f.a(d);
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (IsEmpty != 0) {
                                            try {
                                                IsEmpty.endTransaction();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        e.a(d).b();
                                        return jSONObject;
                                    } catch (Throwable unused3) {
                                        cursor2 = cursorRawQuery;
                                        IsEmpty = IsEmpty;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (IsEmpty != 0) {
                                            IsEmpty.endTransaction();
                                        }
                                        e.a(d).b();
                                        return jSONObject;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorRawQuery;
                            }
                        } catch (SQLiteDatabaseCorruptException unused4) {
                            jSONObject = jSONObject2;
                        } catch (Throwable unused5) {
                            jSONObject = jSONObject2;
                        }
                    }
                    IsEmpty.setTransactionSuccessful();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (IsEmpty != 0) {
                        try {
                            IsEmpty.endTransaction();
                        } catch (Throwable unused6) {
                        }
                    }
                    e.a(d).b();
                    return jSONObject2;
                } catch (SQLiteDatabaseCorruptException unused7) {
                    jSONObject = null;
                } catch (Throwable unused8) {
                    jSONObject = null;
                    IsEmpty = IsEmpty;
                }
            } catch (SQLiteDatabaseCorruptException unused9) {
                IsEmpty = 0;
                jSONObject = null;
            } catch (Throwable th2) {
                th = th2;
                IsEmpty = 0;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (cursor != null) {
            cursor.close();
        }
        if (IsEmpty != 0) {
            try {
                IsEmpty.endTransaction();
            } catch (Throwable unused10) {
            }
        }
        e.a(d).b();
        throw th;
    }

    public JSONObject b(boolean z) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, z);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:91:0x0187 A[EXC_TOP_SPLITTER, PHI: r1
      0x0187: PHI (r1v6 android.database.sqlite.SQLiteDatabase) = 
      (r1v4 android.database.sqlite.SQLiteDatabase)
      (r1v5 android.database.sqlite.SQLiteDatabase)
      (r1v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:69:0x0177, B:75:0x0185, B:61:0x0166] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.Cursor, android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(JSONObject jSONObject, String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        ?? RawQuery = 0;
        RawQuery = 0;
        RawQuery = 0;
        RawQuery = 0;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    RawQuery = sQLiteDatabaseA.rawQuery(TextUtils.isEmpty(str) ? "select *  from __et" : "select *  from __et where __i=\"" + str + "\"", null);
                    if (RawQuery != 0) {
                        ?? jSONObject2 = new JSONObject();
                        ?? jSONObject3 = new JSONObject();
                        String strB = q.a().b();
                        while (RawQuery.moveToNext()) {
                            int i = RawQuery.getInt(RawQuery.getColumnIndex("__t"));
                            String string = RawQuery.getString(RawQuery.getColumnIndex("__i"));
                            String string2 = RawQuery.getString(RawQuery.getColumnIndex("__s"));
                            if (TextUtils.isEmpty(string) || "-1".equals(string)) {
                                if (!TextUtils.isEmpty(strB)) {
                                    string = strB;
                                }
                            }
                            this.j.add(Integer.valueOf(RawQuery.getInt(0)));
                            switch (i) {
                                case f3941a /* 2049 */:
                                    if (!TextUtils.isEmpty(string2)) {
                                        JSONObject jSONObject4 = new JSONObject(d(string2));
                                        JSONArray jSONArrayOptJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                        jSONArrayOptJSONArray.put(jSONObject4);
                                        jSONObject2.put(string, jSONArrayOptJSONArray);
                                    }
                                    break;
                                case f3942b /* 2050 */:
                                    if (!TextUtils.isEmpty(string2)) {
                                        JSONObject jSONObject5 = new JSONObject(d(string2));
                                        JSONArray jSONArrayOptJSONArray2 = jSONObject3.has(string) ? jSONObject3.optJSONArray(string) : new JSONArray();
                                        jSONArrayOptJSONArray2.put(jSONObject5);
                                        jSONObject3.put(string, jSONArrayOptJSONArray2);
                                    }
                                    break;
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            ?? jSONArray = new JSONArray();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject6 = new JSONObject();
                                String next = itKeys.next();
                                jSONObject6.put(next, new JSONArray(jSONObject2.optString(next)));
                                if (jSONObject6.length() > 0) {
                                    jSONArray.put(jSONObject6);
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put(com.umeng.analytics.pro.b.R, jSONArray);
                            }
                        }
                        if (jSONObject3.length() > 0) {
                            ?? jSONArray2 = new JSONArray();
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                JSONObject jSONObject7 = new JSONObject();
                                String next2 = itKeys2.next();
                                jSONObject7.put(next2, new JSONArray(jSONObject3.optString(next2)));
                                if (jSONObject7.length() > 0) {
                                    jSONArray2.put(jSONObject7);
                                }
                            }
                            if (jSONArray2.length() > 0) {
                                jSONObject.put(com.umeng.analytics.pro.b.S, jSONArray2);
                            }
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (SQLiteDatabaseCorruptException unused2) {
                    f.a(d);
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                } catch (Throwable unused3) {
                    f.a(d);
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    RawQuery.close();
                }
                if (0 != 0) {
                    try {
                        RawQuery.endTransaction();
                    } catch (Throwable unused4) {
                    }
                }
                e.a(d).b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
            sQLiteDatabaseA = null;
        } catch (Throwable unused6) {
            sQLiteDatabaseA = null;
        }
        e.a(d).b();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[EXC_TOP_SPLITTER, PHI: r1
      0x008e: PHI (r1v6 android.database.sqlite.SQLiteDatabase) = 
      (r1v4 android.database.sqlite.SQLiteDatabase)
      (r1v5 android.database.sqlite.SQLiteDatabase)
      (r1v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:29:0x007e, B:35:0x008c, B:21:0x006d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.Cursor, android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void b(JSONObject jSONObject, String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        ?? RawQuery = 0;
        RawQuery = 0;
        RawQuery = 0;
        RawQuery = 0;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    String str2 = "select *  from __er";
                    if (!TextUtils.isEmpty(str)) {
                        str2 = "select *  from __er where __i=\"" + str + "\"";
                    }
                    RawQuery = sQLiteDatabaseA.rawQuery(str2, null);
                    if (RawQuery != 0) {
                        JSONArray jSONArray = new JSONArray();
                        while (RawQuery.moveToNext()) {
                            String string = RawQuery.getString(RawQuery.getColumnIndex("__a"));
                            if (!TextUtils.isEmpty(string)) {
                                jSONArray.put(new JSONObject(d(string)));
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put("error", jSONArray);
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (SQLiteDatabaseCorruptException unused2) {
                    f.a(d);
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                } catch (Throwable unused3) {
                    f.a(d);
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    RawQuery.close();
                }
                if (0 != 0) {
                    try {
                        RawQuery.endTransaction();
                    } catch (Throwable unused4) {
                    }
                }
                e.a(d).b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
            sQLiteDatabaseA = null;
        } catch (Throwable unused6) {
            sQLiteDatabaseA = null;
        }
        e.a(d).b();
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[EXC_TOP_SPLITTER, PHI: r0 r3
      0x009a: PHI (r0v11 ??) = (r0v10 ??), (r0v14 ??) binds: [B:32:0x0098, B:39:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r3v3 org.json.JSONObject) = (r3v2 org.json.JSONObject), (r3v5 org.json.JSONObject) binds: [B:32:0x0098, B:39:0x00b3] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public JSONObject g() throws Throwable {
        JSONObject jSONObject;
        ?? IsEmpty = this.i.isEmpty();
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        cursor = null;
        try {
            if (IsEmpty != 0) {
                return null;
            }
            try {
                IsEmpty = e.a(d).a();
                try {
                    IsEmpty.beginTransaction();
                    Cursor cursorRawQuery = IsEmpty.rawQuery("select *  from __sd where __ii=\"" + this.i.get(0) + "\"", null);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.moveToNext()) {
                                    jSONObject = new JSONObject();
                                    try {
                                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__av"));
                                        String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__vc"));
                                        jSONObject.put("__av", string);
                                        jSONObject.put("__vc", string2);
                                        jSONObject2 = jSONObject;
                                    } catch (SQLiteDatabaseCorruptException unused) {
                                        cursor = cursorRawQuery;
                                        f.a(d);
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (IsEmpty != 0) {
                                            try {
                                                IsEmpty.endTransaction();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        e.a(d).b();
                                        return jSONObject;
                                    } catch (Throwable unused3) {
                                        cursor2 = cursorRawQuery;
                                        IsEmpty = IsEmpty;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (IsEmpty != 0) {
                                            IsEmpty.endTransaction();
                                        }
                                        e.a(d).b();
                                        return jSONObject;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorRawQuery;
                            }
                        } catch (SQLiteDatabaseCorruptException unused4) {
                            jSONObject = jSONObject2;
                        } catch (Throwable unused5) {
                            jSONObject = jSONObject2;
                        }
                    }
                    IsEmpty.setTransactionSuccessful();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (IsEmpty != 0) {
                        try {
                            IsEmpty.endTransaction();
                        } catch (Throwable unused6) {
                        }
                    }
                    e.a(d).b();
                    return jSONObject2;
                } catch (SQLiteDatabaseCorruptException unused7) {
                    jSONObject = null;
                } catch (Throwable unused8) {
                    jSONObject = null;
                    IsEmpty = IsEmpty;
                }
            } catch (SQLiteDatabaseCorruptException unused9) {
                IsEmpty = 0;
                jSONObject = null;
            } catch (Throwable th2) {
                th = th2;
                IsEmpty = 0;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (cursor != null) {
            cursor.close();
        }
        if (IsEmpty != 0) {
            try {
                IsEmpty.endTransaction();
            } catch (Throwable unused10) {
            }
        }
        e.a(d).b();
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x01b8 A[EXC_TOP_SPLITTER, PHI: r0 r3
      0x01b8: PHI (r0v6 java.lang.String) = (r0v4 java.lang.String), (r0v8 java.lang.String) binds: [B:69:0x01a7, B:75:0x01b6] A[DONT_GENERATE, DONT_INLINE]
      0x01b8: PHI (r3v5 android.database.sqlite.SQLiteDatabase) = (r3v3 android.database.sqlite.SQLiteDatabase), (r3v6 android.database.sqlite.SQLiteDatabase) binds: [B:69:0x01a7, B:75:0x01b6] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String a(JSONObject jSONObject, boolean z) throws Throwable {
        String str;
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorRawQuery;
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    cursorRawQuery = sQLiteDatabaseA.rawQuery("select *  from __sd", null);
                    if (cursorRawQuery != null) {
                        try {
                            JSONArray jSONArray = new JSONArray();
                            while (cursorRawQuery.moveToNext()) {
                                JSONObject jSONObject2 = new JSONObject();
                                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(c.d.a.g));
                                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__e"));
                                string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ii"));
                                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                                    if (Long.parseLong(string2) - Long.parseLong(string3) > 0) {
                                        String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                                        String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(c.d.a.c));
                                        String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(c.d.a.d));
                                        String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(c.d.a.e));
                                        this.i.add(string);
                                        String string8 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__sp"));
                                        String string9 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__pp"));
                                        jSONObject2.put("id", string);
                                        jSONObject2.put(com.umeng.analytics.pro.b.p, string3);
                                        jSONObject2.put(com.umeng.analytics.pro.b.q, string2);
                                        jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                        if (!TextUtils.isEmpty(string4)) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.s, new JSONArray(d(string4)));
                                        }
                                        if (!TextUtils.isEmpty(string5) && AnalyticsConfig.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.t, new JSONArray(d(string5)));
                                        }
                                        if (!TextUtils.isEmpty(string6)) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.E, new JSONObject(d(string6)));
                                        }
                                        if (!TextUtils.isEmpty(string7)) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.A, new JSONArray(d(string7)));
                                        }
                                        if (!TextUtils.isEmpty(string8)) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.ar, new JSONObject(d(string8)));
                                        }
                                        if (!TextUtils.isEmpty(string9)) {
                                            jSONObject2.put(com.umeng.analytics.pro.b.as, new JSONObject(d(string9)));
                                        }
                                        if (jSONObject2.length() > 0) {
                                            jSONArray.put(jSONObject2);
                                        }
                                    }
                                    if (z) {
                                        break;
                                    }
                                }
                            }
                            if (this.i.size() < 1) {
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (sQLiteDatabaseA != null) {
                                    try {
                                        sQLiteDatabaseA.endTransaction();
                                    } catch (Throwable unused) {
                                    }
                                }
                                e.a(d).b();
                                return string;
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put(com.umeng.analytics.pro.b.n, jSONArray);
                            }
                        } catch (SQLiteDatabaseCorruptException unused2) {
                            str = string;
                            cursor2 = cursorRawQuery;
                            f.a(d);
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                try {
                                    sQLiteDatabaseA.endTransaction();
                                } catch (Throwable unused3) {
                                }
                            }
                            e.a(d).b();
                            return str;
                        } catch (Throwable unused4) {
                            str = string;
                            cursor = cursorRawQuery;
                            f.a(d);
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                            e.a(d).b();
                            return str;
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused5) {
                        }
                    }
                    e.a(d).b();
                    return string;
                } catch (SQLiteDatabaseCorruptException unused6) {
                    str = null;
                } catch (Throwable unused7) {
                    str = null;
                }
            } catch (Throwable th) {
                th = th;
                cursorRawQuery = null;
            }
        } catch (SQLiteDatabaseCorruptException unused8) {
            str = null;
            sQLiteDatabaseA = null;
        } catch (Throwable unused9) {
            str = null;
            sQLiteDatabaseA = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00e6 A[EXC_TOP_SPLITTER, PHI: r1 r11
      0x00e6: PHI (r1v5 android.database.sqlite.SQLiteDatabase) = (r1v4 android.database.sqlite.SQLiteDatabase), (r1v6 android.database.sqlite.SQLiteDatabase) binds: [B:42:0x00d5, B:48:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r11v7 java.lang.String) = (r11v6 java.lang.String), (r11v9 java.lang.String) binds: [B:42:0x00d5, B:48:0x00e4] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String b(JSONObject jSONObject, boolean z) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorRawQuery;
        String str;
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    cursorRawQuery = sQLiteDatabaseA.rawQuery("select *  from __is", null);
                    if (cursorRawQuery != null) {
                        try {
                            JSONArray jSONArray = new JSONArray();
                            while (cursorRawQuery.moveToNext()) {
                                JSONObject jSONObject2 = new JSONObject();
                                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__e"));
                                string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ii"));
                                this.l.add(string);
                                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__sp"));
                                String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__pp"));
                                if (!TextUtils.isEmpty(string3)) {
                                    jSONObject2.put(com.umeng.analytics.pro.b.ar, new JSONObject(d(string3)));
                                }
                                if (!TextUtils.isEmpty(string4)) {
                                    jSONObject2.put(com.umeng.analytics.pro.b.as, new JSONObject(d(string4)));
                                }
                                if (!TextUtils.isEmpty(string2)) {
                                    jSONObject2.put("id", string);
                                    jSONObject2.put(com.umeng.analytics.pro.b.p, string2);
                                    if (jSONObject2.length() > 0) {
                                        jSONArray.put(jSONObject2);
                                    }
                                    if (z) {
                                        break;
                                    }
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put(com.umeng.analytics.pro.b.n, jSONArray);
                            }
                        } catch (SQLiteDatabaseCorruptException unused) {
                            str = string;
                            cursor2 = cursorRawQuery;
                            f.a(d);
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                try {
                                    sQLiteDatabaseA.endTransaction();
                                } catch (Throwable unused2) {
                                }
                            }
                            e.a(d).b();
                            return str;
                        } catch (Throwable th) {
                            th = th;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                try {
                                    sQLiteDatabaseA.endTransaction();
                                } catch (Throwable unused3) {
                                }
                            }
                            e.a(d).b();
                            throw th;
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused4) {
                        }
                    }
                    e.a(d).b();
                    return string;
                } catch (SQLiteDatabaseCorruptException unused5) {
                    str = null;
                } catch (Throwable unused6) {
                    str = null;
                }
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = null;
            }
        } catch (SQLiteDatabaseCorruptException unused7) {
            str = null;
            sQLiteDatabaseA = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseA = null;
            cursorRawQuery = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005e A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0
      0x005e: PHI (r0v4 android.database.sqlite.SQLiteDatabase) = 
      (r0v1 android.database.sqlite.SQLiteDatabase)
      (r0v2 android.database.sqlite.SQLiteDatabase)
      (r0v5 android.database.sqlite.SQLiteDatabase)
     binds: [B:19:0x0056, B:21:0x005c, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(boolean z, boolean z2) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            if (!z2) {
                int size = this.l.size();
                if (size > 0) {
                    for (int i = 0; i < size; i++) {
                        sQLiteDatabaseA.execSQL("delete from __is where __ii=\"" + this.l.get(i) + "\"");
                    }
                }
            } else if (z) {
                sQLiteDatabaseA.execSQL("delete from __is");
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
            f.a(d);
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[Catch: all -> 0x0053, ExcHandler: SQLiteDatabaseCorruptException -> 0x0064, PHI: r0
      0x0064: PHI (r0v2 android.database.sqlite.SQLiteDatabase) = (r0v0 android.database.sqlite.SQLiteDatabase), (r0v5 android.database.sqlite.SQLiteDatabase) binds: [B:34:0x0001, B:37:?] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0053, SQLiteDatabaseCorruptException -> 0x0064, SQLiteDatabaseCorruptException -> 0x0064, Throwable -> 0x0055, blocks: (B:3:0x0001, B:6:0x0012, B:13:0x004d, B:7:0x0018, B:10:0x0021, B:12:0x0029, B:21:0x0064), top: B:34:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0
      0x0057: PHI (r0v4 android.database.sqlite.SQLiteDatabase) = 
      (r0v1 android.database.sqlite.SQLiteDatabase)
      (r0v2 android.database.sqlite.SQLiteDatabase)
      (r0v5 android.database.sqlite.SQLiteDatabase)
     binds: [B:18:0x0055, B:22:0x0069, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(boolean z, boolean z2) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            if (z2) {
                if (z) {
                    sQLiteDatabaseA.execSQL("delete from __sd");
                }
            } else if (this.i.size() > 0) {
                for (int i = 0; i < this.i.size(); i++) {
                    sQLiteDatabaseA.execSQL("delete from __sd where __ii=\"" + this.i.get(i) + "\"");
                }
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0
      0x004b: PHI (r0v6 android.database.sqlite.SQLiteDatabase) = 
      (r0v1 android.database.sqlite.SQLiteDatabase)
      (r0v2 android.database.sqlite.SQLiteDatabase)
      (r0v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:14:0x0049, B:18:0x005d, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void h() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            if (this.j.size() > 0) {
                for (int i = 0; i < this.j.size(); i++) {
                    sQLiteDatabaseA.execSQL("delete from __et where rowid=" + this.j.get(i));
                }
            }
            this.j.clear();
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void i() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                sQLiteDatabaseA = e.a(d).a();
                sQLiteDatabaseA.beginTransaction();
                sQLiteDatabaseA.execSQL("delete from __er");
                sQLiteDatabaseA.setTransactionSuccessful();
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                e.a(d).b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            f.a(d);
            if (sQLiteDatabaseA != null) {
            }
        } catch (Throwable unused4) {
            if (sQLiteDatabaseA != null) {
            }
        }
        e.a(d).b();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a A[EXC_TOP_SPLITTER, PHI: r0
      0x005a: PHI (r0v12 android.database.sqlite.SQLiteDatabase) = 
      (r0v10 android.database.sqlite.SQLiteDatabase)
      (r0v11 android.database.sqlite.SQLiteDatabase)
      (r0v17 android.database.sqlite.SQLiteDatabase)
     binds: [B:11:0x0058, B:16:0x006d, B:6:0x004f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.umeng.analytics.pro.e] */
    public void j() throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        SQLiteDatabase sQLiteDatabaseIsEmpty = TextUtils.isEmpty(this.k);
        try {
            if (sQLiteDatabaseIsEmpty == 0) {
                try {
                    sQLiteDatabaseA = e.a(d).a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        sQLiteDatabaseA.execSQL("delete from __er where __i=\"" + this.k + "\"");
                        sQLiteDatabaseA.execSQL("delete from __et where __i=\"" + this.k + "\"");
                        sQLiteDatabaseA.setTransactionSuccessful();
                        if (sQLiteDatabaseA != null) {
                            try {
                                sQLiteDatabaseA.endTransaction();
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused2) {
                        f.a(d);
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                    } catch (Throwable unused3) {
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                    }
                } catch (SQLiteDatabaseCorruptException unused4) {
                    sQLiteDatabaseA = null;
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabaseIsEmpty = 0;
                    if (sQLiteDatabaseIsEmpty != 0) {
                        try {
                            sQLiteDatabaseIsEmpty.endTransaction();
                        } catch (Throwable unused5) {
                        }
                    }
                    e.a(d).b();
                    throw th;
                }
                sQLiteDatabaseIsEmpty = e.a(d);
                sQLiteDatabaseIsEmpty.b();
            }
            this.k = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r3
      0x006e: PHI (r3v7 android.database.sqlite.SQLiteDatabase) = 
      (r3v2 android.database.sqlite.SQLiteDatabase)
      (r3v3 android.database.sqlite.SQLiteDatabase)
      (r3v10 android.database.sqlite.SQLiteDatabase)
     binds: [B:11:0x006c, B:15:0x0080, B:7:0x0067] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(boolean z, String str) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            if (!TextUtils.isEmpty(str)) {
                sQLiteDatabaseA.execSQL("delete from __er where __i=\"" + str + "\"");
                sQLiteDatabaseA.execSQL("delete from __et where __i=\"" + str + "\"");
                this.j.clear();
                sQLiteDatabaseA.execSQL("delete from __sd where __ii=\"" + str + "\"");
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: all -> 0x0033, ExcHandler: SQLiteDatabaseCorruptException -> 0x0044, PHI: r0
      0x0044: PHI (r0v2 android.database.sqlite.SQLiteDatabase) = (r0v0 android.database.sqlite.SQLiteDatabase), (r0v7 android.database.sqlite.SQLiteDatabase) binds: [B:27:0x0001, B:30:?] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0033, SQLiteDatabaseCorruptException -> 0x0044, SQLiteDatabaseCorruptException -> 0x0044, Throwable -> 0x0035, blocks: (B:3:0x0001, B:5:0x0014, B:6:0x002d, B:14:0x0044), top: B:27:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0037 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r0
      0x0037: PHI (r0v6 android.database.sqlite.SQLiteDatabase) = 
      (r0v1 android.database.sqlite.SQLiteDatabase)
      (r0v2 android.database.sqlite.SQLiteDatabase)
      (r0v7 android.database.sqlite.SQLiteDatabase)
     binds: [B:11:0x0035, B:15:0x0049, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(String str) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            sQLiteDatabaseA = e.a(d).a();
            sQLiteDatabaseA.beginTransaction();
            if (!TextUtils.isEmpty(str)) {
                sQLiteDatabaseA.execSQL("delete from __is where __ii=\"" + str + "\"");
            }
            sQLiteDatabaseA.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException unused) {
            f.a(d);
        } catch (Throwable unused2) {
        } finally {
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused3) {
                }
            }
            e.a(d).b();
        }
    }

    private void l() {
        try {
            if (TextUtils.isEmpty(e)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(d, g);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(d).getString(g, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = DeviceConfig.getDBencryptID(d);
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(d, g, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String strSubstring = multiProcessSP.substring(1, 9);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < strSubstring.length(); i++) {
                        char cCharAt = strSubstring.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                                sb.append(0);
                            } else {
                                sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                    e = sb.toString();
                }
                if (TextUtils.isEmpty(e)) {
                    return;
                }
                e += new StringBuilder(e).reverse().toString();
                String multiProcessSP2 = UMUtils.getMultiProcessSP(d, h);
                if (TextUtils.isEmpty(multiProcessSP2)) {
                    UMUtils.setMultiProcessSP(d, h, c(f));
                } else {
                    if (f.equals(d(multiProcessSP2))) {
                        return;
                    }
                    b(true, false);
                    a(true, false);
                    h();
                    i();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public String c(String str) {
        try {
            return TextUtils.isEmpty(e) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), e.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public String d(String str) {
        try {
            return TextUtils.isEmpty(e) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), e.getBytes()));
        } catch (Exception unused) {
            return null;
        }
    }
}
