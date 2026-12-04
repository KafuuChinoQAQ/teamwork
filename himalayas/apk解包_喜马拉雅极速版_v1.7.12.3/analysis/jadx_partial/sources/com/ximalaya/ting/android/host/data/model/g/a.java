package com.ximalaya.ting.android.host.data.model.g;

import com.coloros.mcssdk.mode.Message;
import com.google.gson.a.c;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.model.album.AlbumM;
import com.ximalaya.ting.android.opensdk.model.album.Announcer;
import com.ximalaya.ting.android.opensdk.model.album.SubordinatedAlbum;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int ALBUM = 1;
    public static final int SOUND = 2;

    @c("list")
    private List<C0203a> list;

    @c("info")
    private b subjectInfo;

    public class b {

        @c("contentType")
        private String contentType;

        @c("coverPathBig")
        private String coverPathBig;

        @c("intro")
        private String intro;

        @c("nickname")
        private String nickName;

        @c("personalSignature")
        private String personalSignature;

        @c("smallLogo")
        private String smallLogo;

        @c("specialId")
        private int specialId;

        @c(Message.TITLE)
        private String title;

        @c(Oauth2AccessToken.KEY_UID)
        private long uid;

        public b() {
        }

        public String getContentType() {
            return this.contentType;
        }

        public void setContentType(String str) {
            this.contentType = str;
        }

        public String getCoverPathBig() {
            return this.coverPathBig;
        }

        public void setCoverPathBig(String str) {
            this.coverPathBig = str;
        }

        public String getIntro() {
            return this.intro;
        }

        public void setIntro(String str) {
            this.intro = str;
        }

        public String getNickName() {
            return this.nickName;
        }

        public void setNickName(String str) {
            this.nickName = str;
        }

        public String getSmallLogo() {
            return this.smallLogo;
        }

        public void setSmallLogo(String str) {
            this.smallLogo = str;
        }

        public int getSpecialId() {
            return this.specialId;
        }

        public void setSpecialId(int i) {
            this.specialId = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public long getUid() {
            return this.uid;
        }

        public void setUid(long j) {
            this.uid = j;
        }

        public String getPersonalSignature() {
            return this.personalSignature;
        }

        public void setPersonalSignature(String str) {
            this.personalSignature = str;
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.data.model.g.a$a, reason: collision with other inner class name */
    public class C0203a {

        @c("albumCoverUrl290")
        private String albumCoverUrl290;
        private long albumId;
        private int commentsCount;
        private int commentsCounts;

        @c("coverSmall")
        private String coverSmall;

        @c("createdAt")
        private long createdAt;
        private BigDecimal discountedPrice;
        private String displayDiscountedPrice;
        private String displayPrice;

        @c("duration")
        private long duration;

        @c("favoritesCounts")
        private int favoritesCounts;

        @c("id")
        private long id;

        @c("intro")
        private String intro;
        private boolean isAuthorized;

        @c("isFinished")
        private int isFinished;
        private boolean isFree;
        private boolean isPaid;

        @c("lastUptrackAt")
        private long lastUptrackAt;

        @c("nickname")
        private String nickname;

        @c("playPath32")
        private String playPath32;

        @c("playPath64")
        private String playPath64;

        @c("playsCounts")
        private long playsCounts;
        private BigDecimal price;
        private int priceTypeEnum;
        private int priceTypeId;
        public String priceUnit;
        private int sampleDuration;
        private double score;

        @c("serialState")
        private int serialState;

        @c("sharesCounts")
        private int sharesCounts;

        @c(Message.TITLE)
        private String title;
        private long trackId;

        @c("tracksCounts")
        private int tracksCounts;

        @c(Oauth2AccessToken.KEY_UID)
        private long uid;

        public C0203a() {
        }

        public int getCommentsCounts() {
            int i = this.commentsCounts;
            return i == 0 ? this.commentsCount : i;
        }

        public void setCommentsCounts(int i) {
            this.commentsCounts = i;
        }

        public void setCommentsCount(int i) {
            this.commentsCount = i;
        }

        public String getCoverSmall() {
            return this.coverSmall;
        }

        public void setCoverSmall(String str) {
            this.coverSmall = str;
        }

        public long getCreatedAt() {
            return this.createdAt;
        }

        public void setCreatedAt(long j) {
            this.createdAt = j;
        }

        public long getDuration() {
            return this.duration;
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public int getFavoritesCounts() {
            return this.favoritesCounts;
        }

        public void setFavoritesCounts(int i) {
            this.favoritesCounts = i;
        }

        public long getId() {
            return this.id;
        }

        public void setId(long j) {
            this.id = j;
        }

        public String getNickname() {
            return this.nickname;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public String getPlayPath32() {
            return this.playPath32;
        }

        public void setPlayPath32(String str) {
            this.playPath32 = str;
        }

        public String getPlayPath64() {
            return this.playPath64;
        }

        public void setPlayPath64(String str) {
            this.playPath64 = str;
        }

        public long getPlaysCounts() {
            return this.playsCounts;
        }

        public void setPlaysCounts(long j) {
            this.playsCounts = j;
        }

        public int getSharesCounts() {
            return this.sharesCounts;
        }

        public void setSharesCounts(int i) {
            this.sharesCounts = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public long getUid() {
            return this.uid;
        }

        public void setUid(long j) {
            this.uid = j;
        }

        public String getAlbumCoverUrl290() {
            return this.albumCoverUrl290;
        }

        public void setAlbumCoverUrl290(String str) {
            this.albumCoverUrl290 = str;
        }

        public String getIntro() {
            return this.intro;
        }

        public void setIntro(String str) {
            this.intro = str;
        }

        public int getIsFinished() {
            return this.isFinished;
        }

        public void setIsFinished(int i) {
            this.isFinished = i;
        }

        public long getLastUptrackAt() {
            return this.lastUptrackAt;
        }

        public void setLastUptrackAt(long j) {
            this.lastUptrackAt = j;
        }

        public int getSerialState() {
            return this.serialState;
        }

        public void setSerialState(int i) {
            this.serialState = i;
        }

        public int getTracksCounts() {
            return this.tracksCounts;
        }

        public void setTracksCounts(int i) {
            this.tracksCounts = i;
        }

        public AlbumM getAlbum() {
            AlbumM albumM = new AlbumM();
            albumM.setId(this.id);
            albumM.setPlayCount(this.playsCounts);
            albumM.setAlbumTitle(this.title);
            albumM.setCoverUrlSmall(this.albumCoverUrl290);
            albumM.setAlbumIntro(this.intro);
            albumM.setIsFinished(this.isFinished);
            albumM.setIncludeTrackCount(this.tracksCounts);
            albumM.setIsPaid(this.isPaid);
            albumM.setPriceTypeId(this.priceTypeId);
            BigDecimal bigDecimal = this.price;
            albumM.setPrice(bigDecimal != null ? bigDecimal.doubleValue() : 0.0d);
            BigDecimal bigDecimal2 = this.discountedPrice;
            albumM.setDiscountedPrice(bigDecimal2 != null ? bigDecimal2.doubleValue() : 0.0d);
            albumM.setPriceTypeEnum(this.priceTypeEnum);
            albumM.setDisplayPrice(this.displayPrice);
            albumM.setDisplayDiscountedPrice(this.displayDiscountedPrice);
            albumM.setScore(this.score);
            albumM.setCommentsCounts(getCommentsCounts());
            albumM.setPriceUnit(this.priceUnit);
            return albumM;
        }

        public Track getTrack() {
            Track track = new Track();
            track.setKind("track");
            track.setDataId(this.id);
            track.setPlayCount((int) this.playsCounts);
            track.setTrackTitle(this.title);
            track.setCommentCount(this.commentsCounts);
            setCoverSmall(this.coverSmall);
            track.setCoverUrlLarge(this.coverSmall);
            track.setCoverUrlMiddle(this.coverSmall);
            track.setCoverUrlSmall(this.coverSmall);
            SubordinatedAlbum subordinatedAlbum = new SubordinatedAlbum();
            subordinatedAlbum.setAlbumId(this.albumId);
            track.setAlbum(subordinatedAlbum);
            track.setCreatedAt(this.createdAt);
            track.setDuration((int) this.duration);
            track.setFavoriteCount(this.favoritesCounts);
            Announcer announcer = new Announcer();
            announcer.setAnnouncerId(this.uid);
            announcer.setNickname(this.nickname);
            track.setAnnouncer(announcer);
            track.setPlayUrl32(this.playPath32);
            track.setPlayUrl64(this.playPath64);
            track.setAuthorized(this.isAuthorized);
            track.setPaid(this.isPaid);
            track.setPriceTypeId(this.priceTypeId);
            BigDecimal bigDecimal = this.price;
            track.setPrice(bigDecimal != null ? bigDecimal.doubleValue() : 0.0d);
            BigDecimal bigDecimal2 = this.discountedPrice;
            track.setDiscountedPrice(bigDecimal2 != null ? bigDecimal2.doubleValue() : 0.0d);
            track.setPriceTypeEnum(this.priceTypeEnum);
            track.setFree(this.isFree);
            track.setSampleDuration(this.sampleDuration);
            return track;
        }
    }

    public b getSubjectInfo() {
        return this.subjectInfo;
    }

    public void setSubjectInfo(b bVar) {
        this.subjectInfo = bVar;
    }

    public List<C0203a> getList() {
        return this.list;
    }

    public List<Track> getTrackList() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0203a> it = this.list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getTrack());
        }
        return arrayList;
    }

    public List<AlbumM> getAlbumList() {
        ArrayList arrayList = new ArrayList();
        List<C0203a> list = this.list;
        if (list != null) {
            Iterator<C0203a> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getAlbum());
            }
        }
        return arrayList;
    }

    public void setList(List<C0203a> list) {
        this.list = list;
    }
}
