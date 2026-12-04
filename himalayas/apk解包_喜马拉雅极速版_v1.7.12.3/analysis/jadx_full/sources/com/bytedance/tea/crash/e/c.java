package com.bytedance.tea.crash.e;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static long a(int i) throws Throwable {
        String[] strArrBa = com.bytedance.tea.crash.g.d.ba("/proc/self/task/" + i + "/stat");
        if (strArrBa == null) {
            return -1L;
        }
        return (Long.parseLong(strArrBa[11]) * i.a.a()) + (Long.parseLong(strArrBa[12]) * i.a.a());
    }
}
