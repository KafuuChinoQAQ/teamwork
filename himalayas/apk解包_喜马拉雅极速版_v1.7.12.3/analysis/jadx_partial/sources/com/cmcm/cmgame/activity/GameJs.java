package com.cmcm.cmgame.activity;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.cmcm.cmgame.utils.ai;

/* JADX INFO: loaded from: classes.dex */
public class GameJs {
    private H5GameActivity aME;
    private d aMF = new d();
    private String c;

    public GameJs(H5GameActivity h5GameActivity) {
        this.aME = h5GameActivity;
    }

    public class GameJsInterface {
        public GameJsInterface() {
        }

        @JavascriptInterface
        public long getStartupTimestamp() {
            Log.d("gamesdk_JsInterface", "getStartupTimestamp");
            if (TextUtils.isEmpty(GameJs.this.aME.getGameId())) {
                return 0L;
            }
            return ai.b("startup_time_game_" + GameJs.this.aME.getGameId(), 0L);
        }

        @JavascriptInterface
        public boolean isAnonymous() {
            StringBuilder sb = new StringBuilder();
            sb.append("isAnonymous: ");
            sb.append(!com.cmcm.cmgame.e.a.aNL.d());
            Log.d("gamesdk_JsInterface", sb.toString());
            return !com.cmcm.cmgame.e.a.aNL.d();
        }

        @JavascriptInterface
        public String getUserUid() {
            try {
                return Long.toString(com.cmcm.cmgame.e.a.aNL.b());
            } catch (Exception unused) {
                return "";
            }
        }

        @JavascriptInterface
        public boolean isTestMode() {
            Log.d("gamesdk_JsInterface", "isTestMode");
            return com.cmcm.cmgame.utils.e.a();
        }

        @JavascriptInterface
        public void showToast(String str, boolean z) {
            Log.d("gamesdk_JsInterface", "showToast");
            if (z) {
                Toast.makeText(GameJs.this.aME, str, 1).show();
            } else {
                Toast.makeText(GameJs.this.aME, str, 0).show();
            }
        }

        @JavascriptInterface
        public int getDisplayWidth() {
            Log.d("gamesdk_JsInterface", "getDisplayWidth");
            return GameJs.this.aME.getResources().getDisplayMetrics().widthPixels;
        }

        @JavascriptInterface
        public int getDisplayHeight() {
            Log.d("gamesdk_JsInterface", "getDisplayHeight");
            return GameJs.this.aME.getResources().getDisplayMetrics().heightPixels;
        }

        @JavascriptInterface
        public String getGameToken() {
            Log.d("gamesdk_JsInterface", "getGameToken");
            return com.cmcm.cmgame.e.e.a();
        }

        @JavascriptInterface
        public float getScreenWidthPixel() {
            Log.d("gamesdk_JsInterface", "getScreenWidthPixel");
            return GameJs.this.aME.getResources().getDisplayMetrics().widthPixels;
        }

        @JavascriptInterface
        public float getScreenHeightPixel() {
            Log.d("gamesdk_JsInterface", "getScreenHeightPixel");
            return GameJs.this.aME.getResources().getDisplayMetrics().heightPixels;
        }

        @JavascriptInterface
        public void setState(String str) {
            Log.d("gamesdk_JsInterface", "state:" + str);
            if (TextUtils.equals(GameJs.this.c, GameJs.this.aME.getGameId())) {
            }
            switch (str) {
                case "loading_begin":
                    GameJs.this.aMF.setStartTime(System.currentTimeMillis());
                    if (GameJs.this.aME.xJ()) {
                        k.g(GameJs.this.aME.xE(), GameJs.this.aME.c(), GameJs.this.aME.xI());
                        break;
                    }
                    break;
                case "loading_end":
                    GameJs.this.aMF.c(GameJs.this.aME.xE(), GameJs.this.aME.xC(), "game_load", GameJs.this.aME.xI());
                    GameJs gameJs = GameJs.this;
                    gameJs.c = gameJs.aME.getGameId();
                    break;
            }
        }

        @JavascriptInterface
        public void setBestScore(int i) {
            Log.d("gamesdk_JsInterface", "setBestScore");
            ai.j("js_setBestScore", i);
        }

        @JavascriptInterface
        public void setBestLevel(int i) {
            Log.d("gamesdk_JsInterface", "setBestLevel");
            ai.j("js_setBestLevel", i);
        }
    }
}
