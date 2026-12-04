package org.a.b.a;

import org.a.a.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    protected int bitflags = 1048576;
    protected Object[] preInitializationState;
    protected Object[] state;

    public abstract Object run(Object[] objArr) throws Throwable;

    public a() {
    }

    public a(Object[] objArr) {
        this.state = objArr;
    }

    public int getFlags() {
        return this.bitflags;
    }

    public Object[] getState() {
        return this.state;
    }

    public Object[] getPreInitializationState() {
        return this.preInitializationState;
    }

    public c linkClosureAndJoinPoint() {
        Object[] objArr = this.state;
        c cVar = (c) objArr[objArr.length - 1];
        cVar.a(this);
        return cVar;
    }

    public c linkClosureAndJoinPoint(int i) {
        Object[] objArr = this.state;
        c cVar = (c) objArr[objArr.length - 1];
        cVar.a(this);
        this.bitflags = i;
        return cVar;
    }
}
