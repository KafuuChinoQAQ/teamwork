package com.huawei.hms.api.internal;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f2823a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<Activity> f2824b = new ArrayList(1);

    d() {
    }

    void a(Activity activity) {
        for (Activity activity2 : this.f2824b) {
            if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                activity2.finish();
            }
        }
        this.f2824b.add(activity);
    }

    void b(Activity activity) {
        this.f2824b.remove(activity);
    }
}
