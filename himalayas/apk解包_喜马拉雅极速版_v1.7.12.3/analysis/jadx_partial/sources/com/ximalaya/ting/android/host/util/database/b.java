package com.ximalaya.ting.android.host.util.database;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.AbstractWindowedCursor;
import android.database.CursorWindow;
import java.sql.Blob;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class b extends AbstractWindowedCursor {
    private SharedPreferences aUY;
    private String[] coI;
    private Map<String, Integer> coJ;
    private String coK;
    private int cs = -1;

    public b(Context context, String str, String[] strArr) {
        this.coK = str;
        int i = 0;
        this.aUY = context.getSharedPreferences(str, 0);
        SharedPreferences sharedPreferences = this.aUY;
        if (sharedPreferences == null) {
            this.coI = new String[0];
            return;
        }
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        if (strArr == null) {
            strArr = new String[setKeySet.size()];
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                strArr[i] = it.next();
                i++;
            }
        }
        this.coI = strArr;
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int i, int i2) {
        if (this.mWindow != null && i2 >= this.mWindow.getStartPosition() && i2 < this.mWindow.getStartPosition() + this.mWindow.getNumRows()) {
            return true;
        }
        kY(i2);
        return true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        if (this.cs == -1) {
            kY(0);
        }
        return this.cs;
    }

    private void kY(int i) {
        jV(this.coK);
        try {
            if (this.cs == -1) {
                this.cs = a(this.mWindow);
            } else {
                a(this.mWindow);
            }
        } catch (RuntimeException e) {
            afQ();
            throw e;
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.coJ == null) {
            String[] strArr = this.coI;
            int length = strArr.length;
            HashMap map = new HashMap(length, 1.0f);
            for (int i = 0; i < length; i++) {
                map.put(strArr[i], Integer.valueOf(i));
            }
            this.coJ = map;
        }
        Integer num = this.coJ.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.coI;
    }

    @Override // android.database.AbstractWindowedCursor
    public void setWindow(CursorWindow cursorWindow) {
        super.setWindow(cursorWindow);
        this.cs = -1;
    }

    @TargetApi(11)
    public int jU(String str) {
        Object obj = this.aUY.getAll().get(str);
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return 1;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return 2;
        }
        if (obj instanceof Blob) {
            return 4;
        }
        return obj instanceof String ? 3 : 0;
    }

    @SuppressLint({"NewApi"})
    private void jV(String str) {
        if (this.mWindow == null) {
            this.mWindow = new CursorWindow(str);
        } else {
            this.mWindow.clear();
        }
    }

    private void afQ() {
        if (this.mWindow != null) {
            this.mWindow.close();
            this.mWindow = null;
        }
    }

    private int a(CursorWindow cursorWindow) {
        boolean zPutNull;
        int columnCount = getColumnCount();
        cursorWindow.clear();
        cursorWindow.setStartPosition(0);
        cursorWindow.setNumColumns(columnCount);
        if (!cursorWindow.allocRow()) {
            return -1;
        }
        int i = 0;
        for (String str : this.coI) {
            int iJU = jU(str);
            if (iJU != 4) {
                switch (iJU) {
                    case 0:
                        zPutNull = cursorWindow.putNull(0, i);
                        break;
                    case 1:
                        zPutNull = cursorWindow.putLong(this.aUY.getInt(str, 0), 0, i);
                        break;
                    case 2:
                        zPutNull = cursorWindow.putDouble(this.aUY.getFloat(str, 0.0f), 0, i);
                        break;
                    default:
                        String string = this.aUY.getString(str, "");
                        if (string != null) {
                            zPutNull = cursorWindow.putString(string, 0, i);
                        } else {
                            zPutNull = cursorWindow.putNull(0, i);
                        }
                        break;
                }
            } else {
                zPutNull = false;
            }
            if (!zPutNull) {
                cursorWindow.freeLastRow();
            }
            i++;
        }
        return i;
    }
}
