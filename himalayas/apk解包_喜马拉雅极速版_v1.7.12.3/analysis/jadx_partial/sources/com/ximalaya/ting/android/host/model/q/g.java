package com.ximalaya.ting.android.host.model.q;

import com.coloros.mcssdk.mode.Message;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.ximalaya.ting.android.opensdk.model.b.a {
    private String calcPeroid;
    private String coverPath;
    public long rankClusterId;
    private int rankingListId;
    private String rankingRule;
    private String subtitle;

    public g(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setCategoryId(jSONObject.optLong("categoryId"));
            this.calcPeroid = jSONObject.optString("calcPeroid");
            setRankContentType(jSONObject.optString("contentType"));
            setCoverUrl(jSONObject.optString("coverPath"));
            setRankFirstItemId(jSONObject.optLong("firstId"));
            setRankFirstItemTitle(jSONObject.optString("firstTitle"));
            setRankKey(jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY));
            setRankOrderNum(jSONObject.optInt("orderNum"));
            setRankPeriod(jSONObject.optInt("period"));
            this.rankingRule = jSONObject.optString("rankingRule");
            setRankTitle(jSONObject.optString(Message.TITLE));
            this.coverPath = jSONObject.optString("coverPath");
            this.subtitle = jSONObject.optString("subtitle");
            this.rankingListId = jSONObject.optInt("rankingListId");
            this.rankClusterId = jSONObject.optLong("rankClusterId");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("firstKResults");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(new e(jSONArrayOptJSONArray.optString(i)));
                }
            }
            setRankItemList(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCalcPeroid() {
        return this.calcPeroid;
    }

    public void setCalcPeroid(String str) {
        this.calcPeroid = str;
    }

    public String getRankingRule() {
        return this.rankingRule;
    }

    public void setRankingRule(String str) {
        this.rankingRule = str;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public int getRankingListId() {
        return this.rankingListId;
    }

    public void setRankingListId(int i) {
        this.rankingListId = i;
    }
}
