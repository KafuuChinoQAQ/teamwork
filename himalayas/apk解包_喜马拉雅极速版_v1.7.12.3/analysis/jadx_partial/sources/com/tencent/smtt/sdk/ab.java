package com.tencent.smtt.sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f3689a = CookieManager.LOGTAG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static File f3690b;

    public static File a(Context context) {
        if (f3690b == null && context != null) {
            f3690b = new File(context.getDir("webview", 0), "Cookies");
        }
        if (f3690b == null) {
            f3690b = new File("/data/data/" + context.getPackageName() + File.separator + "app_webview" + File.separator + "Cookies");
        }
        return f3690b;
    }

    private static String a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from " + str, null);
        int count = cursorRawQuery.getCount();
        int columnCount = cursorRawQuery.getColumnCount();
        StringBuilder sb = new StringBuilder();
        sb.append("raws:" + count + ",columns:" + columnCount + "\n");
        if (count > 0 && cursorRawQuery.moveToFirst()) {
            do {
                sb.append("\n");
                for (int i = 0; i < columnCount; i++) {
                    try {
                        sb.append(cursorRawQuery.getString(i));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    } catch (Exception unused) {
                    }
                }
                sb.append("\n");
            } while (cursorRawQuery.moveToNext());
        }
        return sb.toString();
    }

    public static ArrayList<String> a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        if (sQLiteDatabase == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from sqlite_master where type='table'", null);
            if (cursorRawQuery.moveToFirst()) {
                do {
                    String string = cursorRawQuery.getString(1);
                    cursorRawQuery.getString(4);
                    arrayList.add(string);
                    a(sQLiteDatabase, string);
                } while (cursorRawQuery.moveToNext());
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                sQLiteDatabase.close();
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005e A[Catch: all -> 0x00c4, Throwable -> 0x00c7, TryCatch #1 {Throwable -> 0x00c7, blocks: (B:18:0x0029, B:20:0x0035, B:22:0x003b, B:24:0x0049, B:26:0x004e, B:29:0x0058, B:33:0x00ad, B:32:0x005e), top: B:75:0x0029, outer: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x005e, please report this as an issue */
    public static void a(Context context, CookieManager.a aVar, String str, boolean z, boolean z2) throws Throwable {
        String[] strArrSplit;
        SQLiteDatabase sQLiteDatabaseC;
        if (context == null) {
            return;
        }
        if ((aVar == CookieManager.a.MODE_KEYS && TextUtils.isEmpty(str)) || (strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) == null || strArrSplit.length < 1 || (sQLiteDatabaseC = c(context)) == null) {
            return;
        }
        HashMap map = new HashMap();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseC.rawQuery("select * from cookies", null);
                if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("host_key"));
                        if (aVar == CookieManager.a.MODE_KEYS) {
                            boolean z3 = false;
                            for (String str2 : strArrSplit) {
                                if (string.equals(str2)) {
                                    z3 = true;
                                    break;
                                }
                            }
                            if (z3) {
                                map.put(string, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value")) + ";" + cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")) + ";" + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("expires_utc")) + ";" + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(Message.PRIORITY)));
                            }
                        } else {
                            map.put(string, cursorRawQuery.getString(cursorRawQuery.getColumnIndex("value")) + ";" + cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")) + ";" + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("expires_utc")) + ";" + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(Message.PRIORITY)));
                        }
                    } while (cursorRawQuery.moveToNext());
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                    sQLiteDatabaseC.close();
                }
            } catch (Throwable th) {
                Log.e(f3689a, "getCookieDBVersion exception:" + th.toString());
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                }
            }
            if (map.isEmpty()) {
                return;
            }
            b(context);
            for (Map.Entry entry : map.entrySet()) {
                CookieManager.getInstance().setCookie((String) entry.getKey(), (String) entry.getValue(), true);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                CookieManager.getInstance().flush();
            } else {
                CookieSyncManager.getInstance().sync();
            }
            if (z) {
                a(c(context));
                int iD = d(context);
                if (iD != -1) {
                    CookieManager.getInstance();
                    CookieManager.setROMCookieDBVersion(context, iD);
                }
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                sQLiteDatabaseC.close();
            }
            throw th2;
        }
    }

    public static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        com.tencent.smtt.utils.k.a(a(context), false);
        return true;
    }

    public static SQLiteDatabase c(Context context) {
        File fileA;
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        if (context == null || (fileA = a(context)) == null) {
            return null;
        }
        try {
            sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileA.getAbsolutePath(), null, 0);
        } catch (Exception unused) {
        }
        if (sQLiteDatabaseOpenDatabase == null) {
            TbsLog.i(f3689a, "dbPath is not exist!");
        }
        return sQLiteDatabaseOpenDatabase;
    }

    public static int d(Context context) throws Throwable {
        SQLiteDatabase sQLiteDatabaseC;
        System.currentTimeMillis();
        int i = 0;
        Cursor cursorRawQuery = null;
        try {
            sQLiteDatabaseC = c(context);
            if (sQLiteDatabaseC == null) {
                if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                    sQLiteDatabaseC.close();
                }
                return -1;
            }
            try {
                cursorRawQuery = sQLiteDatabaseC.rawQuery("select * from meta", null);
                int count = cursorRawQuery.getCount();
                cursorRawQuery.getColumnCount();
                if (count > 0 && cursorRawQuery.moveToFirst()) {
                    do {
                        if (cursorRawQuery.getString(0).equals(com.ximalaya.ting.android.hybridview.e.a.cHK)) {
                            i = Integer.parseInt(cursorRawQuery.getString(1));
                            break;
                        }
                    } while (cursorRawQuery.moveToNext());
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                    sQLiteDatabaseC.close();
                }
            } catch (Throwable th) {
                th = th;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (sQLiteDatabaseC != null && sQLiteDatabaseC.isOpen()) {
                    sQLiteDatabaseC.close();
                }
                throw th;
            }
            return i;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseC = null;
        }
    }
}
