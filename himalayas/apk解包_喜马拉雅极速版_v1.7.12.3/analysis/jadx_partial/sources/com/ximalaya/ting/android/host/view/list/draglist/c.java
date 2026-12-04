package com.ximalaya.ting.android.host.view.list.draglist;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class c extends org.a.b.a.a {
    public c(Object[] objArr) {
        super(objArr);
    }

    @Override // org.a.b.a.a
    public Object run(Object[] objArr) {
        Object[] objArr2 = this.state;
        return ResourceDragSortCursorAdapter.b((ResourceDragSortCursorAdapter) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
    }
}
