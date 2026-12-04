package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public enum hu {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f557a;

    hu(int i) {
        this.f557a = i;
    }

    public static hu a(int i) {
        switch (i) {
            case 0:
                return RegIdExpired;
            case 1:
                return PackageUnregistered;
            case 2:
                return Init;
            default:
                return null;
        }
    }

    public int a() {
        return this.f557a;
    }
}
