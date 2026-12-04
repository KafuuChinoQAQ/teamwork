package com.ximalaya.ting.android.host.data.model.live;

import com.ximalaya.ting.android.opensdk.model.live.program.Program;
import com.ximalaya.ting.android.opensdk.model.live.schedule.Schedule;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ScheduleM extends Schedule {
    private long fmUid;

    public ScheduleM(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setStartTime(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME));
            setEndTime(jSONObject.optString(com.ximalaya.ting.android.host.xdcs.a.b.END_TIME));
            Program program = new Program();
            program.setProgramName(jSONObject.optString("programName"));
            program.setProgramId(jSONObject.optLong("programId"));
            program.setBackPicUrl(jSONObject.optString("playBackgroundPic"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("announcerList");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        com.ximalaya.ting.android.opensdk.model.live.schedule.a aVar = new com.ximalaya.ting.android.opensdk.model.live.schedule.a();
                        aVar.setLiveAnnouncerId(jSONObjectOptJSONObject.optLong("announcerId"));
                        aVar.setNickName(jSONObjectOptJSONObject.optString("announcerName"));
                        setUpdateAt(jSONObjectOptJSONObject.optLong("updateAt"));
                        arrayList.add(aVar);
                    }
                }
                program.setAnnouncerList(arrayList);
            }
            setRelatedProgram(program);
            setDataId(jSONObject.optLong("programScheduleId"));
            setPlayType(jSONObject.optInt("playType"));
            this.fmUid = jSONObject.optLong("fmuid");
            setListenBackUrl(jSONObject.optString("listenBackUrl"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public long getFmUid() {
        return this.fmUid;
    }

    public void setFmUid(long j) {
        this.fmUid = j;
    }
}
