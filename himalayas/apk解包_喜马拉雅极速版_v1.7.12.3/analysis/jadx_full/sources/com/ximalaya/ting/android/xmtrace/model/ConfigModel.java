package com.ximalaya.ting.android.xmtrace.model;

import com.google.gson.a.a;
import com.google.gson.a.c;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.xdcs.a.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigModel extends BaseModel {

    @c("departure")
    public ExposureEvent departureEvent;

    @c("exposure")
    public ExposureEvent exposureEvent;
    public ConcurrentHashMap<String, Object> logicPagesSet;
    public String pageId;
    public String pageName;

    @c("scrolls")
    public List<Scroll> scrolls;

    @c("tracks")
    public List<TrackEvent> trackEvens;

    public static class Departure extends ExposureEvent {
    }

    public static class DialogExposure extends BaseModel {
        public int dataId;

        @a
        @c("attrs")
        List<Attr> exposureAttrs;
        public int metaId;
        public String name;
    }

    public static class DialogView extends BaseModel {
        public String desc;

        @c("exposure")
        public DialogExposure dialogExposure;

        @c("pageName")
        public String name;

        @c("pageId")
        public String path;

        @c("tracks")
        public List<TrackEvent> trackEvens;
    }

    public static class Scroll extends TrackEvent {

        @c("scrollPaths")
        List<Integer> scrollPaths;
    }

    public void findLogicPages() {
        String str;
        if (this.logicPagesSet == null) {
            this.logicPagesSet = new ConcurrentHashMap<>();
        }
        List<TrackEvent> list = this.trackEvens;
        if (list == null) {
            return;
        }
        for (TrackEvent trackEvent : list) {
            try {
                if (trackEvent.viewId.contains("#")) {
                    str = trackEvent.viewId.split("#")[0] + "#";
                } else {
                    str = trackEvent.viewId.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0];
                }
                this.logicPagesSet.put(str, com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String toString() {
        return " pageId: " + this.pageId + "\npageName: " + this.pageName + "\n";
    }

    public static class TrackEvent extends BaseModel {

        @a
        @c("attrs")
        public List<Attr> attrs;

        @a
        @c(value = "dataId", zk = {b.TRACK_ID})
        public int dataId;

        @a
        public String desc;

        @c("gres")
        public List<GRes> greses;
        public transient boolean isMultiTrack;

        @a
        @c("metaId")
        public int metaId;

        @a
        public String name;

        @a
        public int type;

        @a
        public String viewId;

        public String toString() {
            return " viewId: " + this.viewId + "\n type: " + this.type + "\nname: " + this.name + "\ndesc: " + this.desc + "\ndataId" + this.dataId + "\natrrs: " + this.attrs;
        }
    }

    public static class ExposureEvent extends BaseModel {
        public static final int PAGE_QUIT = 1;
        public static final int PAGE_SHOW = 0;

        @a
        @c("attrs")
        public List<Attr> attrs;

        @a
        @c(value = "dataId", zk = {"id"})
        public int dataId;

        @a
        public String desc;

        @a
        public int eventType;

        @c("gres")
        public List<GRes> greses;

        @a
        @c("metaId")
        public int metaId;

        @a
        public String name;
        private transient boolean needWaiting = false;

        public boolean isShowPage() {
            return this.eventType == 0;
        }

        public void setNeedWaiting(boolean z) {
            this.needWaiting = z;
        }

        public boolean isNeedWaiting() {
            return this.needWaiting;
        }

        public String toString() {
            return " name: " + this.name + "\n desc: " + this.desc + "\n eventType：" + this.eventType + "\ndataId" + this.dataId + "\nattrs: " + this.attrs;
        }
    }

    public static class Exposure extends ExposureEvent {
        private transient boolean hasPrePage;

        public void setHasPrePage(boolean z) {
            this.hasPrePage = z;
        }

        public boolean isHasPrePage() {
            return this.hasPrePage;
        }
    }

    public static class Attr extends BaseModel {

        @c("expression")
        public String express;
        public String name;
        public String type;

        public String toString() {
            return " name: " + this.name + "\ntype: " + this.type + "\nexpress: " + this.express;
        }
    }

    public static class GRes extends BaseModel {
        public static List<GRes> greses;

        @c("attrs")
        public List<Attr> attrs;
        public String name;
        public Map<String, String> props;

        public String toString() {
            return " name: " + this.name + "\nattrs: " + this.attrs + "\n";
        }
    }
}
