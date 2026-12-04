package com.ximalaya.ting.android.host.data.model.live;

import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.model.live.radio.Radio;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RadioM extends Radio {
    private boolean isSearchModuleItemClicked;
    private long programId;

    public RadioM(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setDataId(((Long) com.ximalaya.ting.android.host.util.a.g.a(Long.class, jSONObject, "radioId", "id")).longValue());
            this.programId = jSONObject.optLong("programId");
            this.programId = ((Long) com.ximalaya.ting.android.host.util.a.g.a(Long.class, jSONObject, "fmUid", "programId")).longValue();
            setRadioName((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject, "radioName", "rname", "name"));
            setCoverUrlSmall((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject, "coverSmall", "radioCoverSmall"));
            setCoverUrlLarge((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject, "coverLarge", "radioCoverLarge"));
            setProgramName(jSONObject.optString("programName"));
            setScheduleID(((Long) com.ximalaya.ting.android.host.util.a.g.a(Long.class, jSONObject, "programSchedulesId", "programScheduleId")).longValue());
            setRadioPlayCount(((Integer) com.ximalaya.ting.android.host.util.a.g.a(Integer.class, jSONObject, "playCount", "radioPlayCount")).intValue());
            Object objA = com.ximalaya.ting.android.host.util.a.g.a(JSONObject.class, jSONObject, "radioPlayUrl", "playUrl");
            if (objA != null) {
                JSONObject jSONObject2 = (JSONObject) objA;
                setRate24AacUrl((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject2, "radio_24_aac", "aac24"));
                setRate24TsUrl((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject2, "radio_24_ts", "ts24"));
                setRate64AacUrl((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject2, "radio_64_aac", "aac64"));
                setRate64TsUrl((String) com.ximalaya.ting.android.host.util.a.g.a(String.class, jSONObject2, "radio_64_ts", "ts64"));
            }
            if (jSONObject.has("liveUrl")) {
                String strOptString = jSONObject.optString("liveUrl");
                setRate24AacUrl(strOptString);
                setRate24TsUrl(strOptString);
                setRate64AacUrl(strOptString);
                setRate64TsUrl(strOptString);
            }
            setUpdateAt(jSONObject.optLong("startPlayTime"));
            setStartTime(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME));
            setEndTime(jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.END_TIME));
            setKind(PlayableModel.KIND_RADIO);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.model.live.radio.Radio
    public long getProgramId() {
        return this.programId;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.live.radio.Radio
    public void setProgramId(long j) {
        this.programId = j;
    }

    public boolean isSearchModuleItemClicked() {
        return this.isSearchModuleItemClicked;
    }

    public void setSearchModuleItemClicked(boolean z) {
        this.isSearchModuleItemClicked = z;
    }
}
