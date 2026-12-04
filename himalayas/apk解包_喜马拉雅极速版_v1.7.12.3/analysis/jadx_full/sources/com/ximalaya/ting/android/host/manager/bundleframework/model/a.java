package com.ximalaya.ting.android.host.manager.bundleframework.model;

import com.ximalaya.ting.android.opensdk.a.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public boolean bZK;
    public boolean bZL;
    public transient com.ximalaya.ting.android.host.manager.bundleframework.a.a bZM;
    public String bZO;
    public boolean bZP;
    public volatile boolean bZQ;
    public String bZV;
    public volatile boolean bZW;
    public String bundleName;
    public String dexFileName;
    public String packageName;
    public String patchBundleName;
    public float size;
    public String soFileName;
    public String summary;
    public String version;
    public List<String> bZJ = new ArrayList();
    public List<String> bZN = new CopyOnWriteArrayList();
    public int usePatchDir = 0;
    public int bZR = -1000;
    public int bZS = -1000;
    public int bZT = -1000;
    public int bZU = -1000;

    public a(String str, String str2) {
        this.bundleName = str;
        this.soFileName = str2;
    }

    public boolean TY() {
        return b.cJz && this.bZP && !this.bZW;
    }
}
