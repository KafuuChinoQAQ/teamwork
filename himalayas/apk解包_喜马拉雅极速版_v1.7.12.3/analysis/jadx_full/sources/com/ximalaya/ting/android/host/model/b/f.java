package com.ximalaya.ting.android.host.model.b;

import com.ximalaya.ting.android.host.model.album.u;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f extends m {
    private int albumNewCommentCount;
    private String albumRecommentIndex;
    private int albums;
    private com.ximalaya.ting.android.host.model.b.a anchorAdInfo;
    private int anchorGrade;
    private int anchorIncreasedRank;
    private com.ximalaya.ting.android.host.model.d.b anchorInfo;

    @com.google.gson.a.c("anchorManualInfo")
    private com.ximalaya.ting.android.host.model.d.c anchorManualInfo;

    @com.google.gson.a.c("anchorPromotionInfo")
    private com.ximalaya.ting.android.host.model.d.d anchorPromotionInfo;
    private int anchorScore;
    private c anchorStoreInfo;
    private a anchorTagInfo;
    private com.ximalaya.ting.android.host.model.d.e anchorUpgradeInfo;

    @com.google.gson.a.c("anchorValueInfo")
    private com.ximalaya.ting.android.host.model.d.f anchorValueInfo;
    private com.ximalaya.ting.android.host.model.p.a answerOfQuestionInfo;
    private int answeredCount;
    private String askAndAnswerAccumulatedIncome;
    private String askAndAnswerBrief;
    private double askPrice;
    private com.ximalaya.ting.android.host.model.k.b commonGroups;

    @com.google.gson.a.c("communityInfo")
    private e communityForMySpace;

    @com.google.gson.a.c("communityInfos")
    private List<e> communityInfoList;

    @com.google.gson.a.c("creditInfo")
    private b creditInfo;

    @com.google.gson.a.c("creditScore")
    private int creditScore;
    private double currentMonthTotalIncome;

    @com.google.gson.a.c("eBookcaseInfo")
    private d eBookcaseInfo;
    private int events;
    private String fansClubUrl;
    private boolean favoriteAlbumIsUpdate;
    private int favorites;
    private int followingTags;
    private int followings;

    @com.google.gson.a.c("gameSubscribeInfo")
    private i gameModel;
    private com.ximalaya.ting.android.host.model.play.c.l giftTopUser;
    private int groupCount;
    private boolean hasAlbumCommentPannel;
    private boolean hasLive;
    private boolean hasPwd;

    @Deprecated
    private boolean ifShowAskAndAnswerBubble;
    private boolean ifShowBubble;
    private int incomeIdentifier;

    @com.google.gson.a.c("newerListenRewardActivityInfo")
    private j inviteNewModel;
    private boolean isInUserGradeBlacklist;
    private boolean isOpenAskAndAnswer;
    private boolean isStar;
    private int lastDayPlayedNum;
    private int lastDaySharedNum;
    private int lastDaySubcribed;
    private int leters;
    private long listeningDuration = -2;
    private com.ximalaya.ting.android.host.model.live.a liveNobleInfo;
    private long livingCount;
    private int messages;

    @com.google.gson.a.c("microLessonInfo")
    private h microLessonInfo;
    private boolean mobileLoginable;
    private boolean musician;

    @com.google.gson.a.c("newComments")
    private int newComments;
    private int newThirdRegisters;

    @com.google.gson.a.c("newTingComments")
    private int newTingComments;

    @com.google.gson.a.c("newTingPraises")
    private int newTingPraises;
    private int newUpdatedAlbums;
    private int newZoneCommentCount;
    private int noReadFollowers;
    private long overCount;
    private String personalSignature;
    private com.ximalaya.ting.android.host.model.a.a photoAlbum;

    @com.google.gson.a.c("promotionIncomeInfo")
    private com.ximalaya.ting.android.host.model.d.g promotionIncomeInfo;
    private String ptitle;
    private int rankOfDaily;
    private int rankOfDifference;
    private int refundCount;
    private long registerTime;

    @com.google.gson.a.c("checkInRemindInfo")
    private l signInEntry;
    private String skilledTopic;
    private int stateInfoIdentifier;
    private u subscribeInfo;
    private String titleTip;
    private double totalIncome;
    private long totalPlayedNum;
    private int totalSharedNum;
    private int totalSubcribed;
    private int userGrade;
    private List<String> userInterestTags;
    private String userTitle;
    private int vipAvailableDays;
    private long vipExpireTime;
    private n vipResourceInfo;
    private int vipStatus;
    private String vipTip;
    private String vipUrl;
    private long waittingCount;

    public class a {
        public List<Object> anchorTagItems;

        public a() {
        }
    }

    public boolean isHasPwd() {
        return this.hasPwd;
    }

    public com.ximalaya.ting.android.host.model.a.a getPhotoAlbum() {
        return this.photoAlbum;
    }

    public void setPhotoAlbum(com.ximalaya.ting.android.host.model.a.a aVar) {
        this.photoAlbum = aVar;
    }

    public d geteBookcaseInfo() {
        return this.eBookcaseInfo;
    }

    public void seteBookcaseInfo(d dVar) {
        this.eBookcaseInfo = dVar;
    }

    public long getLivingCount() {
        return this.livingCount;
    }

    public void setLivingCount(long j) {
        this.livingCount = j;
    }

    public long getWaittingCount() {
        return this.waittingCount;
    }

    public void setWaittingCount(long j) {
        this.waittingCount = j;
    }

    public long getOverCount() {
        return this.overCount;
    }

    public void setOverCount(long j) {
        this.overCount = j;
    }

    public int getFollowings() {
        return this.followings;
    }

    public void setFollowings(int i) {
        this.followings = i;
    }

    public int getEvents() {
        return this.events;
    }

    public void setEvents(int i) {
        this.events = i;
    }

    public int getGroupCount() {
        return this.groupCount;
    }

    public void setGroupCount(int i) {
        this.groupCount = i;
    }

    public int getFollowingTags() {
        return this.followingTags;
    }

    public void setFollowingTags(int i) {
        this.followingTags = i;
    }

    public int getFavorites() {
        return this.favorites;
    }

    public void setFavorites(int i) {
        this.favorites = i;
    }

    public int getRefundCount() {
        return this.refundCount;
    }

    public void setRefundCount(int i) {
        this.refundCount = i;
    }

    public int getNoReadFollowers() {
        return this.noReadFollowers;
    }

    public void setNoReadFollowers(int i) {
        this.noReadFollowers = i;
    }

    public int getLeters() {
        return this.leters;
    }

    public void setLeters(int i) {
        this.leters = i;
    }

    public int getVipAvailableDays() {
        return this.vipAvailableDays;
    }

    public void setVipAvailableDays(int i) {
        this.vipAvailableDays = i;
    }

    public int getAlbums() {
        return this.albums;
    }

    public void setAlbums(int i) {
        this.albums = i;
    }

    public int getNewThirdRegisters() {
        return this.newThirdRegisters;
    }

    public void setNewThirdRegisters(int i) {
        this.newThirdRegisters = i;
    }

    public int getNewUpdatedAlbums() {
        return this.newUpdatedAlbums;
    }

    public void setNewUpdatedAlbums(int i) {
        this.newUpdatedAlbums = i;
    }

    public boolean isFavoriteAlbumIsUpdate() {
        return this.favoriteAlbumIsUpdate;
    }

    public void setFavoriteAlbumIsUpdate(boolean z) {
        this.favoriteAlbumIsUpdate = z;
    }

    public String getVipUrl() {
        return this.vipUrl;
    }

    public void setVipUrl(String str) {
        this.vipUrl = str;
    }

    public String getPersonalSignature() {
        return this.personalSignature;
    }

    public void setPersonalSignature(String str) {
        this.personalSignature = str;
    }

    public String getPtitle() {
        return this.ptitle;
    }

    public void setPtitle(String str) {
        this.ptitle = str;
    }

    public String getTitleTip() {
        return this.titleTip;
    }

    public void setTitleTip(String str) {
        this.titleTip = str;
    }

    public boolean isHasLive() {
        return this.hasLive;
    }

    public void setHasLive(boolean z) {
        this.hasLive = z;
    }

    public int getNewZoneCommentCount() {
        return this.newZoneCommentCount;
    }

    public void setNewZoneCommentCount(int i) {
        this.newZoneCommentCount = i;
    }

    public int getLastDayPlayedNum() {
        return this.lastDayPlayedNum;
    }

    public void setLastDayPlayedNum(int i) {
        this.lastDayPlayedNum = i;
    }

    public double getCurrentMonthTotalIncome() {
        return this.currentMonthTotalIncome;
    }

    public void setCurrentMonthTotalIncome(double d) {
        this.currentMonthTotalIncome = d;
    }

    public int getMessages() {
        return this.messages;
    }

    public void setMessages(int i) {
        this.messages = i;
    }

    public int getTotalSubcribed() {
        return this.totalSubcribed;
    }

    public void setTotalSubcribed(int i) {
        this.totalSubcribed = i;
    }

    public int getLastDaySubcribed() {
        return this.lastDaySubcribed;
    }

    public void setLastDaySubcribed(int i) {
        this.lastDaySubcribed = i;
    }

    public long getVipExpireTime() {
        return this.vipExpireTime;
    }

    public void setVipExpireTime(long j) {
        this.vipExpireTime = j;
    }

    public long getRegisterTime() {
        return this.registerTime;
    }

    public void setRegisterTime(long j) {
        this.registerTime = j;
    }

    public int getIncomeIdentifier() {
        return this.incomeIdentifier;
    }

    public void setIncomeIdentifier(int i) {
        this.incomeIdentifier = i;
    }

    public int getStateInfoIdentifier() {
        return this.stateInfoIdentifier;
    }

    public void setStateInfoIdentifier(int i) {
        this.stateInfoIdentifier = i;
    }

    public double getTotalIncome() {
        return this.totalIncome;
    }

    public void setTotalIncome(double d) {
        this.totalIncome = d;
    }

    public String getAlbumRecommentIndex() {
        return this.albumRecommentIndex;
    }

    public void setAlbumRecommentIndex(String str) {
        this.albumRecommentIndex = str;
    }

    public long getTotalPlayedNum() {
        return this.totalPlayedNum;
    }

    public void setTotalPlayedNum(long j) {
        this.totalPlayedNum = j;
    }

    public boolean isIfShowBubble() {
        return this.ifShowBubble;
    }

    public void setIfShowBubble(boolean z) {
        this.ifShowBubble = z;
    }

    @Deprecated
    public boolean isIfShowAskAndAnswerBubble() {
        return this.ifShowAskAndAnswerBubble;
    }

    public void setIfShowAskAndAnswerBubble(boolean z) {
        this.ifShowAskAndAnswerBubble = z;
    }

    public int getAnsweredCount() {
        return this.answeredCount;
    }

    public void setAnsweredCount(int i) {
        this.answeredCount = i;
    }

    public String getAskAndAnswerAccumulatedIncome() {
        return this.askAndAnswerAccumulatedIncome;
    }

    public void setAskAndAnswerAccumulatedIncome(String str) {
        this.askAndAnswerAccumulatedIncome = str;
    }

    public boolean isMusician() {
        return this.musician;
    }

    public void setMusician(boolean z) {
        this.musician = z;
    }

    public int getAlbumNewCommentCount() {
        return this.albumNewCommentCount;
    }

    public void setAlbumNewCommentCount(int i) {
        this.albumNewCommentCount = i;
    }

    public boolean hasAlbumCommentPannel() {
        return this.hasAlbumCommentPannel;
    }

    public void setHasAlbumCommentPannel(boolean z) {
        this.hasAlbumCommentPannel = z;
    }

    public com.ximalaya.ting.android.host.model.k.b getCommonGroups() {
        return this.commonGroups;
    }

    public void setCommonGroups(com.ximalaya.ting.android.host.model.k.b bVar) {
        this.commonGroups = bVar;
    }

    public com.ximalaya.ting.android.host.model.p.a getAnswerOfQuestionInfo() {
        return this.answerOfQuestionInfo;
    }

    public void setAnswerOfQuestionInfo(com.ximalaya.ting.android.host.model.p.a aVar) {
        this.answerOfQuestionInfo = aVar;
    }

    public com.ximalaya.ting.android.host.model.play.c.l getGiftTopUser() {
        return this.giftTopUser;
    }

    public void setGiftTopUser(com.ximalaya.ting.android.host.model.play.c.l lVar) {
        this.giftTopUser = lVar;
    }

    public boolean isOpenAskAndAnswer() {
        return this.isOpenAskAndAnswer;
    }

    public void setOpenAskAndAnswer(boolean z) {
        this.isOpenAskAndAnswer = z;
    }

    public String getAskAndAnswerBrief() {
        return this.askAndAnswerBrief;
    }

    public void setAskAndAnswerBrief(String str) {
        this.askAndAnswerBrief = str;
    }

    public String getSkilledTopic() {
        return this.skilledTopic;
    }

    public void setSkilledTopic(String str) {
        this.skilledTopic = str;
    }

    public double getAskPrice() {
        return this.askPrice;
    }

    public void setAskPrice(double d) {
        this.askPrice = d;
    }

    public int getRankOfDaily() {
        return this.rankOfDaily;
    }

    public void setRankOfDaily(int i) {
        this.rankOfDaily = i;
    }

    public int getRankOfDifference() {
        return this.rankOfDifference;
    }

    public void setRankOfDifference(int i) {
        this.rankOfDifference = i;
    }

    public u getSubscribeInfo() {
        return this.subscribeInfo;
    }

    public void setSubscribeInfo(u uVar) {
        this.subscribeInfo = uVar;
    }

    public int getVipStatus() {
        return this.vipStatus;
    }

    public void setVipStatus(int i) {
        this.vipStatus = i;
    }

    public String getVipTip() {
        return this.vipTip;
    }

    public boolean isMobileLoginable() {
        return this.mobileLoginable;
    }

    public void setMobileLoginable(boolean z) {
        this.mobileLoginable = z;
    }

    public void setVipTip(String str) {
        this.vipTip = str;
    }

    public List<String> getUserInterestTags() {
        return this.userInterestTags;
    }

    public void setUserInterestTags(List<String> list) {
        this.userInterestTags = list;
    }

    public int getAnchorGrade() {
        return this.anchorGrade;
    }

    public void setAnchorGrade(int i) {
        this.anchorGrade = i;
    }

    public int getAnchorScore() {
        return this.anchorScore;
    }

    public void setAnchorScore(int i) {
        this.anchorScore = i;
    }

    public int getUserGrade() {
        return this.userGrade;
    }

    public void setUserGrade(int i) {
        this.userGrade = i;
    }

    public String getUserTitle() {
        return this.userTitle;
    }

    public void setUserTitle(String str) {
        this.userTitle = str;
    }

    public long getListeningDuration() {
        return this.listeningDuration;
    }

    public void setListeningDuration(long j) {
        this.listeningDuration = j;
    }

    public boolean isInUserGradeBlacklist() {
        return this.isInUserGradeBlacklist;
    }

    public void setInUserGradeBlacklist(boolean z) {
        this.isInUserGradeBlacklist = z;
    }

    public i getGameModel() {
        return this.gameModel;
    }

    public l getSignInEntry() {
        return this.signInEntry;
    }

    public int getNewComments() {
        return this.newComments;
    }

    public int getNewTingPraises() {
        return this.newTingPraises;
    }

    public int getNewTingComments() {
        return this.newTingComments;
    }

    public e getCommunityForMySpace() {
        return this.communityForMySpace;
    }

    public List<e> getCommunityInfoList() {
        return this.communityInfoList;
    }

    public b getCreditInfo() {
        return this.creditInfo;
    }

    public int getAnchorIncreasedRank() {
        return this.anchorIncreasedRank;
    }

    public void setAnchorIncreasedRank(int i) {
        this.anchorIncreasedRank = i;
    }

    public com.ximalaya.ting.android.host.model.d.e getAnchorUpgradeInfo() {
        return this.anchorUpgradeInfo;
    }

    public void setAnchorUpgradeInfo(com.ximalaya.ting.android.host.model.d.e eVar) {
        this.anchorUpgradeInfo = eVar;
    }

    public com.ximalaya.ting.android.host.model.d.b getAnchorInfo() {
        return this.anchorInfo;
    }

    public n getVipResourceInfo() {
        return this.vipResourceInfo;
    }

    public void setVipResourceInfo(n nVar) {
        this.vipResourceInfo = nVar;
    }

    public h getMicroLessonInfo() {
        return this.microLessonInfo;
    }

    public void setMicroLessonInfo(h hVar) {
        this.microLessonInfo = hVar;
    }

    public com.ximalaya.ting.android.host.model.d.c getAnchorManualInfo() {
        return this.anchorManualInfo;
    }

    public void setAnchorManualInfo(com.ximalaya.ting.android.host.model.d.c cVar) {
        this.anchorManualInfo = cVar;
    }

    public com.ximalaya.ting.android.host.model.d.d getAnchorPromotionInfo() {
        return this.anchorPromotionInfo;
    }

    public void setAnchorPromotionInfo(com.ximalaya.ting.android.host.model.d.d dVar) {
        this.anchorPromotionInfo = dVar;
    }

    public com.ximalaya.ting.android.host.model.d.g getPromotionIncomeInfo() {
        return this.promotionIncomeInfo;
    }

    public void setPromotionIncomeInfo(com.ximalaya.ting.android.host.model.d.g gVar) {
        this.promotionIncomeInfo = gVar;
    }

    public com.ximalaya.ting.android.host.model.d.f getAnchorValueInfo() {
        return this.anchorValueInfo;
    }

    public void setAnchorValueInfo(com.ximalaya.ting.android.host.model.d.f fVar) {
        this.anchorValueInfo = fVar;
    }

    public int getLastDaySharedNum() {
        return this.lastDaySharedNum;
    }

    public void setLastDaySharedNum(int i) {
        this.lastDaySharedNum = i;
    }

    public int getTotalSharedNum() {
        return this.totalSharedNum;
    }

    public void setTotalSharedNum(int i) {
        this.totalSharedNum = i;
    }

    public com.ximalaya.ting.android.host.model.live.a getLiveNobleInfo() {
        return this.liveNobleInfo;
    }

    public f setLiveNobleInfo(com.ximalaya.ting.android.host.model.live.a aVar) {
        this.liveNobleInfo = aVar;
        return this;
    }

    public a getAnchorTagInfo() {
        return this.anchorTagInfo;
    }

    public void setAnchorTagInfo(a aVar) {
        this.anchorTagInfo = aVar;
    }

    public com.ximalaya.ting.android.host.model.b.a getAnchorAdInfo() {
        return this.anchorAdInfo;
    }

    public void setAnchorAdInfo(com.ximalaya.ting.android.host.model.b.a aVar) {
        this.anchorAdInfo = aVar;
    }

    public int getCreditScore() {
        return this.creditScore;
    }

    public void setCreditScore(int i) {
        this.creditScore = i;
    }

    public boolean isStar() {
        return this.isStar;
    }

    public void setStar(boolean z) {
        this.isStar = z;
    }

    public String getFansClubUrl() {
        return this.fansClubUrl;
    }

    public void setFansClubUrl(String str) {
        this.fansClubUrl = str;
    }

    public j getInviteNewModel() {
        return this.inviteNewModel;
    }

    public c getAnchorStoreInfo() {
        return this.anchorStoreInfo;
    }

    public void setAnchorStoreInfo(c cVar) {
        this.anchorStoreInfo = cVar;
    }
}
