package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import com.tencent.smtt.export.external.interfaces.IX5WebSettings;

/* JADX INFO: loaded from: classes.dex */
public class WebSettings {
    public static final int LOAD_CACHE_ELSE_NETWORK = 1;
    public static final int LOAD_CACHE_ONLY = 3;
    public static final int LOAD_DEFAULT = -1;
    public static final int LOAD_NORMAL = 0;
    public static final int LOAD_NO_CACHE = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IX5WebSettings f3660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private android.webkit.WebSettings f3661b;
    private boolean c;

    public enum LayoutAlgorithm {
        NORMAL,
        SINGLE_COLUMN,
        NARROW_COLUMNS
    }

    public enum PluginState {
        ON,
        ON_DEMAND,
        OFF
    }

    public enum RenderPriority {
        NORMAL,
        HIGH,
        LOW
    }

    public enum TextSize {
        SMALLEST(50),
        SMALLER(75),
        NORMAL(100),
        LARGER(TbsListener.ErrorCode.DOWNLOAD_THROWABLE),
        LARGEST(150);

        int value;

        TextSize(int i) {
            this.value = i;
        }
    }

    public enum ZoomDensity {
        FAR(150),
        MEDIUM(100),
        CLOSE(75);

        int value;

        ZoomDensity(int i) {
            this.value = i;
        }
    }

    WebSettings(android.webkit.WebSettings webSettings) {
        this.f3660a = null;
        this.f3661b = null;
        this.c = false;
        this.f3660a = null;
        this.f3661b = webSettings;
        this.c = false;
    }

    WebSettings(IX5WebSettings iX5WebSettings) {
        this.f3660a = null;
        this.f3661b = null;
        this.c = false;
        this.f3660a = iX5WebSettings;
        this.f3661b = null;
        this.c = true;
    }

    @TargetApi(17)
    public static String getDefaultUserAgent(Context context) {
        Object objA;
        if (ca.a().b()) {
            return ca.a().c().i(context);
        }
        if (Build.VERSION.SDK_INT >= 17 && (objA = com.tencent.smtt.utils.r.a((Class<?>) android.webkit.WebSettings.class, "getDefaultUserAgent", (Class<?>[]) new Class[]{Context.class}, context)) != null) {
            return (String) objA;
        }
        return null;
    }

    @Deprecated
    public boolean enableSmoothTransition() {
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.enableSmoothTransition();
        }
        if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11 || (objA = com.tencent.smtt.utils.r.a(this.f3661b, "enableSmoothTransition")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    @TargetApi(11)
    public boolean getAllowContentAccess() {
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getAllowContentAccess();
        }
        if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11 || (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getAllowContentAccess")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    @TargetApi(3)
    public boolean getAllowFileAccess() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getAllowFileAccess();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getAllowFileAccess();
    }

    public synchronized boolean getBlockNetworkImage() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getBlockNetworkImage();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getBlockNetworkImage();
    }

