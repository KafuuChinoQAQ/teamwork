package com.ximalaya.ting.android.host.model.live;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.xdcs.a.b;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PersonalLiveM implements Parcelable {
    private static final Parcelable.Creator<PersonalLiveM> CREATOR = new Parcelable.Creator() { // from class: com.ximalaya.ting.android.host.model.live.PersonalLiveM.1
        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i) {
            return new Object[i];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new PersonalLiveM(parcel);
        }
    };
    protected long actualStartAt;
    protected long actualStopAt;
    private String belongModule;
    protected int categoryId;
    private String categoryName;
    protected long chatId;
    protected String coverLarge;
    protected String coverMiddle;
    protected String coverSmall;
    protected String description;
    public boolean hasTrackId;
    protected long id;
    private int indexOfList;
    protected boolean isSaveTrack;
    protected String name;
    protected String nickname;
    protected int onlineCount;
    protected int permissionType;
    protected int playCount;
    protected int price;
    protected String recSrc;
    protected String recTrack;
    protected long roomId;
    protected String shareUrl;
    public transient boolean showListDriver;
    protected List<String> slides;
    protected long startAt;
    protected int status;
    protected double totalGiftXiBiIncome;
    public long trackId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PersonalLiveM(String str) {
        String[] strArrSplit;
        this.showListDriver = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            setId(jSONObject.optLong("id"));
            setRoomId(jSONObject.optLong("roomId"));
            setChatId(jSONObject.optLong("chatId"));
            setName(jSONObject.optString("name"));
            setNickName(jSONObject.optString("nickname"));
            setCoverLarge(jSONObject.optString("coverLarge"));
            setCoverMiddle(jSONObject.optString("coverMiddle"));
            setCoverSmall(jSONObject.optString("coverSmall"));
            setStartAt(jSONObject.optLong("startAt"));
            setCategoryId(jSONObject.optInt("categoryId"));
            setActualStartAt(jSONObject.optLong("actualStartAt"));
            setActualStopAt(jSONObject.optLong("actualStopAt"));
            setDescription(jSONObject.optString(Message.DESCRIPTION));
            setStatus(jSONObject.optInt("status"));
            setOnlineCount(jSONObject.optInt("onlineCount"));
            setPlayCount(jSONObject.optInt("playCount"));
            setShareUrl(jSONObject.optString("shareUrl"));
            setSaveTrack(jSONObject.optBoolean("isSaveTrack"));
            if (jSONObject.has("permissionType")) {
                setPermissionType(jSONObject.optInt("permissionType"));
            }
            if (jSONObject.has(b.CATEGORYNAME)) {
                setCategoryName(jSONObject.optString(b.CATEGORYNAME));
            }
            if (jSONObject.has(b.PRICE)) {
                setPrice(jSONObject.optInt(b.PRICE));
            }
            if (jSONObject.has("slides")) {
                String strOptString = jSONObject.optString("slides");
                if (!TextUtils.isEmpty(strOptString) && (strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null) {
                    this.slides = Arrays.asList(strArrSplit);
                }
            }
            if (jSONObject.has("totalGiftXiBiIncome")) {
                setTotalGiftXiBiIncome(jSONObject.optDouble("totalGiftXiBiIncome"));
            }
            if (jSONObject.has("hasTrackId")) {
                this.hasTrackId = jSONObject.optBoolean("hasTrackId");
            }
            if (jSONObject.has(b.TRACK_ID)) {
                this.trackId = jSONObject.optLong(b.TRACK_ID);
            }
            if (jSONObject.has("recSrc")) {
                this.recSrc = jSONObject.optString("recSrc");
            }
            if (jSONObject.has("recTrack")) {
                this.recTrack = jSONObject.optString("recTrack");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public long getChatId() {
        return this.chatId;
    }

    public void setChatId(long j) {
        this.chatId = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNickName(String str) {
        this.nickname = str;
    }

    public String getNickName() {
        return this.nickname;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public String getCoverLarge() {
        return this.coverLarge;
    }

    public void setCoverLarge(String str) {
        this.coverLarge = str;
    }

    public String getCoverMiddle() {
        return this.coverMiddle;
    }

    public void setCoverMiddle(String str) {
        this.coverMiddle = str;
    }

    public String getCoverSmall() {
        return this.coverSmall;
    }

    public void setCoverSmall(String str) {
        this.coverSmall = str;
    }

    public long getStartAt() {
        return this.startAt;
    }

    public void setStartAt(long j) {
        this.startAt = j;
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(int i) {
        this.categoryId = i;
    }

    public long getActualStartAt() {
        return this.actualStartAt;
    }

    public void setActualStartAt(long j) {
        this.actualStartAt = j;
    }

    public long getActualStopAt() {
        return this.actualStopAt;
    }

    public void setActualStopAt(long j) {
        this.actualStopAt = j;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getOnlineCount() {
        return this.onlineCount;
    }

    public void setOnlineCount(int i) {
        this.onlineCount = i;
    }

    public int getPlayCount() {
        return this.playCount;
    }

    public void setPlayCount(int i) {
        this.playCount = i;
    }

    public void setPermissionType(int i) {
        this.permissionType = i;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public void setSlides(List<String> list) {
        this.slides = list;
    }

    public List<String> getSlides() {
        return this.slides;
    }

    public int getPermissionType() {
        return this.permissionType;
    }

    public int getPrice() {
        return this.price;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public boolean isSaveTrack() {
        return this.isSaveTrack;
    }

    public void setSaveTrack(boolean z) {
        this.isSaveTrack = z;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public double getTotalGiftXiBiIncome() {
        return this.totalGiftXiBiIncome;
    }

    public void setTotalGiftXiBiIncome(double d) {
        this.totalGiftXiBiIncome = d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeLong(this.roomId);
        parcel.writeLong(this.chatId);
        parcel.writeString(this.name);
        parcel.writeString(this.nickname);
        parcel.writeString(this.coverLarge);
        parcel.writeString(this.coverMiddle);
        parcel.writeString(this.coverSmall);
        parcel.writeLong(this.startAt);
        parcel.writeInt(this.categoryId);
        parcel.writeLong(this.actualStartAt);
        parcel.writeLong(this.actualStopAt);
        parcel.writeString(this.description);
        parcel.writeInt(this.status);
        parcel.writeInt(this.onlineCount);
        parcel.writeInt(this.playCount);
        parcel.writeInt(this.permissionType);
        parcel.writeInt(this.price);
        parcel.writeStringList(this.slides);
        parcel.writeInt(this.isSaveTrack ? 1 : 0);
        parcel.writeString(this.shareUrl);
    }

    public PersonalLiveM() {
        this.showListDriver = false;
    }

    private PersonalLiveM(Parcel parcel) {
        this.showListDriver = false;
        this.id = parcel.readLong();
        this.roomId = parcel.readLong();
        this.chatId = parcel.readInt();
        this.name = parcel.readString();
        this.nickname = parcel.readString();
        this.coverLarge = parcel.readString();
        this.coverMiddle = parcel.readString();
        this.coverSmall = parcel.readString();
        this.startAt = parcel.readLong();
        this.categoryId = parcel.readInt();
        this.actualStartAt = parcel.readLong();
        this.actualStopAt = parcel.readLong();
        this.description = parcel.readString();
        this.status = parcel.readInt();
        this.onlineCount = parcel.readInt();
        this.playCount = parcel.readInt();
        this.permissionType = parcel.readInt();
        this.price = parcel.readInt();
        this.slides = parcel.createStringArrayList();
        this.isSaveTrack = parcel.readInt() == 1;
        this.shareUrl = parcel.readString();
    }

    public int getIndexOfList() {
        return this.indexOfList;
    }

    public void setIndexOfList(int i) {
        this.indexOfList = i;
    }

    public String getBelongModule() {
        return this.belongModule;
    }

    public void setBelongModule(String str) {
        this.belongModule = str;
    }

    public String getRecTrack() {
        return this.recTrack;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }

    public String getRecSrc() {
        return this.recSrc;
    }

    public void setRecSrc(String str) {
        this.recSrc = str;
    }
}
