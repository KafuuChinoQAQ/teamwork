package com.ximalaya.ting.android.host.model.play;

import com.ximalaya.ting.android.host.model.ad.AnchorAlbumAd;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.host.model.album.v;
import com.ximalaya.ting.android.host.model.album.x;
import com.ximalaya.ting.android.host.model.album.y;
import com.ximalaya.ting.android.host.model.community.CommunityInfo;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.opensdk.model.album.Album;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.LastUpTrack;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public a albumInfo;
    public com.ximalaya.ting.android.host.model.album.j artistListInfo;
    public List<Object> backgroundMusicInfos;
    public g ebookInfo;
    public String musicLyricUrl;
    public i noCacheInfo = new i();
    public String recAlbumsPanelTitle;
    public n trackInfo;
    public p userInfo;

    @com.google.gson.a.c("vipResourceTrackBtns")
    public List<com.ximalaya.ting.android.host.model.play.e> vipResourceTrackBtns;

    @com.google.gson.a.c("vipResourceTrackPlayEndBtns")
    public List<com.ximalaya.ting.android.host.model.play.e> vipResourceTrackPlayEndBtns;

    @com.google.gson.a.c("vipResourceVipFirstContentBtn")
    public com.ximalaya.ting.android.host.model.play.e vipResourceVipFirstContentBtn;

    @com.google.gson.a.c("vipResourceVipFirstVoiceAlert")
    public com.ximalaya.ting.android.host.model.play.e vipResourceVipFirstVoiceAlert;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.model.play.c$c, reason: collision with other inner class name */
    public static class C0253c {
        public List<TrackM> associationTracksInfo;
        public boolean hasMore;
    }

    public static class d {
        public boolean hasWiretapped;
        public boolean isAlbumAuthorized;
        public boolean isTrackAuthorized;
    }

    public static class e {
        public ArrayList<Object> list;
        public int maxPageId;
        public int pageId;
        public int pageSize;
        public int totalCount;
    }

    public static class f {
        public Map<String, Long> albumPlays;
        public Map<String, Long> albumSubscribes;
        public Map<String, Long> albumTracks;
        public Map<String, Long> trackShareCounts;
    }

    public static class g {
        public long albumId;
        public String authorName;
        public long bookId;
        public String bookName;
        public String bookTip;
        public String bookWxCover;
        public String key;
        public String landingBtn;
        public String landingTitle;
        public String landingUrl;
        public String newChapterBtn;
        public String newChapterUrl;
    }

    public static class h {
        public k paidVoiceAlertTemplate;
    }

    public static class k {
        public int templateId;
        public String templateName;
        public String templateUrl;
    }

    public static class l {
        public List<Object> list;
        public int totalCount;
    }

    public static class m {
        public List<Object> list;
        public int totalCount;
    }

    public static class n {
        public long albumId;
        public String albumTitle;
        public int bulletSwitchType;
        public int categoryId;
        public String categoryName;
        public long channelId;
        public long chantBookId;
        public String chantBookUrl;
        public int comments;
        public String coverLarge;
        public String coverMiddle;
        public String coverSmall;
        public long createdAt;
        public String displayVipPrice;
        public long downloadAacSize;
        public String downloadAacUrl;
        public long downloadSize;
        public String downloadUrl;
        public int duration;
        public ArrayList<String> images;
        public String intro;
        public boolean isAntiLeech;
        public boolean isAuthorized;
        public boolean isDraft;
        public boolean isFree;
        public boolean isPaid;
        public boolean isPublic;
        public boolean isRichAudio;
        public boolean isVideo;
        public boolean isVipFree;
        public int likes;
        public String playPathAacv164;
        public String playPathAacv224;
        public String playPathHq;
        public int playSource;
        public String playUrl32;
        public String playUrl64;
        public int playtimes;
        public int priceTypeEnum;
        public int priceTypeId;
        public int processState;
        public long relatedId;
        public int ret;
        public int sampleDuration;
        public int shares;
        public String shortRichIntro;
        public int status;
        public String title;
        public long trackId;
        public int type;
        public long uid;
        public int userSource;
        public String videoCover;
        public int vipFreeType;
        public double vipPrice;

        @com.google.gson.a.c("vipFirstStatus")
        public int vipPriorListenStatus;
    }

    public static class p {
        public int albums;
        public int anchorGrade;
        public int answerCount;
        public String askAndAnswerBrief;
        public String askPrice;
        public int followers;
        public boolean isOpenAskAndAnswer;
        public boolean isVerified;
        public String nickname;
        public String personDescribe;
        public String personalSignature;
        public String ptitle;
        public String skilledTopic;
        public String smallLogo;
        public int tracks;
        public long uid;
        public int verifyType;
    }

    public static class q {
        public String text;
        public String url;
    }

    public static class o {
        public long markId;
        public int markTime;
        public long trackId;

        public o(long j, long j2, int i) {
            this.trackId = j;
            this.markId = j2;
            this.markTime = i;
        }
    }

    public static class a {
        public int ageLevel;
        public long albumId;
        public boolean canInviteListen;
        public boolean canShareAndStealListen;
        public long categoryId;
        public String categoryName;
        public String coverLarge;
        public String coverMiddle;
        public String coverOrigin;
        public String coverSmall;
        public String coverWebLarge;
        public long createdAt;
        public double discountedPrice;
        public String displayDiscountedPrice;
        public String displayPrice;
        public String displayVipPrice;
        public boolean hasNew;
        public String intro;
        public boolean isAlbumOpenGift;
        public boolean isAuthorized;
        public boolean isFavorite;
        public boolean isPaid;
        public boolean isVip;
        public boolean isVipFree;
        public k paidVoiceAlertTemplate;
        public long playTimes;
        public long playsCounts;
        public double price;
        public int priceTypeId;
        public int serialState;
        public int serializeStatus;
        public long shares;
        public int status;
        public String tags;
        public String title;
        public long tracks;
        public long uid;
        public long updatedAt;
        public int vipFreeType;
        public double vipPrice;

        public static Album toAlbumM(SubordinatedAlbum subordinatedAlbum) {
            AlbumM albumM = new AlbumM();
            albumM.setId(subordinatedAlbum.getAlbumId());
            albumM.setAlbumTitle(subordinatedAlbum.getAlbumTitle());
            albumM.setCoverUrlSmall(subordinatedAlbum.getCoverUrlSmall());
            albumM.setCoverUrlMiddle(subordinatedAlbum.getCoverUrlMiddle());
            albumM.setCoverUrlLarge(subordinatedAlbum.getCoverUrlLarge());
            albumM.setUpdatedAt(subordinatedAlbum.getUptoDateTime());
            return albumM;
        }

        public static Album toAlbumM(c cVar) {
            if (cVar == null) {
                return null;
            }
            a aVar = cVar.albumInfo;
            j otherInfo = cVar.noCacheInfo != null ? cVar.noCacheInfo.getOtherInfo() : null;
            AlbumM albumM = new AlbumM();
            albumM.setId(aVar.getIAlbumId());
            if (otherInfo != null) {
                albumM.setHasGetFavoriteStatus(true);
                albumM.setFavorite(otherInfo.isFavorite);
            }
            aVar.setIAlbumCollect(!aVar.isIAlbumCollect());
            albumM.setLastUptrackAt(aVar.getIAlbumLastUpdateAt() + "");
            albumM.setIncludeTrackCount((long) ((int) aVar.getIAlbumTrackCount()));
            albumM.setCoverUrlSmall(aVar.coverSmall);
            albumM.setCoverUrlMiddle(aVar.coverMiddle);
            albumM.setCoverWebLarge(aVar.coverWebLarge);
            albumM.setCoverOrigin(aVar.coverOrigin);
            albumM.setCoverUrlLarge(aVar.coverLarge);
            albumM.setLastUptrack(new LastUpTrack());
            albumM.setAnnouncer(new Announcer());
            if (cVar.userInfo != null) {
                albumM.getAnnouncer().setNickname(cVar.userInfo.nickname);
            }
            albumM.getLastUptrack().setUpdatedAt(aVar.getIAlbumLastUpdateAt());
            albumM.setAlbumTitle(aVar.getIAlbumTitle());
            albumM.setPriceTypeId(aVar.getPriceTypeId());
            albumM.setIsPaid(aVar.isPaid);
            albumM.setVip(aVar.isVip);
            return albumM;
        }

        public boolean isVipTrack() {
            return this.isVipFree || this.vipFreeType == 1;
        }

        public boolean isVipAlbum() {
            return this.isVipFree || this.vipFreeType == 1;
        }

        public int getPriceTypeId() {
            return this.priceTypeId;
        }

        public void setPriceTypeId(int i) {
            this.priceTypeId = i;
        }

        public long getIAlbumId() {
            return this.albumId;
        }

        public String getIAlbumTitle() {
            return this.title;
        }

        public String getIAlbumCoverUrl() {
            return this.coverSmall;
        }

        public String getIAlbumTag() {
            return this.tags;
        }

        public long getIAlbumLastUpdateAt() {
            return this.updatedAt;
        }

        public long getIAlbumPlayCount() {
            return this.playsCounts;
        }

        public long getIAlbumTrackCount() {
            return this.tracks;
        }

        public boolean isIAlbumCollect() {
            return this.isFavorite;
        }

        public void setIAlbumCollect(boolean z) {
            this.isFavorite = z;
        }

        public String getIIntro() {
            return this.intro;
        }

        public String getCoverMiddle() {
            return this.coverMiddle;
        }

        public void setCoverMiddle(String str) {
            this.coverMiddle = str;
        }

        public int getVipFreeType() {
            return this.vipFreeType;
        }
    }

    public static class j {
        public static final int ALLOW_COMMENT_TYPE_LEVEL_1 = 1;
        public static final int ALLOW_COMMENT_TYPE_LEVEL_2 = 2;
        public static final int ALLOW_COMMENT_TYPE_LEVEL_3 = 3;
        public static final String COMMENT_HINT_LEVEL_1 = "期待您的神评论";
        public static final String COMMENT_HINT_LEVEL_2 = "请先关注对方才能评论哦～";
        public static final String COMMENT_HINT_LEVEL_3 = "由于对方的设置，你不能评论哦";
        public int allowCommentType = 1;

        @Deprecated
        public String commentCloseTip;
        public Integer expireDays;
        public long followerNum;
        public int invitedOpenAskAndAnswerCount;

        @Deprecated
        public boolean isAllowComment;
        public boolean isAutoBuy;
        public boolean isAutoPlay;
        public boolean isFavorite;
        public boolean isFollowed;
        public boolean isInvitedOpenAskAndAnswerByUser;
        public boolean isLike;
        public boolean isNoCopyright;
        public int likeCount;
        public int renewDays;

        public static boolean canComment(int i) {
            return i == 1;
        }

        public String getCommentHint() {
            return getCommentHint(this.allowCommentType);
        }

        public static String getCommentHint(int i) {
            switch (i) {
                case 1:
                    return com.ximalaya.ting.android.host.util.c.er(false);
                case 2:
                    return COMMENT_HINT_LEVEL_2;
                case 3:
                    return COMMENT_HINT_LEVEL_3;
                default:
                    return "";
            }
        }
    }

    public static class b {
        public AnchorAlbumAd adInfo;
        public long albumId;
        public double albumScore;
        public int commentNum;
        public String coverMiddle;
        public String coverSmall;
        public double discountedPrice;
        public String displayDiscountedPrice;
        public String displayPrice;
        public String intro;
        public boolean isDraft;
        public boolean isPaid;
        public boolean isVipFree;
        public double price;
        public int priceTypeEnum;
        public int priceTypeId;
        public String priceUnit;
        public String recSrc;
        public String recTrack;
        public String title;
        public long tracks;
        public long uid;
        public long updatedAt;
        public int vipFreeType;

        public long getIAlbumPlayCount() {
            return 0L;
        }

        public String getIAlbumTag() {
            return null;
        }

        public void setIAlbumCollect(boolean z) {
        }

        public boolean isPaid() {
            return this.isPaid;
        }

        public long getIAlbumId() {
            return this.albumId;
        }

        public String getIAlbumTitle() {
            return this.title;
        }

        public String getIAlbumCoverUrl() {
            return this.coverSmall;
        }

        public long getIAlbumLastUpdateAt() {
            return this.updatedAt;
        }

        public long getIAlbumTrackCount() {
            return this.tracks;
        }

        public String getIIntro() {
            return this.intro;
        }

        public AlbumM conver() {
            AlbumM albumM = new AlbumM();
            albumM.setId(this.albumId);
            albumM.setAlbumTitle(this.title);
            albumM.setCoverUrlSmall(this.coverSmall);
            albumM.setCoverUrlMiddle(this.coverMiddle);
            albumM.setUpdatedAt(this.updatedAt);
            albumM.setIncludeTrackCount(this.tracks);
            Announcer announcer = new Announcer();
            announcer.setAnnouncerId(this.uid);
            albumM.setAnnouncer(announcer);
            albumM.setRecommentSrc(this.recSrc);
            albumM.setRecommendTrace(this.recTrack);
            albumM.setAlbumIntro(this.intro);
            albumM.setIsPaid(this.isPaid);
            albumM.setVipFreeType(this.vipFreeType);
            albumM.setVipFree(this.isVipFree);
            albumM.setScore(this.albumScore);
            albumM.setCommentsCounts(this.commentNum);
            albumM.setDiscountedPrice(this.discountedPrice);
            albumM.setPrice(this.price);
            albumM.setDisplayDiscountedPrice(this.displayDiscountedPrice);
            albumM.setDisplayPrice(this.displayPrice);
            albumM.setPriceTypeEnum(this.priceTypeEnum);
            albumM.setPriceTypeId(this.priceTypeId);
            albumM.setPriceUnit(this.priceUnit);
            albumM.setIsDraft(this.isDraft);
            albumM.setAdInfo(this.adInfo);
            return albumM;
        }
    }

    public class i {

        @com.google.gson.a.c("freeToPaidInfo")
        public com.ximalaya.ting.android.host.model.play.b albumFreeToPaidInfo;
        private List<v> albumTags;
        private com.ximalaya.ting.android.host.model.p.a answerOfQuestionsInfo;
        public b[] associationAlbumsInfo;
        public C0253c associationTracks;
        private d authorizeInfo;
        private e commentInfo;
        public CommunityInfo communityInfo;
        private f countInfo;
        private l giftSponsorUsersInfo;
        private m giftTopUsersInfo;
        private com.ximalaya.ting.android.host.model.k.a groupInfo;

        @com.google.gson.a.c("albumInfo")
        public h noCacheAlbumInfo;
        private j otherInfo;
        public String recAlbumsPanelTitle;

        @com.google.gson.a.c("albumUnlockInfo")
        public com.ximalaya.ting.android.host.model.play.d shareToFreeListenInfo;
        public List<o> trackMarks;
        private m userGiftTopUsersInfo;

        @com.google.gson.a.c("vipCheckInActivityInfo")
        public x vipCheckInActivityInfo;

        @com.google.gson.a.c("vipFirstResourceBtns")
        public List<Object> vipPriorListenBtnRes;

        @com.google.gson.a.c("vipFirstText")
        public y vipPriorListenRes;
        public q[] vipResourceBtns;

        public i() {
        }

        public e getCommentInfo() {
            return this.commentInfo;
        }

        public m getUserGiftTopUsersInfo() {
            return this.userGiftTopUsersInfo;
        }

        public void setUserGiftTopUsersInfo(m mVar) {
            this.userGiftTopUsersInfo = mVar;
        }

        public void setCommentInfo(e eVar) {
            this.commentInfo = eVar;
        }

        public j getOtherInfo() {
            return this.otherInfo;
        }

        public void setOtherInfo(j jVar) {
            this.otherInfo = jVar;
        }

        public f getCountInfo() {
            return this.countInfo;
        }

        public void setCountInfo(f fVar) {
            this.countInfo = fVar;
        }

        public d getAuthorizeInfo() {
            return this.authorizeInfo;
        }

        public void setAuthorizeInfo(d dVar) {
            this.authorizeInfo = dVar;
        }

        public com.ximalaya.ting.android.host.model.k.a getGroupInfo() {
            return this.groupInfo;
        }

        public void setGroupInfo(com.ximalaya.ting.android.host.model.k.a aVar) {
            this.groupInfo = aVar;
        }

        public m getGiftTopUsersInfo() {
            return this.giftTopUsersInfo;
        }

        public void setGiftTopUsersInfo(m mVar) {
            this.giftTopUsersInfo = mVar;
        }

        public l getGiftSponsorUsersInfo() {
            return this.giftSponsorUsersInfo;
        }

        public void setGiftSponsorUsersInfo(l lVar) {
            this.giftSponsorUsersInfo = lVar;
        }

        public com.ximalaya.ting.android.host.model.p.a getAnswerOfQuestionsInfo() {
            return this.answerOfQuestionsInfo;
        }

        public void setAnswerOfQuestionsInfo(com.ximalaya.ting.android.host.model.p.a aVar) {
            this.answerOfQuestionsInfo = aVar;
        }

        public List<v> getAlbumTags() {
            return this.albumTags;
        }

        public void setAlbumTags(List<v> list) {
            this.albumTags = list;
        }
    }

    public static TrackM trackInfo2TrackM(c cVar) {
        n nVar;
        if (cVar == null || (nVar = cVar.trackInfo) == null) {
            return null;
        }
        TrackM trackM = new TrackM();
        trackM.setKind("track");
        trackM.setPlaySource(nVar.playSource);
        trackM.setChannelId(nVar.channelId);
        trackM.setType(nVar.type);
        trackM.setDataId(nVar.trackId);
        trackM.setFavoriteCount(nVar.likes);
        i iVar = cVar.noCacheInfo;
        if (iVar != null && iVar.otherInfo != null) {
            trackM.setHasCopyRight(!cVar.noCacheInfo.otherInfo.isNoCopyright);
        }
        SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
        subordinatedAlbum.setAlbumId(nVar.albumId);
        subordinatedAlbum.setAlbumTitle(nVar.albumTitle);
        trackM.setAlbum(subordinatedAlbum);
        Announcer announcer = new Announcer();
        announcer.setAnnouncerId(nVar.uid);
        p pVar = cVar.userInfo;
        if (pVar != null) {
            announcer.setNickname(pVar.nickname);
            announcer.setAvatarUrl(cVar.userInfo.smallLogo);
        }
        trackM.setAnnouncer(announcer);
        trackM.setUid(nVar.uid);
        trackM.setCoverUrlSmall(nVar.coverSmall);
        trackM.setCoverUrlMiddle(nVar.coverMiddle);
        trackM.setCoverUrlLarge(nVar.coverLarge);
        trackM.setVideoCover(nVar.videoCover);
        trackM.setDownloadSize(nVar.downloadSize);
        trackM.setDownloadAacSize(nVar.downloadAacSize);
        trackM.setDownloadAacUrl(nVar.downloadAacUrl);
        trackM.setDownloadUrl(nVar.downloadUrl);
        trackM.setTrackTitle(nVar.title);
        trackM.setCreatedAt(nVar.createdAt);
        trackM.setDuration(nVar.duration);
        trackM.setPriceTypeEnum(nVar.priceTypeEnum);
        trackM.setPaid(nVar.isPaid);
        trackM.setFree(nVar.isFree);
        trackM.setAuthorized(nVar.isAuthorized);
        trackM.setAntiLeech(nVar.isAntiLeech);
        trackM.setVipFree(nVar.isVipFree);
        trackM.setCategoryName(nVar.categoryName);
        trackM.setTrackIntro(nVar.intro);
        trackM.setDraft(nVar.isDraft);
        trackM.setPublic(nVar.isPublic);
        trackM.setRichAudio(nVar.isRichAudio);
        trackM.setVideo(nVar.isVideo);
        trackM.setPlayUrl64M4a(nVar.playPathAacv164);
        trackM.setPlayUrl24M4a(nVar.playPathAacv224);
        trackM.setPlayUrl32(nVar.playUrl32);
        trackM.setPlayUrl64(nVar.playUrl64);
        trackM.setPlayPathHq(nVar.playPathHq);
        trackM.setPlayCount(nVar.playtimes);
        trackM.setPriceTypeId(nVar.priceTypeId);
        trackM.setProcessState(nVar.processState);
        trackM.setSampleDuration(nVar.sampleDuration);
        trackM.setSharesCounts(nVar.shares);
        trackM.setShortRichIntro(nVar.shortRichIntro);
        trackM.setVipPriorListenStatus(nVar.vipPriorListenStatus);
        trackM.setCommentCount(nVar.comments);
        trackM.setVipPrice(nVar.vipPrice);
        trackM.setDisplayVipPrice(nVar.displayVipPrice);
        trackM.setFavoriteCount(nVar.likes);
        a aVar = cVar.albumInfo;
        if (aVar != null) {
            trackM.setAgeLevel(aVar.ageLevel);
            trackM.setVipFreeType(cVar.albumInfo.vipFreeType);
        }
        return trackM;
    }
}
