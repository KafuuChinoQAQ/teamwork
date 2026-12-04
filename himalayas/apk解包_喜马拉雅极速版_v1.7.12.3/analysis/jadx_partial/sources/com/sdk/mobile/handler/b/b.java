package com.sdk.mobile.handler.b;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.f;
import com.sdk.mobile.manager.login.ctc.ConstantCtc;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import com.sdk.mobile.manager.login.manager.ViewManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3099a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f3100b;
    private HashMap<String, View> c = new HashMap<>();
    private ViewManager d;

    public b(Activity activity, HashMap<String, View> map) {
        a(activity, map);
    }

    public b(Activity activity, HashMap<String, View> map, ViewManager viewManager) {
        this.d = viewManager;
        a(activity, map);
    }

    private void a(Activity activity, HashMap<String, View> map) {
        this.f3100b = activity;
        this.c = map;
    }

    private static void a(View view, int i) {
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(view.getLayoutParams());
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setLayoutParams(new LinearLayout.LayoutParams(marginLayoutParams));
        } catch (Throwable th) {
            c.b(f3099a, "设置控件:《" + view.getId() + "》位置异常！\n" + th, Boolean.valueOf(f.f3030b));
        }
    }

    public void a() {
        ViewManager viewManager = this.d;
        if (viewManager != null) {
            b(viewManager.getViewsBackgroundResource());
            c(this.d.getViewsOffsetY());
            a(this.d.getViewsVisibility());
        }
    }

    public final <T> void a(Map<T, Boolean> map) {
        String str;
        String str2;
        Boolean boolValueOf;
        int iA;
        if (map != null) {
            try {
                for (Map.Entry<T, Boolean> entry : map.entrySet()) {
                    T key = entry.getKey();
                    Boolean value = entry.getValue();
                    if (key != null && value != null) {
                        int i = value.booleanValue() ? 0 : 8;
                        if (key instanceof String) {
                            if (c.b((String) key).booleanValue()) {
                                if (ConstantCucc.IS_AGREE.equals(key) || ConstantCtc.IS_AGREE.equals(key)) {
                                    str = f3099a;
                                    str2 = "暂不支持对协议复选框的显示或隐藏";
                                    boolValueOf = Boolean.valueOf(f.f3030b);
                                } else if (ConstantCucc.OAUTH_LOGIN.equals(key) || ConstantCtc.OAUTH_LOGIN.equals(key)) {
                                    str = f3099a;
                                    str2 = "暂不支持对登陆按钮的显示或隐藏";
                                    boolValueOf = Boolean.valueOf(f.f3030b);
                                } else if (ConstantCucc.OTHER_LOGIN.equals(key) || ConstantCtc.OTHER_LOGIN.equals(key)) {
                                    str = f3099a;
                                    str2 = "暂不支持对其他登陆按钮的显示或隐藏";
                                    boolValueOf = Boolean.valueOf(f.f3030b);
                                } else if (ConstantCucc.SERVICE_AND_PRIVACY.equals(key) || ConstantCtc.SERVICE_AND_PRIVACY.equals(key)) {
                                    str = f3099a;
                                    str2 = "暂不支持对协议的显示或隐藏";
                                    boolValueOf = Boolean.valueOf(f.f3030b);
                                } else {
                                    View viewFindViewById = this.c.get(key);
                                    if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3100b, "id", (String) key)) != 0) {
                                        viewFindViewById = this.f3100b.findViewById(iA);
                                    }
                                    if (viewFindViewById != null) {
                                        viewFindViewById.setVisibility(i);
                                    }
                                }
                                c.c(str, str2, boolValueOf);
                            }
                        } else if (key instanceof View) {
                            ((View) key).setVisibility(i);
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3099a, "《setViewsVisibility》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }

    public final <T> void b(Map<T, Integer> map) {
        int iA;
        if (map != null) {
            try {
                for (Map.Entry<T, Integer> entry : map.entrySet()) {
                    T key = entry.getKey();
                    Integer value = entry.getValue();
                    if (key != null && value != null && value.intValue() != 0) {
                        if (key instanceof String) {
                            if (c.b((String) key).booleanValue()) {
                                View viewFindViewById = this.c.get(key);
                                if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3100b, "id", (String) key)) != 0) {
                                    viewFindViewById = this.f3100b.findViewById(iA);
                                }
                                if (viewFindViewById != null) {
                                    viewFindViewById.setBackgroundResource(value.intValue());
                                }
                            }
                        } else if (key instanceof View) {
                            ((View) key).setBackgroundResource(value.intValue());
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3099a, "《setViewsBackgroundResource》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }

    public final <T> void c(Map<T, Integer> map) {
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
                                if (viewFindViewById == null && (iA = com.sdk.base.framework.g.f.a.a(this.f3100b, "id", (String) key)) != 0) {
                                    viewFindViewById = this.f3100b.findViewById(iA);
                                }
                                if (viewFindViewById != null) {
                                    a(viewFindViewById, value.intValue());
                                }
                            }
                        } else if (key instanceof View) {
                            a((View) key, value.intValue());
                        }
                    }
                }
            } catch (Throwable th) {
                c.b(f3099a, "《setViewsOffsetY》方法异常：\n" + th, Boolean.valueOf(f.f3030b));
            }
        }
    }
}
