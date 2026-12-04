package com.ximalaya.ting.android.player;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    public static int cUK = 5;
    private static o cUM;
    private volatile LinkedHashMap<String, String> cUL;

    private o() {
    }

    public static synchronized o aqz() {
        if (cUM == null) {
            cUM = new o();
        }
        return cUM;
    }

    public static void release() {
        o oVar = cUM;
        if (oVar != null) {
            oVar.aqA();
            cUM = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void init() {
        try {
            if (this.cUL == null) {
                this.cUL = new LinkedHashMap<String, String>(cUK, 0.75f, true) { // from class: com.ximalaya.ting.android.player.o.1
                    @Override // java.util.LinkedHashMap
                    protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
                        if (size() <= o.cUK) {
                            return false;
                        }
                        p.me(entry.getKey());
                        return true;
                    }
                };
                try {
                    Iterator<String> itKeys = new JSONObject(p.fE(v.cVz)).keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            this.cUL.put(itKeys.next(), "");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void mb(String str) {
        if (str != null) {
            if (str.startsWith("http")) {
                this.cUL.put(n.ma(str), "");
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.cUL.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    p.T(jSONObject.toString(), v.cVz);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public synchronized void mc(String str) {
        if (this.cUL == null) {
            init();
        }
        this.cUL.clear();
        mb(str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void aqA() {
        File[] fileArrListFiles;
        try {
            File file = new File(v.cVx);
            if (file.exists() && (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.ximalaya.ting.android.player.o.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    int iLastIndexOf;
                    if (v.cVy.equals(str)) {
                        return false;
                    }
                    if (o.this.cUL == null || TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) {
                        return true;
                    }
                    return !o.this.cUL.containsKey(str.substring(0, iLastIndexOf));
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2 != null) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
