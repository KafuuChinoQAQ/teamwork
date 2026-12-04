package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilterWord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1316b;
    private boolean c;
    private List<FilterWord> d;

    public String getId() {
        return this.f1315a;
    }

    public void setId(String str) {
        this.f1315a = str;
    }

    public String getName() {
        return this.f1316b;
    }

    public void setName(String str) {
        this.f1316b = str;
    }

    public boolean getIsSelected() {
        return this.c;
    }

    public void setIsSelected(boolean z) {
        this.c = z;
    }

    public List<FilterWord> getOptions() {
        return this.d;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add(filterWord);
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.f1315a) || TextUtils.isEmpty(this.f1316b)) ? false : true;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.d;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
