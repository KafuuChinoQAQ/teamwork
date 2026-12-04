package com.ta.utdid2.c.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.b.a.i;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f16a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f18a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private d f19a;
    private String e;
    private String f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private Context mContext;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences.Editor f3353a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b.a f17a = null;

    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    public c(Context context, String str, String str2, boolean z, boolean z2) {
        long j;
        long j2;
        this.e = "";
        this.f = "";
        this.g = false;
        this.h = false;
        this.i = false;
        String externalStorageState = null;
        this.f16a = null;
        this.f18a = null;
        this.mContext = null;
        this.f19a = null;
        this.j = false;
        this.g = z;
        this.j = z2;
        this.e = str2;
        this.f = str;
        this.mContext = context;
        if (context != null) {
            this.f16a = context.getSharedPreferences(str2, 0);
            j = this.f16a.getLong(com.umeng.commonsdk.proguard.e.ar, 0L);
        } else {
            j = 0;
        }
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i.m8a(externalStorageState)) {
            this.i = false;
            this.h = false;
        } else if (externalStorageState.equals("mounted")) {
            this.i = true;
            this.h = true;
        } else if (externalStorageState.equals("mounted_ro")) {
            this.h = true;
            this.i = false;
        } else {
            this.i = false;
            this.h = false;
        }
        if ((!this.h && !this.i) || context == null || i.m8a(str)) {
            j2 = 0;
        } else {
            this.f19a = a(str);
            d dVar = this.f19a;
            if (dVar != null) {
                try {
                    this.f18a = dVar.a(str2, 0);
                    long j3 = this.f18a.getLong(com.umeng.commonsdk.proguard.e.ar, 0L);
                    try {
                        if (z2) {
                            j = this.f16a.getLong("t2", 0L);
                            j2 = this.f18a.getLong("t2", 0L);
                            try {
                                if (j < j2 && j > 0) {
                                    a(this.f16a, this.f18a);
                                    this.f18a = this.f19a.a(str2, 0);
                                } else if (j > j2 && j2 > 0) {
                                    a(this.f18a, this.f16a);
                                    this.f16a = context.getSharedPreferences(str2, 0);
                                } else if (j == 0 && j2 > 0) {
                                    a(this.f18a, this.f16a);
                                    this.f16a = context.getSharedPreferences(str2, 0);
                                } else if ((j2 == 0 && j > 0) || j == j2) {
                                    a(this.f16a, this.f18a);
                                    this.f18a = this.f19a.a(str2, 0);
                                }
                            } catch (Exception unused) {
                            }
                        } else {
                            if (j > j3) {
                                a(this.f16a, this.f18a);
                                this.f18a = this.f19a.a(str2, 0);
                            } else if (j < j3) {
                                a(this.f18a, this.f16a);
                                this.f16a = context.getSharedPreferences(str2, 0);
                            } else if (j == j3) {
                                a(this.f16a, this.f18a);
                                this.f18a = this.f19a.a(str2, 0);
                            }
                            j2 = j3;
                        }
                    } catch (Exception unused2) {
                        j2 = j3;
                    }
                } catch (Exception unused3) {
                    j2 = 0;
                }
            } else {
                j2 = 0;
            }
        }
        if (j != j2 || (j == 0 && j2 == 0)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z3 = this.j;
            if (!z3 || (z3 && j == 0 && j2 == 0)) {
                SharedPreferences sharedPreferences = this.f16a;
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong("t2", jCurrentTimeMillis);
                    editorEdit.commit();
                }
                try {
                    if (this.f18a != null) {
                        b.a aVarA = this.f18a.a();
                        aVarA.a("t2", jCurrentTimeMillis);
                        aVarA.commit();
                    }
                } catch (Exception unused4) {
                }
            }
        }
    }

    private d a(String str) {
        File fileM10a = m10a(str);
        if (fileM10a == null) {
            return null;
        }
        this.f19a = new d(fileM10a.getAbsolutePath());
        return this.f19a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private File m10a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a aVarA;
        if (sharedPreferences == null || bVar == null || (aVarA = bVar.a()) == null) {
            return;
        }
        aVarA.b();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                aVarA.a(key, (String) value);
            } else if (value instanceof Integer) {
                aVarA.a(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                aVarA.a(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                aVarA.a(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                aVarA.a(key, ((Boolean) value).booleanValue());
            }
        }
        aVarA.commit();
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit;
        if (bVar == null || sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.clear();
        for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        editorEdit.commit();
    }

    private boolean b() {
        b bVar = this.f18a;
        if (bVar == null) {
            return false;
        }
        boolean zMo9a = bVar.mo9a();
        if (!zMo9a) {
            commit();
        }
        return zMo9a;
    }

    private void c() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.f3353a == null && (sharedPreferences = this.f16a) != null) {
            this.f3353a = sharedPreferences.edit();
        }
        if (this.i && this.f17a == null && (bVar = this.f18a) != null) {
            this.f17a = bVar.a();
        }
        b();
    }

    public void putString(String str, String str2) {
        if (i.m8a(str) || str.equals(com.umeng.commonsdk.proguard.e.ar)) {
            return;
        }
        c();
        SharedPreferences.Editor editor = this.f3353a;
        if (editor != null) {
            editor.putString(str, str2);
        }
        b.a aVar = this.f17a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public void remove(String str) {
        if (i.m8a(str) || str.equals(com.umeng.commonsdk.proguard.e.ar)) {
            return;
        }
        c();
        SharedPreferences.Editor editor = this.f3353a;
        if (editor != null) {
            editor.remove(str);
        }
        b.a aVar = this.f17a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    public boolean commit() {
        boolean z;
        Context context;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.f3353a;
        if (editor == null) {
            z = true;
        } else {
            if (!this.j && this.f16a != null) {
                editor.putLong(com.umeng.commonsdk.proguard.e.ar, jCurrentTimeMillis);
            }
            if (this.f3353a.commit()) {
                z = true;
            } else {
                z = false;
            }
        }
        if (this.f16a != null && (context = this.mContext) != null) {
            this.f16a = context.getSharedPreferences(this.e, 0);
        }
        String externalStorageState = null;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!i.m8a(externalStorageState)) {
            if (externalStorageState.equals("mounted")) {
                if (this.f18a == null) {
                    d dVarA = a(this.f);
                    if (dVarA != null) {
                        this.f18a = dVarA.a(this.e, 0);
                        if (!this.j) {
                            a(this.f16a, this.f18a);
                        } else {
                            a(this.f18a, this.f16a);
                        }
                        this.f17a = this.f18a.a();
                    }
                } else {
                    b.a aVar = this.f17a;
                    if (aVar != null && !aVar.commit()) {
                        z = false;
                    }
                }
            }
            if (externalStorageState.equals("mounted") || (externalStorageState.equals("mounted_ro") && this.f18a != null)) {
                try {
                    if (this.f19a != null) {
                        this.f18a = this.f19a.a(this.e, 0);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return z;
    }

    public String getString(String str) {
        b();
        SharedPreferences sharedPreferences = this.f16a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!i.m8a(string)) {
                return string;
            }
        }
        b bVar = this.f18a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}
