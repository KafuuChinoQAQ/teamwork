package com.huawei.hms.api.internal;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f2827b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2828a = 1;

    public static g a() {
        return f2827b;
    }

    public int a(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            this.f2828a = 1;
            return this.f2828a;
        }
        if (!list.contains(2)) {
            this.f2828a = list.get(list.size() - 1).intValue();
        } else {
            this.f2828a = 2;
        }
        return this.f2828a;
    }

    public int b() {
        return this.f2828a;
    }
}
