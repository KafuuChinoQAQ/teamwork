package com.ximalaya.ting.android.host.model.b;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private int behavior;
    private int operatePerDay;
    private int point;

    public k(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setBehavior(jSONObject.optInt("behavior"));
            setPoint(jSONObject.optInt("point"));
            setOperatePerDay(jSONObject.optInt("operatePerDay"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public int getBehavior() {
        return this.behavior;
    }

    public void setBehavior(int i) {
        this.behavior = i;
    }

    public int getPoint() {
        return this.point;
    }

    public void setPoint(int i) {
        this.point = i;
    }

    public int getOperatePerDay() {
        return this.operatePerDay;
    }

    public void setOperatePerDay(int i) {
        this.operatePerDay = i;
    }

    public String toString() {
        return "ScoreConfig [behavior=" + this.behavior + ", point=" + this.point + ", operatePerDay=" + this.operatePerDay + "]";
    }
}
