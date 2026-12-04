package com.ximalaya.ting.lite.main.base.adapter.mulitviewtype;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter.a;

/* JADX INFO: loaded from: classes2.dex */
public interface a<T extends HolderAdapter.a, Model> {
    void bindViewDatas(T t, c<Model> cVar, View view, int i);

    T buildHolder(View view);

    View getView(LayoutInflater layoutInflater, int i, ViewGroup viewGroup);
}
