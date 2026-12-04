package com.ximalaya.ting.android.hybridview.a.b;

import com.ximalaya.ting.android.hybridview.component.Component;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<T extends Component> implements Callable {
    protected T bNU;
    protected com.ximalaya.ting.android.hybridview.a.d.a cGn;
    protected int priority;

    public c(T t, com.ximalaya.ting.android.hybridview.a.d.a aVar, int i) {
        this.bNU = t;
        this.priority = i;
        this.cGn = aVar;
    }

    public T ajG() {
        return this.bNU;
    }

    public int getPriority() {
        return this.priority;
    }
}
