package com.sina.weibo.sdk.b;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.StateSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static final String TAG;
    private static final String[] aYg;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ResourceManager.java", h.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "org.xmlpull.v1.XmlPullParser:android.view.ViewGroup", "parser:root", "", "android.view.View"), 305);
    }

    static {
        ajc$preClinit();
        TAG = h.class.getName();
        aYg = new String[]{"drawable-xxhdpi", "drawable-xhdpi", "drawable-hdpi", "drawable-mdpi", "drawable-ldpi", "drawable"};
    }

    public static String e(Context context, String str, String str2, String str3) {
        Locale language = getLanguage();
        if (Locale.SIMPLIFIED_CHINESE.equals(language) || ("zh".equals(language.getLanguage()) && language.getCountry().contains("CN"))) {
            return str2;
        }
        return (Locale.TRADITIONAL_CHINESE.equals(language) || ("zh".equals(language.getLanguage()) && language.getCountry().contains("TW"))) ? str3 : str;
    }

    public static Locale getLanguage() {
        Locale locale = Locale.getDefault();
        return (Locale.SIMPLIFIED_CHINESE.equals(locale) || Locale.TRADITIONAL_CHINESE.equals(locale) || (locale.getLanguage().equals("zh") && (locale.getCountry().contains("CN") || locale.getCountry().contains("TW")))) ? locale : Locale.ENGLISH;
    }

    public static ColorStateList q(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, StateSet.WILD_CARD}, new int[]{i2, i2, i2, i});
    }
}
