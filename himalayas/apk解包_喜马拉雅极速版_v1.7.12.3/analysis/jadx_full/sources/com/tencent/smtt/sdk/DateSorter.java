package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.interfaces.IX5DateSorter;

/* JADX INFO: loaded from: classes.dex */
public class DateSorter {
    public static int DAY_COUNT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private android.webkit.DateSorter f3586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IX5DateSorter f3587b;

    static {
        a();
        DAY_COUNT = 5;
    }

    public DateSorter(Context context) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            this.f3586a = new android.webkit.DateSorter(context);
        } else {
            this.f3587b = caVarA.c().h(context);
        }
    }

    private static boolean a() {
        ca caVarA = ca.a();
        return caVarA != null && caVarA.b();
    }

    public long getBoundary(int i) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? this.f3586a.getBoundary(i) : this.f3587b.getBoundary(i);
    }

    public int getIndex(long j) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? this.f3586a.getIndex(j) : this.f3587b.getIndex(j);
    }

    public String getLabel(int i) {
        ca caVarA = ca.a();
        return (caVarA == null || !caVarA.b()) ? this.f3586a.getLabel(i) : this.f3587b.getLabel(i);
    }
}
