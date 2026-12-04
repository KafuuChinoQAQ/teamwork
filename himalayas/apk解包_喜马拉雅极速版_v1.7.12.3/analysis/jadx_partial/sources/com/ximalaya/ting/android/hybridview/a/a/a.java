package com.ximalaya.ting.android.hybridview.a.a;

import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements com.ximalaya.ting.android.hybridview.a.c {
    private Map<String, Component> cGb;

    protected Component kK(String str) {
        Map<String, Component> map = this.cGb;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    protected List<Component> ajE() {
        Map<String, Component> map = this.cGb;
        if (map == null || map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.cGb.size());
        Iterator<Component> it = this.cGb.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    protected void g(Component component) {
        if (component == null) {
            return;
        }
        if (this.cGb == null) {
            this.cGb = new HashMap();
        }
        this.cGb.put(component.getID(), component);
    }

    protected void aw(List<Component> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Component> it = list.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
    }

    protected void kL(String str) {
        this.cGb.remove(str);
    }
}
