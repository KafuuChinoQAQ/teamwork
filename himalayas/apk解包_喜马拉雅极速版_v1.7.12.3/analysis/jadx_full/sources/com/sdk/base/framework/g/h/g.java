package com.sdk.base.framework.g.h;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f3060b;
    public static final g c;

    static {
        final String str = "CMCC";
        final int i = 0;
        f3059a = new g(str, i) { // from class: com.sdk.base.framework.g.h.h
            {
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.g
            public final String a() {
                return "CMCC";
            }

            @Override // com.sdk.base.framework.g.h.g
            public final int b() {
                return 1;
            }
        };
        final String str2 = "CUCC";
        final int i2 = 1;
        f3060b = new g(str2, i2) { // from class: com.sdk.base.framework.g.h.i
            {
                int i3 = 1;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.g
            public final String a() {
                return "CUCC";
            }

            @Override // com.sdk.base.framework.g.h.g
            public final int b() {
                return 2;
            }
        };
        final String str3 = "CTC";
        final int i3 = 2;
        c = new g(str3, i3) { // from class: com.sdk.base.framework.g.h.j
            {
                int i4 = 2;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.g.h.g
            public final String a() {
                return "CTC";
            }

            @Override // com.sdk.base.framework.g.h.g
            public final int b() {
                return 3;
            }
        };
        g[] gVarArr = {f3059a, f3060b, c};
    }

    private g(String str, int i) {
        super(str, i);
    }

    /* synthetic */ g(String str, int i, byte b2) {
        this(str, i);
    }

    public abstract String a();

    public abstract int b();
}