    @TargetApi(8)
    public synchronized boolean getBlockNetworkLoads() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getBlockNetworkLoads();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 8) {
            return false;
        }
        return this.f3661b.getBlockNetworkLoads();
    }

    @TargetApi(3)
    public boolean getBuiltInZoomControls() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getBuiltInZoomControls();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getBuiltInZoomControls();
    }

    public int getCacheMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getCacheMode();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return 0;
        }
        return webSettings.getCacheMode();
    }

    public synchronized String getCursiveFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getCursiveFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getCursiveFontFamily();
    }

    @TargetApi(5)
    public synchronized boolean getDatabaseEnabled() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDatabaseEnabled();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getDatabaseEnabled();
    }

    @TargetApi(5)
    public synchronized String getDatabasePath() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDatabasePath();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getDatabasePath();
    }

    public synchronized int getDefaultFixedFontSize() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDefaultFixedFontSize();
        }
        if (this.c || this.f3661b == null) {
            return 0;
        }
        return this.f3661b.getDefaultFixedFontSize();
    }

    public synchronized int getDefaultFontSize() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDefaultFontSize();
        }
        if (this.c || this.f3661b == null) {
            return 0;
        }
        return this.f3661b.getDefaultFontSize();
    }

    public synchronized String getDefaultTextEncodingName() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDefaultTextEncodingName();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getDefaultTextEncodingName();
    }

    @TargetApi(7)
    public ZoomDensity getDefaultZoom() {
        android.webkit.WebSettings webSettings;
        String strName;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            strName = iX5WebSettings.getDefaultZoom().name();
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return null;
            }
            strName = webSettings.getDefaultZoom().name();
        }
        return ZoomDensity.valueOf(strName);
    }

    public int getDisabledActionModeMenuItems() {
        Object objA;
        try {
            if (this.c && this.f3660a != null) {
                return this.f3660a.getDisabledActionModeMenuItems();
            }
            if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 24 && (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getDisabledActionModeMenuItems")) != null) {
                return ((Integer) objA).intValue();
            }
            return 0;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 0;
    }

    @TargetApi(11)
    public boolean getDisplayZoomControls() {
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getDisplayZoomControls();
        }
        if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11 || (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getDisplayZoomControls")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    @TargetApi(7)
    public synchronized boolean getDomStorageEnabled() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getDomStorageEnabled();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getDomStorageEnabled();
    }

    public synchronized String getFantasyFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getFantasyFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getFantasyFontFamily();
    }

    public synchronized String getFixedFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getFixedFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getFixedFontFamily();
    }

    public synchronized boolean getJavaScriptCanOpenWindowsAutomatically() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getJavaScriptCanOpenWindowsAutomatically();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getJavaScriptCanOpenWindowsAutomatically();
    }

    public synchronized boolean getJavaScriptEnabled() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getJavaScriptEnabled();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getJavaScriptEnabled();
    }

    public synchronized LayoutAlgorithm getLayoutAlgorithm() {
        if (this.c && this.f3660a != null) {
            return LayoutAlgorithm.valueOf(this.f3660a.getLayoutAlgorithm().name());
        }
        if (this.c || this.f3661b == null) {
            return null;
        }
        return LayoutAlgorithm.valueOf(this.f3661b.getLayoutAlgorithm().name());
    }

    public boolean getLightTouchEnabled() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getLightTouchEnabled();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getLightTouchEnabled();
    }

    @TargetApi(7)
    public boolean getLoadWithOverviewMode() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getLoadWithOverviewMode();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getLoadWithOverviewMode();
    }

    public synchronized boolean getLoadsImagesAutomatically() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getLoadsImagesAutomatically();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getLoadsImagesAutomatically();
    }

    @TargetApi(17)
    public boolean getMediaPlaybackRequiresUserGesture() {
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getMediaPlaybackRequiresUserGesture();
        }
        if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 17 || (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getMediaPlaybackRequiresUserGesture")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public synchronized int getMinimumFontSize() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getMinimumFontSize();
        }
        if (this.c || this.f3661b == null) {
            return 0;
        }
        return this.f3661b.getMinimumFontSize();
    }

    public synchronized int getMinimumLogicalFontSize() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getMinimumLogicalFontSize();
        }
        if (this.c || this.f3661b == null) {
            return 0;
        }
        return this.f3661b.getMinimumLogicalFontSize();
    }

    public synchronized int getMixedContentMode() {
        int iIntValue = -1;
        if (this.c && this.f3660a != null) {
            try {
                return this.f3660a.getMixedContentMode();
            } catch (Throwable th) {
                th.printStackTrace();
                return -1;
            }
        }
        if (Build.VERSION.SDK_INT < 21) {
            return -1;
        }
        Object objA = com.tencent.smtt.utils.r.a(this.f3661b, "getMixedContentMode", (Class<?>[]) new Class[0], new Object[0]);
        if (objA != null) {
            iIntValue = ((Integer) objA).intValue();
        }
        return iIntValue;
    }

    public boolean getNavDump() {
        android.webkit.WebSettings webSettings;
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getNavDump();
        }
        if (this.c || (webSettings = this.f3661b) == null || (objA = com.tencent.smtt.utils.r.a(webSettings, "getNavDump")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public boolean getOffscreenPreRaster() {
        Object objA;
        try {
            if (this.c && this.f3660a != null) {
                return this.f3660a.getOffscreenPreRaster();
            }
            if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 24 && (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getOffscreenPreRaster")) != null) {
                return ((Boolean) objA).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    @TargetApi(8)
    @Deprecated
    public synchronized PluginState getPluginState() {
        if (this.c && this.f3660a != null) {
            return PluginState.valueOf(this.f3660a.getPluginState().name());
        }
        if (this.c || this.f3661b == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 8) {
            return null;
        }
        Object objA = com.tencent.smtt.utils.r.a(this.f3661b, "getPluginState");
        if (objA == null) {
            return null;
        }
        return PluginState.valueOf(((android.webkit.WebSettings.PluginState) objA).name());
    }

    @TargetApi(8)
    @Deprecated
    public synchronized boolean getPluginsEnabled() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getPluginsEnabled();
        }
        boolean zBooleanValue = false;
        if (this.c || this.f3661b == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT > 17) {
            if (Build.VERSION.SDK_INT == 18) {
                return android.webkit.WebSettings.PluginState.ON == this.f3661b.getPluginState();
            }
            return false;
        }
        Object objA = com.tencent.smtt.utils.r.a(this.f3661b, "getPluginsEnabled");
        if (objA != null) {
            zBooleanValue = ((Boolean) objA).booleanValue();
        }
        return zBooleanValue;
    }

    @Deprecated
    public synchronized String getPluginsPath() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getPluginsPath();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT > 17) {
            return "";
        }
        Object objA = com.tencent.smtt.utils.r.a(this.f3661b, "getPluginsPath");
        return objA == null ? null : (String) objA;
    }

    public boolean getSafeBrowsingEnabled() {
        Object objA;
        try {
            if (this.c && this.f3660a != null) {
                return this.f3660a.getSafeBrowsingEnabled();
            }
            if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 26 && (objA = com.tencent.smtt.utils.r.a(this.f3661b, "getSafeBrowsingEnabled")) != null) {
                return ((Boolean) objA).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    public synchronized String getSansSerifFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getSansSerifFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getSansSerifFontFamily();
    }

    public boolean getSaveFormData() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getSaveFormData();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getSaveFormData();
    }

    public boolean getSavePassword() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getSavePassword();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.getSavePassword();
    }

    public synchronized String getSerifFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getSerifFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getSerifFontFamily();
    }

    public synchronized String getStandardFontFamily() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getStandardFontFamily();
        }
        if (this.c || this.f3661b == null) {
            return "";
        }
        return this.f3661b.getStandardFontFamily();
    }

    public TextSize getTextSize() {
        android.webkit.WebSettings webSettings;
        String strName;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            strName = iX5WebSettings.getTextSize().name();
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return null;
            }
            strName = webSettings.getTextSize().name();
        }
        return TextSize.valueOf(strName);
    }

    @TargetApi(14)
    public synchronized int getTextZoom() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getTextZoom();
        }
        if (this.c || this.f3661b == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        try {
            return this.f3661b.getTextZoom();
        } catch (Exception unused) {
            Object objA = com.tencent.smtt.utils.r.a(this.f3661b, "getTextZoom");
            if (objA == null) {
                return 0;
            }
            return ((Integer) objA).intValue();
        }
    }

    @Deprecated
    public boolean getUseWebViewBackgroundForOverscrollBackground() {
        android.webkit.WebSettings webSettings;
        Object objA;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.getUseWebViewBackgroundForOverscrollBackground();
        }
        if (this.c || (webSettings = this.f3661b) == null || (objA = com.tencent.smtt.utils.r.a(webSettings, "getUseWebViewBackgroundForOverscrollBackground")) == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public synchronized boolean getUseWideViewPort() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.getUseWideViewPort();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.getUseWideViewPort();
    }

    @TargetApi(3)
    public String getUserAgentString() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (!this.c || (iX5WebSettings = this.f3660a) == null) {
            return (this.c || (webSettings = this.f3661b) == null) ? "" : webSettings.getUserAgentString();
        }
        return iX5WebSettings.getUserAgentString();
    }

    @TargetApi(11)
    public void setAllowContentAccess(boolean z) {
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAllowContentAccess(z);
        } else {
            if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11) {
                return;
            }
            com.tencent.smtt.utils.r.a(this.f3661b, "setAllowContentAccess", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(3)
    public void setAllowFileAccess(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAllowFileAccess(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setAllowFileAccess(z);
        }
    }

    @TargetApi(16)
    public void setAllowFileAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAllowFileAccessFromFileURLs(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setAllowFileAccessFromFileURLs", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(16)
    public void setAllowUniversalAccessFromFileURLs(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAllowUniversalAccessFromFileURLs(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setAllowUniversalAccessFromFileURLs", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(7)
    public void setAppCacheEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAppCacheEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setAppCacheEnabled(z);
        }
    }

    @TargetApi(7)
    public void setAppCacheMaxSize(long j) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAppCacheMaxSize(j);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setAppCacheMaxSize(j);
        }
    }

    @TargetApi(7)
    public void setAppCachePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setAppCachePath(str);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setAppCachePath(str);
        }
    }

    public void setBlockNetworkImage(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setBlockNetworkImage(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setBlockNetworkImage(z);
        }
    }

    @TargetApi(8)
    public synchronized void setBlockNetworkLoads(boolean z) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setBlockNetworkLoads(z);
        } else {
            if (this.c || this.f3661b == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 8) {
                this.f3661b.setBlockNetworkLoads(z);
            }
        }
    }

    @TargetApi(3)
    public void setBuiltInZoomControls(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setBuiltInZoomControls(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setBuiltInZoomControls(z);
        }
    }

    public void setCacheMode(int i) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setCacheMode(i);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setCacheMode(i);
        }
    }

    public synchronized void setCursiveFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setCursiveFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setCursiveFontFamily(str);
        }
    }

    @TargetApi(5)
    public void setDatabaseEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setDatabaseEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setDatabaseEnabled(z);
        }
    }

    @TargetApi(5)
    @Deprecated
    public void setDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setDatabasePath(str);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setDatabasePath", (Class<?>[]) new Class[]{String.class}, str);
        }
    }

    public synchronized void setDefaultFixedFontSize(int i) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setDefaultFixedFontSize(i);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setDefaultFixedFontSize(i);
        }
    }

    public synchronized void setDefaultFontSize(int i) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setDefaultFontSize(i);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setDefaultFontSize(i);
        }
    }

    public synchronized void setDefaultTextEncodingName(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setDefaultTextEncodingName(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setDefaultTextEncodingName(str);
        }
    }

    @TargetApi(7)
    public void setDefaultZoom(ZoomDensity zoomDensity) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setDefaultZoom(IX5WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setDefaultZoom(android.webkit.WebSettings.ZoomDensity.valueOf(zoomDensity.name()));
        }
    }

    public void setDisabledActionModeMenuItems(int i) {
        try {
            if (this.c && this.f3660a != null) {
                this.f3660a.setDisabledActionModeMenuItems(i);
            } else if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 24) {
                com.tencent.smtt.utils.r.a(this.f3661b, "setDisabledActionModeMenuItems", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(i));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @TargetApi(11)
    public void setDisplayZoomControls(boolean z) {
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setDisplayZoomControls(z);
        } else {
            if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11) {
                return;
            }
            com.tencent.smtt.utils.r.a(this.f3661b, "setDisplayZoomControls", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @TargetApi(7)
    public void setDomStorageEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setDomStorageEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setDomStorageEnabled(z);
        }
    }

    @TargetApi(11)
    @Deprecated
    public void setEnableSmoothTransition(boolean z) {
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setEnableSmoothTransition(z);
        } else {
            if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 11) {
                return;
            }
            com.tencent.smtt.utils.r.a(this.f3661b, "setEnableSmoothTransition", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setFantasyFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setFantasyFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setFantasyFontFamily(str);
        }
    }

    public synchronized void setFixedFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setFixedFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setFixedFontFamily(str);
        }
    }

    @TargetApi(5)
    public void setGeolocationDatabasePath(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setGeolocationDatabasePath(str);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setGeolocationDatabasePath(str);
        }
    }

    @TargetApi(5)
    public void setGeolocationEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setGeolocationEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setGeolocationEnabled(z);
        }
    }

    public synchronized void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setJavaScriptCanOpenWindowsAutomatically(z);
        }
    }

    @Deprecated
    public void setJavaScriptEnabled(boolean z) {
        try {
            if (this.c && this.f3660a != null) {
                this.f3660a.setJavaScriptEnabled(z);
            } else if (this.c || this.f3661b == null) {
            } else {
                this.f3661b.setJavaScriptEnabled(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setLayoutAlgorithm(LayoutAlgorithm layoutAlgorithm) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setLayoutAlgorithm(IX5WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setLayoutAlgorithm(android.webkit.WebSettings.LayoutAlgorithm.valueOf(layoutAlgorithm.name()));
        }
    }

    public void setLightTouchEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setLightTouchEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setLightTouchEnabled(z);
        }
    }

    @TargetApi(7)
    public void setLoadWithOverviewMode(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setLoadWithOverviewMode(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setLoadWithOverviewMode(z);
        }
    }

    public void setLoadsImagesAutomatically(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setLoadsImagesAutomatically(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setLoadsImagesAutomatically(z);
        }
    }

    @TargetApi(17)
    public void setMediaPlaybackRequiresUserGesture(boolean z) {
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setMediaPlaybackRequiresUserGesture(z);
        } else {
            if (this.c || this.f3661b == null || Build.VERSION.SDK_INT < 17) {
                return;
            }
            com.tencent.smtt.utils.r.a(this.f3661b, "setMediaPlaybackRequiresUserGesture", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setMinimumFontSize(int i) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setMinimumFontSize(i);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setMinimumFontSize(i);
        }
    }

    public synchronized void setMinimumLogicalFontSize(int i) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setMinimumLogicalFontSize(i);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setMinimumLogicalFontSize(i);
        }
    }

    @TargetApi(21)
    public void setMixedContentMode(int i) {
        if ((!this.c || this.f3660a == null) && !this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 21) {
            com.tencent.smtt.utils.r.a(this.f3661b, "setMixedContentMode", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(i));
        }
    }

    public void setNavDump(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setNavDump(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setNavDump", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setNeedInitialFocus(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setNeedInitialFocus(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setNeedInitialFocus(z);
        }
    }

    public void setOffscreenPreRaster(boolean z) {
        try {
            if (this.c && this.f3660a != null) {
                this.f3660a.setOffscreenPreRaster(z);
            } else if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 23) {
                com.tencent.smtt.utils.r.a(this.f3661b, "setOffscreenPreRaster", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @TargetApi(8)
    @Deprecated
    public synchronized void setPluginState(PluginState pluginState) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setPluginState(IX5WebSettings.PluginState.valueOf(pluginState.name()));
        } else {
            if (this.c || this.f3661b == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 8) {
                com.tencent.smtt.utils.r.a(this.f3661b, "setPluginState", (Class<?>[]) new Class[]{android.webkit.WebSettings.PluginState.class}, android.webkit.WebSettings.PluginState.valueOf(pluginState.name()));
            }
        }
    }

    @Deprecated
    public void setPluginsEnabled(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setPluginsEnabled(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setPluginsEnabled", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    @Deprecated
    public synchronized void setPluginsPath(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setPluginsPath(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            com.tencent.smtt.utils.r.a(this.f3661b, "setPluginsPath", (Class<?>[]) new Class[]{String.class}, str);
        }
    }

    public void setRenderPriority(RenderPriority renderPriority) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setRenderPriority(IX5WebSettings.RenderPriority.valueOf(renderPriority.name()));
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setRenderPriority(android.webkit.WebSettings.RenderPriority.valueOf(renderPriority.name()));
        }
    }

    public void setSafeBrowsingEnabled(boolean z) {
        try {
            if (this.c && this.f3660a != null) {
                this.f3660a.setSafeBrowsingEnabled(z);
            } else if (!this.c && this.f3661b != null && Build.VERSION.SDK_INT >= 26) {
                com.tencent.smtt.utils.r.a(this.f3661b, "setSafeBrowsingEnabled", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public synchronized void setSansSerifFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setSansSerifFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setSansSerifFontFamily(str);
        }
    }

    public void setSaveFormData(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setSaveFormData(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setSaveFormData(z);
        }
    }

    public void setSavePassword(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setSavePassword(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setSavePassword(z);
        }
    }

    public synchronized void setSerifFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setSerifFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setSerifFontFamily(str);
        }
    }

    public synchronized void setStandardFontFamily(String str) {
        if (this.c && this.f3660a != null) {
            this.f3660a.setStandardFontFamily(str);
        } else if (this.c || this.f3661b == null) {
        } else {
            this.f3661b.setStandardFontFamily(str);
        }
    }

    public void setSupportMultipleWindows(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setSupportMultipleWindows(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setSupportMultipleWindows(z);
        }
    }

    public void setSupportZoom(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setSupportZoom(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setSupportZoom(z);
        }
    }

    public void setTextSize(TextSize textSize) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setTextSize(IX5WebSettings.TextSize.valueOf(textSize.name()));
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setTextSize(android.webkit.WebSettings.TextSize.valueOf(textSize.name()));
        }
    }

    @TargetApi(14)
    public synchronized void setTextZoom(int i) {
        try {
            if (this.c && this.f3660a != null) {
                this.f3660a.setTextZoom(i);
            } else if (!this.c && this.f3661b != null) {
                if (Build.VERSION.SDK_INT < 14) {
                    return;
                }
                try {
                    this.f3661b.setTextZoom(i);
                } catch (Exception unused) {
                    com.tencent.smtt.utils.r.a(this.f3661b, "setTextZoom", (Class<?>[]) new Class[]{Integer.TYPE}, Integer.valueOf(i));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public void setUseWebViewBackgroundForOverscrollBackground(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setUseWebViewBackgroundForOverscrollBackground(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            com.tencent.smtt.utils.r.a(webSettings, "setUseWebViewBackgroundForOverscrollBackground", (Class<?>[]) new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public void setUseWideViewPort(boolean z) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setUseWideViewPort(z);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setUseWideViewPort(z);
        }
    }

    public void setUserAgent(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setUserAgent(str);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setUserAgentString(str);
        }
    }

    @TargetApi(3)
    public void setUserAgentString(String str) {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            iX5WebSettings.setUserAgentString(str);
        } else {
            if (this.c || (webSettings = this.f3661b) == null) {
                return;
            }
            webSettings.setUserAgentString(str);
        }
    }

    public synchronized boolean supportMultipleWindows() {
        if (this.c && this.f3660a != null) {
            return this.f3660a.supportMultipleWindows();
        }
        if (this.c || this.f3661b == null) {
            return false;
        }
        return this.f3661b.supportMultipleWindows();
    }

    public boolean supportZoom() {
        android.webkit.WebSettings webSettings;
        IX5WebSettings iX5WebSettings;
        if (this.c && (iX5WebSettings = this.f3660a) != null) {
            return iX5WebSettings.supportZoom();
        }
        if (this.c || (webSettings = this.f3661b) == null) {
            return false;
        }
        return webSettings.supportZoom();
    }
}
