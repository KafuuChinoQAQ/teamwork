package com.ximalaya.ting.android.xmtrace.model;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SampleTraceData {
    public int base;
    public boolean inSamplingRange;
    public String jsonStr;
    public ArrayList<String> range;

    public SampleTraceData(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            this.inSamplingRange = false;
            return;
        }
        this.inSamplingRange = false;
        this.base = jSONObject.optInt("base");
        int iAbs = Math.abs(i) % this.base;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("range");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        if (this.range == null) {
            this.range = new ArrayList<>(jSONArrayOptJSONArray.length());
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            try {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                this.range.add(strOptString);
                String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (!this.inSamplingRange && iAbs >= Integer.valueOf(strArrSplit[0]).intValue() && iAbs <= Integer.valueOf(strArrSplit[1]).intValue()) {
                    this.inSamplingRange = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
