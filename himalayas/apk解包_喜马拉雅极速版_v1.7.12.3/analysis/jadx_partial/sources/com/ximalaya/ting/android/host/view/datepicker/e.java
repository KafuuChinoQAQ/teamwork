package com.ximalaya.ting.android.host.view.datepicker;

import android.view.View;
import android.widget.LinearLayout;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private List<View> cui;
    private WheelView cuj;
    private List<View> items;

    public e(WheelView wheelView) {
        this.cuj = wheelView;
    }

    public int a(LinearLayout linearLayout, int i, a aVar) {
        int i2 = 0;
        int i3 = i;
        while (i2 < linearLayout.getChildCount()) {
            if (aVar.contains(i3)) {
                i2++;
            } else {
                M(linearLayout.getChildAt(i2), i3);
                linearLayout.removeViewAt(i2);
                if (i2 == 0) {
                    i++;
                }
            }
            i3++;
        }
        return i;
    }

    public View agP() {
        return ap(this.items);
    }

    public View agQ() {
        return ap(this.cui);
    }

    public void clearAll() {
        List<View> list = this.items;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.cui;
        if (list2 != null) {
            list2.clear();
        }
    }

    private List<View> a(View view, List<View> list) {
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(view);
        return list;
    }

    private void M(View view, int i) {
        int iAhf = this.cuj.getViewAdapter().ahf();
        if ((i < 0 || i >= iAhf) && !this.cuj.aha()) {
            this.cui = a(view, this.cui);
            return;
        }
        while (i < 0) {
            i += iAhf;
        }
        int i2 = i % iAhf;
        this.items = a(view, this.items);
    }

    private View ap(List<View> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        View view = list.get(0);
        list.remove(0);
        return view;
    }
}
