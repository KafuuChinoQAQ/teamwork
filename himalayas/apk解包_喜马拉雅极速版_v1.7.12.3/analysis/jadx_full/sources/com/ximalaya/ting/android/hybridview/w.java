package com.ximalaya.ting.android.hybridview;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.ximalaya.ting.android.hybridview.model.JsCmdArgs;

/* JADX INFO: loaded from: classes2.dex */
public class w extends WebChromeClient {
    private l cFF;

    public w(l lVar) {
        this.cFF = lVar;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        z zVarG;
        String url = webView != null ? webView.getUrl() : null;
        if (v.isDebug) {
            v.e("JsSdkWebChromeClient", "url:" + str + ",view.getUrl:" + url);
        }
        if (!com.ximalaya.ting.android.hybridview.h.d.l(this.cFF)) {
            jsPromptResult.confirm(z.ajs());
            return true;
        }
        if (com.ximalaya.ting.android.hybridview.h.d.aN(str, url)) {
            jsPromptResult.confirm(z.ajs());
            return true;
        }
        if (t.ajh() != null) {
            t.ajh().aiQ();
        }
        try {
            JsCmdArgs jsCmdArgs = JsCmdArgs.parse(str2, str3);
            try {
                zVarG = s.ajf().a(this.cFF, str, jsCmdArgs);
                if (zVarG != null) {
                    jsPromptResult.confirm(zVarG.toString());
                }
            } catch (com.ximalaya.ting.android.hybridview.c.a unused) {
                zVarG = z.g(2L, "action not exist!");
                s.ajf().a(this.cFF, jsCmdArgs, jsPromptResult, zVarG);
            } catch (com.ximalaya.ting.android.hybridview.c.c e) {
                zVarG = z.g(5L, e.getMessage());
                s.ajf().a(this.cFF, jsCmdArgs, jsPromptResult, zVarG);
            } catch (Exception e2) {
                e2.printStackTrace();
                zVarG = z.g(-1L, e2.getMessage());
                s.ajf().a(this.cFF, jsCmdArgs, jsPromptResult, zVarG);
            }
            return zVarG != null;
        } catch (com.ximalaya.ting.android.hybridview.c.b e3) {
            e3.printStackTrace();
            return false;
        }
    }
}
