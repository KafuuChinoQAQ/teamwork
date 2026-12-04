package android.support.v7.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {
    static final int abJ = android.support.v7.a.a.g.abc_popup_menu_item_layout;
    private final LayoutInflater RR;
    private final boolean aaS;
    private int abH = -1;
    j abK;
    private boolean abh;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuAdapter(j jVar, LayoutInflater layoutInflater, boolean z) {
        this.aaS = z;
        this.RR = layoutInflater;
        this.abK = jVar;
        ll();
    }

    public void setForceShowIcon(boolean z) {
        this.abh = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<l> arrayListLw = this.aaS ? this.abK.lw() : this.abK.lt();
        if (this.abH < 0) {
            return arrayListLw.size();
        }
        return arrayListLw.size() - 1;
    }

    public j lm() {
        return this.abK;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: dg, reason: merged with bridge method [inline-methods] */
    public l getItem(int i) {
        ArrayList<l> arrayListLw = this.aaS ? this.abK.lw() : this.abK.lt();
        int i2 = this.abH;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListLw.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.RR.inflate(abJ, viewGroup, false);
        }
        s.a aVar = (s.a) view;
        if (this.abh) {
            ((ListMenuItemView) view).setForceShowIcon(true);
        }
        aVar.a(getItem(i), 0);
        return view;
    }

    void ll() {
        l lVarLC = this.abK.lC();
        if (lVarLC != null) {
            ArrayList<l> arrayListLw = this.abK.lw();
            int size = arrayListLw.size();
            for (int i = 0; i < size; i++) {
                if (arrayListLw.get(i) == lVarLC) {
                    this.abH = i;
                    return;
                }
            }
        }
        this.abH = -1;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        ll();
        super.notifyDataSetChanged();
    }
}
