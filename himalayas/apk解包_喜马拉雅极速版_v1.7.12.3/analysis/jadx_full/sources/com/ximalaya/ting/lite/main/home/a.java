package com.ximalaya.ting.lite.main.home;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.lite.main.album.fragment.GroupRankSingleFragment;
import com.ximalaya.ting.lite.main.b.b;
import com.ximalaya.ting.lite.main.home.fragment.KeywordMetadataFragment;
import com.ximalaya.ting.lite.main.home.viewmodel.c;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryM;
import com.ximalaya.ting.lite.main.model.album.RecommendDiscoveryProps;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private BaseFragment2 bLs;

    public a(BaseFragment2 baseFragment2) {
        this.bLs = baseFragment2;
    }

    public void a(View view, c cVar) {
        if (this.bLs == null || cVar == null || cVar.recommendDiscoveryM == null) {
            return;
        }
        RecommendDiscoveryM recommendDiscoveryM = cVar.recommendDiscoveryM;
        if (TextUtils.isEmpty(recommendDiscoveryM.getContentType())) {
            return;
        }
        RecommendDiscoveryProps properties = recommendDiscoveryM.getProperties();
        switch (recommendDiscoveryM.getContentType()) {
            case "iting":
            case "uting":
                String uri = "";
                if (!TextUtils.isEmpty(recommendDiscoveryM.getUrl())) {
                    uri = recommendDiscoveryM.getUrl();
                } else if (properties != null && !TextUtils.isEmpty(properties.getUri())) {
                    uri = properties.getUri();
                }
                if (TextUtils.isEmpty(uri)) {
                    return;
                }
                new b().c(this.bLs.eY(), Uri.parse(uri));
                return;
            case "html5":
            case "h5":
                String url = recommendDiscoveryM.getUrl();
                if (TextUtils.isEmpty(url)) {
                    return;
                }
                if (url.startsWith("iting://") || url.startsWith("uting://")) {
                    new b().c(this.bLs.eY(), Uri.parse(url));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("extra_url", url);
                bundle.putBoolean("show_share_btn", recommendDiscoveryM.isEnableShare());
                bundle.putString("share_cover_path", recommendDiscoveryM.getSharePic());
                bundle.putBoolean("is_external_url", recommendDiscoveryM.isExternalUrl());
                this.bLs.a(NativeHybridFragment.class, bundle, view);
                return;
            case "html5.audio":
            case "html5.mall":
                Intent intent = new Intent(this.bLs.eY(), (Class<?>) WebActivity.class);
                intent.putExtra("extra_url", recommendDiscoveryM.getUrl());
                intent.putExtra("show_share_btn", recommendDiscoveryM.isEnableShare());
                intent.putExtra("is_external_url", recommendDiscoveryM.isExternalUrl());
                intent.putExtra("share_cover_path", recommendDiscoveryM.getSharePic());
                this.bLs.startActivity(intent);
                return;
            case "html5.game":
                Bundle bundle2 = new Bundle();
                bundle2.putString("extra_url", recommendDiscoveryM.getUrl());
                bundle2.putBoolean("is_external_url", recommendDiscoveryM.isExternalUrl());
                bundle2.putBoolean("show_share_btn", recommendDiscoveryM.isEnableShare());
                bundle2.putString("share_cover_path", recommendDiscoveryM.getSharePic());
                this.bLs.a(NativeHybridFragment.class, bundle2, view);
                return;
            case "album_detail":
                if (properties == null) {
                    return;
                }
                com.ximalaya.ting.android.host.manager.z.a.a(properties.getAlbumId(), 17, 99, (String) null, (String) null, -1, this.bLs.eY());
                return;
            case "rank_cluster":
                if (properties == null) {
                    return;
                }
                this.bLs.F(GroupRankSingleFragment.bD(properties.rankClusterId));
                return;
            case "html5.hotline":
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("extra_url", recommendDiscoveryM.getUrl());
                    this.bLs.a(NativeHybridFragment.class, bundle3, view);
                    break;
                } else {
                    com.ximalaya.ting.android.host.manager.a.c.dd(this.bLs.eY());
                    break;
                }
                break;
            case "album_sub_category":
                break;
            default:
                return;
        }
        if (properties == null) {
            return;
        }
        Bundle bundleI = KeywordMetadataFragment.i(properties.getCategoryId(), properties.getKeywordId(), properties.getSubCategory());
        KeywordMetadataFragment keywordMetadataFragment = new KeywordMetadataFragment();
        keywordMetadataFragment.setArguments(bundleI);
        this.bLs.F(keywordMetadataFragment);
    }
}
