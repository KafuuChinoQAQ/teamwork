package com.ximalaya.ting.android.framework.adapter;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultiTypeAdapter<T> extends HolderAdapter<T> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private android.support.v4.f.a<Integer, Integer> brC;
    private android.support.v4.f.a<Integer, Integer> brD;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("MultiTypeAdapter.java", MultiTypeAdapter.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 99);
    }

    public MultiTypeAdapter(Context context, List<T> list) {
        super(context, list);
        this.brC = new android.support.v4.f.a<>();
        this.brD = new android.support.v4.f.a<>();
    }
}
