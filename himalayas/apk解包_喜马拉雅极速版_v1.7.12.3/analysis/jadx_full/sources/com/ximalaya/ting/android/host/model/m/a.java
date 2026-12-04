package com.ximalaya.ting.android.host.model.m;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String bucketName;
    private List<b> imageList;
    private long updatedTime;
    private int count = 0;
    private boolean selected = false;

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public List<b> getImageList() {
        return this.imageList;
    }

    public void setImageList(List<b> list) {
        this.imageList = list;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public long getUpdatedTime() {
        return this.updatedTime;
    }

    public void setUpdatedTime(long j) {
        this.updatedTime = j;
    }
}
