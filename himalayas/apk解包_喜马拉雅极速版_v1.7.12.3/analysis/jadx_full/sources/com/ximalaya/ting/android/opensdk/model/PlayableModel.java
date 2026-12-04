package com.ximalaya.ting.android.opensdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.a.c;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import com.ximalaya.ting.android.opensdk.model.track.Track;
import com.ximalaya.ting.android.opensdk.util.n;

/* JADX INFO: loaded from: classes2.dex */
public class PlayableModel extends n implements Parcelable {
    public static final Parcelable.Creator<PlayableModel> CREATOR = new Parcelable.Creator<PlayableModel>() { // from class: com.ximalaya.ting.android.opensdk.model.PlayableModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlayableModel createFromParcel(Parcel parcel) {
            return new PlayableModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PlayableModel[] newArray(int i) {
            return new PlayableModel[i];
        }
    };
    public static final String KIND_KSONG_FLV = "ksong_flv";
    public static final String KIND_LIVE_FLV = "live_flv";
    public static final String KIND_MIX_TRACK = "mix_track";
    public static final String KIND_RADIO = "radio";
    public static final String KIND_SCHEDULE = "schedule";
    public static final String KIND_TRACK = "track";
    public static final String KIND_TTS = "tts";

    @c(value = "id", zk = {b.TRACK_ID})
    private long dataId;
    public boolean isWeikeSimplePlay;
    public boolean isWeikeTrack;
    private String kind;
    public long ksongRoomId;
    private int lastPlayedMills;
    private long playedDuration;
    public long weikeLessonId;
    public long weikeRoomId;
    public String weikeTrackId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDataId() {
        return this.dataId;
    }

    public void setDataId(long j) {
        this.dataId = j;
    }

    public String getKind() {
        return this.kind;
    }

    public void setKind(String str) {
        this.kind = str;
    }

    public int getLastPlayedMills() {
        return this.lastPlayedMills;
    }

    public void setLastPlayedMills(int i) {
        this.lastPlayedMills = i;
    }

    public boolean getIsWeikeTrack() {
        return this.isWeikeTrack;
    }

    public void setIsWeikeTrack(boolean z) {
        this.isWeikeTrack = z;
    }

    public boolean getIsWeikeSimplePlay() {
        return this.isWeikeSimplePlay;
    }

    public void setIsWeikeSimplePlay(boolean z) {
        this.isWeikeSimplePlay = z;
    }

    public long getWeikeRoomId() {
        return this.weikeRoomId;
    }

    public void setWeikeRoomId(long j) {
        this.weikeRoomId = j;
    }

    public long getWeikeLessonId() {
        return this.weikeLessonId;
    }

    public void setWeikeLessonId(long j) {
        this.weikeLessonId = j;
    }

    public String getWeikeTrackId() {
        return this.weikeTrackId;
    }

    public void setWeikeTrackId(String str) {
        this.weikeTrackId = str;
    }

    public long getKsongRoomId() {
        return this.ksongRoomId;
    }

    public void setKsongRoomId(long j) {
        this.ksongRoomId = j;
    }

    public int hashCode() {
        long j = this.dataId;
        return 31 + ((int) (j ^ (j >>> 32)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        boolean z = (obj instanceof Track) && (this instanceof Track);
        boolean z2 = (obj instanceof Radio) && (this instanceof Radio);
        boolean z3 = (obj instanceof Schedule) && (this instanceof Schedule);
        boolean z4 = getClass() == obj.getClass();
        if (!z && !z2 && !z3 && !z4) {
            return false;
        }
        PlayableModel playableModel = (PlayableModel) obj;
        boolean z5 = this.isWeikeTrack;
        if (z5 != playableModel.isWeikeTrack || this.isWeikeSimplePlay != playableModel.isWeikeSimplePlay) {
            return false;
        }
        if (z5) {
            return TextUtils.equals(this.weikeTrackId, playableModel.weikeTrackId);
        }
        return this.dataId == playableModel.dataId;
    }

    public void readFromParcel(Parcel parcel) {
        setDataId(parcel.readLong());
        setKind(parcel.readString());
        setLastPlayedMills(parcel.readInt());
        setIsWeikeTrack(parcel.readInt() != 0);
        setWeikeRoomId(parcel.readLong());
        setWeikeLessonId(parcel.readLong());
        setWeikeTrackId(parcel.readString());
        setPlayedDuration(parcel.readLong());
        setIsWeikeSimplePlay(parcel.readInt() != 0);
        setKsongRoomId(parcel.readLong());
    }

    public String toString() {
        return "PlayableModel{dataId=" + this.dataId + ", kind='" + this.kind + "', lastPlayedMills=" + this.lastPlayedMills + '}';
    }

    public PlayableModel() {
        this.lastPlayedMills = -1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.dataId);
        parcel.writeString(this.kind);
        parcel.writeInt(this.lastPlayedMills);
        parcel.writeByte(this.isWeikeTrack ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.weikeRoomId);
        parcel.writeLong(this.weikeLessonId);
        parcel.writeString(this.weikeTrackId);
        parcel.writeLong(this.playedDuration);
        parcel.writeByte(this.isWeikeSimplePlay ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.ksongRoomId);
    }

    protected PlayableModel(Parcel parcel) {
        this.lastPlayedMills = -1;
        this.dataId = parcel.readLong();
        this.kind = parcel.readString();
        this.lastPlayedMills = parcel.readInt();
        this.isWeikeTrack = parcel.readByte() != 0;
        this.weikeRoomId = parcel.readLong();
        this.weikeLessonId = parcel.readLong();
        this.weikeTrackId = parcel.readString();
        this.playedDuration = parcel.readLong();
        this.isWeikeSimplePlay = parcel.readByte() != 0;
        this.ksongRoomId = parcel.readLong();
    }

    public long getPlayedDuration() {
        return this.playedDuration;
    }

    public void setPlayedDuration(long j) {
        this.playedDuration = j;
    }
}
