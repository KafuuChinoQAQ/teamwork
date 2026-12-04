package com.ximalaya.ting.android.host.view.list.draglist;

import android.database.Cursor;
import android.support.v4.widget.CursorAdapter;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DragSortCursorAdapter extends CursorAdapter implements DragSortListView.e {
    private SparseIntArray cyK;
    private ArrayList<Integer> cyL;

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.b
    public void cf(int i, int i2) {
    }

    @Override // android.support.v4.widget.CursorAdapter
    public Cursor swapCursor(Cursor cursor) {
        Cursor cursorSwapCursor = super.swapCursor(cursor);
        ahL();
        return cursorSwapCursor;
    }

    @Override // android.support.v4.widget.CursorAdapter, android.support.v4.widget.f.a
    public void changeCursor(Cursor cursor) {
        super.changeCursor(cursor);
        ahL();
    }

    private void ahL() {
        this.cyK.clear();
        this.cyL.clear();
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.Adapter
    public Object getItem(int i) {
        return super.getItem(this.cyK.get(i, i));
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return super.getItemId(this.cyK.get(i, i));
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return super.getDropDownView(this.cyK.get(i, i), view, viewGroup);
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return super.getView(this.cyK.get(i, i), view, viewGroup);
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.h
    public void ce(int i, int i2) {
        if (i != i2) {
            int i3 = this.cyK.get(i, i);
            if (i > i2) {
                while (i > i2) {
                    SparseIntArray sparseIntArray = this.cyK;
                    int i4 = i - 1;
                    sparseIntArray.put(i, sparseIntArray.get(i4, i4));
                    i--;
                }
            } else {
                while (i < i2) {
                    SparseIntArray sparseIntArray2 = this.cyK;
                    int i5 = i + 1;
                    sparseIntArray2.put(i, sparseIntArray2.get(i5, i5));
                    i = i5;
                }
            }
            this.cyK.put(i2, i3);
            ahM();
            notifyDataSetChanged();
        }
    }

    @Override // com.ximalaya.ting.android.host.view.list.draglist.DragSortListView.m
    public void remove(int i) {
        int i2 = this.cyK.get(i, i);
        if (!this.cyL.contains(Integer.valueOf(i2))) {
            this.cyL.add(Integer.valueOf(i2));
        }
        int count = getCount();
        while (i < count) {
            SparseIntArray sparseIntArray = this.cyK;
            int i3 = i + 1;
            sparseIntArray.put(i, sparseIntArray.get(i3, i3));
            i = i3;
        }
        this.cyK.delete(count);
        ahM();
        notifyDataSetChanged();
    }

    private void ahM() {
        ArrayList arrayList = new ArrayList();
        int size = this.cyK.size();
        for (int i = 0; i < size; i++) {
            if (this.cyK.keyAt(i) == this.cyK.valueAt(i)) {
                arrayList.add(Integer.valueOf(this.cyK.keyAt(i)));
            }
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            this.cyK.delete(((Integer) arrayList.get(i2)).intValue());
        }
    }

    @Override // android.support.v4.widget.CursorAdapter, android.widget.Adapter
    public int getCount() {
        return super.getCount() - this.cyL.size();
    }
}
