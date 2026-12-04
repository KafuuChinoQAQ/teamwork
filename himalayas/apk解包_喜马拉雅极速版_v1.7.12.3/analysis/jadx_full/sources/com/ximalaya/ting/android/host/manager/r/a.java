package com.ximalaya.ting.android.host.manager.r;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.lite.main.model.album.h;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements i.a {
    private Intent ceQ;
    private MainActivity ceR;
    private List<com.ximalaya.ting.android.host.model.o.a> ceS = new ArrayList();

    public a(MainActivity mainActivity) {
        this.ceR = mainActivity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x0548, code lost:
    
        if (r11.equals(r1 + "") == false) goto L214;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean q(android.content.Intent r11) {
        /*
            Method dump skipped, instruction units count: 1439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ximalaya.ting.android.host.manager.r.a.q(android.content.Intent):boolean");
    }

    private String s(Uri uri) {
        Cursor cursorQuery;
        String string = null;
        try {
            cursorQuery = BaseApplication.getMyApplicationContext().getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        } catch (Exception e) {
            e.printStackTrace();
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                cursorQuery.close();
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
                cursorQuery.close();
            }
        }
        return string;
    }

    private boolean r(Intent intent) {
        String action = intent.getAction();
        String type = intent.getType();
        if (TextUtils.isEmpty(action) || !action.equals("android.intent.action.SEND") || TextUtils.isEmpty(type) || !type.startsWith("audio/") || intent.getExtras() == null || intent.getExtras().get("android.intent.extra.STREAM") == null || !(intent.getExtras().get("android.intent.extra.STREAM") instanceof Uri)) {
            return false;
        }
        Uri uri = (Uri) intent.getExtras().get("android.intent.extra.STREAM");
        final String path = uri.getPath();
        if (!TextUtils.isEmpty(uri.toString()) && uri.toString().startsWith("content") && !path.contains("storage")) {
            path = s(uri);
        }
        if (TextUtils.isEmpty(path)) {
            g.fz("导入的音频找不到本地文件！");
            return true;
        }
        if (!new File(path).exists()) {
            if (path.contains("root")) {
                path = path.substring(5);
                if (TextUtils.isEmpty(path) || !new File(path).exists()) {
                    g.fz("导入的音频找不到本地文件！");
                    return true;
                }
            } else {
                g.fz("导入的音频找不到本地文件！");
                return true;
            }
        }
        i.b(new i.a() { // from class: com.ximalaya.ting.android.host.manager.r.a.2
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
            public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
                if (aVar == null || TextUtils.isEmpty(aVar.bundleName) || !aVar.bundleName.equals(com.ximalaya.ting.android.host.manager.bundleframework.a.bZs.bundleName)) {
                    return;
                }
                i.a(this);
                try {
                    if (!c.SI()) {
                        g.fz("您还未登录哦！");
                        c.dd(a.this.ceR);
                    } else {
                        a.this.ceR.F(i.UM().UK().hI(path));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return true;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.a
    public void a(com.ximalaya.ting.android.host.manager.bundleframework.model.a aVar) {
        if (com.ximalaya.ting.android.host.manager.bundleframework.a.bZp.bundleName.equals(aVar.bundleName)) {
            d.i("ItingManager", "main bundle install success");
            i.a(this);
            Iterator<com.ximalaya.ting.android.host.model.o.a> it = this.ceS.iterator();
            while (it.hasNext()) {
                try {
                    i.UU().UF().a(this.ceR, it.next());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.ceS.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0394  */
    /* JADX WARN: Code duplicated, block: B:57:0x03af  */
    /* JADX WARN: Code duplicated, block: B:60:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x04de  */
    /* JADX WARN: Code duplicated, block: B:78:0x059c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0628  */
    /* JADX WARN: Code duplicated, block: B:87:0x062d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0642  */
    /* JADX WARN: Code duplicated, block: B:94:0x0692  */
    public static com.ximalaya.ting.android.host.model.o.a b(Uri uri, String str) {
        String str2;
        String queryParameter;
        String str3;
        String str4;
        boolean z;
        if (uri == null) {
            return new com.ximalaya.ting.android.host.model.o.a();
        }
        d.d("Uting==", uri.toString());
        HashMap<String, String> map = new HashMap<>();
        String queryParameter2 = uri.getQueryParameter("msg_type");
        String queryParameter3 = uri.getQueryParameter(Oauth2AccessToken.KEY_UID);
        String queryParameter4 = uri.getQueryParameter("album_id");
        String queryParameter5 = uri.getQueryParameter("track_id");
        String queryParameter6 = uri.getQueryParameter("act_id");
        String queryParameter7 = uri.getQueryParameter("zone_id");
        String queryParameter8 = uri.getQueryParameter("recSrc");
        String queryParameter9 = uri.getQueryParameter("recTrack");
        String queryParameter10 = uri.getQueryParameter("term");
        String queryParameter11 = uri.getQueryParameter("source");
        String queryParameter12 = uri.getQueryParameter("type");
        String queryParameter13 = uri.getQueryParameter(b.CATEGORY_ID);
        String queryParameter14 = TextUtils.isEmpty(queryParameter13) ? uri.getQueryParameter("categoryid") : queryParameter13;
        String queryParameter15 = uri.getQueryParameter("tag_name");
        String queryParameter16 = uri.getQueryParameter("id");
        String queryParameter17 = TextUtils.isEmpty(queryParameter16) ? uri.getQueryParameter("subject_id") : queryParameter16;
        String queryParameter18 = uri.getQueryParameter("content_type");
        String str5 = queryParameter14;
        String queryParameter19 = uri.getQueryParameter(com.ximalaya.ting.android.hybridview.e.a.KEY);
        String queryParameter20 = uri.getQueryParameter("live_id");
        String queryParameter21 = uri.getQueryParameter("live_type");
        String queryParameter22 = uri.getQueryParameter("rankingListId");
        String queryParameter23 = uri.getQueryParameter("clusterId");
        String queryParameter24 = uri.getQueryParameter("toUid");
        String queryParameter25 = uri.getQueryParameter("_ka");
        String queryParameter26 = uri.getQueryParameter("_in_web_activity");
        String queryParameter27 = uri.getQueryParameter("amount");
        String queryParameter28 = uri.getQueryParameter("action_id");
        String queryParameter29 = uri.getQueryParameter("classId");
        String queryParameter30 = uri.getQueryParameter("liveroom_id");
        String queryParameter31 = uri.getQueryParameter("liveStatus");
        String queryParameter32 = uri.getQueryParameter("adPosition");
        String queryParameter33 = uri.getQueryParameter("open_type");
        String queryParameter34 = uri.getQueryParameter("redeemCode");
        String queryParameter35 = uri.getQueryParameter("screenShotPath");
        String queryParameter36 = uri.getQueryParameter("pref_id");
        String queryParameter37 = uri.getQueryParameter("status");
        String queryParameter38 = uri.getQueryParameter("group_uid");
        String queryParameter39 = uri.getQueryParameter("group_id");
        String queryParameter40 = uri.getQueryParameter("community_id");
        String queryParameter41 = uri.getQueryParameter("section_id");
        String queryParameter42 = uri.getQueryParameter("article_id");
        String queryParameter43 = uri.getQueryParameter("auto_join");
        String queryParameter44 = uri.getQueryParameter("date");
        String queryParameter45 = uri.getQueryParameter("question_id");
        String queryParameter46 = uri.getQueryParameter("productType");
        String queryParameter47 = uri.getQueryParameter("radio_id");
        String queryParameter48 = uri.getQueryParameter("open_doc");
        String queryParameter49 = uri.getQueryParameter("open_rich");
        uri.getQueryParameter("tracks");
        String queryParameter50 = uri.getQueryParameter("citycode");
        String strTrim = queryParameter50 != null ? queryParameter50.trim() : queryParameter50;
        String queryParameter51 = uri.getQueryParameter("cityname");
        String strTrim2 = queryParameter51 != null ? queryParameter51.trim() : queryParameter51;
        String queryParameter52 = uri.getQueryParameter("tag");
        String queryParameter53 = uri.getQueryParameter("id");
        String queryParameter54 = uri.getQueryParameter("api");
        String queryParameter55 = uri.getQueryParameter("categoryId");
        String queryParameter56 = uri.getQueryParameter("ad_album_id");
        String queryParameter57 = uri.getQueryParameter("sessionId");
        String queryParameter58 = uri.getQueryParameter("opName");
        String queryParameter59 = uri.getQueryParameter("opGroup");
        String queryParameter60 = uri.getQueryParameter("created");
        String queryParameter61 = uri.getQueryParameter("processTime");
        String queryParameter62 = uri.getQueryParameter("listen_category_id");
        String queryParameter63 = uri.getQueryParameter("listen_channel_id");
        String queryParameter64 = uri.getQueryParameter("scene");
        String queryParameter65 = uri.getQueryParameter("toChannelId");
        String queryParameter66 = uri.getQueryParameter("tabId");
        String queryParameter67 = uri.getQueryParameter(b.TRACK_ID);
        String queryParameter68 = uri.getQueryParameter("lid");
        String strTrim3 = queryParameter68 != null ? queryParameter68.trim() : queryParameter68;
        String queryParameter69 = uri.getQueryParameter("weike_type");
        String strTrim4 = queryParameter69 != null ? queryParameter69.trim() : queryParameter69;
        String queryParameter70 = uri.getQueryParameter("weike_entenrance");
        String queryParameter71 = uri.getQueryParameter("weike_category_id");
        String strTrim5 = queryParameter71 != null ? queryParameter71.trim() : queryParameter71;
        String queryParameter72 = uri.getQueryParameter("weike_category_name");
        String queryParameter73 = uri.getQueryParameter("weike_coupon_price");
        String queryParameter74 = uri.getQueryParameter("weike_coupon_id");
        String queryParameter75 = uri.getQueryParameter("weike_host_id");
        String strTrim6 = queryParameter75 != null ? queryParameter75.trim() : queryParameter75;
        String queryParameter76 = uri.getQueryParameter("weike_lesson_id");
        String strTrim7 = queryParameter76 != null ? queryParameter76.trim() : queryParameter76;
        String queryParameter77 = uri.getQueryParameter("weike_discuss_id");
        String strTrim8 = queryParameter77 != null ? queryParameter77.trim() : queryParameter77;
        String queryParameter78 = uri.getQueryParameter("topic_name");
        String queryParameter79 = uri.getQueryParameter("topic_id");
        String queryParameter80 = uri.getQueryParameter("list");
        String queryParameter81 = uri.getQueryParameter("sourceType");
        String queryParameter82 = uri.getQueryParameter(b.TRACK_LIST);
        String queryParameter83 = uri.getQueryParameter("pageId");
        String queryParameter84 = uri.getQueryParameter("limit");
        String queryParameter85 = uri.getQueryParameter(b.TOPIC_ID);
        String queryParameter86 = uri.getQueryParameter("moduleId");
        String queryParameter87 = uri.getQueryParameter("reqType");
        String queryParameter88 = uri.getQueryParameter("videoId");
        String queryParameter89 = uri.getQueryParameter("order_by");
        String queryParameter90 = uri.getQueryParameter("tag_id");
        String queryParameter91 = uri.getQueryParameter("src");
        String queryParameter92 = uri.getQueryParameter("anchor_title");
        String queryParameter93 = uri.getQueryParameter("anchor_category");
        String queryParameter94 = uri.getQueryParameter("channel");
        String queryParameter95 = uri.getQueryParameter(h.RECOMMEND_KEYWORD_ID);
        String queryParameter96 = uri.getQueryParameter("is_display");
        String queryParameter97 = uri.getQueryParameter("topic_id");
        String queryParameter98 = uri.getQueryParameter("pktopic_id");
        String queryParameter99 = uri.getQueryParameter("feed_id");
        String queryParameter100 = uri.getQueryParameter("root_comment_id");
        String queryParameter101 = uri.getQueryParameter("text");
        String queryParameter102 = uri.getQueryParameter("openChannel");
        String queryParameter103 = uri.getQueryParameter("fold");
        String queryParameter104 = uri.getQueryParameter("from");
        String queryParameter105 = uri.getQueryParameter("squareOperationId");
        String queryParameter106 = uri.getQueryParameter("play_source");
        String queryParameter107 = uri.getQueryParameter("tab_id");
        String queryParameter108 = uri.getQueryParameter("play_first");
        String queryParameter109 = uri.getQueryParameter("navigation");
        com.ximalaya.ting.android.host.model.o.a aVar = new com.ximalaya.ting.android.host.model.o.a();
        if (TextUtils.isEmpty(str)) {
            str2 = queryParameter29;
            if (uri.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL) != null) {
                aVar.url = URLDecoder.decode(uri.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL));
            }
            if (!TextUtils.isEmpty(queryParameter94)) {
                aVar.channel = queryParameter94;
                new b().setItem("站外用户唤醒计划落地页").setChannel(queryParameter94).statIting("lite-event", com.umeng.analytics.pro.b.au);
            }
            queryParameter = uri.getQueryParameter(b.CHANNEL_ID);
            if (TextUtils.isEmpty(queryParameter)) {
                str3 = queryParameter19;
                str4 = queryParameter15;
            } else {
                str3 = queryParameter19;
                str4 = queryParameter15;
                try {
                    aVar.channelId = Long.parseLong(queryParameter);
                } catch (Exception e) {
                    e.printStackTrace();
                    map.put(b.CHANNEL_ID, queryParameter);
                    o.JV().c("uting", "iting", map);
                }
            }
            aVar.liveCommonId = queryParameter53;
            aVar.title = uri.getQueryParameter(Message.TITLE);
            aVar.activityName = uri.getQueryParameter("act_name");
            aVar.metadataStr = uri.getQueryParameter("metadataStr");
            aVar.metadatas = uri.getQueryParameter("metadatas");
            aVar.calcDimension = uri.getQueryParameter("calcDimension");
            aVar.tag = queryParameter52;
            aVar.toUid = queryParameter24;
            aVar.mRecSrc = queryParameter8;
            aVar.mRecTrack = queryParameter9;
            aVar.term = queryParameter10;
            aVar.source = queryParameter11;
            aVar.type = queryParameter12;
            aVar.tagName = str4;
            aVar.key = str3;
            aVar.actionId = queryParameter28;
            aVar.classId = str2;
            aVar.prefID = queryParameter36;
            aVar.status = queryParameter37;
            aVar.screenShotPath = queryParameter35;
            aVar.api = queryParameter54;
            map.put("source", queryParameter11);
            map.put("type", queryParameter12);
            aVar.messageType = parseInt(queryParameter2);
            map.put("msgType", queryParameter2);
            aVar.uid = parseLong(queryParameter3);
            map.put(Oauth2AccessToken.KEY_UID, queryParameter3);
            aVar.albumId = parseLong(queryParameter4);
            map.put(b.ALBUMID, queryParameter4);
            aVar.trackId = parseLong(queryParameter5);
            map.put(b.TRACK_ID, queryParameter5);
            aVar.activityId = parseLong(queryParameter6);
            map.put("actId", queryParameter6);
            aVar.zoneId = parseLong(queryParameter7);
            aVar.categoryId = parseInt(str5);
            aVar.tingListId = parseLong(queryParameter17);
            aVar.contentType = parseInt(queryParameter18);
            aVar.liveId = parseInt(queryParameter20);
            aVar.liveType = parseInt(queryParameter21);
            aVar.rankingListId = parseInt(queryParameter22);
            aVar.clusterId = parseLong(queryParameter23);
            if (parseInt(queryParameter25) == 1) {
                z = true;
            } else {
                z = false;
            }
            aVar.keepWeb = z;
            aVar.inWebActivity = parseInt(queryParameter26) == 1;
            aVar.amount = parseDouble(queryParameter27);
            aVar.liveRoomId = parseLong(queryParameter30);
            aVar.liveStatus = parseInt(queryParameter31);
            if (!TextUtils.isEmpty(queryParameter32)) {
                aVar.adPosition = parseInt(queryParameter32);
            }
            aVar.open_type = parseInt(queryParameter33);
            aVar.groupMasterUid = parseLong(queryParameter38);
            aVar.groupId = parseLong(queryParameter39);
            aVar.productType = parseInt(queryParameter46);
            aVar.communityId = parseLong(queryParameter40);
            aVar.sectionId = parseLong(queryParameter41);
            aVar.articleId = parseLong(queryParameter42);
            aVar.auto_join = parseInt(queryParameter43);
            aVar.date = queryParameter44;
            aVar.questionId = parseLong(queryParameter45);
            aVar.cityCode = strTrim;
            aVar.cityName = strTrim2;
            aVar.xdcsParams = map;
            aVar.redeemCode = queryParameter34;
            aVar.schema = uri.toString();
            aVar.radioId = parseInt(queryParameter47);
            aVar.openDoc = parseBoolean(queryParameter48);
            aVar.openRich = parseBoolean(queryParameter49);
            aVar.radioCategoryId = parseInt(queryParameter55);
            aVar.adAlbumId = parseLong(queryParameter56);
            aVar.sessionId = parseLong(queryParameter57);
            aVar.opGroup = queryParameter59;
            aVar.opName = queryParameter58;
            aVar.created = parseLong(queryParameter60);
            aVar.processTime = parseLong(queryParameter61);
            aVar.listenCategoryId = parseLong(queryParameter62);
            aVar.listenChannelId = parseLong(queryParameter63);
            aVar.scene = parseInt(queryParameter64);
            aVar.onekeyListenChannelId = parseLong(queryParameter65);
            aVar.headLineTabId = parseLong(queryParameter66);
            aVar.headLineTrackId = parseLong(queryParameter67);
            aVar.weikeCourseId = parseLong(strTrim3);
            if (aVar.weikeCourseId <= 0) {
                aVar.weikeCourseId = parseLong(strTrim7);
            }
            aVar.weikeCourseType = parseInt(strTrim4);
            aVar.weikeEntertrance = queryParameter70;
            aVar.weikeCategoryId = parseInt(strTrim5);
            aVar.weikeCategoryName = queryParameter72;
            aVar.weikeCouponPrice = parseDouble(queryParameter73);
            aVar.weikeCouponId = parseLong(queryParameter74);
            aVar.weikeHostId = parseLong(strTrim6);
            aVar.weikeOpenDiscussId = parseLong(strTrim8);
            aVar.dubTopicId = parseInt(queryParameter79);
            aVar.videoId = parseInt(queryParameter88);
            aVar.dubTopicName = queryParameter78;
            aVar.dubTypeFrom = queryParameter80;
            aVar.sourceType = parseInt(queryParameter81);
            aVar.pageId = parseInt(queryParameter83);
            aVar.trackList = queryParameter82;
            aVar.limit = parseInt(queryParameter84);
            aVar.topicId = parseInt(queryParameter85);
            aVar.moduleId = queryParameter86;
            aVar.reqType = parseInt(queryParameter87);
            if (!TextUtils.isEmpty(queryParameter93) && !TextUtils.isEmpty(queryParameter92)) {
                aVar.title = queryParameter92;
                aVar.category = queryParameter93;
            }
            aVar.keywordId = parseInt(queryParameter95);
            if (TextUtils.isEmpty(queryParameter96)) {
                aVar.isDisplay = true;
            } else {
                aVar.isDisplay = parseBoolean(queryParameter96);
            }
            aVar.tag_id = queryParameter90;
            aVar.order_by = "hot".equals(queryParameter89) ? 1 : 2;
            aVar.src = queryParameter91;
            aVar.feedTopicId = parseLong(queryParameter97);
            aVar.pkTopicId = parseLong(queryParameter98);
            aVar.feedId = parseLong(queryParameter99);
            aVar.rootCommentId = parseLong(queryParameter100);
            aVar.text = queryParameter101;
            aVar.openChannel = queryParameter102;
            aVar.fold = parseInt(queryParameter103, -1);
            aVar.from = parseInt(queryParameter104);
            aVar.playSource = parseInt(queryParameter106, -1);
            aVar.squareOperationId = parseInt(queryParameter105, -1);
            aVar.albumActivityParams = uri.getQueryParameter(com.umeng.analytics.pro.b.Q);
            if (queryParameter107 != null) {
                aVar.voice_tab_id = parseInt(queryParameter107, -1);
            }
            aVar.playFirst = parseBoolean(queryParameter108);
            aVar.navigation = queryParameter109;
            return aVar;
        }
        str2 = queryParameter29;
        aVar.url = str;
        if (!TextUtils.isEmpty(queryParameter94)) {
            aVar.channel = queryParameter94;
            new b().setItem("站外用户唤醒计划落地页").setChannel(queryParameter94).statIting("lite-event", com.umeng.analytics.pro.b.au);
        }
        queryParameter = uri.getQueryParameter(b.CHANNEL_ID);
        if (TextUtils.isEmpty(queryParameter)) {
            str3 = queryParameter19;
            str4 = queryParameter15;
            aVar.channelId = Long.parseLong(queryParameter);
        } else {
            str3 = queryParameter19;
            str4 = queryParameter15;
        }
        aVar.liveCommonId = queryParameter53;
        aVar.title = uri.getQueryParameter(Message.TITLE);
        aVar.activityName = uri.getQueryParameter("act_name");
        aVar.metadataStr = uri.getQueryParameter("metadataStr");
        aVar.metadatas = uri.getQueryParameter("metadatas");
        aVar.calcDimension = uri.getQueryParameter("calcDimension");
        aVar.tag = queryParameter52;
        aVar.toUid = queryParameter24;
        aVar.mRecSrc = queryParameter8;
        aVar.mRecTrack = queryParameter9;
        aVar.term = queryParameter10;
        aVar.source = queryParameter11;
        aVar.type = queryParameter12;
        aVar.tagName = str4;
        aVar.key = str3;
        aVar.actionId = queryParameter28;
        aVar.classId = str2;
        aVar.prefID = queryParameter36;
        aVar.status = queryParameter37;
        aVar.screenShotPath = queryParameter35;
        aVar.api = queryParameter54;
        map.put("source", queryParameter11);
        map.put("type", queryParameter12);
        aVar.messageType = parseInt(queryParameter2);
        map.put("msgType", queryParameter2);
        aVar.uid = parseLong(queryParameter3);
        map.put(Oauth2AccessToken.KEY_UID, queryParameter3);
        aVar.albumId = parseLong(queryParameter4);
        map.put(b.ALBUMID, queryParameter4);
        aVar.trackId = parseLong(queryParameter5);
        map.put(b.TRACK_ID, queryParameter5);
        aVar.activityId = parseLong(queryParameter6);
        map.put("actId", queryParameter6);
        aVar.zoneId = parseLong(queryParameter7);
        aVar.categoryId = parseInt(str5);
        aVar.tingListId = parseLong(queryParameter17);
        aVar.contentType = parseInt(queryParameter18);
        aVar.liveId = parseInt(queryParameter20);
        aVar.liveType = parseInt(queryParameter21);
        aVar.rankingListId = parseInt(queryParameter22);
        aVar.clusterId = parseLong(queryParameter23);
        if (parseInt(queryParameter25) == 1) {
            z = true;
        } else {
            z = false;
        }
        aVar.keepWeb = z;
        aVar.inWebActivity = parseInt(queryParameter26) == 1;
        aVar.amount = parseDouble(queryParameter27);
        aVar.liveRoomId = parseLong(queryParameter30);
        aVar.liveStatus = parseInt(queryParameter31);
        if (!TextUtils.isEmpty(queryParameter32)) {
            aVar.adPosition = parseInt(queryParameter32);
        }
        aVar.open_type = parseInt(queryParameter33);
        aVar.groupMasterUid = parseLong(queryParameter38);
        aVar.groupId = parseLong(queryParameter39);
        aVar.productType = parseInt(queryParameter46);
        aVar.communityId = parseLong(queryParameter40);
        aVar.sectionId = parseLong(queryParameter41);
        aVar.articleId = parseLong(queryParameter42);
        aVar.auto_join = parseInt(queryParameter43);
        aVar.date = queryParameter44;
        aVar.questionId = parseLong(queryParameter45);
        aVar.cityCode = strTrim;
        aVar.cityName = strTrim2;
        aVar.xdcsParams = map;
        aVar.redeemCode = queryParameter34;
        aVar.schema = uri.toString();
        aVar.radioId = parseInt(queryParameter47);
        aVar.openDoc = parseBoolean(queryParameter48);
        aVar.openRich = parseBoolean(queryParameter49);
        aVar.radioCategoryId = parseInt(queryParameter55);
        aVar.adAlbumId = parseLong(queryParameter56);
        aVar.sessionId = parseLong(queryParameter57);
        aVar.opGroup = queryParameter59;
        aVar.opName = queryParameter58;
        aVar.created = parseLong(queryParameter60);
        aVar.processTime = parseLong(queryParameter61);
        aVar.listenCategoryId = parseLong(queryParameter62);
        aVar.listenChannelId = parseLong(queryParameter63);
        aVar.scene = parseInt(queryParameter64);
        aVar.onekeyListenChannelId = parseLong(queryParameter65);
        aVar.headLineTabId = parseLong(queryParameter66);
        aVar.headLineTrackId = parseLong(queryParameter67);
        aVar.weikeCourseId = parseLong(strTrim3);
        if (aVar.weikeCourseId <= 0) {
            aVar.weikeCourseId = parseLong(strTrim7);
        }
        aVar.weikeCourseType = parseInt(strTrim4);
        aVar.weikeEntertrance = queryParameter70;
        aVar.weikeCategoryId = parseInt(strTrim5);
        aVar.weikeCategoryName = queryParameter72;
        aVar.weikeCouponPrice = parseDouble(queryParameter73);
        aVar.weikeCouponId = parseLong(queryParameter74);
        aVar.weikeHostId = parseLong(strTrim6);
        aVar.weikeOpenDiscussId = parseLong(strTrim8);
        aVar.dubTopicId = parseInt(queryParameter79);
        aVar.videoId = parseInt(queryParameter88);
        aVar.dubTopicName = queryParameter78;
        aVar.dubTypeFrom = queryParameter80;
        aVar.sourceType = parseInt(queryParameter81);
        aVar.pageId = parseInt(queryParameter83);
        aVar.trackList = queryParameter82;
        aVar.limit = parseInt(queryParameter84);
        aVar.topicId = parseInt(queryParameter85);
        aVar.moduleId = queryParameter86;
        aVar.reqType = parseInt(queryParameter87);
        if (!TextUtils.isEmpty(queryParameter93)) {
            aVar.title = queryParameter92;
            aVar.category = queryParameter93;
        }
        aVar.keywordId = parseInt(queryParameter95);
        if (TextUtils.isEmpty(queryParameter96)) {
            aVar.isDisplay = true;
        } else {
            aVar.isDisplay = parseBoolean(queryParameter96);
        }
        aVar.tag_id = queryParameter90;
        aVar.order_by = "hot".equals(queryParameter89) ? 1 : 2;
        aVar.src = queryParameter91;
        aVar.feedTopicId = parseLong(queryParameter97);
        aVar.pkTopicId = parseLong(queryParameter98);
        aVar.feedId = parseLong(queryParameter99);
        aVar.rootCommentId = parseLong(queryParameter100);
        aVar.text = queryParameter101;
        aVar.openChannel = queryParameter102;
        aVar.fold = parseInt(queryParameter103, -1);
        aVar.from = parseInt(queryParameter104);
        aVar.playSource = parseInt(queryParameter106, -1);
        aVar.squareOperationId = parseInt(queryParameter105, -1);
        aVar.albumActivityParams = uri.getQueryParameter(com.umeng.analytics.pro.b.Q);
        if (queryParameter107 != null) {
            aVar.voice_tab_id = parseInt(queryParameter107, -1);
        }
        aVar.playFirst = parseBoolean(queryParameter108);
        aVar.navigation = queryParameter109;
        return aVar;
    }

    private static int parseInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static int parseInt(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return i;
        }
    }

    private static long parseLong(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private static double parseDouble(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    private static boolean parseBoolean(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Boolean.parseBoolean(str);
    }
}
