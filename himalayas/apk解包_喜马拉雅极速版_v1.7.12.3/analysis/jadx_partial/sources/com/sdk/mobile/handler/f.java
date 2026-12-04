package com.sdk.mobile.handler;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sdk.mobile.manager.login.ctc.ConstantCtc;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sdk.mobile.manager.login.manager.UiConfig;
import com.sdk.mobile.manager.login.views.AppName;
import com.sdk.mobile.manager.login.views.Brand;
import com.sdk.mobile.manager.login.views.LocalMobile;
import com.sdk.mobile.manager.login.views.LoginButton;
import com.sdk.mobile.manager.login.views.Logo;
import com.sdk.mobile.manager.login.views.NavigationBar;
import com.sdk.mobile.manager.login.views.OtherLogin;
import com.sdk.mobile.manager.login.views.Protocol;
import com.umeng.commonsdk.proguard.ap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3105a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UiConfig f3106b;
    private HashMap<String, View> c;

    public f(UiConfig uiConfig, HashMap<String, View> map) {
        this.f3106b = uiConfig;
        this.c = map;
    }

    static /* synthetic */ void a(f fVar, View view, int i) {
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(new LinearLayout.LayoutParams(marginLayoutParams));
        } catch (Throwable th) {
            com.sdk.base.framework.b.a.c.b(f3105a, "设置控件:《" + view.getId() + "》位置异常！\n" + th, Boolean.valueOf(com.sdk.base.framework.d.f.f3030b));
        }
    }

    static /* synthetic */ void b(f fVar, View view, int i) {
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
            marginLayoutParams.setMargins(i, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(new LinearLayout.LayoutParams(marginLayoutParams));
        } catch (Throwable th) {
            com.sdk.base.framework.b.a.c.b(f3105a, "设置控件:《" + view.getId() + "》位置异常！\n" + th, Boolean.valueOf(com.sdk.base.framework.d.f.f3030b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x020e A[PHI: r3 r4 r5
      0x020e: PHI (r3v66 android.widget.CheckBox) = (r3v30 android.widget.CheckBox), (r3v75 android.widget.CheckBox) binds: [B:234:0x04da, B:107:0x020c] A[DONT_GENERATE, DONT_INLINE]
      0x020e: PHI (r4v72 com.sdk.mobile.manager.login.views.Protocol) = (r4v30 com.sdk.mobile.manager.login.views.Protocol), (r4v75 com.sdk.mobile.manager.login.views.Protocol) binds: [B:234:0x04da, B:107:0x020c] A[DONT_GENERATE, DONT_INLINE]
      0x020e: PHI (r5v58 int) = (r5v28 int), (r5v67 int) binds: [B:234:0x04da, B:107:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0318 A[PHI: r5
      0x0318: PHI (r5v47 android.widget.ImageView) = (r5v11 android.widget.ImageView), (r5v49 android.widget.ImageView) binds: [B:278:0x05c7, B:153:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:164:0x0344 A[PHI: r3 r4 r5
      0x0344: PHI (r3v44 int) = (r3v8 int), (r3v47 int) binds: [B:286:0x05ee, B:163:0x0342] A[DONT_GENERATE, DONT_INLINE]
      0x0344: PHI (r4v48 com.sdk.mobile.manager.login.views.LocalMobile) = (r4v12 com.sdk.mobile.manager.login.views.LocalMobile), (r4v51 com.sdk.mobile.manager.login.views.LocalMobile) binds: [B:286:0x05ee, B:163:0x0342] A[DONT_GENERATE, DONT_INLINE]
      0x0344: PHI (r5v43 android.widget.EditText) = (r5v9 android.widget.EditText), (r5v45 android.widget.EditText) binds: [B:286:0x05ee, B:163:0x0342] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x03b1 A[PHI: r3 r4 r5
      0x03b1: PHI (r3v38 android.widget.TextView) = (r3v5 android.widget.TextView), (r3v39 android.widget.TextView) binds: [B:307:0x0649, B:186:0x03af] A[DONT_GENERATE, DONT_INLINE]
      0x03b1: PHI (r4v36 com.sdk.mobile.manager.login.views.AppName) = (r4v5 com.sdk.mobile.manager.login.views.AppName), (r4v39 com.sdk.mobile.manager.login.views.AppName) binds: [B:307:0x0649, B:186:0x03af] A[DONT_GENERATE, DONT_INLINE]
      0x03b1: PHI (r5v34 int) = (r5v5 int), (r5v39 int) binds: [B:307:0x0649, B:186:0x03af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a() {
        AppName appName;
        TextView textView;
        int textSize;
        TextView textView2;
        int color;
        LocalMobile localMobile;
        EditText editText;
        int textSize2;
        ImageView imageView;
        LoginButton loginButton;
        HashMap<String, View> map;
        String str;
        Protocol protocol;
        CheckBox checkBox;
        int checkBoxStyle;
        TextView textView3;
        OtherLogin otherLogin;
        f fVar;
        TextPaint paint;
        boolean zIsBold;
        if (this.f3106b == null || this.c == null) {
            return;
        }
        h hVar = new h(this);
        g gVar = new g(this);
        for (Map.Entry<String, View> entry : this.c.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            byte b2 = -1;
            int i = 0;
            switch (key.hashCode()) {
                case -1361230470:
                    if (key.equals(ConstantCucc.OTHER_LOGIN)) {
                        b2 = 7;
                    }
                    break;
                case -1017100101:
                    if (key.equals(ConstantCtc.NAVIGATION_BAR)) {
                        b2 = ap.k;
                    }
                    break;
                case -989163880:
                    if (key.equals(ConstantCucc.PROTOCOL)) {
                        b2 = 6;
                    }
                    break;
                case -951993196:
                    if (key.equals(ConstantCtc.OAUTH_LOGIN)) {
                        b2 = 12;
                    }
                    break;
                case -879318579:
                    if (key.equals(ConstantCtc.OTHER_LOGIN)) {
                        b2 = ap.m;
                    }
                    break;
                case -786964134:
                    if (key.equals(ConstantCtc.BRAND)) {
                        b2 = 9;
                    }
                    break;
                case 14527767:
                    if (key.equals(ConstantCtc.OAUTH_MOBILE_ET)) {
                        b2 = 10;
                    }
                    break;
                case 93997959:
                    if (key.equals("brand")) {
                        b2 = 1;
                    }
                    break;
                case 112936486:
                    if (key.equals(ConstantCtc.OAUTH_LOGO)) {
                        b2 = 11;
                    }
                    break;
                case 161362923:
                    if (key.equals(ConstantCtc.PROTOCOL)) {
                        b2 = ap.l;
                    }
                    break;
                case 171412328:
                    if (key.equals(ConstantCucc.NAVIGATION_BAR)) {
                        b2 = 5;
                    }
                    break;
                case 437703617:
                    if (key.equals(ConstantCucc.OAUTH_LOGIN)) {
                        b2 = 4;
                    }
                    break;
                case 1122498131:
                    if (key.equals(ConstantCucc.OAUTH_LOGO)) {
                        b2 = 3;
                    }
                    break;
                case 1167648233:
                    if (key.equals(ConstantCucc.APP_NAME)) {
                        b2 = 0;
                    }
                    break;
                case 1391295940:
                    if (key.equals(ConstantCucc.OAUTH_MOBILE_ET)) {
                        b2 = 2;
                    }
                    break;
                case 1637776060:
                    if (key.equals(ConstantCtc.APP_NAME)) {
                        b2 = 8;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    appName = hVar.f3108a.f3106b.getAppName();
                    if (appName != null) {
                        textView = (TextView) value;
                        textView.setVisibility(appName.isShow() ? 0 : 8);
                        a(hVar.f3108a, textView, appName.getOffsetY());
                        int textColor = appName.getTextColor();
                        if (textColor != 0) {
                            textView.setTextColor(textColor);
                        }
                        textSize = appName.getTextSize();
                        if (textSize != 0) {
                            textView.setTextSize(textSize);
                        }
                        paint = textView.getPaint();
                        zIsBold = appName.isBold();
                        paint.setFakeBoldText(zIsBold);
                    }
                    break;
                case 1:
                    Brand brand = hVar.f3108a.f3106b.getBrand();
                    if (brand != null) {
                        textView2 = (TextView) value;
                        textView2.setVisibility(brand.isShow() ? 0 : 8);
                        a(hVar.f3108a, textView2, brand.getOffsetY());
                        color = brand.getColor();
                        if (color != 0) {
                            textView2.setTextColor(color);
                        }
                    }
                    break;
                case 2:
                    localMobile = hVar.f3108a.f3106b.getLocalMobile();
                    if (localMobile != null) {
                        editText = (EditText) value;
                        a(hVar.f3108a, value, localMobile.getOffsetY());
                        int textColor2 = localMobile.getTextColor();
                        if (textColor2 != 0) {
                            editText.setTextColor(textColor2);
                        }
                        textSize2 = localMobile.getTextSize();
                        if (textSize2 != 0) {
                            editText.setTextSize(textSize2);
                        }
                        paint = editText.getPaint();
                        zIsBold = localMobile.isBold();
                        paint.setFakeBoldText(zIsBold);
                    }
                    break;
                case 3:
                    Logo logo = hVar.f3108a.f3106b.getLogo();
                    if (logo != null) {
                        imageView = (ImageView) value;
                        int height = logo.getHeight();
                        int width = logo.getWidth();
                        if (height != 0 && width != 0) {
                            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                            layoutParams.height = height;
                            layoutParams.width = width;
                            imageView.setLayoutParams(layoutParams);
                        }
                        a(hVar.f3108a, value, logo.getOffsetY());
                        int src = logo.getSrc();
                        if (src != 0) {
                            imageView.setImageResource(src);
                        }
                        if (!logo.isShow()) {
                            i = 8;
                        }
                        imageView.setVisibility(i);
                    }
                    break;
                case 4:
                    loginButton = hVar.f3108a.f3106b.getLoginButton();
                    if (loginButton != null) {
                        int height2 = loginButton.getHeight();
                        int width2 = loginButton.getWidth();
                        if (height2 != 0 && width2 != 0) {
                            ViewGroup.LayoutParams layoutParams2 = value.getLayoutParams();
                            layoutParams2.height = height2;
                            layoutParams2.width = width2;
                            value.setLayoutParams(layoutParams2);
                        }
                        a(hVar.f3108a, value, loginButton.getOffsetY());
                        if (com.sdk.base.framework.b.a.c.b(loginButton.getText()).booleanValue()) {
                            ((Button) value).setText(loginButton.getText());
                        }
                    }
                    break;
                case 5:
                    NavigationBar navigationBar = hVar.f3108a.f3106b.getNavigationBar();
                    if (navigationBar != null) {
                        int backgroundColor = navigationBar.getBackgroundColor();
                        if (backgroundColor != -2) {
                            ((LinearLayout) value).setBackgroundColor(backgroundColor);
                        }
                        int backButtonBackground = navigationBar.getBackButtonBackground();
                        if (backButtonBackground != 0) {
                            ((Button) hVar.f3108a.c.get(ConstantCucc.OAUTH_BACK)).setBackgroundResource(backButtonBackground);
                        }
                        int textColor3 = navigationBar.getTextColor();
                        TextView textView4 = (TextView) hVar.f3108a.c.get(ConstantCucc.OAUTH_TITLE);
                        if (textColor3 != 0) {
                            textView4.setTextColor(textColor3);
                        }
                        String text = navigationBar.getText();
                        if (com.sdk.base.framework.b.a.c.b(text).booleanValue()) {
                            textView4.setText(text);
                        }
                        int textSize3 = navigationBar.getTextSize();
                        if (textSize3 != 0) {
                            textView4.setTextSize(textSize3);
                        }
                        if (navigationBar.isBold()) {
                            textView4.setTypeface(Typeface.defaultFromStyle(1));
                        }
                        if (!navigationBar.isShowLine()) {
                            map = hVar.f3108a.c;
                            str = ConstantCucc.NAVIGATION_BAR_LINE;
                            ((TextView) map.get(str)).setVisibility(8);
                        }
                    }
                    break;
                case 6:
                    protocol = hVar.f3108a.f3106b.getProtocol();
                    if (protocol != null) {
                        a(hVar.f3108a, value, protocol.getOffsetY());
                        int textColor4 = protocol.getTextColor();
                        int textSize4 = protocol.getTextSize();
                        String text2 = protocol.getText();
                        TextView textView5 = (TextView) hVar.f3108a.c.get(ConstantCucc.SERVICE_AND_PRIVACY);
                        if (textColor4 != 0) {
                            textView5.setTextColor(textColor4);
                        }
                        if (textSize4 != 0) {
                            textView5.setTextSize(textSize4);
                        }
                        if (com.sdk.base.framework.b.a.c.b(text2).booleanValue()) {
                            textView5.setText(text2);
                        }
                        TextView textView6 = (TextView) hVar.f3108a.c.get(protocol.getCustomProtocol1_id());
                        String customProtocol1_text = protocol.getCustomProtocol1_text();
                        if (textView6 != null) {
                            if (textColor4 != 0) {
                                textView6.setTextColor(textColor4);
                            }
                            if (textSize4 != 0) {
                                textView6.setTextSize(textSize4);
                            }
                            if (com.sdk.base.framework.b.a.c.b(customProtocol1_text).booleanValue()) {
                                textView6.setText(customProtocol1_text);
                            }
                        }
                        TextView textView7 = (TextView) hVar.f3108a.c.get(protocol.getCustomProtocol2_id());
                        String customProtocol2_text = protocol.getCustomProtocol2_text();
                        if (textView7 != null) {
                            if (textColor4 != 0) {
                                textView7.setTextColor(textColor4);
                            }
                            if (textSize4 != 0) {
                                textView7.setTextSize(textSize4);
                            }
                            if (com.sdk.base.framework.b.a.c.b(customProtocol2_text).booleanValue()) {
                                textView7.setText(customProtocol2_text);
                            }
                        }
                        TextView textView8 = (TextView) hVar.f3108a.c.get(ConstantCucc.LOGIN_BEFORE_TEXT);
                        TextView textView9 = (TextView) hVar.f3108a.c.get(ConstantCucc.AUTHORIZE_APP);
                        if (protocol.getOtherTextColor() != 0) {
                            textView8.setTextColor(protocol.getOtherTextColor());
                            textView9.setTextColor(protocol.getOtherTextColor());
                        }
                        checkBox = (CheckBox) hVar.f3108a.c.get(ConstantCucc.IS_AGREE);
                        checkBoxStyle = protocol.getCheckBoxStyle();
                        if (checkBoxStyle != 0) {
                            checkBox.setBackgroundResource(checkBoxStyle);
                        }
                        checkBox.setChecked(protocol.isCheck());
                    }
                    break;
                case 7:
                    textView3 = (TextView) value;
                    otherLogin = hVar.f3108a.f3106b.getOtherLogin();
                    if (otherLogin != null) {
                        int color2 = otherLogin.getColor();
                        if (color2 != 0) {
                            textView3.setTextColor(color2);
                        }
                        String text3 = otherLogin.getText();
                        if (com.sdk.base.framework.b.a.c.b(text3).booleanValue()) {
                            textView3.setText(text3);
                        }
                        textView3.getPaint().setFakeBoldText(otherLogin.isBold());
                        if (!otherLogin.isShow()) {
                            textView3.setVisibility(8);
                        }
                        fVar = hVar.f3108a;
                        b(fVar, textView3, otherLogin.getOffsetX());
                    }
                    break;
                case 8:
                    appName = gVar.f3107a.f3106b.getAppName();
                    if (appName != null) {
                        textView = (TextView) value;
                        textView.setVisibility(appName.isShow() ? 0 : 8);
                        a(gVar.f3107a, textView, appName.getOffsetY());
                        int textColor5 = appName.getTextColor();
                        if (textColor5 != 0) {
                            textView.setTextColor(textColor5);
                        }
                        textSize = appName.getTextSize();
                        if (textSize != 0) {
                            textView.setTextSize(textSize);
                        }
                        paint = textView.getPaint();
                        zIsBold = appName.isBold();
                        paint.setFakeBoldText(zIsBold);
                    }
                    break;
                case 9:
                    Brand brand2 = gVar.f3107a.f3106b.getBrand();
                    if (brand2 != null) {
                        textView2 = (TextView) value;
                        textView2.setVisibility(brand2.isShow() ? 0 : 8);
                        a(gVar.f3107a, textView2, brand2.getOffsetY());
                        color = brand2.getColor();
                        if (color != 0) {
                            textView2.setTextColor(color);
                        }
                    }
                    break;
                case 10:
                    localMobile = gVar.f3107a.f3106b.getLocalMobile();
                    if (localMobile != null) {
                        editText = (EditText) value;
                        a(gVar.f3107a, value, localMobile.getOffsetY());
                        int textColor6 = localMobile.getTextColor();
                        if (textColor6 != 0) {
                            editText.setTextColor(textColor6);
                        }
                        textSize2 = localMobile.getTextSize();
                        if (textSize2 != 0) {
                            editText.setTextSize(textSize2);
                        }
                        paint = editText.getPaint();
                        zIsBold = localMobile.isBold();
                        paint.setFakeBoldText(zIsBold);
                    }
                    break;
                case 11:
                    Logo logo2 = gVar.f3107a.f3106b.getLogo();
                    if (logo2 != null) {
                        imageView = (ImageView) value;
                        int height3 = logo2.getHeight();
                        int width3 = logo2.getWidth();
                        if (height3 != 0 && width3 != 0) {
                            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                            layoutParams3.height = height3;
                            layoutParams3.width = width3;
                            imageView.setLayoutParams(layoutParams3);
                        }
                        a(gVar.f3107a, value, logo2.getOffsetY());
                        int src2 = logo2.getSrc();
                        if (src2 != 0) {
                            imageView.setImageResource(src2);
                        }
                        if (!logo2.isShow()) {
                            i = 8;
                        }
                        imageView.setVisibility(i);
                    }
                    break;
                case 12:
                    loginButton = gVar.f3107a.f3106b.getLoginButton();
                    if (loginButton != null) {
                        int height4 = loginButton.getHeight();
                        int width4 = loginButton.getWidth();
                        if (height4 != 0 && width4 != 0) {
                            ViewGroup.LayoutParams layoutParams4 = value.getLayoutParams();
                            layoutParams4.height = height4;
                            layoutParams4.width = width4;
                            value.setLayoutParams(layoutParams4);
                        }
                        a(gVar.f3107a, value, loginButton.getOffsetY());
                        if (com.sdk.base.framework.b.a.c.b(loginButton.getText()).booleanValue()) {
                            ((Button) value).setText(loginButton.getText());
                        }
                    }
                    break;
                case 13:
                    NavigationBar navigationBar2 = gVar.f3107a.f3106b.getNavigationBar();
                    if (navigationBar2 != null) {
                        int backgroundColor2 = navigationBar2.getBackgroundColor();
                        if (backgroundColor2 != -2) {
                            ((LinearLayout) value).setBackgroundColor(backgroundColor2);
                        }
                        int backButtonBackground2 = navigationBar2.getBackButtonBackground();
                        if (backButtonBackground2 != 0) {
                            ((Button) gVar.f3107a.c.get(ConstantCtc.OAUTH_BACK)).setBackgroundResource(backButtonBackground2);
                        }
                        int textColor7 = navigationBar2.getTextColor();
                        TextView textView10 = (TextView) gVar.f3107a.c.get(ConstantCtc.OAUTH_TITLE);
                        if (textColor7 != 0) {
                            textView10.setTextColor(textColor7);
                        }
                        String text4 = navigationBar2.getText();
                        if (com.sdk.base.framework.b.a.c.b(text4).booleanValue()) {
                            textView10.setText(text4);
                        }
                        int textSize5 = navigationBar2.getTextSize();
                        if (textSize5 != 0) {
                            textView10.setTextSize(textSize5);
                        }
                        if (navigationBar2.isBold()) {
                            textView10.setTypeface(Typeface.defaultFromStyle(1));
                        }
                        if (!navigationBar2.isShowLine()) {
                            map = gVar.f3107a.c;
                            str = ConstantCtc.NAVIGATION_BAR_LINE;
                            ((TextView) map.get(str)).setVisibility(8);
                        }
                    }
                    break;
                case 14:
                    protocol = gVar.f3107a.f3106b.getProtocol();
                    if (protocol != null) {
                        a(gVar.f3107a, value, protocol.getOffsetY());
                        int textColor8 = protocol.getTextColor();
                        int textSize6 = protocol.getTextSize();
                        String text5 = protocol.getText();
                        TextView textView11 = (TextView) gVar.f3107a.c.get(ConstantCtc.SERVICE_AND_PRIVACY);
                        if (com.sdk.base.framework.b.a.c.b(text5).booleanValue()) {
                            textView11.setText(text5);
                        }
                        if (textColor8 != 0) {
                            textView11.setTextColor(textColor8);
                        }
                        if (textSize6 != 0) {
                            textView11.setTextSize(textSize6);
                        }
                        TextView textView12 = (TextView) gVar.f3107a.c.get(protocol.getCustomProtocol1_id());
                        String customProtocol1_text2 = protocol.getCustomProtocol1_text();
                        if (textView12 != null) {
                            if (com.sdk.base.framework.b.a.c.b(customProtocol1_text2).booleanValue()) {
                                textView12.setText(customProtocol1_text2);
                            }
                            if (textColor8 != 0) {
                                textView12.setTextColor(textColor8);
                            }
                            if (textSize6 != 0) {
                                textView12.setTextSize(textSize6);
                            }
                        }
                        TextView textView13 = (TextView) gVar.f3107a.c.get(protocol.getCustomProtocol2_id());
                        String customProtocol2_text2 = protocol.getCustomProtocol2_text();
                        if (textView13 != null) {
                            if (com.sdk.base.framework.b.a.c.b(customProtocol2_text2).booleanValue()) {
                                textView13.setText(customProtocol2_text2);
                            }
                            if (textColor8 != 0) {
                                textView13.setTextColor(textColor8);
                            }
                            if (textSize6 != 0) {
                                textView13.setTextSize(textSize6);
                            }
                        }
                        TextView textView14 = (TextView) gVar.f3107a.c.get(ConstantCtc.LOGIN_BEFORE_TEXT);
                        TextView textView15 = (TextView) gVar.f3107a.c.get(ConstantCtc.AUTHORIZE_APP);
                        if (protocol.getOtherTextColor() != 0) {
                            textView14.setTextColor(protocol.getOtherTextColor());
                            textView15.setTextColor(protocol.getOtherTextColor());
                        }
                        checkBox = (CheckBox) gVar.f3107a.c.get(ConstantCtc.IS_AGREE);
                        checkBoxStyle = protocol.getCheckBoxStyle();
                        if (checkBoxStyle != 0) {
                            checkBox.setBackgroundResource(checkBoxStyle);
                        }
                        checkBox.setChecked(protocol.isCheck());
                    }
                    break;
                case 15:
                    textView3 = (TextView) value;
                    otherLogin = gVar.f3107a.f3106b.getOtherLogin();
                    if (otherLogin != null) {
                        int color3 = otherLogin.getColor();
                        if (color3 != 0) {
                            textView3.setTextColor(color3);
                        }
                        String text6 = otherLogin.getText();
                        if (com.sdk.base.framework.b.a.c.b(text6).booleanValue()) {
                            textView3.setText(text6);
                        }
                        textView3.getPaint().setFakeBoldText(otherLogin.isBold());
                        if (!otherLogin.isShow()) {
                            textView3.setVisibility(8);
                        }
                        fVar = gVar.f3107a;
                        b(fVar, textView3, otherLogin.getOffsetX());
                    }
                    break;
            }
        }
    }
}
