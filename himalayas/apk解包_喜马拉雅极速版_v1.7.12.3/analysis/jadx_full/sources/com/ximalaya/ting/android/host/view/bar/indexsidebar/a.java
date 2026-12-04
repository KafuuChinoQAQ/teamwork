package com.ximalaya.ting.android.host.view.bar.indexsidebar;

import android.text.TextUtils;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    protected abstract void am(List<? extends b> list);

    public a al(List<? extends b> list) {
        if (list == null || list.size() == 0) {
            return this;
        }
        am(list);
        return this;
    }

    public a an(List<? extends b> list) {
        if (list == null || list.size() == 0) {
            return this;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            b bVar = list.get(i);
            if (bVar.ctS) {
                String strSubstring = bVar.ctP.substring(0, 1);
                if (strSubstring.matches("[A-Z]")) {
                    bVar.ctR = strSubstring;
                } else {
                    bVar.ctR = "#";
                }
            }
        }
        return this;
    }

    public a ao(List<? extends b> list) {
        if (list == null || list.size() == 0) {
            return this;
        }
        al(list);
        an(list);
        Collections.sort(list, new Comparator<b>() { // from class: com.ximalaya.ting.android.host.view.bar.indexsidebar.a.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(b bVar, b bVar2) {
                if (!bVar.ctS && !bVar2.ctS) {
                    return 0;
                }
                if (!bVar.ctS) {
                    return -1;
                }
                if (!bVar2.ctS) {
                    return 1;
                }
                if (TextUtils.equals(bVar.ctR, "#") && TextUtils.equals(bVar2.ctR, "#")) {
                    return 0;
                }
                if (TextUtils.equals(bVar.ctR, "#")) {
                    return 1;
                }
                if (TextUtils.equals(bVar2.ctR, "#")) {
                    return -1;
                }
                return bVar.ctP.compareTo(bVar2.ctP);
            }
        });
        return this;
    }

    public a f(List<? extends b> list, List<String> list2) {
        if (list == null || list.size() == 0) {
            return this;
        }
        list2.clear();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String str = list.get(i).ctR;
            if (!list2.contains(str)) {
                list2.add(str);
            }
        }
        return this;
    }
}
