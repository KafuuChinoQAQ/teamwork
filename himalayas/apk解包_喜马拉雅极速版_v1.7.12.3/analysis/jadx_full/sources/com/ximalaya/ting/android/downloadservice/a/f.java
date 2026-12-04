package com.ximalaya.ting.android.downloadservice.a;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.tencent.smtt.sdk.TbsListener;
import java.text.Collator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static final char[] bqj = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Collator bqk = null;

    public static String a(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return null;
        }
        String string = cursor.getString(columnIndex);
        contentValues.put(str, string);
        return string;
    }

    public static String a(Cursor cursor, ContentValues contentValues, String str, boolean z, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        String string = cursor.getString(i);
        if (z) {
            contentValues.put("track" + str, string);
        } else {
            contentValues.put("album" + str, string);
        }
        return string;
    }

    public static long b(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return Long.MAX_VALUE;
        }
        long j = cursor.getLong(columnIndex);
        contentValues.put(str, Long.valueOf(j));
        return j;
    }

    public static int c(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return Integer.MAX_VALUE;
        }
        int i = cursor.getInt(columnIndex);
        contentValues.put(str, Integer.valueOf(i));
        return i;
    }

    public static double d(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return Double.MAX_VALUE;
        }
        double d = cursor.getDouble(columnIndex);
        contentValues.put(str, Double.valueOf(d));
        return d;
    }

    @Deprecated
    public static class a {
        private final SQLiteDatabase bql;
        private final String bqm;
        private HashMap<String, Integer> bqn;
        private String bqo = null;
        private SQLiteStatement bqp = null;
        private SQLiteStatement bqq = null;
        private SQLiteStatement bqr = null;

        public a(SQLiteDatabase sQLiteDatabase, String str) {
            this.bql = sQLiteDatabase;
            this.bqm = str;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private void HR() throws SQLException {
            StringBuilder sb = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            sb.append("INSERT INTO ");
            sb.append(this.bqm);
            sb.append(" (");
            StringBuilder sb2 = new StringBuilder(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            sb2.append("VALUES (");
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = this.bql.rawQuery("PRAGMA table_info(" + this.bqm + ")", null);
                this.bqn = new HashMap<>(cursorRawQuery.getCount());
                int i = 1;
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(1);
                    String string2 = cursorRawQuery.getString(4);
                    this.bqn.put(string, Integer.valueOf(i));
                    sb.append("'");
                    sb.append(string);
                    sb.append("'");
                    if (string2 == null) {
                        sb2.append("?");
                    } else {
                        sb2.append("COALESCE(?, ");
                        sb2.append(string2);
                        sb2.append(")");
                    }
                    sb.append(i == cursorRawQuery.getCount() ? ") " : ", ");
                    sb2.append(i == cursorRawQuery.getCount() ? ");" : ", ");
                    i++;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                sb.append((CharSequence) sb2);
                this.bqo = sb.toString();
                com.ximalaya.ting.android.xmutil.d.v("DatabaseUtils", "insert statement is " + this.bqo);
                for (Map.Entry<String, Integer> entry : this.bqn.entrySet()) {
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }

        private SQLiteStatement cD(boolean z) throws SQLException {
            if (z) {
                if (this.bqq == null) {
                    if (this.bqo == null) {
                        HR();
                    }
                    this.bqq = this.bql.compileStatement("INSERT OR REPLACE" + this.bqo.substring(6));
                }
                return this.bqq;
            }
            if (this.bqp == null) {
                if (this.bqo == null) {
                    HR();
                }
                this.bqp = this.bql.compileStatement(this.bqo);
            }
            return this.bqp;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public long c(ContentValues contentValues) {
            try {
                SQLiteStatement sQLiteStatementCD = cD(false);
                sQLiteStatementCD.clearBindings();
                for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                    DatabaseUtils.bindObjectToProgram(sQLiteStatementCD, getColumnIndex(entry.getKey()), entry.getValue());
                }
                return sQLiteStatementCD.executeInsert();
            } catch (SQLException e) {
                com.ximalaya.ting.android.xmutil.d.e("DatabaseUtils", "Error inserting " + contentValues + " into table  " + this.bqm, e);
                return -1L;
            }
        }

        public int getColumnIndex(String str) {
            cD(false);
            Integer num = this.bqn.get(str);
            if (num == null) {
                throw new IllegalArgumentException("column '" + str + "' is invalid");
            }
            return num.intValue();
        }
    }
}
