package com.ximalaya.ting.android.framework.adapter;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAdapter<T> extends BaseAdapter {
    protected Context context;
    protected LayoutInflater layoutInflater;
    protected List<T> listData;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public AbstractAdapter(Context context, List<T> list) {
        this.context = context;
        this.listData = list;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<T> list = this.listData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i >= 0 && this.listData != null && getCount() > 0 && i < this.listData.size()) {
            return this.listData.get(i);
        }
        return null;
    }

    public int indexOf(T t) {
        List<T> list = this.listData;
        if (list != null) {
            return list.indexOf(t);
        }
        return -1;
    }

    public boolean be(T t) {
        List<T> list = this.listData;
        if (list == null) {
            return false;
        }
        return list.contains(t);
    }

    public List<T> getListData() {
        return this.listData;
    }

    public void H(List<T> list) {
        this.listData = list;
    }

    public void I(List<T> list) {
        List<T> list2 = this.listData;
        if (list2 == null) {
            this.listData = list;
        } else {
            list2.addAll(list);
        }
    }

    public void J(List<T> list) {
        List<T> list2 = this.listData;
        if (list2 == null) {
            this.listData = list;
        } else {
            list2.addAll(list);
        }
        notifyDataSetChanged();
    }

    public void c(int i, List<T> list) {
        List<T> list2 = this.listData;
        if (list2 == null) {
            this.listData = list;
        } else {
            list2.addAll(i, list);
        }
        notifyDataSetChanged();
    }

    public void jk(int i) {
        List<T> list = this.listData;
        if (list == null || list.size() <= i) {
            return;
        }
        this.listData.remove(i);
        notifyDataSetChanged();
    }

    public void bf(T t) {
        List<T> list = this.listData;
        if (list != null) {
            list.remove(t);
            notifyDataSetChanged();
        }
    }

    public void clear() {
        List<T> list = this.listData;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        } else {
            this.listData = new ArrayList();
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        if (eP("notifyDataSetChanged")) {
            super.notifyDataSetChanged();
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        if (eP("notifyDataSetInvalidated")) {
            super.notifyDataSetInvalidated();
        }
    }

    private boolean eP(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        Log.e("ERROR", "不能在线程中调用" + str + "方法" + getClass().getName());
        return false;
    }
}
