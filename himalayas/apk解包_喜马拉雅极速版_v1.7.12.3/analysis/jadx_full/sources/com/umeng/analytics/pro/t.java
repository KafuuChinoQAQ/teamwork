package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes.dex */
class t implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3973a = AnalyticsConfig.kContinueSessionMillis;

    t() {
    }

    @Override // com.umeng.analytics.pro.s
    public void a(long j) {
        this.f3973a = j;
    }

    @Override // com.umeng.analytics.pro.s
    public long a() {
        return this.f3973a;
    }

    @Override // com.umeng.analytics.pro.s
    public String a(Context context) {
        String deviceId = DeviceConfig.getDeviceId(context);
        String appkey = UMUtils.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey == null) {
            throw new RuntimeException("Appkey is null or empty, Please check!");
        }
        return UMUtils.MD5(jCurrentTimeMillis + appkey + deviceId);
    }

    @Override // com.umeng.analytics.pro.s
    public boolean a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (j == 0 || jCurrentTimeMillis - j >= this.f3973a) && j2 > 0 && jCurrentTimeMillis - j2 > this.f3973a;
    }

    @Override // com.umeng.analytics.pro.s
    public void a(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(q.c, str);
            editorEdit.putLong(q.f3969b, 0L);
            editorEdit.putLong(q.e, jCurrentTimeMillis);
            editorEdit.putLong(q.f, 0L);
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }
}
