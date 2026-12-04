package com.sdk.base.framework.d;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f3032b;
    private static g c;
    private static g d;
    private static g e;
    private static g f;
    private static g g;

    static {
        final String str = "PRODUCE_STATISTICAL";
        final int i = 0;
        f3031a = new g(str, i) { // from class: com.sdk.base.framework.d.h
            {
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "https://daily.m.zzx9.cn";
            }
        };
        final String str2 = "PRODUCE_MS";
        final int i2 = 1;
        f3032b = new g(str2, i2) { // from class: com.sdk.base.framework.d.i
            {
                int i3 = 1;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "https://ms.zzx9.cn";
            }
        };
        final String str3 = "PRODUCE_APP";
        final int i3 = 2;
        c = new g(str3, i3) { // from class: com.sdk.base.framework.d.j
            {
                int i4 = 2;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "http://app.zzx9.cn";
            }
        };
        final String str4 = "PRODUCE_SDI2";
        final int i4 = 3;
        d = new g(str4, i4) { // from class: com.sdk.base.framework.d.k
            {
                int i5 = 3;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "http://sdk2.zzx9.cn";
            }
        };
        final String str5 = "PRODUCE_CUCC";
        final int i5 = 4;
        e = new g(str5, i5) { // from class: com.sdk.base.framework.d.l
            {
                int i6 = 4;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "https://hmrz.wo.cn";
            }
        };
        final String str6 = "PRODUCE_PUSH";
        final int i6 = 5;
        f = new g(str6, i6) { // from class: com.sdk.base.framework.d.m
            {
                int i7 = 5;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "http://push.zzx9.cn";
            }
        };
        final String str7 = "DEVELOP";
        final int i7 = 6;
        g = new g(str7, i7) { // from class: com.sdk.base.framework.d.n
            {
                int i8 = 6;
                byte b2 = 0;
            }

            @Override // com.sdk.base.framework.d.g
            public final String a() {
                return "http://testsdk.cnklog.com";
            }
        };
        g[] gVarArr = {f3031a, f3032b, c, d, e, f, g};
    }

    private g(String str, int i) {
        super(str, i);
    }

    /* synthetic */ g(String str, int i, byte b2) {
        this(str, i);
    }

    public abstract String a();
}
