package com.cmcm.cmgame.gamedata;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class l extends org.a.b.a.a {
    public l(Object[] objArr) {
        super(objArr);
    }

    @Override // org.a.b.a.a
    public Object run(Object[] objArr) {
        Object[] objArr2 = this.state;
        LayoutInflater layoutInflater = (LayoutInflater) objArr2[1];
        int iBM = org.a.b.a.b.bM(objArr2[2]);
        ViewGroup viewGroup = (ViewGroup) objArr2[3];
        boolean zBO = org.a.b.a.b.bO(objArr2[4]);
        return layoutInflater.inflate(iBM, viewGroup, zBO);
    }
}
