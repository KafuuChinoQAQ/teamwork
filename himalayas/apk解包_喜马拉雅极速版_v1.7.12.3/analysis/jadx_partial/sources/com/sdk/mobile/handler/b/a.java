package com.sdk.mobile.handler.b;

import android.app.Activity;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import com.sdk.mobile.manager.login.manager.TextViewManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3097a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f3098b;
    private HashMap<String, View> c;
    private TextViewManager d;

    public a(Activity activity, HashMap<String, View> map, TextViewManager textViewManager) {
        super(activity, map);
        this.c = new HashMap<>();
        this.d = textViewManager;
        this.f3098b = activity;
        this.c = map;
    }

    private <T> void d(Map<T, Integer> map) {
        int iA;
        if (map != null) {
            try {
                for (Map.Entry<T, Integer> entry : map.entrySet()) {
                    T key = entry.getKey();
                    Integer value = entry.getValue();
                    if (key != null && value != null) {
                        if (key instanceof String) {
                            if (c.b((String) key).booleanValue()) {
                                View viewFindViewById = this.c.get(key);
                                if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3098b, "id", (String) key)) != 0) {
                                    viewFindViewById = this.f3098b.findViewById(iA);
                                }
                                if (viewFindViewById instanceof TextView) {
                                    ((TextView) viewFindViewById).setTextSize(value.intValue());
                                }
                            }
                        } else if (key instanceof TextView) {
                            ((TextView) key).setTextSize(value.intValue());
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3097a, "《setViewsTextSize》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }

    private <T> void e(Map<T, Boolean> map) {
        TextPaint paint;
        boolean zBooleanValue;
        int iA;
        if (map != null) {
            try {
                for (Map.Entry<T, Boolean> entry : map.entrySet()) {
                    T key = entry.getKey();
                    Boolean value = entry.getValue();
                    if (key != null && value != null) {
                        if (key instanceof String) {
                            if (c.b((String) key).booleanValue()) {
                                View viewFindViewById = this.c.get(key);
                                if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3098b, "id", (String) key)) != 0) {
                                    viewFindViewById = this.f3098b.findViewById(iA);
                                }
                                if (viewFindViewById != null) {
                                    paint = ((TextView) viewFindViewById).getPaint();
                                    zBooleanValue = value.booleanValue();
                                    paint.setFakeBoldText(zBooleanValue);
                                }
                            }
                        } else if (key instanceof View) {
                            paint = ((TextView) key).getPaint();
                            zBooleanValue = value.booleanValue();
                            paint.setFakeBoldText(zBooleanValue);
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3097a, "《setViewsBold》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }

    private <T> void f(Map<T, Integer> map) {
        int iA;
        if (map != null) {
            try {
                for (Map.Entry<T, Integer> entry : map.entrySet()) {
                    T key = entry.getKey();
                    Integer value = entry.getValue();
                    if (key != null && value != null) {
                        if (key instanceof String) {
                            if (c.b((String) key).booleanValue()) {
                                View viewFindViewById = this.c.get(key);
                                if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3098b, "id", (String) key)) != 0) {
                                    viewFindViewById = this.f3098b.findViewById(iA);
                                }
                                if (viewFindViewById instanceof TextView) {
                                    ((TextView) viewFindViewById).setTextColor(value.intValue());
                                }
                            }
                        } else if (key instanceof TextView) {
                            ((TextView) key).setTextColor(value.intValue());
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3097a, "《setViewsTextColor》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }

    @Override // com.sdk.mobile.handler.b.b
    public final void a() {
        int iA;
        TextViewManager textViewManager = this.d;
        if (textViewManager != null) {
            super.b(textViewManager.getViewsBackgroundResource());
            super.c(this.d.getViewsOffsetY());
            super.a(this.d.getViewsVisibility());
            Map<String, String> viewsText = this.d.getViewsText();
            if (viewsText != null) {
                try {
                    for (Map.Entry<String, String> entry : viewsText.entrySet()) {
                        Object key = entry.getKey();
                        String value = entry.getValue();
                        if (key != null && value != null) {
                            if (key instanceof String) {
                                if (c.b((String) key).booleanValue()) {
                                    View viewFindViewById = this.c.get(key);
                                    if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3098b, "id", (String) key)) != 0) {
                                        viewFindViewById = this.f3098b.findViewById(iA);
                                    }
                                    if (viewFindViewById instanceof TextView) {
                                        ((TextView) viewFindViewById).setText(value);
                                    }
                                }
                            } else if (key instanceof TextView) {
                                ((TextView) key).setText(value);
                            }
                        }
                    }
                } catch (Throwable th) {
                    c.b(f3097a, "《setViewsText》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
                }
            }
            d(this.d.getViewsTextSize());
            f(this.d.getViewsTextColor());
            e(this.d.getViewsBold());
        }
    }
}
