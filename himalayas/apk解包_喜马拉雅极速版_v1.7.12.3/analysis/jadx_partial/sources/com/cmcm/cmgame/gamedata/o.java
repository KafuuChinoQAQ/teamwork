package com.cmcm.cmgame.gamedata;

import android.support.v4.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends android.support.v4.app.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Fragment> f2592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f2593b;

    public o(android.support.v4.app.j jVar) {
        super(jVar);
        this.f2592a = new ArrayList();
        this.f2593b = new ArrayList();
    }

    @Override // android.support.v4.app.m
    public Fragment bi(int i) {
        return this.f2592a.get(i);
    }

    @Override // android.support.v4.view.o
    public CharSequence bT(int i) {
        return this.f2593b.get(i);
    }

    @Override // android.support.v4.view.o
    public int getCount() {
        return this.f2592a.size();
    }

    public final void d(List<? extends Fragment> list, List<String> list2) {
        a.b.b.c.i(list, "fragments");
        a.b.b.c.i(list2, "titles");
        this.f2592a.clear();
        this.f2592a.addAll(list);
        this.f2593b.clear();
        this.f2593b.addAll(list2);
        notifyDataSetChanged();
    }
}
