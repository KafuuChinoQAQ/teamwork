package com.ximalaya.ting.android.hybridview.d;

import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.hybridview.b;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private Component bNU;
    private long cHF;
    private String cHG;
    private long cHE = System.currentTimeMillis();
    private boolean cHH = true;

    private void akg() {
        if (!(this.bNU == null && TextUtils.isEmpty(this.cHG)) && this.cHE > 0 && this.cHF > 0) {
            HashMap map = new HashMap();
            Component component = this.bNU;
            if (component != null) {
                map.put("compid", component.getID());
                map.put("compv", this.bNU.getVersion());
            }
            map.put("pageid", this.cHG);
            map.put("directload", Boolean.valueOf(this.cHH));
            map.put("jsv", b.aiR());
            map.put("runloop", Long.valueOf(this.cHF - this.cHE));
            com.ximalaya.ting.android.hybridview.g.b.akv().l("hybridopenpage", map);
        }
    }

    public void aY(long j) {
        this.cHE = j;
    }

    public void eR(boolean z) {
        this.cHH = z;
    }

    public void b(Component component, String str) {
        if (component == null && TextUtils.isEmpty(str)) {
            return;
        }
        this.bNU = component;
        this.cHG = str;
    }

    public void end() {
        this.cHF = System.currentTimeMillis();
        Log.d("comp_monitor", "page load success");
        akg();
        this.cHE = -1L;
        this.cHF = -1L;
        this.cHH = true;
    }

    public void reset() {
        this.cHE = System.currentTimeMillis();
        this.cHF = -1L;
        this.cHH = true;
    }
}
