package com.ximalaya.ting.android.host.model.c;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.host.model.e.b;
import com.ximalaya.ting.android.host.model.track.TrackM;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final String ONLINE_ALARM = e.aad().aai() + "m/alarm_clock";
    public static final int ONLINE_ALARM_CROSSTALK = 4;
    public static final int ONLINE_ALARM_MUSIC = 2;
    public static final int ONLINE_ALARM_NEWS = 1;
    public static final int ONLINE_ALARM_RECOMMEND = 6;
    public static final int TYPE_BUILDIN = 2;
    public static final int TYPE_DOWNLOADED = 0;
    public static final int TYPE_LIVE = 3;
    public static final int TYPE_ONLINE = 1;
    public String mLocalFilePath;
    public String mLocationDir;
    public String mTitle;
    public int mType;
    public String mUrl;

    public static a getAlarmFromPref(Context context) {
        m mVarFr = m.fr(context);
        a aVar = new a();
        aVar.mLocationDir = mVarFr.getString("alarm_ringtone_location");
        aVar.mTitle = mVarFr.getString("alarm_ringtone_title");
        aVar.mUrl = mVarFr.getString("alarm_ringtone_download_url");
        aVar.mType = mVarFr.getInt("type", 2);
        return aVar;
    }

    public static void clearAlarm(Context context) {
        m mVarFr = m.fr(context);
        mVarFr.jW("alarm_ringtone_location");
        mVarFr.jW("alarm_ringtone_download_url");
        mVarFr.jW("alarm_ringtone_title");
        mVarFr.jW("type");
    }

    private static boolean isStrEquals(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        if (str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static List<TrackM> parseInfoFromJson(String str) {
        C0250a c0250a;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            c0250a = new C0250a(str, TrackM.class, "list");
        } catch (JSONException e) {
            e.printStackTrace();
            c0250a = null;
        }
        if (c0250a != null) {
            return c0250a.getList();
        }
        return null;
    }

    public static void setAlarm(Context context, a aVar) {
        m mVarFr = m.fr(context);
        String string = mVarFr.getString("alarm_ringtone_location");
        String string2 = mVarFr.getString("alarm_ringtone_download_url");
        String string3 = mVarFr.getString("alarm_ringtone_title");
        if (isStrEquals(string, aVar.mLocationDir) && isStrEquals(string2, aVar.mUrl) && isStrEquals(string3, aVar.mTitle)) {
            return;
        }
        mVarFr.av("alarm_ringtone_location", aVar.mLocationDir);
        mVarFr.av("alarm_ringtone_download_url", aVar.mUrl);
        mVarFr.av("alarm_ringtone_title", aVar.mTitle);
        mVarFr.m("type", aVar.mType);
    }

    public static void setAlarmSound(Context context, String str, String str2, String str3, int i) {
        m mVarFr = m.fr(context);
        String string = mVarFr.getString("alarm_ringtone_location");
        String string2 = mVarFr.getString("alarm_ringtone_download_url");
        String string3 = mVarFr.getString("alarm_ringtone_title");
        if (isStrEquals(string, str2) && isStrEquals(string2, str) && isStrEquals(string3, str3)) {
            return;
        }
        mVarFr.av("alarm_ringtone_location", str2);
        mVarFr.av("alarm_ringtone_download_url", str);
        mVarFr.av("alarm_ringtone_title", str3);
        mVarFr.m("type", i);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.model.c.a$a, reason: collision with other inner class name */
    public static class C0250a extends b<TrackM> {
        private long count;
        private String flag;
        private int page;
        private int per_page;

        public C0250a(String str, Class<TrackM> cls, String str2) throws JSONException {
            super(str, cls, str2);
            JSONObject jSONObject = new JSONObject(str);
            this.flag = jSONObject.optString("flag");
            this.page = jSONObject.optInt("page", -1);
            this.per_page = jSONObject.optInt("per_page", 0);
            this.count = jSONObject.optLong("count", 0L);
        }

        public String getFlag() {
            return this.flag;
        }

        public void setFlag(String str) {
            this.flag = str;
        }

        public int getPage() {
            return this.page;
        }

        public void setPage(int i) {
            this.page = i;
        }

        public int getPer_page() {
            return this.per_page;
        }

        public void setPer_page(int i) {
            this.per_page = i;
        }

        public long getCount() {
            return this.count;
        }

        public void setCount(long j) {
            this.count = j;
        }
    }
}
