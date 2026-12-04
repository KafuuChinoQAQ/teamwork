package com.cmcm.cmgame.gamedata.b;

import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    @com.google.gson.a.c("back_position")
    private int back_position;

    @com.google.gson.a.c("gameLoadingImg")
    private String gameLoadingImg;

    @com.google.gson.a.c("game_channel_id")
    private String game_channel_id;

    @com.google.gson.a.c("h5_game_url")
    private String h5_game_url;

    @com.google.gson.a.c("h5_game_ver")
    private String h5_game_ver;

    @com.google.gson.a.c("pkg_root_url")
    private String pkg_root_url;

    @com.google.gson.a.c("pkg_ver")
    private String pkg_ver;

    @com.google.gson.a.c("rewardvideoid")
    private String rewardvideoid;

    public k() {
        this(null, null, null, null, null, 0, null, null, 255, null);
    }

    public final String component1() {
        return this.h5_game_url;
    }

    public final String component2() {
        return this.h5_game_ver;
    }

    public final String component3() {
        return this.pkg_root_url;
    }

    public final String component4() {
        return this.pkg_ver;
    }

    public final String component5() {
        return this.game_channel_id;
    }

    public final int component6() {
        return this.back_position;
    }

    public final String component7() {
        return this.rewardvideoid;
    }

    public final String component8() {
        return this.gameLoadingImg;
    }

    public final k copy(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7) {
        a.b.b.c.i(str2, "h5_game_ver");
        return new k(str, str2, str3, str4, str5, i, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k) {
                k kVar = (k) obj;
                if (a.b.b.c.m(this.h5_game_url, kVar.h5_game_url) && a.b.b.c.m(this.h5_game_ver, kVar.h5_game_ver) && a.b.b.c.m(this.pkg_root_url, kVar.pkg_root_url) && a.b.b.c.m(this.pkg_ver, kVar.pkg_ver) && a.b.b.c.m(this.game_channel_id, kVar.game_channel_id)) {
                    if (!(this.back_position == kVar.back_position) || !a.b.b.c.m(this.rewardvideoid, kVar.rewardvideoid) || !a.b.b.c.m(this.gameLoadingImg, kVar.gameLoadingImg)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.h5_game_url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.h5_game_ver;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.pkg_root_url;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.pkg_ver;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.game_channel_id;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.back_position) * 31;
        String str6 = this.rewardvideoid;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.gameLoadingImg;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "H5Game(h5_game_url=" + this.h5_game_url + ", h5_game_ver=" + this.h5_game_ver + ", pkg_root_url=" + this.pkg_root_url + ", pkg_ver=" + this.pkg_ver + ", game_channel_id=" + this.game_channel_id + ", back_position=" + this.back_position + ", rewardvideoid=" + this.rewardvideoid + ", gameLoadingImg=" + this.gameLoadingImg + ")";
    }

    public k(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7) {
        a.b.b.c.i(str2, "h5_game_ver");
        this.h5_game_url = str;
        this.h5_game_ver = str2;
        this.pkg_root_url = str3;
        this.pkg_ver = str4;
        this.game_channel_id = str5;
        this.back_position = i;
        this.rewardvideoid = str6;
        this.gameLoadingImg = str7;
    }

    public final String getH5_game_url() {
        return this.h5_game_url;
    }

    public final void setH5_game_url(String str) {
        this.h5_game_url = str;
    }

    public final String getH5_game_ver() {
        return this.h5_game_ver;
    }

    public final void setH5_game_ver(String str) {
        a.b.b.c.i(str, "<set-?>");
        this.h5_game_ver = str;
    }

    public final String getPkg_root_url() {
        return this.pkg_root_url;
    }

    public final void setPkg_root_url(String str) {
        this.pkg_root_url = str;
    }

    public final String getPkg_ver() {
        return this.pkg_ver;
    }

    public final void setPkg_ver(String str) {
        this.pkg_ver = str;
    }

    public final String getGame_channel_id() {
        return this.game_channel_id;
    }

    public final void setGame_channel_id(String str) {
        this.game_channel_id = str;
    }

    public final int getBack_position() {
        return this.back_position;
    }

    public final void setBack_position(int i) {
        this.back_position = i;
    }

    public final String getRewardvideoid() {
        return this.rewardvideoid;
    }

    public final void setRewardvideoid(String str) {
        this.rewardvideoid = str;
    }

    public /* synthetic */ k(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, a.b.b.a aVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? 1 : i, (i2 & 64) != 0 ? "" : str6, (i2 & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != 0 ? "" : str7);
    }

    public final String getGameLoadingImg() {
        return this.gameLoadingImg;
    }

    public final void setGameLoadingImg(String str) {
        this.gameLoadingImg = str;
    }
}
