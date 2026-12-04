package com.ximalaya.ting.android.host.manager.statistic;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import com.ximalaya.ting.android.host.c.q;

/* JADX INFO: loaded from: classes2.dex */
public class UserOneDataOperatingSPContentProvider extends ContentProvider {
    public static final Uri bGo = Uri.parse("content://com.ximalaya.ting.lite.useronedata_readandwritesp");
    private static SharedPreferences cja;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        cja = dP(getContext());
        return true;
    }

    public static SharedPreferences dP(Context context) {
        SharedPreferences sharedPreferences = cja;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (context != null) {
            cja = context.getSharedPreferences("user_one_date_data", com.ximalaya.ting.android.opensdk.util.b.bpf);
        }
        return cja;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3 = strArr2[0];
        String str4 = strArr2[1];
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_value"});
        if (("listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid()).equals(str4)) {
            q.RH().RK();
        }
        Object[] objArr = new Object[1];
        switch (str3) {
            case "string":
                objArr[0] = cja.getString(str4, "");
                break;
            case "int":
                objArr[0] = Integer.valueOf(cja.getInt(str4, 0));
                break;
            case "boolean":
                objArr[0] = Integer.valueOf(cja.getBoolean(str4, false) ? 1 : 0);
                break;
            case "long":
                objArr[0] = Long.valueOf(cja.getLong(str4, 0L));
                break;
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        String asString = contentValues.getAsString("type");
        String asString2 = contentValues.getAsString("name");
        if (contentValues.get("value") == null) {
            return 0;
        }
        if ("string".equals(asString)) {
            av(asString2, contentValues.getAsString("value"));
        } else if ("int".equals(asString)) {
            m(asString2, contentValues.getAsInteger("value").intValue());
        } else if ("boolean".equals(asString)) {
            j(asString2, contentValues.getAsBoolean("value").booleanValue());
        } else if ("long".equals(asString)) {
            j(asString2, contentValues.getAsLong("value").longValue());
        }
        return 0;
    }

    public static void av(String str, String str2) {
        b(cja.edit().putString(str, str2));
    }

    public static void m(String str, int i) {
        b(cja.edit().putInt(str, i));
    }

    public static void j(String str, long j) {
        b(cja.edit().putLong(str, j));
    }

    public static void j(String str, boolean z) {
        b(cja.edit().putBoolean(str, z));
    }

    public static void b(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT >= 9) {
            editor.apply();
        } else {
            editor.commit();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized Object c(Context context, String str, String str2, Object obj) throws Exception {
        try {
            if (com.ximalaya.ting.android.opensdk.util.c.fk(context)) {
                if ("string".equals(str)) {
                    return dP(context).getString(str2, obj instanceof String ? (String) obj : "");
                }
                if ("int".equals(str)) {
                    return Integer.valueOf(dP(context).getInt(str2, obj instanceof Integer ? ((Integer) obj).intValue() : 0));
                }
                if ("boolean".equals(str)) {
                    return Boolean.valueOf(dP(context).getBoolean(str2, obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false));
                }
                if ("long".equals(str)) {
                    return Long.valueOf(dP(context).getLong(str2, obj instanceof Long ? ((Long) obj).longValue() : 0L));
                }
                return obj;
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                Cursor cursor = null;
                try {
                    try {
                        boolean z = true;
                        Cursor cursorQuery = contentResolver.query(bGo, null, "type=?&name=?", new String[]{str, str2}, null);
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("cursor_value");
                            if ("string".equals(str)) {
                                String string = cursorQuery.getString(columnIndex);
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                return string;
                            }
                            if ("int".equals(str)) {
                                Integer numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndex));
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                return numValueOf;
                            }
                            if ("boolean".equals(str)) {
                                if (cursorQuery.getInt(columnIndex) != 1) {
                                    z = false;
                                }
                                Boolean boolValueOf = Boolean.valueOf(z);
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                return boolValueOf;
                            }
                            if ("long".equals(str)) {
                                Long lValueOf = Long.valueOf(cursorQuery.getLong(columnIndex));
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Exception e4) {
                                        e4.printStackTrace();
                                    }
                                }
                                return lValueOf;
                            }
                            throw th;
                        }
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e5) {
                                e = e5;
                                e.printStackTrace();
                            }
                        }
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        if (0 != 0) {
                            try {
                                cursor.close();
                            } catch (Exception e7) {
                                e = e7;
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            return obj;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void d(Context context, String str, String str2, Object obj) throws Exception {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug && (("string".equals(str) && !(obj instanceof String)) || (("int".equals(str) && !(obj instanceof Integer)) || (("boolean".equals(str) && !(obj instanceof Boolean)) || ("long".equals(str) && !(obj instanceof Long)))))) {
            throw new RuntimeException("类型和值不匹配  " + str2);
        }
        if (com.ximalaya.ting.android.opensdk.util.c.fk(context)) {
            dP(context);
            if ("string".equals(str) && (obj instanceof String)) {
                av(str2, (String) obj);
            } else if ("int".equals(str) && (obj instanceof Integer)) {
                m(str2, ((Integer) obj).intValue());
            } else if ("boolean".equals(str) && (obj instanceof Boolean)) {
                j(str2, ((Boolean) obj).booleanValue());
            } else if ("long".equals(str) && (obj instanceof Long)) {
                j(str2, ((Long) obj).longValue());
            }
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("type", str);
                contentValues.put("name", str2);
                if ("string".equals(str) && (obj instanceof String)) {
                    contentValues.put("value", (String) obj);
                } else if ("int".equals(str) && (obj instanceof Integer)) {
                    contentValues.put("value", (Integer) obj);
                } else if ("boolean".equals(str) && (obj instanceof Boolean)) {
                    contentValues.put("value", (Boolean) obj);
                } else if ("long".equals(str) && (obj instanceof Long)) {
                    contentValues.put("value", (Long) obj);
                }
                contentResolver.update(bGo, contentValues, null, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
