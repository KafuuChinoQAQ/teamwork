package com.c.a.a.b;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    boolean equalsAdData(b bVar);

    double getAPPPrice();

    int getAPPScore();

    int getAPPStatus();

    int getAdPatternType();

    String getDesc();

    long getDownloadCount();

    String getIconUrl();

    List<String> getImgList();

    String getImgUrl();

    int getProgress();

    String getTitle();

    boolean isAPP();

    void negativeFeedback();

    void onClicked(View view);

    void onExposured(View view);
}
