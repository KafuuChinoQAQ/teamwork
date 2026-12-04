package com.cmcm.cmgame.activity;

import android.util.Log;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.cmcm.cmgame.l;
import com.cmcm.cmgame.utils.ah;
import com.cmcm.cmgame.utils.m;

/* JADX INFO: loaded from: classes.dex */
public class RewardVideoJs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2548a = "gamesdk_Reward";
    private H5GameActivity aNl;

    public RewardVideoJs(H5GameActivity h5GameActivity) {
        this.aNl = h5GameActivity;
    }

    public class RewardVideoJsInterface {
        public RewardVideoJsInterface() {
        }

        @JavascriptInterface
        public void setInteractionPosId(String str) {
            Log.d(RewardVideoJs.f2548a, "setInteractionPosId");
            RewardVideoJs.this.aNl.xG();
        }

        @JavascriptInterface
        public void showInteractionAd() {
            Log.d(RewardVideoJs.f2548a, "showInteractionAd");
            RewardVideoJs.this.aNl.showInteractionAd();
        }

        @JavascriptInterface
        public void setGameName(String str) {
            Log.d(RewardVideoJs.f2548a, "setGameName");
            RewardVideoJs.this.aNl.setGameName(str);
            RewardVideoJs.this.aNl.xB();
        }

        @JavascriptInterface
        public void setRewardVideoADId(String str) {
            Log.d(RewardVideoJs.f2548a, "setRewardVideoADId");
        }

        @JavascriptInterface
        public void setBannerAdId(String str) {
            Log.d(RewardVideoJs.f2548a, "setBannerAdId");
            RewardVideoJs.this.aNl.xF();
        }

        @JavascriptInterface
        public void startRewardVideo() {
            Log.d(RewardVideoJs.f2548a, "startRewardVideo");
            if (!com.cmcm.cmgame.utils.b.aE(RewardVideoJs.this.aNl)) {
                Toast.makeText(RewardVideoJs.this.aNl, l.g.cmgame_sdk_net_error_text, 0).show();
            } else {
                RewardVideoJs.this.aNl.runOnUiThread(new Runnable() { // from class: com.cmcm.cmgame.activity.RewardVideoJs.RewardVideoJsInterface.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ah.b()) {
                            PermissionRequestActivity.a(RewardVideoJs.this.aNl, new PermissionRequestActivity.a() { // from class: com.cmcm.cmgame.activity.RewardVideoJs.RewardVideoJsInterface.1.1
                                @Override // com.cmcm.cmgame.activity.PermissionRequestActivity.a
                                public void a() {
                                    RewardVideoJs.this.aNl.xH();
                                }
                            }, 1);
                        } else {
                            if (RewardVideoJs.this.aNl.xy()) {
                                return;
                            }
                            RewardVideoJs.this.aNl.xz();
                        }
                    }
                });
            }
        }

        @JavascriptInterface
        public void Log(String str) {
            Log.d(RewardVideoJs.f2548a, "Log and msg: " + str);
        }

        @JavascriptInterface
        public void reportData(String str, String str2) {
            if (str.isEmpty() || str2.isEmpty()) {
                return;
            }
            if (str.contains("_game_h5_wujin")) {
                if (str2 != null) {
                    if (!str2.contains("&uptime2=") && !str2.startsWith("uptime2=")) {
                        str2 = str2 + "&uptime2=" + (System.currentTimeMillis() / 1000);
                    }
                    if (!str2.contains("&network=") && !str2.startsWith("network=")) {
                        str2 = str2 + "&network=" + com.cmcm.cmgame.utils.b.aF(m.a());
                    }
                    if (!str2.contains("&game_ver=") && !str2.startsWith("game_ver=")) {
                        str2 = str2 + "&game_ver=";
                    }
                    if (!str2.contains("&sdk_ver=") && !str2.startsWith("sdk_ver=")) {
                        str2 = str2 + "&sdk_ver=";
                    }
                    if (!str2.contains("&game_type=") && !str2.startsWith("game_type=")) {
                        str2 = (str2 + "&game_type=") + RewardVideoJs.this.aNl.getGameType();
                    }
                    new com.cmcm.cmgame.report.g().bo(str2 + a());
                    return;
                }
                return;
            }
            if (str.contains("_gametime")) {
                if (str2 != null) {
                    if (!str2.contains("&network=") && !str2.startsWith("network=")) {
                        str2 = str2 + "&network=" + com.cmcm.cmgame.utils.b.aF(m.a());
                    }
                    if (!str2.contains("&game_ver=") && !str2.startsWith("game_ver=")) {
                        str2 = str2 + "&game_ver=";
                    }
                    new com.cmcm.cmgame.report.k().bo(str2 + a());
                    return;
                }
                return;
            }
            if (str.contains("_business_h5game_errmsg")) {
                if (str2 != null) {
                    if (!str2.contains("&uptime2=") && !str2.startsWith("uptime2=")) {
                        str2 = str2 + "&uptime2=" + (System.currentTimeMillis() / 1000);
                    }
                    if (!str2.contains("&network=") && !str2.startsWith("network=")) {
                        str2 = str2 + "&network=" + com.cmcm.cmgame.utils.b.aF(m.a());
                    }
                    new com.cmcm.cmgame.report.f().bo(str2);
                    return;
                }
                return;
            }
            int i = 0;
            if (!str.contains("_tbs_info_report")) {
                if (!str.contains("_gameload") || str2 == null) {
                    return;
                }
                com.cmcm.cmgame.report.j.a(str2 + "&scene=0" + a());
                return;
            }
            if (str2 != null) {
                String str3 = "";
                if (RewardVideoJs.this.aNl.isX5()) {
                    i = com.cmcm.cmgame.utils.c.aPc;
                    str3 = com.cmcm.cmgame.utils.c.aPd;
                }
                new com.cmcm.cmgame.report.l().bo(((str2 + "&version=1") + "&tbs_version=" + i) + "&tbs_package=" + str3);
            }
        }

        private String a() {
            return "&x5=" + (RewardVideoJs.this.aNl.isX5() ? 2 : 1);
        }

        @JavascriptInterface
        public void showBanner() {
            Log.d(RewardVideoJs.f2548a, "showBanner");
            RewardVideoJs.this.aNl.showBanner();
        }

        @JavascriptInterface
        public void hideBanner() {
            Log.d(RewardVideoJs.f2548a, "hideBanner");
            RewardVideoJs.this.aNl.hideBanner();
        }
    }
}
