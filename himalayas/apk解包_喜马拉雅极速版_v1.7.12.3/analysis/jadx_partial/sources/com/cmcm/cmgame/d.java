package com.cmcm.cmgame;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends org.a.b.a.a {
    public d(Object[] objArr) {
        super(objArr);
    }

    @Override // org.a.b.a.a
    public Object run(Object[] objArr) {
        Object[] objArr2 = this.state;
        LayoutInflater layoutInflater = (LayoutInflater) objArr2[1];
        int iBM = org.a.b.a.b.bM(objArr2[2]);
        ViewGroup viewGroup = (ViewGroup) objArr2[3];
        return layoutInflater.inflate(iBM, viewGroup);
    }
}
