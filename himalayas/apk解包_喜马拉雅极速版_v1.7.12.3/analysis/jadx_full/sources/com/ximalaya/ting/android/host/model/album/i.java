package com.ximalaya.ting.android.host.model.album;

import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public List<a> mAlbumVideoInfoList;
    public int maxPageId;
    public int pageSize;
    public int totalCount;

    public static class a {
        public long albumId;
        public String coverLarge;
        public String coverMiddle;
        public String coverSmall;
        public long createdAt;
        public double duration;
        public long id;
        public boolean isAuthorized;
        public boolean isFree;
        public boolean isPaid;
        public boolean isPublic;
        public long playtimes;
        public String priceTypeEnum;
        public int priceTypeId;
        public int sampleDuration;
        public int status;
        public String title;
        public long uid;
        public String videoCover;
        public int vipFirstStatus;

        public boolean isAllFreeWatch() {
            return this.isPaid && this.isFree;
        }

        public boolean isPartWatch() {
            return !this.isAuthorized && this.sampleDuration > 0 && !this.isFree && this.isPaid;
        }

        public boolean isNotFreeWatch() {
            return !this.isFree && this.isPaid;
        }

        public boolean canWatch() {
            if (this.vipFirstStatus == 1 && this.isAuthorized) {
                return true;
            }
            if (this.vipFirstStatus != 1 || this.isAuthorized) {
                return !isNotFreeWatch() || this.sampleDuration > 0 || this.isAuthorized;
            }
            return false;
        }

        public boolean isVipFirstState() {
            return this.vipFirstStatus == 1;
        }

        public boolean needBuyVip() {
            return (this.isPaid || this.vipFirstStatus != 1 || this.isAuthorized) ? false : true;
        }

        public static a initAlbumVideoInfo(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a aVar = new a();
            aVar.id = jSONObject.optLong("id");
            aVar.uid = jSONObject.optLong(Oauth2AccessToken.KEY_UID);
            aVar.duration = jSONObject.optDouble("duration");
            aVar.albumId = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
            aVar.isPaid = jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_PAID);
            aVar.isFree = jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_FREE);
            aVar.isAuthorized = jSONObject.optBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_AUTHORIZED);
            aVar.createdAt = jSONObject.optLong("createdAt");
            aVar.coverSmall = jSONObject.optString("coverSmall");
            aVar.coverMiddle = jSONObject.optString("coverMiddle");
            aVar.coverLarge = jSONObject.optString("coverLarge");
            aVar.videoCover = jSONObject.optString("videoCover");
            aVar.isPublic = jSONObject.optBoolean("isPublic");
            aVar.playtimes = jSONObject.optLong("playtimes");
            aVar.status = jSONObject.optInt("status");
            aVar.sampleDuration = jSONObject.optInt("sampleDuration");
            aVar.priceTypeId = jSONObject.optInt("priceTypeId");
            aVar.priceTypeEnum = jSONObject.optString("priceTypeEnum");
            aVar.title = jSONObject.optString(Message.TITLE);
            aVar.vipFirstStatus = jSONObject.optInt("vipFirstStatus");
            return aVar;
        }
    }

    public static i parse(JSONObject jSONObject) {
        i iVar;
        if (jSONObject == null) {
            return null;
        }
        try {
            iVar = new i();
            try {
                iVar.totalCount = jSONObject.optInt("totalCount");
                iVar.pageSize = jSONObject.optInt("pageSize");
                iVar.maxPageId = jSONObject.optInt("maxPageId");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 0) {
                    return iVar;
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    a aVarInitAlbumVideoInfo = a.initAlbumVideoInfo(jSONArrayOptJSONArray.getJSONObject(i));
                    if (aVarInitAlbumVideoInfo != null) {
                        arrayList.add(aVarInitAlbumVideoInfo);
                    }
                }
                if (arrayList.size() <= 0) {
                    return iVar;
                }
                iVar.mAlbumVideoInfoList = arrayList;
                return iVar;
            } catch (Exception e) {
                e = e;
                com.ximalaya.ting.android.xmutil.d.e("AlbumVideoInfoModel", "cause: " + e.getCause() + ", message: " + e.getMessage());
                return iVar;
            }
        } catch (Exception e2) {
            e = e2;
            iVar = null;
        }
    }
}
