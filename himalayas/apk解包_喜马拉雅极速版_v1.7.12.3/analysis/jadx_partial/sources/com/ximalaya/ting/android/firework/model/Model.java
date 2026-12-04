package com.ximalaya.ting.android.firework.model;

import com.ximalaya.ting.android.d.a;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
public class Model {
    public boolean inLimit(long j) {
        return true;
    }

    public static long getOneDayOriginTime() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(a.currentTimeMillis());
        gregorianCalendar.add(5, 0);
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTime().getTime();
    }
}
