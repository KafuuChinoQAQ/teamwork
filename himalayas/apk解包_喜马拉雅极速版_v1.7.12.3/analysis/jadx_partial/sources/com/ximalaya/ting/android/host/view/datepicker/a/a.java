package com.ximalaya.ting.android.host.view.datepicker.a;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements f {
    private List<DataSetObserver> cuW;

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public View b(View view, ViewGroup viewGroup) {
        return null;
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        if (this.cuW == null) {
            this.cuW = new LinkedList();
        }
        this.cuW.add(dataSetObserver);
    }

    @Override // com.ximalaya.ting.android.host.view.datepicker.a.f
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        List<DataSetObserver> list = this.cuW;
        if (list != null) {
            list.remove(dataSetObserver);
        }
    }
}
