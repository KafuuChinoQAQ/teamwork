package com.ximalaya.ting.android.host.model.ad;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private int adDuration;
    private long adid;
    private long albumId;
    private int breakPoint;
    private long broadcastId;
    private int categoryId;
    private int completeType;
    private String dropDownStage;
    private int frames;
    private boolean ignoreTarget;
    private int isDisplayedInScreen;
    private boolean isProductManagerStyle;
    private int[] keywordId;
    private String logType;
    private int position;
    private String positionName;
    private String realUrl;
    private int showPlace;
    private int showType;
    private String sourceId;
    private int sourcePage;
    private int sourceType;
    private int subcategoryId;
    private String type;
    private float x;
    private float y;

    private d(a aVar) {
        this.albumId = -1L;
        setLogType(aVar.logType);
        setPositionName(aVar.positionName);
        setCategoryId(aVar.categoryId);
        setSubcategoryId(aVar.subcategoryId);
        setKeywordId(aVar.keywordId);
        setShowPlace(aVar.showPlace);
        setShowType(aVar.showType);
        setFrames(aVar.frames);
        setPosition(aVar.position);
        setSourceType(aVar.sourceType);
        setProductManagerStyle(aVar.isProductManagerStyle);
        setSourcePage(aVar.sourcePage);
        setSourceId(aVar.sourceId);
        setIsDisplayedInScreen(aVar.isDisplayedInScreen);
        setAlbumId(aVar.albumId);
        setRealUrl(aVar.realUrl);
        setType(aVar.type);
        setBroadcastId(aVar.broadcastId);
        setIgnoreTarget(aVar.ignoreTarget);
        setDropDownStage(aVar.dropDownStage);
        setAdDuration(aVar.adDuration);
        setBreakPoint(aVar.breakPoint);
        setX(aVar.x);
        setY(aVar.y);
        setCompleteType(aVar.completeType);
    }

    public static a newBuilder(String str, String str2) {
        return new a(str, str2);
    }

    public b createAdCollectData() {
        b aVar;
        if (this.x > 0.0f || this.y > 0.0f) {
            aVar = new com.ximalaya.ting.android.host.model.ad.a();
            com.ximalaya.ting.android.host.model.ad.a aVar2 = (com.ximalaya.ting.android.host.model.ad.a) aVar;
            aVar2.setX(this.x);
            aVar2.setY(this.y);
        } else {
            aVar = new b();
        }
        aVar.setLogType(getLogType());
        aVar.setPositionName(getPositionName());
        aVar.setShowType(getShowType());
        aVar.setCategoryId(getCategoryId());
        aVar.setFrames(getFrames());
        aVar.setDropDownStage(getDropDownStage());
        aVar.setSubcategoryId(getSubcategoryId());
        if (getKeywordId() != null && getKeywordId().length > 0) {
            aVar.setKeywordId(getKeywordId()[0]);
        }
        aVar.setShowPlace(getPosition());
        aVar.setSourcePage(getSourcePage());
        aVar.setSourceId(getSourceId());
        aVar.setDisplayedInScreen(getIsDisplayedInScreen());
        aVar.setType(getType());
        aVar.setBroadcastId(getBroadcastId());
        aVar.setTotalSeconds(Integer.valueOf(getAdDuration() / 1000));
        aVar.setFinishSeconds(Integer.valueOf(getBreakPoint() / 1000));
        aVar.setCompleteType(getCompleteType());
        return aVar;
    }

    public boolean isProductManagerStyle() {
        return this.isProductManagerStyle;
    }

    public void setProductManagerStyle(boolean z) {
        this.isProductManagerStyle = z;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public void setSourceId(String str) {
        this.sourceId = str;
    }

    public int getIsDisplayedInScreen() {
        return this.isDisplayedInScreen;
    }

    public void setIsDisplayedInScreen(int i) {
        this.isDisplayedInScreen = i;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(long j) {
        this.albumId = j;
    }

    public String getRealUrl() {
        return this.realUrl;
    }

    public void setRealUrl(String str) {
        this.realUrl = str;
    }

    public long getAdid() {
        return this.adid;
    }

    public void setAdid(long j) {
        this.adid = j;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public long getBroadcastId() {
        return this.broadcastId;
    }

    public void setBroadcastId(long j) {
        this.broadcastId = j;
    }

    public boolean isIgnoreTarget() {
        return this.ignoreTarget;
    }

    public void setIgnoreTarget(boolean z) {
        this.ignoreTarget = z;
    }

    public String getDropDownStage() {
        return this.dropDownStage;
    }

    public void setDropDownStage(String str) {
        this.dropDownStage = str;
    }

    public int getCompleteType() {
        return this.completeType;
    }

    public void setCompleteType(int i) {
        this.completeType = i;
    }

    public static final class a {
        private int adDuration;
        private long albumId = -1;
        private int breakPoint;
        private long broadcastId;
        private int categoryId;
        private int completeType;
        public String dropDownStage;
        private int frames;
        private boolean ignoreTarget;
        private int isDisplayedInScreen;
        private boolean isProductManagerStyle;
        private int[] keywordId;
        private String logType;
        private int position;
        private String positionName;
        private String realUrl;
        private int showPlace;
        private int showType;
        private String sourceId;
        private int sourcePage;
        private int sourceType;
        private int subcategoryId;
        private String type;
        private float x;
        private float y;

        public a completeType(int i) {
            this.completeType = i;
            return this;
        }

        public a adDurationAndBreakPoint(int i, int i2) {
            this.adDuration = i;
            this.breakPoint = i2;
            return this;
        }

        public a(String str, String str2) {
            this.logType = str;
            this.positionName = str2;
        }

        public a dropDownStage(String str) {
            this.dropDownStage = str;
            return this;
        }

        public a categoryId(int i) {
            this.categoryId = i;
            return this;
        }

        public a subcategoryId(int i) {
            this.subcategoryId = i;
            return this;
        }

        public a keywordId(int[] iArr) {
            this.keywordId = iArr;
            return this;
        }

        public a showPlace(int i) {
            this.showPlace = i;
            return this;
        }

        public a showType(int i) {
            this.showType = i;
            return this;
        }

        public a frames(int i) {
            this.frames = i;
            return this;
        }

        public a position(int i) {
            this.position = i;
            return this;
        }

        public d build() {
            return new d(this);
        }

        public a logType(String str) {
            this.logType = str;
            return this;
        }

        public a positionName(String str) {
            this.positionName = str;
            return this;
        }

        public a isProductManagerStyle(boolean z) {
            this.isProductManagerStyle = z;
            return this;
        }

        public a sourcePage(int i) {
            this.sourcePage = i;
            return this;
        }

        public a sourceId(String str) {
            this.sourceId = str;
            return this;
        }

        public a isDisplayedInScreen(int i) {
            this.isDisplayedInScreen = i;
            return this;
        }

        public a albumId(long j) {
            this.albumId = j;
            return this;
        }

        public a realUrl(String str) {
            this.realUrl = str;
            return this;
        }

        public a type(String str) {
            this.type = str;
            return this;
        }

        public a broadcastId(long j) {
            this.broadcastId = j;
            return this;
        }

        public a ignoreTarget(boolean z) {
            this.ignoreTarget = z;
            return this;
        }

        public a xy(float f, float f2) {
            this.x = f;
            this.y = f2;
            return this;
        }
    }

    public String getLogType() {
        return this.logType;
    }

    public void setLogType(String str) {
        this.logType = str;
    }

    public String getPositionName() {
        return this.positionName;
    }

    public void setPositionName(String str) {
        this.positionName = str;
    }

    public int[] getKeywordId() {
        return this.keywordId;
    }

    public void setKeywordId(int[] iArr) {
        this.keywordId = iArr;
    }

    public int getShowPlace() {
        return this.showPlace;
    }

    public void setShowPlace(int i) {
        this.showPlace = i;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public int getFrames() {
        return this.frames;
    }

    public void setFrames(int i) {
        this.frames = i;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public int getSubcategoryId() {
        return this.subcategoryId;
    }

    public void setSubcategoryId(int i) {
        this.subcategoryId = i;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(int i) {
        this.sourceType = i;
    }

    public int getSourcePage() {
        return this.sourcePage;
    }

    public void setSourcePage(int i) {
        this.sourcePage = i;
    }

    public float getX() {
        return this.x;
    }

    public void setX(float f) {
        this.x = f;
    }

    public float getY() {
        return this.y;
    }

    public void setY(float f) {
        this.y = f;
    }

    public int getAdDuration() {
        return this.adDuration;
    }

    public void setAdDuration(int i) {
        this.adDuration = i;
    }

    public int getBreakPoint() {
        return this.breakPoint;
    }

    public void setBreakPoint(int i) {
        this.breakPoint = i;
    }
}
