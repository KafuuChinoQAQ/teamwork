package com.ximalaya.ting.android.host.view.datepicker.a;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public interface f {
    View a(int i, View view, ViewGroup viewGroup);

    int ahf();

    View b(View view, ViewGroup viewGroup);

    void registerDataSetObserver(DataSetObserver dataSetObserver);

    void unregisterDataSetObserver(DataSetObserver dataSetObserver);
}
