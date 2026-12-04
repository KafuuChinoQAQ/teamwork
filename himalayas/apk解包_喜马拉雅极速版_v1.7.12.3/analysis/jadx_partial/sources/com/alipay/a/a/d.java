package com.alipay.a.a;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i, j {
    @Override // com.alipay.a.a.j
    public final Object a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // com.alipay.a.a.i
    public final Object a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // com.alipay.a.a.i, com.alipay.a.a.j
    public final boolean k(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
