package com.ximalaya.ting.android.hybridview.a.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f extends a {
    private String cGf = "comps";
    private c cGg;

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean av(List<Component> list) {
        return false;
    }

    public f(Context context) {
        this.cGg = new c(this.cGf, context, 2);
    }

    public Component kM(String str) throws b {
        Component componentKK = kK(str);
        if (componentKK != null) {
            return componentKK;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.cGg.getReadableDatabase().rawQuery("SELECT * FROM " + this.cGf + " WHERE id=?", new String[]{str});
                cursorRawQuery.moveToFirst();
                Component componentJ = this.cGg.j(cursorRawQuery);
                g(componentJ);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return componentJ;
            } catch (Exception e) {
                throw new b(e);
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public Component kJ(String str) {
        try {
            return kM(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public List<Component> ajF() throws b {
        List<Component> listAjE = ajE();
        if (listAjE != null && !listAjE.isEmpty()) {
            return listAjE;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = this.cGg.getReadableDatabase().rawQuery("SELECT * FROM " + this.cGf, null);
                cursorRawQuery.moveToFirst();
                do {
                    Component componentJ = this.cGg.j(cursorRawQuery);
                    if (componentJ != null) {
                        arrayList.add(componentJ);
                    }
                } while (cursorRawQuery.moveToNext());
                aw(arrayList);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            } catch (Exception e) {
                throw new b(e);
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean kE(String str) {
        boolean z = this.cGg.getReadableDatabase().delete(this.cGf, "id=?", new String[]{str}) > 0;
        if (z) {
            kL(str);
        }
        return z;
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public List<Component> ajD() {
        try {
            return ajF();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public synchronized boolean e(Component component) throws d {
        SQLiteDatabase writableDatabase;
        if (component == null) {
            return false;
        }
        ContentValues contentValuesH = this.cGg.h(component);
        if (contentValuesH == null || contentValuesH.size() == 0) {
            return false;
        }
        try {
            try {
                try {
                    writableDatabase = this.cGg.getWritableDatabase();
                    try {
                        writableDatabase.beginTransaction();
                        long jReplaceOrThrow = writableDatabase.replaceOrThrow(this.cGf, null, contentValuesH);
                        if (!this.cGg.b(writableDatabase, component)) {
                            this.cGg.a(writableDatabase, component);
                        }
                        if (jReplaceOrThrow != -1) {
                            g(component);
                            writableDatabase.setTransactionSuccessful();
                            if (writableDatabase != null) {
                                writableDatabase.endTransaction();
                            }
                            return true;
                        }
                        throw new d();
                    } catch (Exception e) {
                        e = e;
                        throw new d(e);
                    } catch (Throwable th) {
                        th = th;
                        if (writableDatabase != null) {
                            writableDatabase.endTransaction();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    writableDatabase = null;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th3) {
            throw new d(th3);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a.c
    public boolean f(Component component) {
        try {
            return e(component);
        } catch (Exception unused) {
            return false;
        }
    }

    public synchronized void c(Component component) {
        if (component != null) {
            try {
                this.cGg.a(this.cGg.getWritableDatabase(), component);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
