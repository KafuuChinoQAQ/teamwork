package com.ximalaya.ting.android.opensdk.model.history;

import com.ximalaya.ting.android.opensdk.b.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a extends e {
    public static final int DEPRECATED_OLD_TYPE = 0;
    public static final int PLAY_TYPE_LOCAL = 1;
    public static final int PLAY_TYPE_ONLINE = 0;
    public static final int RECORD_ACTIVITY_LIVE = 3;
    public static final int RECORD_ANCHOR_LIVE = 4;
    public static final int RECORD_RADIO = 2;
    public static final int RECORD_TRACK = 1;
    private long activityId;
    private long albumId;
    private long anchorId;
    private String audio_url;
    private int blockCount;
    private long blockDuration;
    private int breakSecond;
    private int connect_device;
    private String connect_deviceName;
    private int connect_type;
    private long feedId;
    private boolean isActivity;
    private boolean isPlayTrack;
    private long liveRoomId;
    private long loadingMillisecond;
    private String mAppId;
    private String mBundleId;
    private long mClientTraffic;
    private String mDeviceId;
    private int mDuration;
    private long mEndTime;
    private long mId;
    private int mListenedDuration;
    private int mPlayType;
    private float mPlayedSecs;
    private String mRecSrc;
    private String mRecTrack;
    private long mSendDataTime;
    private int mShowDurationSec;
    private long mStartTime;
    private int mStartedPosition;
    private String mTraceId;
    private long materialId;
    private int nextType;
    private long oneKeyChannelId;
    private long pauseAllTime;
    private boolean playBackProgress;
    private int playMode;
    private String playUrl;

    @Deprecated
    private String play_type;
    private long programId;
    private long programScheduleId;
    private int recordKind;
    private String res_id;
    private long screenOffMillisecond;
    private boolean screenPlay;
    private int statType;
    private String tid;
    private long topicId;

    @Deprecated
    private String track_url;
    private int videoDuration;
    private long videoId;
    private String xmUploadPlayResource;
    private List<Integer> switchInSecs = new ArrayList();
    private List<Integer> switchOutSecs = new ArrayList();
    private String mOSType = "android";
    private String mSDKVersion = "1.0";
    private int mPlaySource = 25;
    private int showType = 1;

    public List<Integer> getSwitchInSecs() {
        return this.switchInSecs;
    }

    public void setSwitchInSecs(List<Integer> list) {
        this.switchInSecs = list;
    }

    public List<Integer> getSwitchOutSecs() {
        return this.switchOutSecs;
    }

    public void setSwitchOutSecs(List<Integer> list) {
        this.switchOutSecs = list;
    }

    public long getScreenOffMillisecond() {
        return this.screenOffMillisecond;
    }

    public void setScreenOffMillisecond(long j) {
        this.screenOffMillisecond = j;
    }

    public int getPlayMode() {
        return this.playMode;
    }

    public void setPlayMode(int i) {
        this.playMode = i;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public long getVideoId() {
        return this.videoId;
    }

    public void setVideoId(long j) {
        this.videoId = j;
    }

    public long getFeedId() {
        return this.feedId;
    }

    public void setFeedId(long j) {
        this.feedId = j;
    }

    public long getMaterialId() {
        return this.materialId;
    }

    public void setMaterialId(long j) {
        this.materialId = j;
    }

    public boolean isScreenPlay() {
        return this.screenPlay;
    }

    public void setScreenPlay(boolean z) {
        this.screenPlay = z;
    }

    public boolean isPlayBackProgress() {
        return this.playBackProgress;
    }

    public void setPlayBackProgress(boolean z) {
        this.playBackProgress = z;
    }

    public String getPlayUrl() {
        return this.playUrl;
    }

    public void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public int getBreakSecond() {
        return this.breakSecond;
    }

    public void setBreakSecond(int i) {
        this.breakSecond = i;
    }

    public boolean isPlayTrack() {
        return this.isPlayTrack;
    }

    public void setIfPlayTrack(boolean z) {
        this.isPlayTrack = z;
    }

    public boolean isActivity() {
        return this.isActivity;
    }

    public void setIfPlayActivity(boolean z) {
        this.isActivity = z;
    }

    public long getActivityId() {
        return this.activityId;
    }

    public void setActivityId(long j) {
        this.activityId = j;
    }

    public int getPlayType() {
        return this.mPlayType;
    }

    public void setPlayType(int i) {
        this.mPlayType = i;
    }

    public String getRecSrc() {
        return this.mRecSrc;
    }

    public void setRecSrc(String str) {
        this.mRecSrc = str;
    }

    public String getRecTrack() {
        return this.mRecTrack;
    }

    public void setRecTrack(String str) {
        this.mRecTrack = str;
    }

    public int getListenedDuration() {
        return this.mListenedDuration;
    }

    public void setListenedDuration(int i) {
        this.mListenedDuration = i;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public void setShowDurationSec(int i) {
        this.mShowDurationSec = i;
    }

    public int getShowDurationSec() {
        return this.mShowDurationSec;
    }

    public int getBlockCount() {
        return this.blockCount;
    }

    public void setBlockCount(int i) {
        this.blockCount = i;
    }

    public int getRecordKind() {
        return this.recordKind;
    }

    public void setRecordKind(int i) {
        this.recordKind = i;
    }

    public long getBlockDuration() {
        return this.blockDuration;
    }

    public void setBlockDuration(long j) {
        this.blockDuration = j;
    }

    public float getPlayedSecs() {
        return this.mPlayedSecs;
    }

    public void setPlayedSecs(long j) {
        this.mPlayedSecs = j / 1000.0f;
    }

    public long getId() {
        return this.mId;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(long j) {
        this.albumId = j;
    }

    public void setId(long j) {
        this.mId = j;
    }

    public String getOSType() {
        return this.mOSType;
    }

    public void setOSType(String str) {
        this.mOSType = str;
    }

    public String getSDKVersion() {
        return this.mSDKVersion;
    }

    public void setSDKVersion(String str) {
        this.mSDKVersion = str;
    }

    public String getDeviceId() {
        return this.mDeviceId;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public String getBundleId() {
        return this.mBundleId;
    }

    public void setBundleId(String str) {
        this.mBundleId = str;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public void setAppId(String str) {
        this.mAppId = str;
    }

    public int getPlaySource() {
        return this.mPlaySource;
    }

    public void setPlaySource(int i) {
        this.mPlaySource = i;
    }

    public int getStartedPosition() {
        return this.mStartedPosition;
    }

    public void setStartedPosition(int i) {
        this.mStartedPosition = i;
    }

    public long getEndTime() {
        return this.mEndTime;
    }

    public void setEndTime(long j) {
        this.mEndTime = j;
    }

    public long getStartTime() {
        return this.mStartTime;
    }

    public void setStartTime(long j) {
        this.mStartTime = j;
    }

    public void setLoadingMillisecond(long j) {
        this.loadingMillisecond = j;
    }

    public long getLoadingMillisecond() {
        return this.loadingMillisecond;
    }

    public int getConnect_type() {
        return this.connect_type;
    }

    public void setConnectType(int i) {
        this.connect_type = i;
    }

    public int getConnect_device() {
        return this.connect_device;
    }

    public void setConnectDevice(int i) {
        this.connect_device = i;
    }

    public String getConnect_deviceName() {
        return this.connect_deviceName;
    }

    public void setConnectDeviceName(String str) {
        this.connect_deviceName = str;
    }

    public long getProgramScheduleId() {
        return this.programScheduleId;
    }

    public void setProgramScheduleId(long j) {
        this.programScheduleId = j;
    }

    public long getProgramId() {
        return this.programId;
    }

    public void setProgramId(long j) {
        this.programId = j;
    }

    public int getStatType() {
        return this.statType;
    }

    public void setStatType(int i) {
        this.statType = i;
    }

    public long getClientTraffic() {
        return this.mClientTraffic;
    }

    public void setClientTraffic(long j) {
        this.mClientTraffic = j;
    }

    public long getSendDataTime() {
        return this.mSendDataTime;
    }

    public void setSendDataTime(long j) {
        this.mSendDataTime = j;
    }

    public String getmTraceId() {
        return this.mTraceId;
    }

    public void setmTraceId(String str) {
        this.mTraceId = str;
    }

    @Deprecated
    public String getPlay_type() {
        return this.play_type;
    }

    @Deprecated
    public void setPlay_type(String str) {
        this.play_type = str;
    }

    public String getRes_id() {
        return this.res_id;
    }

    public void setRes_id(String str) {
        this.res_id = str;
    }

    public String getAudio_url() {
        return this.audio_url;
    }

    public void setAudio_url(String str) {
        this.audio_url = str;
    }

    @Deprecated
    public String getTrack_url() {
        return this.playUrl;
    }

    @Deprecated
    public void setTrack_url(String str) {
        this.playUrl = str;
    }

    public String getXmUploadPlayResource() {
        return this.xmUploadPlayResource;
    }

    public void setXmUploadPlayResource(String str) {
        this.xmUploadPlayResource = str;
    }

    public String getTid() {
        return this.tid;
    }

    public void setTid(String str) {
        this.tid = str;
    }

    public long getLiveRoomId() {
        return this.liveRoomId;
    }

    public void setLiveRoomId(long j) {
        this.liveRoomId = j;
    }

    public long getAnchorId() {
        return this.anchorId;
    }

    public void setAnchorId(long j) {
        this.anchorId = j;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public void setTopicId(long j) {
        this.topicId = j;
    }

    public long getOneKeyChannelId() {
        return this.oneKeyChannelId;
    }

    public void setOneKeyChannelId(long j) {
        this.oneKeyChannelId = j;
    }

    public long getPauseAllTime() {
        return this.pauseAllTime;
    }

    public void setPauseAllTime(long j) {
        this.pauseAllTime = j;
    }

    public int getNextType() {
        return this.nextType;
    }

    public void setNextType(int i) {
        this.nextType = i;
    }
}
