package com.sdk.base.framework.g.h;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f3057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f3058b;
    public static final c c;

    static {
        final String str = "WIFI";
        final int i = 0;
        f3057a = new c(str, i) { // from class: com.sdk.base.framework.g.h.d
            {
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.c
            public final int a() {
                return 0;
            }
        };
        final String str2 = "NET";
        final int i2 = 1;
        f3058b = new c(str2, i2) { // from class: com.sdk.base.framework.g.h.e
            {
                int i3 = 1;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.c
            public final int a() {
                return 1;
            }
        };
        final String str3 = "UNKNOW";
        final int i3 = 2;
        c = new c(str3, i3) { // from class: com.sdk.base.framework.g.h.f
            {
                int i4 = 2;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.c
            public final int a() {
                return -1;
            }
        };
        c[] cVarArr = {f3057a, f3058b, c};
    }

    private c(String str, int i) {
        super(str, i);
    }

    /* synthetic */ c(String str, int i, byte b2) {
        this(str, i);
    }

    public abstract int a();
}
