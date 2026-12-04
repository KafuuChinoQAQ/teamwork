package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4488a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final String f134a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final boolean f135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4489b;
    public static final boolean c;
    public static final boolean d;
    public static boolean e;
    public static final boolean f;
    public static final boolean g;

    static {
        int i;
        f134a = ae.f136a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f135a = f134a.contains("2A2FE0D7");
        boolean z = false;
        f4489b = f135a || "DEBUG".equalsIgnoreCase(f134a);
        c = "LOGABLE".equalsIgnoreCase(f134a);
        d = f134a.contains("YY");
        e = f134a.equalsIgnoreCase("TEST");
        f = "BETA".equalsIgnoreCase(f134a);
        String str = f134a;
        if (str != null && str.startsWith("RC")) {
            z = true;
        }
        g = z;
        f4488a = 1;
        if (f134a.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!f134a.equalsIgnoreCase("ONEBOX")) {
                f4488a = 1;
                return;
            }
            i = 3;
        }
        f4488a = i;
    }

    public static int a() {
        return f4488a;
    }

    public static void a(int i) {
        f4488a = i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m94a() {
        return f4488a == 2;
    }

    public static boolean b() {
        return f4488a == 3;
    }
}
