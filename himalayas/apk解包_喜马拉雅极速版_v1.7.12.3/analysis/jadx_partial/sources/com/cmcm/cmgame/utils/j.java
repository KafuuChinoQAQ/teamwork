package com.cmcm.cmgame.utils;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class j {
    public static boolean a(View view) {
        if (view == null || view.getVisibility() != 0 || view.getParent() == null) {
            return false;
        }
        View view2 = view;
        for (int i = 0; i < 5; i++) {
            if (view2 != null && (view2.getParent() instanceof View) && (view2 = (View) view2.getParent()) != null && view2.getVisibility() != 0) {
                return false;
            }
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        double dWidth = rect.width() * rect.height();
        double width = view.getWidth() * view.getHeight();
        Double.isNaN(width);
        return dWidth >= width * 0.800000011920929d;
    }
}
