package com.e.a.a.a.b;

import android.content.Context;
import android.util.Log;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c<T> {
    private Context context;
    private final int dGu;
    protected final List<T> dGv;
    private List<File> dGw;
    private String dGx;

    public c(Context context, int i, String str) {
        this.dGv = new ArrayList();
        this.dGw = new ArrayList();
        this.context = context;
        this.dGu = i;
        this.dGx = str;
        try {
            File[] fileArrListFiles = getCacheDir().listFiles();
            if (fileArrListFiles != null) {
                Collections.addAll(this.dGw, fileArrListFiles);
                Collections.sort(this.dGw, new Comparator<File>() { // from class: com.e.a.a.a.b.c.1
                    @Override // java.util.Comparator
                    public int compare(File file, File file2) {
                        return file.getName().compareTo(file2.getName());
                    }
                });
            }
        } catch (Exception e) {
            Log.e("statistics", "fail to initialize statistics cache helper", e);
        }
    }

    public c(Context context, int i) {
        this(context, i, "hybridstatistics");
    }

    protected File getCacheDir() {
        File file = new File(this.context.getFilesDir(), this.dGx);
        if (!file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int bG(T t) {
        int size;
        synchronized (this.dGv) {
            if (this.dGv.size() < this.dGu) {
                this.dGv.add(t);
            } else {
                com.e.a.a.a.a.b<T> bVarABx = aBx();
                if (bVarABx != null && !a(bVarABx)) {
                    for (int iABt = bVarABx.aBt() - 1; iABt > 0; iABt--) {
                        this.dGv.add(0, bVarABx.oo(iABt));
                    }
                    this.dGv.add(0, t);
                }
            }
            size = this.dGv.size();
        }
        return size;
    }

    private boolean a(com.e.a.a.a.a.b bVar) {
        return a(bVar, String.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    private boolean a(com.e.a.a.a.a.b bVar, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        OutputStreamWriter outputStreamWriter;
        if (bVar == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(getCacheDir(), str);
            if (file.exists() || !file.createNewFile()) {
                return false;
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                try {
                    byte[] bytes = new Gson().toJson(bVar).getBytes();
                    fileOutputStream.write(bytes, 0, bytes.length);
                    this.dGw.add(file);
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                    try {
                        outputStreamWriter.close();
                        return true;
                    } catch (IOException unused2) {
                        return true;
                    }
                } catch (Exception e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    Log.w("statistics", "fail to save suite file", e);
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                            throw th;
                        } catch (IOException unused6) {
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                outputStreamWriter = null;
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter = null;
            }
        } catch (Exception e3) {
            e = e3;
            outputStreamWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            outputStreamWriter = null;
        }
        try {
            Log.w("statistics", "fail to save suite file", e);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            if (outputStreamWriter != null) {
                outputStreamWriter.close();
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = fileOutputStream2;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            if (outputStreamWriter != null) {
                outputStreamWriter.close();
                throw th;
            }
            throw th;
        }
    }

    public boolean T(File file) {
        for (File file2 : this.dGw) {
            if (file.getName().equals(file2.getName())) {
                if (!file2.exists()) {
                    return false;
                }
                this.dGw.remove(file2);
                return file2.delete();
            }
        }
        return false;
    }

    public int count() {
        int size;
        synchronized (this.dGv) {
            size = this.dGv.size();
        }
        return size;
    }

    public int aBv() {
        return this.dGw.size();
    }

    public File aBw() {
        if (this.dGw.isEmpty()) {
            synchronized (this.dGv) {
                com.e.a.a.a.a.b<T> bVarABx = aBx();
                if (bVarABx != null && !a(bVarABx)) {
                    for (int iABt = bVarABx.aBt() - 1; iABt >= 0; iABt--) {
                        this.dGv.add(0, bVarABx.oo(iABt));
                    }
                    return null;
                }
                if (this.dGw.isEmpty()) {
                    return null;
                }
            }
        }
        return this.dGw.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected com.e.a.a.a.a.b<T> aBx() {
        if (this.dGv.isEmpty()) {
            return null;
        }
        com.e.a.a.a.a.b<T> bVar = (com.e.a.a.a.a.b<T>) new com.e.a.a.a.a.b();
        this.dGv.toArray();
        bVar.p(this.dGv.toArray());
        this.dGv.clear();
        Log.i("statistics", "finish pack [size:" + bVar.aBt() + "] ");
        return bVar;
    }
}
