package com.ximalaya.ting.lite.b;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.model.search.SearchHotWord;
import com.ximalaya.ting.lite.fragment.SearchAlbumFragment;
import com.ximalaya.ting.lite.fragment.SearchAnchorFragment;
import com.ximalaya.ting.lite.fragment.SearchAudioFragment;
import com.ximalaya.ting.lite.fragment.SearchTrackFragment;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class s {

    public interface a<T> {
        T nf(String str);
    }

    public static com.ximalaya.ting.android.framework.adapter.c.a a(com.ximalaya.ting.lite.model.i iVar, Bundle bundle) {
        if (iVar == null || TextUtils.isEmpty(iVar.getTypeValue())) {
            return null;
        }
        String typeValue = iVar.getTypeValue();
        String typeName = iVar.getTypeName();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("core", typeValue);
        if ("album".equals(typeValue)) {
            return new com.ximalaya.ting.android.framework.adapter.c.a(SearchAlbumFragment.class, bq(typeName, "专辑"), bundle);
        }
        if ("track".equals(typeValue)) {
            return new com.ximalaya.ting.android.framework.adapter.c.a(SearchTrackFragment.class, bq(typeName, "声音"), bundle);
        }
        if ("live".equals(typeValue)) {
            return new com.ximalaya.ting.android.framework.adapter.c.a(SearchAudioFragment.class, bq(typeName, "广播"), bundle);
        }
        if ("user1".equals(typeValue) || com.ximalaya.ting.android.host.xdcs.a.b.USER.equals(typeValue)) {
            return new com.ximalaya.ting.android.framework.adapter.c.a(SearchAnchorFragment.class, bq(typeName, "主播"), bundle);
        }
        return null;
    }

    public static String bq(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static boolean a(BaseFragment2 baseFragment2, View view, SearchHotWord searchHotWord) {
        if (searchHotWord == null || baseFragment2 == null || !baseFragment2.IX()) {
            return false;
        }
        if (!TextUtils.isEmpty(searchHotWord.getUrl())) {
            baseFragment2.F(NativeHybridFragment.f(searchHotWord.getUrl(), true));
            return true;
        }
        switch (searchHotWord.getThroughType()) {
            case 1:
                com.ximalaya.ting.android.host.manager.z.a.a(searchHotWord.getTgId(), 8, 9, (String) null, (String) null, -1, baseFragment2.eY());
                return true;
            case 2:
                com.ximalaya.ting.android.host.util.c.d.a(baseFragment2.getContext(), searchHotWord.getTgId(), 9, view);
                return true;
            case 3:
                baseFragment2.F(q.f(searchHotWord.getTgId(), 9));
                return true;
            case 4:
                Bundle bundle = new Bundle();
                bundle.putString("extra_url", com.ximalaya.ting.android.host.util.b.e.aad().aaP() + "\\" + searchHotWord.getTgId());
                bundle.putInt("web_view_type", 8);
                baseFragment2.a(NativeHybridFragment.class, bundle);
                return true;
            case 5:
                baseFragment2.F(NativeHybridFragment.f(searchHotWord.getUrl(), true));
                return true;
            case 6:
                baseFragment2.F(NativeHybridFragment.f(searchHotWord.getUrl(), false));
                return true;
            default:
                return false;
        }
    }

    public static CharSequence br(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (str.length() > 16) {
            str = str.substring(0, 16) + "...";
        }
        String str3 = "相关内容";
        if ("album".equals(str2)) {
            str3 = "相关节目";
        } else if ("track".equals(str2)) {
            str3 = "相关声音";
        } else if ("user2".equals(str2)) {
            str3 = "相关用户";
        } else if ("live".equals(str2)) {
            str3 = "相关广播";
        } else if ("video".equals(str2)) {
            str3 = "相关视频";
        } else if ("dub".equals(str2)) {
            str3 = "相关趣配音";
        } else if ("chosen".equals(str2)) {
            str3 = "相关精选";
        } else if ("ebook".equals(str2)) {
            str3 = "相关小说";
        } else if ("liveroom".equals(str2)) {
            str3 = "相关直播";
        } else if ("user1".equals(str2) || com.ximalaya.ting.android.host.xdcs.a.b.USER.equals(str2)) {
            str3 = "相关主播";
        }
        SpannableString spannableString = new SpannableString("\"" + str + "\"\n没有找到" + str3);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#666666"));
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(com.ximalaya.ting.android.framework.g.b.d(CommonRequestM.getContext(), 15.0f));
        spannableString.setSpan(foregroundColorSpan, 0, str.length() + 2, 18);
        spannableString.setSpan(absoluteSizeSpan, 0, str.length() + 2, 18);
        return spannableString;
    }

    public static CharSequence nT(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (str.length() > 20) {
            str = new StringBuilder(str.substring(0, 20) + "...").toString();
        }
        return Html.fromHtml("暂无相关内容版权。以下为 “<font color=\"#f86442\">" + str + "</font>” 的相关内容结果");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj, Class<?> cls) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T a(Object obj, Class<?> cls, T t) {
        return (obj == 0 || !cls.isInstance(obj)) ? t : obj;
    }

    public static CharSequence aBq() {
        return String.valueOf("没有找到相关结果");
    }

    public static void a(View view, ViewGroup.LayoutParams layoutParams, BaseFragment.a aVar, int i, int i2, int i3) {
        if (layoutParams == null || view == null) {
            return;
        }
        Context context = view.getContext();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (aVar == BaseFragment.a.LOADING) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.ximalaya.ting.android.framework.g.b.d(context, i);
            } else if (aVar == BaseFragment.a.NETWOEKERROR) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.ximalaya.ting.android.framework.g.b.d(context, i2);
            } else if (aVar == BaseFragment.a.NOCONTENT) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.ximalaya.ting.android.framework.g.b.d(context, i3);
            }
        }
    }

    public static <T> List<T> a(String str, a<T> aVar) {
        if (TextUtils.isEmpty(str) || aVar == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                T tNf = aVar.nf(jSONArray.optString(i));
                if (tNf != null) {
                    arrayList.add(tNf);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
