package com.chuanglan.shanyan_sdk.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chuanglan.shanyan_sdk.e.m;
import com.chuanglan.shanyan_sdk.e.n;
import com.coloros.mcssdk.mode.CommandMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private d aHK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2427b;
    private boolean c;

    public c(Context context) {
        this.aHK = d.ay(context);
    }

    private synchronized void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void a(m mVar, long j, long j2, int i, SQLiteDatabase sQLiteDatabase) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("count", Integer.valueOf(mVar.v + 1));
            contentValues.put("costTime", Long.valueOf(mVar.o + j));
            contentValues.put("stepTime", Long.valueOf(mVar.p + j2));
            sQLiteDatabase.update("report_behavior", contentValues, "id=?", new String[]{"" + i});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void a(String str, long j, long j2, SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        int i;
        Cursor cursor = null;
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    cursorRawQuery = sQLiteDatabase.rawQuery("select * from report_behavior where sid = '" + String.valueOf(str) + "'", null);
                    try {
                        if (cursorRawQuery.moveToLast()) {
                            m mVar = new m();
                            mVar.f2459a = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("DID"));
                            mVar.f2460b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("telcom"));
                            mVar.c = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sdkMode"));
                            mVar.d = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("osVersion"));
                            mVar.e = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("romVersion"));
                            mVar.f = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CommandMessage.SDK_VERSION));
                            mVar.g = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("uuid"));
                            mVar.h = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ip"));
                            mVar.i = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("network"));
                            mVar.j = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("dbm"));
                            mVar.k = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("wifidbm"));
                            mVar.l = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("processName"));
                            mVar.m = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("method"));
                            mVar.n = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("beginTime"));
                            mVar.o = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("costTime"));
                            mVar.p = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("stepTime"));
                            mVar.q = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("status"));
                            mVar.r = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("resCode"));
                            mVar.s = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("resDesc"));
                            mVar.t = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("innerCode"));
                            mVar.u = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("innerDesc"));
                            mVar.v = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count"));
                            mVar.w = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("sid"));
                            arrayList.add(mVar);
                            i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"));
                        } else {
                            i = 0;
                        }
                        if (arrayList.size() > 0) {
                            a((m) arrayList.get(0), j, j2, i, sQLiteDatabase);
                            this.c = false;
                        } else {
                            this.c = true;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Exception e) {
                        e = e;
                        cursor = cursorRawQuery;
                        e.printStackTrace();
                        if (cursor == null) {
                        } else {
                            cursor.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        if (cursorRawQuery == null) {
                            throw th2;
                        }
                        try {
                            cursorRawQuery.close();
                            throw th2;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            throw th2;
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = cursor;
        }
    }

    private synchronized SQLiteDatabase vE() {
        return this.aHK.getWritableDatabase();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public List<n> a() throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        Throwable th;
        Cursor cursor;
        Cursor cursorQuery;
        try {
            try {
                sQLiteDatabaseVE = vE();
                try {
                    cursorQuery = sQLiteDatabaseVE.query("report_device", null, null, null, null, null, "DID ASC", null);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            n nVar = new n();
                            nVar.f2461a = cursorQuery.getString(cursorQuery.getColumnIndex("DID"));
                            nVar.f2462b = cursorQuery.getString(cursorQuery.getColumnIndex("IMEI"));
                            nVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("IMSI"));
                            nVar.d = cursorQuery.getString(cursorQuery.getColumnIndex("ICCID"));
                            nVar.e = cursorQuery.getString(cursorQuery.getColumnIndex("MAC"));
                            nVar.f = cursorQuery.getString(cursorQuery.getColumnIndex("appPlatform"));
                            nVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("device"));
                            nVar.h = cursorQuery.getString(cursorQuery.getColumnIndex(com.ximalaya.ting.android.host.xdcs.a.b.CAR_LINK_DEVICE_NAME));
                            arrayList.add(nVar);
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        a(sQLiteDatabaseVE);
                        return arrayList;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        a(sQLiteDatabaseVE);
                        return null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    cursor = null;
                    th = th2;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e6) {
            e = e6;
            cursorQuery = null;
            sQLiteDatabaseVE = null;
        } catch (Throwable th4) {
            sQLiteDatabaseVE = null;
            th = th4;
            cursor = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public List<m> a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        Throwable th;
        Cursor cursorQuery;
        try {
            sQLiteDatabaseVE = vE();
            try {
                cursorQuery = sQLiteDatabaseVE.query("report_behavior", null, null, null, null, null, "id ASC", str);
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            m mVar = new m();
                            mVar.f2459a = cursorQuery.getString(cursorQuery.getColumnIndex("DID"));
                            mVar.f2460b = cursorQuery.getString(cursorQuery.getColumnIndex("telcom"));
                            mVar.c = cursorQuery.getString(cursorQuery.getColumnIndex("sdkMode"));
                            mVar.d = cursorQuery.getString(cursorQuery.getColumnIndex("osVersion"));
                            mVar.e = cursorQuery.getString(cursorQuery.getColumnIndex("romVersion"));
                            mVar.f = cursorQuery.getString(cursorQuery.getColumnIndex(CommandMessage.SDK_VERSION));
                            mVar.g = cursorQuery.getString(cursorQuery.getColumnIndex("uuid"));
                            mVar.h = cursorQuery.getString(cursorQuery.getColumnIndex("ip"));
                            mVar.i = cursorQuery.getString(cursorQuery.getColumnIndex("network"));
                            mVar.j = cursorQuery.getString(cursorQuery.getColumnIndex("dbm"));
                            mVar.k = cursorQuery.getString(cursorQuery.getColumnIndex("wifidbm"));
                            mVar.l = cursorQuery.getString(cursorQuery.getColumnIndex("processName"));
                            mVar.m = cursorQuery.getString(cursorQuery.getColumnIndex("method"));
                            mVar.n = cursorQuery.getString(cursorQuery.getColumnIndex("beginTime"));
                            mVar.o = cursorQuery.getLong(cursorQuery.getColumnIndex("costTime"));
                            mVar.p = cursorQuery.getLong(cursorQuery.getColumnIndex("stepTime"));
                            mVar.q = cursorQuery.getString(cursorQuery.getColumnIndex("status"));
                            mVar.r = cursorQuery.getString(cursorQuery.getColumnIndex("resCode"));
                            mVar.s = cursorQuery.getString(cursorQuery.getColumnIndex("resDesc"));
                            mVar.t = cursorQuery.getString(cursorQuery.getColumnIndex("innerCode"));
                            mVar.u = cursorQuery.getString(cursorQuery.getColumnIndex("innerDesc"));
                            mVar.v = cursorQuery.getInt(cursorQuery.getColumnIndex("count"));
                            mVar.w = cursorQuery.getString(cursorQuery.getColumnIndex("sid"));
                            this.f2427b = cursorQuery.getInt(cursorQuery.getColumnIndex("id"));
                            arrayList.add(mVar);
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        a(sQLiteDatabaseVE);
                        return arrayList;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        a(sQLiteDatabaseVE);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                a(sQLiteDatabaseVE);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            cursorQuery = null;
            sQLiteDatabaseVE = null;
        } catch (Throwable th4) {
            sQLiteDatabaseVE = null;
            th = th4;
            cursorQuery = null;
        }
    }

    public void a(long j) {
        SQLiteDatabase sQLiteDatabaseVE = null;
        try {
            try {
                sQLiteDatabaseVE = vE();
                sQLiteDatabaseVE.delete("report_behavior", "id <= ?", new String[]{String.valueOf(j)});
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            a(sQLiteDatabaseVE);
        }
    }

    public void a(m mVar, boolean z) throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        SQLiteDatabase sQLiteDatabase = null;
        if (mVar != null) {
            try {
                try {
                    sQLiteDatabaseVE = vE();
                    try {
                        this.c = true;
                        if (z) {
                            a(mVar.w, mVar.o, mVar.o, sQLiteDatabaseVE);
                        }
                        if (this.c || !z) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("DID", mVar.f2459a);
                            contentValues.put("telcom", mVar.f2460b);
                            contentValues.put("sdkMode", mVar.c);
                            contentValues.put("osVersion", mVar.d);
                            contentValues.put("romVersion", mVar.e);
                            contentValues.put(CommandMessage.SDK_VERSION, mVar.f);
                            contentValues.put("uuid", mVar.g);
                            contentValues.put("ip", mVar.h);
                            contentValues.put("network", mVar.i);
                            contentValues.put("dbm", mVar.j);
                            contentValues.put("wifidbm", mVar.k);
                            contentValues.put("processName", mVar.l);
                            contentValues.put("method", mVar.m);
                            contentValues.put("beginTime", mVar.n);
                            contentValues.put("costTime", Long.valueOf(mVar.o));
                            contentValues.put("stepTime", Long.valueOf(mVar.p));
                            contentValues.put("status", mVar.q);
                            contentValues.put("resCode", mVar.r);
                            contentValues.put("resDesc", mVar.s);
                            contentValues.put("innerCode", mVar.t);
                            contentValues.put("innerDesc", mVar.u);
                            contentValues.put("count", (Integer) 1);
                            contentValues.put("sid", mVar.w);
                            sQLiteDatabaseVE.insert("report_behavior", null, contentValues);
                        }
                        sQLiteDatabase = sQLiteDatabaseVE;
                    } catch (Exception e) {
                        e = e;
                        sQLiteDatabase = sQLiteDatabaseVE;
                        e.printStackTrace();
                    } catch (Throwable th) {
                        th = th;
                        a(sQLiteDatabaseVE);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabaseVE = sQLiteDatabase;
            }
        }
        a(sQLiteDatabase);
    }

    public void a(n nVar) throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        Cursor cursorQuery;
        Cursor cursor = null;
        SQLiteDatabase sQLiteDatabase = null;
        cursor = null;
        cursor = null;
        cursor = null;
        if (nVar != null) {
            try {
                sQLiteDatabaseVE = vE();
                try {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("DID", nVar.f2461a);
                        contentValues.put("IMEI", nVar.f2462b);
                        contentValues.put("IMSI", nVar.c);
                        contentValues.put("ICCID", nVar.d);
                        contentValues.put("MAC", nVar.e);
                        contentValues.put("appPlatform", nVar.f);
                        contentValues.put("device", nVar.g);
                        contentValues.put(com.ximalaya.ting.android.host.xdcs.a.b.CAR_LINK_DEVICE_NAME, nVar.h);
                        cursorQuery = sQLiteDatabaseVE.query("report_device", new String[]{"DID"}, "DID = ?", new String[]{nVar.f2461a}, null, null, null, null);
                        try {
                            if (cursorQuery.getCount() == 0) {
                                sQLiteDatabaseVE.insert("report_device", null, contentValues);
                            }
                            sQLiteDatabase = sQLiteDatabaseVE;
                        } catch (Exception e) {
                            cursor = cursorQuery;
                            e = e;
                            e.printStackTrace();
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            a(sQLiteDatabaseVE);
                            return;
                        } catch (Throwable th) {
                            cursor = cursorQuery;
                            th = th;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                            a(sQLiteDatabaseVE);
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e5) {
                e = e5;
                sQLiteDatabaseVE = null;
            } catch (Throwable th3) {
                th = th3;
                sQLiteDatabaseVE = null;
            }
        } else {
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
        a(sQLiteDatabase);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean a(int i) throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        Cursor cursorRawQuery = null;
        try {
            sQLiteDatabaseVE = vE();
            try {
                try {
                    cursorRawQuery = sQLiteDatabaseVE.rawQuery("select count(*) from report_behavior", null);
                    cursorRawQuery.moveToFirst();
                    boolean z = cursorRawQuery.getLong(0) > ((long) i);
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    return z;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                a(sQLiteDatabaseVE);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            sQLiteDatabaseVE = null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseVE = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            a(sQLiteDatabaseVE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public long b() throws Throwable {
        SQLiteDatabase sQLiteDatabaseVE;
        Cursor cursorRawQuery = null;
        try {
            try {
                sQLiteDatabaseVE = vE();
                try {
                    cursorRawQuery = sQLiteDatabaseVE.rawQuery("select count(*) from report_behavior", null);
                    cursorRawQuery.moveToFirst();
                    long j = cursorRawQuery.getLong(0);
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    return j;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    a(sQLiteDatabaseVE);
                    return 0L;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                a((SQLiteDatabase) null);
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            sQLiteDatabaseVE = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursorRawQuery.close();
            }
            a((SQLiteDatabase) null);
            throw th;
        }
    }

    public long c() {
        return this.f2427b;
    }
}
