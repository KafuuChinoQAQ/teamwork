package com.ximalaya.ting.android.configurecenter.b;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public android.support.v4.f.a<String, a> diff;

    public static class a {

        @com.google.gson.a.c("data")
        public String data;
        public android.support.v4.f.a<String, List<f>> diffItems;
        public String gourpName;
        public int version;

        public void parseDiffItems() {
            if (TextUtils.isEmpty(this.data)) {
                return;
            }
            try {
                this.diffItems = (android.support.v4.f.a) new Gson().fromJson(this.data, new com.google.gson.c.a<android.support.v4.f.a<String, List<f>>>() { // from class: com.ximalaya.ting.android.configurecenter.b.d.a.1
                }.getType());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
