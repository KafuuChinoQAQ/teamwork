package com.ximalaya.ting.android.opensdk.model.live.program;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.a.c;
import com.ximalaya.ting.android.opensdk.model.live.schedule.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Program implements Parcelable {
    public static final Parcelable.Creator<Program> CREATOR = new Parcelable.Creator<Program>() { // from class: com.ximalaya.ting.android.opensdk.model.live.program.Program.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Program createFromParcel(Parcel parcel) {
            Program program = new Program();
            program.readFromParcel(parcel);
            return program;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Program[] newArray(int i) {
            return new Program[i];
        }
    };

    @c("live_announcers")
    private List<a> announcerList;

    @c("back_pic_url")
    private String backPicUrl;

    @c("id")
    private long programId;

    @c("program_name")
    private String programName;

    @c("rate24_aac_url")
    private String rate24AacUrl;

    @c("rate24_ts_url")
    private String rate24TsUrl;

    @c("rate64_aac_url")
    private String rate64AacUrl;

    @c("rate64_ts_url")
    private String rate64TsUrl;

    @c("support_bitrates")
    private int[] supportBitrates;

    @c("update_at")
    private long updateAt;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getProgramId() {
        return this.programId;
    }

    public void setProgramId(long j) {
        this.programId = j;
    }

    public String getProgramName() {
        return this.programName;
    }

    public void setProgramName(String str) {
        this.programName = str;
    }

    public String getBackPicUrl() {
        return this.backPicUrl;
    }

    public void setBackPicUrl(String str) {
        this.backPicUrl = str;
    }

    public int[] getSupportBitrates() {
        return this.supportBitrates;
    }

    public void setSupportBitrates(int[] iArr) {
        this.supportBitrates = iArr;
    }

    public String getRate24AacUrl() {
        return this.rate24AacUrl;
    }

    public void setRate24AacUrl(String str) {
        this.rate24AacUrl = str;
    }

    public String getRate24TsUrl() {
        return this.rate24TsUrl;
    }

    public void setRate24TsUrl(String str) {
        this.rate24TsUrl = str;
    }

    public String getRate64AacUrl() {
        return this.rate64AacUrl;
    }

    public void setRate64AacUrl(String str) {
        this.rate64AacUrl = str;
    }

    public String getRate64TsUrl() {
        return this.rate64TsUrl;
    }

    public void setRate64TsUrl(String str) {
        this.rate64TsUrl = str;
    }

    public List<a> getAnnouncerList() {
        return this.announcerList;
    }

    public void setAnnouncerList(List<a> list) {
        this.announcerList = list;
    }

    public long getUpdateAt() {
        return this.updateAt;
    }

    public void setUpdateAt(long j) {
        this.updateAt = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.programId);
        parcel.writeString(this.programName);
        parcel.writeString(this.backPicUrl);
        int[] iArr = this.supportBitrates;
        int length = iArr == null ? 0 : iArr.length;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeIntArray(this.supportBitrates);
        }
        parcel.writeString(this.rate24AacUrl);
        parcel.writeString(this.rate24TsUrl);
        parcel.writeString(this.rate64AacUrl);
        parcel.writeString(this.rate64TsUrl);
        parcel.writeList(this.announcerList);
        parcel.writeLong(this.updateAt);
    }

    public void readFromParcel(Parcel parcel) {
        setProgramId(parcel.readLong());
        setProgramName(parcel.readString());
        setBackPicUrl(parcel.readString());
        int i = parcel.readInt();
        if (i > 0) {
            int[] iArr = new int[i];
            parcel.readIntArray(iArr);
            setSupportBitrates(iArr);
        }
        setRate24AacUrl(parcel.readString());
        setRate24TsUrl(parcel.readString());
        setRate64AacUrl(parcel.readString());
        setRate64TsUrl(parcel.readString());
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, a.class.getClassLoader());
        setAnnouncerList(arrayList);
        setUpdateAt(parcel.readInt());
    }
}
