package com.ximalaya.ting.android.firework.model;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public class Firework extends FireworkShowInfo {
    public long expireMilliseconds;
    public String httpCheckCallback;
    protected int id;
    public int jumpType;
    public String jumpUrl;
    protected String name;
    public long preDelayMilliseconds;
    public int prevFireworkId;
    public Resource resource;
    public long startAt;

    public static class Resource {
        public static final int RES_OFF_LINE = 2;
        public static final int RES_ON_LINE = 1;
        public String backgroundPictureMD5;
        public String backgroundPictureUrl;
        public String md5;
        public String previewPictureMD5;
        public String previewPictureUrl;
        public int type;
        public String url;
    }

    protected Firework(Parcel parcel) {
        super(parcel);
    }

    public void update(Firework firework) {
        this.contentType = firework.contentType;
        this.expireMilliseconds = firework.expireMilliseconds;
        this.httpCheckCallback = firework.httpCheckCallback;
        this.jumpUrl = firework.jumpUrl;
        this.jumpType = firework.jumpType;
        this.name = firework.name;
        this.resource = firework.resource;
        this.preDelayMilliseconds = firework.preDelayMilliseconds;
        this.prevFireworkId = firework.prevFireworkId;
        this.startAt = firework.startAt;
    }

    public boolean isHasShow() {
        return this.hasShow;
    }

    public static boolean isChanged() {
        return changed;
    }

    public static void setChanged(boolean z) {
        changed = z;
    }

    @Override // com.ximalaya.ting.android.firework.model.FireworkShowInfo
    public int getId() {
        return this.id;
    }

    @Override // com.ximalaya.ting.android.firework.model.FireworkShowInfo
    public String getName() {
        return this.name;
    }
}
