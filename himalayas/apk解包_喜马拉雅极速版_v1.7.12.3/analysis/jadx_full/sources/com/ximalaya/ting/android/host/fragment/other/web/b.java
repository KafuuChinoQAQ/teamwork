package com.ximalaya.ting.android.host.fragment.other.web;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.coloros.mcssdk.mode.CommandMessage;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.util.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private NativeHybridFragment bIA;
    private int bIy = 0;
    private int bIz = 0;
    private com.ximalaya.ting.android.host.fragment.other.web.a bIB = new a();

    public void onDestroy() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(WebView webView) {
        if (Build.VERSION.SDK_INT >= 19) {
            webView.evaluateJavascript("(function(){var g=\"\";var f=\"\";var b=window.location.href;var a=document.getElementsByTagName(\"img\");if(a.length>0){g=a[0].getAttribute(\"src\");if(g.indexOf(\"//\")==0){g=window.location.protocol+g}}var c=document.querySelector('meta[name=\"description\"]');if(c){f=c.getAttribute(\"content\")}try{f=f||document.body.innerText.replace(/(\\r\\n)|(\\n)/g,\"\")||b}catch(d){}f=f||b;return{title:document.title,desc:f,imgUrl:g,url:b}})()", new ValueCallback<String>() { // from class: com.ximalaya.ting.android.host.fragment.other.web.b.1
                @Override // android.webkit.ValueCallback
                /* JADX INFO: renamed from: ga, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                    JSONObject jSONObjectOptJSONObject;
                    String strGl = b.this.gl(str);
                    if (TextUtils.isEmpty(strGl)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(strGl);
                        String strOptString = jSONObject.optString(Message.TITLE);
                        String strOptString2 = jSONObject.optString("desc");
                        String strOptString3 = jSONObject.optString("imgUrl");
                        String strOptString4 = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                        String str2 = !b.this.isHttpUrl(strOptString3) ? "" : strOptString3;
                        String strGk = b.this.gk(strOptString);
                        String strGk2 = b.this.gk(strOptString2);
                        com.ximalaya.ting.android.host.model.share.c.a aVar = null;
                        if (jSONObject.has(CommandMessage.PARAMS) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(CommandMessage.PARAMS)) != null) {
                            String strOptString5 = jSONObjectOptJSONObject.optString("srcId", "");
                            String strOptString6 = jSONObjectOptJSONObject.optString("srcType", "");
                            String strOptString7 = jSONObjectOptJSONObject.optString("subType", "");
                            if (!TextUtils.isEmpty(strOptString5)) {
                                aVar = new com.ximalaya.ting.android.host.model.share.c.a(strOptString5, strOptString6, strOptString7);
                            }
                        }
                        if (TextUtils.isEmpty(strGk) || TextUtils.isEmpty(strOptString4) || !b.this.isHttpUrl(strOptString4)) {
                            return;
                        }
                        com.ximalaya.ting.android.host.model.share.c cVar = new com.ximalaya.ting.android.host.model.share.c(strOptString4, str2, strGk, strGk2, "");
                        cVar.setParams(aVar);
                        r.b(b.this.bIA.eY(), b.this.NQ(), cVar, "link", "");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gk(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() <= 30) {
            return str;
        }
        return str.substring(0, 30) + "...";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isHttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return (str.startsWith("\"") && str.endsWith("\"")) ? str.substring(str.indexOf("\"") + 1, str.lastIndexOf("\"")) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONArray NQ() {
        try {
            return new JSONArray("[\"weixin\", \"weixinGroup\", \"qq\", \"qzone\", \"tSina\"]");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public b(NativeHybridFragment nativeHybridFragment) {
        this.bIA = nativeHybridFragment;
    }

    public int NR() {
        return this.bIy;
    }

    public void jS(int i) {
        this.bIy = i;
    }

    public void jT(int i) {
        this.bIz = i;
    }

    public void NS() {
        this.bIy = this.bIz;
    }

    public void i(WebView webView, String str) {
        NS();
    }

    public void j(WebView webView, String str) {
        gm(str);
    }

    private void gm(String str) {
        if (!TextUtils.isEmpty(str) && isHttpUrl(str)) {
            if (this.bIB.gj(str)) {
                if (this.bIA.getTitleView().gT("share") != null) {
                    this.bIA.getTitleView().gU("share");
                    return;
                }
                return;
            }
            if (NR() == 0) {
                if (this.bIA.getTitleView().gT("share") == null) {
                    com.ximalaya.ting.android.xmutil.d.d("ShareButtonHandler", "add share button for default ");
                    this.bIA.getTitleView().a(new com.ximalaya.ting.android.hybridview.view.c("share", "分享", "host_image_share", -1, new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.other.web.b.2
                        @Override // com.ximalaya.ting.android.hybridview.view.c.a
                        public void NT() {
                            String url = b.this.bIA.getWebView().getUrl();
                            if (url == null || !b.this.isHttpUrl(url)) {
                                return;
                            }
                            b bVar = b.this;
                            bVar.d(bVar.bIA.getWebView());
                        }
                    }));
                    this.bIA.getTitleView().Qk();
                    return;
                }
                com.ximalaya.ting.android.xmutil.d.d("ShareButtonHandler", "reset share button for default ");
                this.bIA.getTitleView().gT("share").a(new com.ximalaya.ting.android.hybridview.view.c.a() { // from class: com.ximalaya.ting.android.host.fragment.other.web.b.3
                    @Override // com.ximalaya.ting.android.hybridview.view.c.a
                    public void NT() {
                        String url = b.this.bIA.getWebView().getUrl();
                        if (url == null || !b.this.isHttpUrl(url)) {
                            return;
                        }
                        b bVar = b.this;
                        bVar.d(bVar.bIA.getWebView());
                    }
                });
                return;
            }
            if (NR() == 1) {
                this.bIA.Pj();
            } else if (NR() == 4) {
                this.bIA.Ph();
            }
        }
    }

    class a implements com.ximalaya.ting.android.host.fragment.other.web.a {
        a() {
        }

        @Override // com.ximalaya.ting.android.host.fragment.other.web.a
        public boolean gj(String str) {
            Uri uri;
            return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || !uri.isHierarchical() || uri == null || !com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equalsIgnoreCase(uri.getQueryParameter("_default_share"))) ? false : true;
        }
    }
}
