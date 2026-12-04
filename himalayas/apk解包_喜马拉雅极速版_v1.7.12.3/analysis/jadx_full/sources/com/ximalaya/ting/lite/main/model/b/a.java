package com.ximalaya.ting.lite.main.model.b;

import android.text.TextUtils;
import com.google.gson.a.c;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.lite.main.model.album.AlbumMInWoTing;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Serializable {

    @c("data")
    private C0315a data;

    @c("ret")
    private int ret;
    private String sourceJson;

    public C0315a getData() {
        return this.data;
    }

    public void setData(C0315a c0315a) {
        this.data = c0315a;
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public String getSourceJson() {
        return this.sourceJson;
    }

    public void setSourceJson(String str) {
        this.sourceJson = str;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.model.b.a$a, reason: collision with other inner class name */
    public static class C0315a {

        @c("activityEntrance")
        private C0316a activityEntrance;

        @c("albumResults")
        private List<b> albumResults;

        @c("hasMore")
        private boolean hasMore;

        @c("totalSize")
        private int totalSize;

        @c("upgradeDataStatus")
        private int upgradeDataStatus;

        public List<b> getAlbumResults() {
            return this.albumResults;
        }

        public boolean isHasMore() {
            return this.hasMore;
        }

        public void setHasMore(boolean z) {
            this.hasMore = z;
        }

        public int getTotalSize() {
            return this.totalSize;
        }

        public void setTotalSize(int i) {
            this.totalSize = i;
        }

        public C0316a getActivityEntrance() {
            return this.activityEntrance;
        }

        public List<Album> createAlbums() {
            ArrayList arrayList = new ArrayList();
            List<b> list = this.albumResults;
            if (list != null) {
                for (b bVar : list) {
                    if (bVar != null) {
                        AlbumMInWoTing albumMInWoTing = new AlbumMInWoTing();
                        albumMInWoTing.setId(bVar.getAlbumId());
                        albumMInWoTing.setCoverUrlMiddle(bVar.getAlbumCover());
                        albumMInWoTing.setAlbumTitle(bVar.getAlbumTitle());
                        albumMInWoTing.setDisplayDiscountedPrice(bVar.getDisplayDiscountedPrice());
                        albumMInWoTing.setDisplayPrice(bVar.getDisplayPrice());
                        albumMInWoTing.setDraft(bVar.isIsDraft());
                        albumMInWoTing.setIsPaid(bVar.isIsPaid());
                        albumMInWoTing.setUpdatedAt(bVar.getLastUpdateAt());
                        albumMInWoTing.setPriceTypeEnum(bVar.getPriceTypeEnum());
                        albumMInWoTing.setSerialState(bVar.getSerialState());
                        albumMInWoTing.setStatus(bVar.getStatus());
                        albumMInWoTing.setTimeline(String.valueOf(bVar.getTimeline()));
                        albumMInWoTing.setAuthorized(bVar.isAuthorized());
                        albumMInWoTing.setOfficialPublish(bVar.getContractStatus() == 1);
                        if (!TextUtils.isEmpty(bVar.getRecommendation())) {
                            albumMInWoTing.setRecommendation(bVar.getRecommendation());
                        }
                        albumMInWoTing.setFeatureLabelList(bVar.getFeatureLabelList());
                        albumMInWoTing.setActivityTag(bVar.getActivityTag());
                        albumMInWoTing.setVipFree(bVar.isVipFree);
                        albumMInWoTing.setVipFreeType(bVar.getVipFreeType());
                        Announcer announcer = new Announcer();
                        announcer.setAvatarUrl(bVar.getAvatar());
                        announcer.setNickname(bVar.getNickname());
                        albumMInWoTing.setAnnouncer(announcer);
                        com.ximalaya.ting.android.host.data.model.d.b bVar2 = new com.ximalaya.ting.android.host.data.model.d.b();
                        bVar2.setAlbumId(bVar.getAlbumId());
                        bVar2.setAlbumCover(bVar.getAlbumCover());
                        bVar2.setAlbumTitle(bVar.getAlbumTitle());
                        bVar2.setDynamicType(bVar.getDynamicType());
                        bVar2.setDisplayDiscountedPrice(bVar.getDisplayDiscountedPrice());
                        bVar2.setDisplayPrice(bVar.getDisplayPrice());
                        bVar2.setIsPaid(bVar.isIsPaid());
                        bVar2.setLastUpdateAt(bVar.getLastUpdateAt());
                        bVar2.setPriceTypeEnum(bVar.getPriceTypeEnum());
                        bVar2.setStatus(bVar.getStatus());
                        bVar2.setSerialState(bVar.getSerialState());
                        bVar2.setTop(bVar.isIsTop());
                        bVar2.setTimeline(String.valueOf(bVar.getTimeline()));
                        bVar2.setTrackId(bVar.getTrackId());
                        bVar2.setTrackTitle(bVar.getTrackTitle());
                        bVar2.setTrackType(bVar.getTrackType());
                        bVar2.setUid(bVar.getUid());
                        bVar2.setUnreadNum(bVar.getUnreadNum());
                        albumMInWoTing.setAttentionModel(bVar2);
                        albumMInWoTing.setShowDiscount(bVar.isShowDiscount());
                        albumMInWoTing.setTrackingCampInfo(bVar.trackingCampInfo);
                        arrayList.add(albumMInWoTing);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.model.b.a$a$b */
        public static class b {

            @c("activityTag")
            private String activityTag;

            @c("albumCover")
            private String albumCover;

            @c(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID)
            private int albumId;

            @c("albumTitle")
            private String albumTitle;

            @c(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED)
            private boolean authorized;

            @c("avatar")
            private String avatar;

            @c("contractStatus")
            private int contractStatus;

            @c("displayDiscountedPrice")
            private String displayDiscountedPrice;

            @c("displayPrice")
            private String displayPrice;

            @c("dynamicType")
            private int dynamicType;

            @c("trackSellingPoints")
            private List<Object> featureLabelList;

            @c("isDraft")
            private boolean isDraft;

            @c(com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID)
            private boolean isPaid;

            @c("isTop")
            private boolean isTop;

            @c("isVipFree")
            private boolean isVipFree;

            @c("lastUpdateAt")
            private long lastUpdateAt;

            @c("nickname")
            private String nickname;

            @c("priceTypeEnum")
            private int priceTypeEnum;

            @c("recommendation")
            private String recommendation;

            @c("serialState")
            private int serialState;

            @c("showDiscount")
            private boolean showDiscount;

            @c("status")
            private int status;

            @c("timeline")
            private double timeline;

            @c(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID)
            private int trackId;

            @c("trackTitle")
            private String trackTitle;

            @c("trackType")
            private int trackType;

            @c("trainingCampInfo")
            private AlbumMInWoTing.a trackingCampInfo;

            @c(Oauth2AccessToken.KEY_UID)
            private int uid;

            @c("unreadNum")
            private int unreadNum;

            @c("vipFreeType")
            private int vipFreeType;

            public String getAlbumCover() {
                return this.albumCover;
            }

            public void setAlbumCover(String str) {
                this.albumCover = str;
            }

            public int getAlbumId() {
                return this.albumId;
            }

            public void setAlbumId(int i) {
                this.albumId = i;
            }

            public String getAlbumTitle() {
                return this.albumTitle;
            }

            public void setAlbumTitle(String str) {
                this.albumTitle = str;
            }

            public String getAvatar() {
                return this.avatar;
            }

            public int getContractStatus() {
                return this.contractStatus;
            }

            public String getDisplayDiscountedPrice() {
                return this.displayDiscountedPrice;
            }

            public String getDisplayPrice() {
                return this.displayPrice;
            }

            public void setDisplayPrice(String str) {
                this.displayPrice = str;
            }

            public int getDynamicType() {
                return this.dynamicType;
            }

            public boolean isIsDraft() {
                return this.isDraft;
            }

            public boolean isIsPaid() {
                return this.isPaid;
            }

            public void setIsPaid(boolean z) {
                this.isPaid = z;
            }

            public boolean isIsTop() {
                return this.isTop;
            }

            public void setIsTop(boolean z) {
                this.isTop = z;
            }

            public long getLastUpdateAt() {
                return this.lastUpdateAt;
            }

            public String getNickname() {
                return this.nickname;
            }

            public void setNickname(String str) {
                this.nickname = str;
            }

            public int getPriceTypeEnum() {
                return this.priceTypeEnum;
            }

            public void setPriceTypeEnum(int i) {
                this.priceTypeEnum = i;
            }

            public int getSerialState() {
                return this.serialState;
            }

            public int getStatus() {
                return this.status;
            }

            public void setStatus(int i) {
                this.status = i;
            }

            public double getTimeline() {
                return this.timeline;
            }

            public int getTrackId() {
                return this.trackId;
            }

            public void setTrackId(int i) {
                this.trackId = i;
            }

            public String getTrackTitle() {
                return this.trackTitle;
            }

            public int getTrackType() {
                return this.trackType;
            }

            public void setTrackType(int i) {
                this.trackType = i;
            }

            public int getUid() {
                return this.uid;
            }

            public void setUid(int i) {
                this.uid = i;
            }

            public int getUnreadNum() {
                return this.unreadNum;
            }

            public boolean isShowDiscount() {
                return this.showDiscount;
            }

            public String getRecommendation() {
                return this.recommendation;
            }

            public boolean isAuthorized() {
                return this.authorized;
            }

            public List<Object> getFeatureLabelList() {
                return this.featureLabelList;
            }

            public String getActivityTag() {
                return this.activityTag;
            }

            public boolean isVipFree() {
                return this.isVipFree;
            }

            public int getVipFreeType() {
                return this.vipFreeType;
            }
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.model.b.a$a$a, reason: collision with other inner class name */
        public static class C0316a {

            @c("activityPicture")
            private String activityPicture;

            @c("activityTitle")
            private String activityTitle;

            @c("activityUrl")
            private String activityUrl;

            public String getActivityPicture() {
                return this.activityPicture;
            }

            public String getActivityTitle() {
                return this.activityTitle;
            }

            public String getActivityUrl() {
                return this.activityUrl;
            }
        }
    }
}
