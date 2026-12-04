package com.cmcm.cmgame.utils;

import android.content.Context;
import android.util.Log;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class r implements com.cmcm.cmgame.k {
    @Override // com.cmcm.cmgame.k
    public void a(Context context, String str, ImageView imageView, int i) {
        Log.e("cmgame", "请重新初始化CmGameSdk.INSTANCE.initCmGameSdk，应用未初始化或发生了内存清理");
    }
}
