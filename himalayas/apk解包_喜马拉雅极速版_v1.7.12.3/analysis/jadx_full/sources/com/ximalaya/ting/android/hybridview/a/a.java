package com.ximalaya.ting.android.hybridview.a;

import android.text.TextUtils;
import com.ximalaya.ting.android.hybridview.HybridView;
import com.ximalaya.ting.android.hybridview.component.Component;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class a {
    private Map<String, Component> cFR;
    private HashSet<WeakReference<HybridView>> cFS;

    a() {
    }

    public boolean kw(String str) {
        Map<String, Component> map = this.cFR;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    public void a(Component component) {
        if (component == null || TextUtils.isEmpty(component.getID())) {
            return;
        }
        if (this.cFR == null) {
            this.cFR = new HashMap();
        }
        this.cFR.put(component.getID(), component);
    }

    public Component kx(String str) {
        Map<String, Component> map;
        if (TextUtils.isEmpty(str) || (map = this.cFR) == null) {
            return null;
        }
        return map.get(str);
    }

    public Component ky(String str) {
        Map<String, Component> map;
        if (TextUtils.isEmpty(str) || (map = this.cFR) == null) {
            return null;
        }
        return map.remove(str);
    }

    public void removeAll() {
        Map<String, Component> map = this.cFR;
        if (map != null) {
            map.clear();
        }
    }

    public void o(HybridView hybridView) {
        if (hybridView == null) {
            return;
        }
        if (this.cFS == null) {
            this.cFS = new HashSet<>();
        }
        q(hybridView);
        this.cFS.add(new WeakReference<>(hybridView));
    }

    public void p(HybridView hybridView) {
        if (hybridView == null || this.cFS == null) {
            return;
        }
        q(hybridView);
    }

    private void q(HybridView hybridView) {
        Iterator<WeakReference<HybridView>> it = this.cFS.iterator();
        while (it.hasNext()) {
            HybridView hybridView2 = it.next().get();
            if (hybridView2 == null || hybridView2 == hybridView) {
                it.remove();
            }
        }
        if (this.cFS.size() == 0) {
            removeAll();
        }
    }
}
