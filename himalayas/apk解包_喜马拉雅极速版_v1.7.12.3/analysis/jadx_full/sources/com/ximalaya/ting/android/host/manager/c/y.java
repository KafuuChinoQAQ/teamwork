package com.ximalaya.ting.android.host.manager.c;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class y {
    private static volatile y bXY;
    final Pattern bXZ = Pattern.compile("\\{\\w*\\}");
    final Pattern bYa = Pattern.compile("\\[\\w*\\]");
    final Pattern bYb = Pattern.compile("__\\w*__");
    private Map<String, String> bYc = new com.ximalaya.ting.android.framework.g.o();
    private Context mContext;

    private y(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
            init();
        }
    }

    public static y di(Context context) {
        if (bXY == null) {
            synchronized (y.class) {
                if (bXY == null) {
                    bXY = new y(context);
                }
            }
        }
        return bXY;
    }

    public void init() {
        this.bYc.put("OS", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        try {
            this.bYc.put("IMEI", com.ximalaya.ting.android.player.n.jr(com.ximalaya.ting.android.framework.g.u.cz(context)));
        } catch (Exception e) {
            this.bYc.put("IMEI", "");
            e.printStackTrace();
        }
        String localMacAddress = com.ximalaya.ting.android.host.util.a.c.getLocalMacAddress(this.mContext);
        if (!TextUtils.isEmpty(localMacAddress)) {
            this.bYc.put("MAC1", com.ximalaya.ting.android.player.n.jr(localMacAddress));
            this.bYc.put("MAC", com.ximalaya.ting.android.player.n.jr(localMacAddress.replaceAll(Constants.COLON_SEPARATOR, "")));
        }
        this.bYc.put("ANDROIDID", com.ximalaya.ting.android.player.n.jr(com.ximalaya.ting.android.framework.g.u.getAndroidId(this.mContext)));
        this.bYc.put("ANDROIDID1", com.ximalaya.ting.android.framework.g.u.getAndroidId(this.mContext));
        this.bYc.put("UA", URLEncoder.encode(com.ximalaya.ting.android.host.util.a.c.ek(MainApplication.getMyApplicationContext())));
        this.bYc.put("OSVS", com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext));
        this.bYc.put("TERM", Build.MODEL);
        this.bYc.put("APPID", "1463");
        try {
            String strEncode = URLEncoder.encode(this.mContext.getResources().getString(com.ximalaya.ting.android.host.a.h.host_app_name), "UTF-8");
            this.bYc.put("APPNAME", strEncode);
            this.bYc.put("APP", strEncode);
            this.bYc.put("ANAME", strEncode);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.bYc.put("FIRSTOPENTIME", To());
    }

    public void hC(String str) {
        if (com.ximalaya.ting.android.host.util.a.j.jK(str)) {
            return;
        }
        Tp();
        CommonRequestM.getInstanse().getStringRequest(a(str, false, false), null, null);
    }

    public String a(String str, Advertis advertis, com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (advertis == null || dVar == null || com.ximalaya.ting.android.host.util.a.j.jK(str)) {
            return "";
        }
        try {
            Tp();
            return b(ao(hD(str), a.aa(advertis.getClickTokens())), advertis, dVar);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return str;
        }
    }

    private String b(String str, Advertis advertis, com.ximalaya.ting.android.host.model.ad.d dVar) {
        if (TextUtils.isEmpty(str) || dVar == null || advertis == null) {
            return "";
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("logType", dVar.getLogType());
            builderBuildUpon.appendQueryParameter("time", System.currentTimeMillis() + "");
            builderBuildUpon.appendQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID, com.ximalaya.ting.android.host.util.c.d.eJ(MainApplication.getMyApplicationContext()) + "");
            builderBuildUpon.appendQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.AD_ITEM_ID, advertis.getAdid() + "");
            if (advertis.getResponseId() != 0) {
                builderBuildUpon.appendQueryParameter("responseId", advertis.getResponseId() + "");
            }
            builderBuildUpon.appendQueryParameter("adSource", advertis.getAdtype() + "");
            builderBuildUpon.appendQueryParameter("positionName", dVar.getPositionName() + "");
            if (dVar.getCategoryId() != 0) {
                builderBuildUpon.appendQueryParameter("categoryId", dVar.getCategoryId() + "");
            }
            if (com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_TYPE_FOCUS.equals(dVar.getPositionName())) {
                builderBuildUpon.appendQueryParameter("frames", dVar.getPosition() + "");
            } else {
                builderBuildUpon.appendQueryParameter("showPlace", dVar.getPosition() + "");
            }
            if (dVar.getSubcategoryId() != 0) {
                builderBuildUpon.appendQueryParameter(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_SUB_CATEGORY_ID, dVar.getSubcategoryId() + "");
            }
            if (dVar.getKeywordId() != null && dVar.getKeywordId().length > 0) {
                builderBuildUpon.appendQueryParameter(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_KEYWORD_ID, dVar.getKeywordId()[0] + "");
            }
            if (dVar.getSourcePage() != 0) {
                builderBuildUpon.appendQueryParameter("sourcePage", dVar.getSourcePage() + "");
            }
            if (!TextUtils.isEmpty(dVar.getSourceId())) {
                builderBuildUpon.appendQueryParameter("sourceId", dVar.getSourceId());
            }
            if (dVar.getAlbumId() > 0) {
                builderBuildUpon.appendQueryParameter(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, dVar.getAlbumId() + "");
            }
            if (!TextUtils.isEmpty(dVar.getType())) {
                builderBuildUpon.appendQueryParameter("type", dVar.getType());
            }
            if (dVar.getBroadcastId() > 0) {
                builderBuildUpon.appendQueryParameter("broadcastId", dVar.getBroadcastId() + "");
            }
            if (!TextUtils.isEmpty(dVar.getDropDownStage())) {
                builderBuildUpon.appendQueryParameter("dropDownStage", dVar.getDropDownStage());
            }
            if ("loading".equals(dVar.getPositionName())) {
                builderBuildUpon.appendQueryParameter(com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu, dVar.getX() + "");
                builderBuildUpon.appendQueryParameter("y", dVar.getY() + "");
            }
            if (("my_cooperation".equals(dVar.getPositionName()) || "brocaster_cooperation".equals(dVar.getPositionName())) && !TextUtils.isEmpty(advertis.getRealLink())) {
                builderBuildUpon.appendQueryParameter("realLink", advertis.getRealLink());
            }
            if (!TextUtils.isEmpty(advertis.getPopupId())) {
                builderBuildUpon.appendQueryParameter("popupId", advertis.getPopupId());
            }
            builderBuildUpon.appendQueryParameter("toutiaoType", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK);
            return builderBuildUpon.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public String hD(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return str;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (!com.ximalaya.ting.android.host.util.a.l.c(queryParameterNames)) {
                Uri.Builder builderBuildUpon = Uri.parse(a(uri.buildUpon().clearQuery().build().toString(), false, false)).buildUpon();
                for (String str2 : queryParameterNames) {
                    builderBuildUpon.appendQueryParameter(str2, a(uri.getQueryParameter(str2), false, false));
                }
                return builderBuildUpon.build().toString();
            }
            return a(str, false, false);
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e(e);
            return null;
        }
    }

    public String a(String str, boolean z, boolean z2) {
        if (com.ximalaya.ting.android.host.util.a.j.jK(str)) {
            return null;
        }
        if (z) {
            try {
                str = URLDecoder.decode(str, "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String strReplace = a(a(a(str, this.bXZ, 1), this.bYa, 1), this.bYb, 2).replace(" ", "");
        if (!z2) {
            return strReplace;
        }
        try {
            return URLEncoder.encode(strReplace, "utf-8");
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
            return strReplace;
        } catch (Exception e4) {
            e4.printStackTrace();
            return strReplace;
        }
    }

    private String a(String str, Pattern pattern, int i) {
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group();
            if (strGroup != null) {
                if (strGroup.length() > i && i < strGroup.length() - i) {
                    String upperCase = strGroup.substring(i, strGroup.length() - i).toUpperCase();
                    String str2 = this.bYc.get(upperCase);
                    if (!TextUtils.isEmpty(str2)) {
                        strGroup = str2;
                    } else if ("IMEI".equals(upperCase)) {
                        strGroup = "";
                    }
                }
                matcher.appendReplacement(stringBuffer, strGroup);
            }
        }
        return matcher.appendTail(stringBuffer).toString();
    }

    private String To() {
        com.ximalaya.ting.android.opensdk.util.m mVarFr = com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext);
        String string = mVarFr.getString("ad_first_open_time");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String str = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
        mVarFr.av("ad_first_open_time", str);
        return str;
    }

    private void Tp() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date(jCurrentTimeMillis));
        this.bYc.put("TS", "" + jCurrentTimeMillis);
        this.bYc.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, "" + jCurrentTimeMillis);
        this.bYc.put("clicktime", "" + jCurrentTimeMillis);
        this.bYc.put("CLICKTIME", str);
        this.bYc.put("IP", com.ximalaya.ting.android.host.util.c.c.eC(MainApplication.getMyApplicationContext()));
    }

    private String ao(String str, String str2) {
        if (this.mContext == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append("&appid=1463&device=android&android_id=");
        } else {
            sb.append("?appid=1463&device=android&android_id=");
        }
        try {
            sb.append(Settings.Secure.getString(this.mContext.getContentResolver(), "android_id"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        String strJr = com.ximalaya.ting.android.player.n.jr(com.ximalaya.ting.android.framework.g.u.getIMEI(this.mContext));
        sb.append("&native_device_id=");
        sb.append(strJr);
        sb.append("&clickToken=");
        if (!TextUtils.isEmpty(str2)) {
            try {
                str2 = URLEncoder.encode(str2, "utf-8");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            sb.append(str2);
        }
        return sb.toString();
    }
}
