package com.cmcm.cmgame.c;

import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    @com.google.gson.a.c(Constants.APP_ID)
    private String app_id;

    @com.google.gson.a.c("channel_id")
    private List<String> channel_id;

    @com.google.gson.a.c("token")
    private String token;

    public f() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ f copy$default(f fVar, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fVar.token;
        }
        if ((i & 2) != 0) {
            list = fVar.channel_id;
        }
        if ((i & 4) != 0) {
            str2 = fVar.app_id;
        }
        return fVar.copy(str, list, str2);
    }

    public final String component1() {
        return this.token;
    }

    public final List<String> component2() {
        return this.channel_id;
    }

    public final String component3() {
        return this.app_id;
    }

    public final f copy(String str, List<String> list, String str2) {
        return new f(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return a.b.b.c.m(this.token, fVar.token) && a.b.b.c.m(this.channel_id, fVar.channel_id) && a.b.b.c.m(this.app_id, fVar.app_id);
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.channel_id;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.app_id;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TokenGetBean(token=" + this.token + ", channel_id=" + this.channel_id + ", app_id=" + this.app_id + ")";
    }

    public f(String str, List<String> list, String str2) {
        this.token = str;
        this.channel_id = list;
        this.app_id = str2;
    }

    public /* synthetic */ f(String str, List list, String str2, int i, a.b.b.a aVar) {
        this((i & 1) != 0 ? (String) null : str, (i & 2) != 0 ? (List) null : list, (i & 4) != 0 ? "funnygame" : str2);
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final List<String> getChannel_id() {
        return this.channel_id;
    }

    public final void setChannel_id(List<String> list) {
        this.channel_id = list;
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final void setApp_id(String str) {
        this.app_id = str;
    }
}
