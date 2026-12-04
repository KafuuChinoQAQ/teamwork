package com.ximalaya.ting.lite.main.base.adapter.mulitviewtype;

/* JADX INFO: loaded from: classes2.dex */
public class c<Model> {
    public int dataType;
    private boolean mCurrentAdStatue;
    public Model object;
    public Object tag;
    public int viewType;

    public c(Model model, int i) {
        this.dataType = -1;
        this.object = model;
        this.viewType = i;
    }

    public c(Model model, int i, int i2) {
        this.dataType = -1;
        this.object = model;
        this.dataType = i2;
        this.viewType = i;
    }

    public Model getObject() {
        return this.object;
    }

    public void setObject(Model model) {
        this.object = model;
    }

    public Object getTag() {
        return this.tag;
    }

    public void setTag(Object obj) {
        this.tag = obj;
    }

    public int getViewType() {
        return this.viewType;
    }

    public int getDataType() {
        return this.dataType;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public boolean isCurrentAdStatue() {
        return this.mCurrentAdStatue;
    }

    public void setCurrentAdStatue(boolean z) {
        this.mCurrentAdStatue = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return getObject() == cVar.getObject() && getTag() == cVar.getTag() && getDataType() == getDataType() && getViewType() == getViewType();
    }
}
