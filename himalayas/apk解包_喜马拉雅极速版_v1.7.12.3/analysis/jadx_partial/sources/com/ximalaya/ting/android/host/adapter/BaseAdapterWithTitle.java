package com.ximalaya.ting.android.host.adapter;

import android.content.Context;
import com.ximalaya.ting.android.framework.adapter.HolderAdapter;
import java.util.List;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAdapterWithTitle<T> extends HolderAdapter<T> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("BaseAdapterWithTitle.java", BaseAdapterWithTitle.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 61);
    }

    public BaseAdapterWithTitle(Context context, List<T> list) {
        super(context, list);
    }
}
