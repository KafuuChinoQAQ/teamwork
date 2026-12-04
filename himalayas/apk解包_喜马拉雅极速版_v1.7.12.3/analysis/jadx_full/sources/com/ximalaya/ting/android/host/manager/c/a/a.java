package com.ximalaya.ting.android.host.manager.c.a;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
class a implements e {
    public boolean dk(Context context) {
        return true;
    }

    a() {
    }

    @Override // com.ximalaya.ting.android.host.manager.c.a.e
    public String s(String str, int i) {
        if (i != 10014) {
            return null;
        }
        if ("toutiaoSighAwardVideo".equals(str)) {
            return "929027984";
        }
        if (com.ximalaya.ting.android.host.util.b.a.cnr.equals(str)) {
            return "929027521";
        }
        if ("toutiaoTimeExchangeAward".equals(str)) {
            return "929027414";
        }
        if ("toutiaoInterestingVideo".equals(str)) {
            return "929027336";
        }
        if ("sub_listen_award".equals(str)) {
            return "929027120";
        }
        if ("toutiaoGoldAwardVideo".equals(str)) {
            return "929027272";
        }
        if ("sub_award_popup_large".equals(str)) {
            return "929027831";
        }
        if ("sub_sign_popup_large".equals(str)) {
            return "929027556";
        }
        if ("sub_gold_popup_large".equals(str)) {
            return "929027529";
        }
        if ("loading".equals(str)) {
            return "829027521";
        }
        if ("sub_personal_center_large".equals(str)) {
            return "929027803";
        }
        if ("cm_game_video".equals(str)) {
            return "929027764";
        }
        if ("toutiao_feed_award_video".equals(str)) {
            return "941212498";
        }
        if ("toutiao_feed_gold_popup".equals(str)) {
            return "941212499";
        }
        if ("toutiao_time_award_full_popup".equals(str)) {
            return "929027229";
        }
        if ("toutiao_time_award_part_popup".equals(str)) {
            return "929027482";
        }
        if ("toutiao_general_popup_large".equals(str)) {
            return "929027218";
        }
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException("此位置还未注册");
        }
        return null;
    }
}
