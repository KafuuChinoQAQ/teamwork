package com.ximalaya.ting.lite.main.model.album;

import com.ximalaya.ting.android.host.model.album.AlbumM;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumMInWoTing extends AlbumM {
    private List<Object> featureLabelList;
    private boolean showDiscount;
    private a trackingCampInfo;

    public boolean isShowDiscount() {
        return this.showDiscount;
    }

    public void setShowDiscount(boolean z) {
        this.showDiscount = z;
    }

    public List<Object> getFeatureLabelList() {
        return this.featureLabelList;
    }

    public void setFeatureLabelList(List<Object> list) {
        this.featureLabelList = list;
    }

    public a getTrackingCampInfo() {
        return this.trackingCampInfo;
    }

    public void setTrackingCampInfo(a aVar) {
        this.trackingCampInfo = aVar;
    }

    public static class a {

        @com.google.gson.a.c("campGroupId")
        private long campGroupId;

        @com.google.gson.a.c("campUnreadNum")
        private int campUnreadNum;

        public long getCampGroupId() {
            return this.campGroupId;
        }

        public int getCampUnreadNum() {
            return this.campUnreadNum;
        }
    }
}
