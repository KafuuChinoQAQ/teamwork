package com.ximalaya.ting.lite.model;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.google.gson.Gson;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    @com.google.gson.a.c(CommandMessage.PARAMS)
    Map<String, String> params;

    @com.google.gson.a.c("QTime")
    int qtime;

    @com.google.gson.a.c("status")
    int status;

    public int getQtime() {
        return this.qtime;
    }

    public void setQtime(int i) {
        this.qtime = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public Map<String, String> getParams() {
        return this.params;
    }

    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    public static g parse(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (g) new Gson().fromJson(str, g.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
