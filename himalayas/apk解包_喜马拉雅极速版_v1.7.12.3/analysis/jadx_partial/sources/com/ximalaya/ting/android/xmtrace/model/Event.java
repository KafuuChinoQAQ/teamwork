package com.ximalaya.ting.android.xmtrace.model;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.a.a;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.xdcs.a.b;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.c.f;
import com.ximalaya.ting.android.xmtrace.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Event {
    public static final String DATA_PRE_PAGE = "append#data";
    public static final String DATA_TYPE_NORMAL = "datas";
    public static final String DATA_TYPE_PAGE = "pageData";
    public static final String DATA_TYPE_SPECIAL = "special";
    public static final int EVENT_TYPE_DIALOG_TRACE_EVENT = 3;
    public static final int EVENT_TYPE_DIALOG_VIEW_EVENT = 4;
    public static final int EVENT_TYPE_EXPOSURE_EVENT = 1;
    public static final int EVENT_TYPE_SCROLL_EVENT = 2;
    public static final int EVENT_TYPE_TRACE_EVENT = 0;
    public static final String VALUE_TYPE_FINAL_ATTR_VALUE = "2";
    public static final String VALUE_TYPE_SOURCE_MODULE = "3";
    private static CachePageEvent currPageEvent;
    private static transient String externalCurrPage;
    private transient String appendPageId;
    private transient List<ConfigModel.Attr> attrs;
    private int cid;

    @a
    private long clientTime;
    private transient long cpuTime;
    private transient String currPage;
    private transient Object data;

    @a
    private int dataId;
    private transient WeakReference<AutoTraceHelper.IDataProvider> dataProviderWeakReference;
    private transient Object dialogData;

    @a
    public ConfigModel.DialogExposure dialogExposure;
    private transient String dialogId;
    private transient ErrorInfo error;
    private transient int eventType;

    @a
    public ConfigModel.ExposureEvent exposureEvent;

    @a
    public List<ConfigModel.GRes> greses;
    public transient Map<String, String> logTag;
    private transient int metaId;
    private transient Object pageAppendData;
    private transient Bundle pageDataObj;
    private transient String pageId;

    @a
    private String pageName;
    private transient String pageObjStringValue;
    private transient String pageTitle;
    private transient String prePage;

    @a
    private HashMap<String, String> properties;
    private transient String scrollViewId;
    private long seq;

    @a
    private String serviceId;
    private transient SpecialProperty specialProperty;

    @a
    public ConfigModel.TrackEvent trackEvent;
    private transient String viewId;
    public static List<PageShowStack> pageShowStacks = new ArrayList();
    private static Map<String, SrcModule> sSrcModuleMap = new HashMap();
    private static SrcModule srcModule = null;
    private static Map<String, Long> sPageStayTimeMap = new HashMap();
    private static Map<String, PageShowInfo> pageShowInfoMap = new HashMap();
    private static String prePageStr = null;
    private static String externalPrePageStr = null;

    public static CachePageEvent getPrePageLeftEvent() {
        return null;
    }

    public static boolean prePageIsNull() {
        return false;
    }

    private Event() {
        this.eventType = -1;
        this.attrs = null;
        this.pageObjStringValue = null;
        this.dataId = 0;
    }

    private Event(long j, String str, Bundle bundle, String str2, String str3, String str4, String str5, String str6, String str7, Object obj, SpecialProperty specialProperty, int i, long j2) {
        this.eventType = -1;
        this.attrs = null;
        this.pageObjStringValue = null;
        this.dataId = 0;
        this.pageObjStringValue = str;
        this.pageDataObj = bundle;
        this.pageName = str2;
        this.pageId = str3;
        this.pageTitle = str4;
        this.appendPageId = str5;
        this.viewId = str6;
        this.scrollViewId = str7;
        this.data = obj;
        this.eventType = i;
        this.properties = new HashMap<>();
        this.clientTime = j;
        if (j <= 0) {
            this.clientTime = com.ximalaya.ting.android.d.a.currentTimeMillis();
        }
        this.cpuTime = SystemClock.elapsedRealtime();
        this.attrs = null;
        this.seq = j2;
        if (specialProperty == null) {
            this.specialProperty = new SpecialProperty();
        } else {
            this.specialProperty = specialProperty;
        }
        if (this.specialProperty.exploreType != null && i == 2) {
            this.properties.put("exploreType", this.specialProperty.exploreType);
        }
        initPageData();
    }

    private void initPageData() {
        int i = this.eventType;
        if (i == 0 || i == 2) {
            this.currPage = getCurrPageStr();
            this.pageDataObj = getCurrPageDataObj();
            this.pageAppendData = getCurrPageAppendDataObj();
        }
    }

    public static Event createPageEvent(String str, Bundle bundle, String str2, String str3, String str4, SpecialProperty specialProperty, int i, long j, int i2) {
        Event event = new Event(0L, str, bundle, null, str2, str3, str4, null, null, null, specialProperty, i, j);
        event.createExposureEvent(i2);
        return event;
    }

    public static Event createViewEvent(long j, String str, String str2, String str3, String str4, Object obj, SpecialProperty specialProperty, int i, long j2) {
        return new Event(j, null, null, null, str, str3, str4, str2, null, obj, specialProperty, i, j2);
    }

    public static Event createScrollEvent(String str, String str2, String str3, String str4, String str5, Object obj, SpecialProperty specialProperty, int i, long j) {
        return new Event(0L, null, null, null, str, str3, str4, str2, str5, obj, specialProperty, i, j);
    }

    public static Event createDialogExposureEvent(Object obj, String str, int i, long j) {
        Event event = new Event(0L, null, null, null, null, null, null, null, null, null, null, i, j);
        event.dialogData = obj;
        event.dialogId = str;
        return event;
    }

    public static Event createDialogTraceEvent(String str, String str2, Object obj, SpecialProperty specialProperty, int i, long j) {
        Event event = new Event(0L, null, null, null, null, null, null, str2, null, obj, specialProperty, i, j);
        event.dialogId = str;
        return event;
    }

    public static Event createEmptyEvent() {
        return new Event();
    }

    public void setDataProvider(AutoTraceHelper.IDataProvider iDataProvider) {
        if (iDataProvider != null) {
            this.dataProviderWeakReference = new WeakReference<>(iDataProvider);
        }
    }

    public AutoTraceHelper.IDataProvider getDataProvider() {
        WeakReference<AutoTraceHelper.IDataProvider> weakReference = this.dataProviderWeakReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void setDialogData(Object obj) {
        this.dialogData = obj;
    }

    public void createErrorInfo() {
        if (this.error == null) {
            this.error = new ErrorInfo();
        }
    }

    public ErrorInfo getError() {
        return this.error;
    }

    public long getSeq() {
        return this.seq;
    }

    public String getCurrPage() {
        return this.currPage;
    }

    public void setCurrPage(String str) {
        this.currPage = str;
    }

    public static void setExternalCurrPage(String str) {
        externalCurrPage = str;
    }

    public Bundle getPageDataObj() {
        return this.pageDataObj;
    }

    public void setPageDataObj(Bundle bundle) {
        this.pageDataObj = bundle;
    }

    public Object getPageAppendData() {
        return this.pageAppendData;
    }

    public void setPageAppendData(Object obj) {
        this.pageAppendData = obj;
    }

    public String getPageObjStringValue() {
        return this.pageObjStringValue;
    }

    public void findViewTraceConfigAndPackData(ConfigDataModel configDataModel) throws Exception {
        clearSrcModule();
        ConfigModel.TrackEvent trackEventFindViewTraceConfig = findViewTraceConfig(configDataModel);
        if (trackEventFindViewTraceConfig != null) {
            parseViewTraceData(trackEventFindViewTraceConfig);
        }
    }

    public ConfigModel.TrackEvent findViewTraceConfig(ConfigDataModel configDataModel) {
        ConfigModel.TrackEvent trackEvent = null;
        if (configDataModel == null || configDataModel.configModels == null) {
            return null;
        }
        String str = this.viewId.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0];
        String str2 = str + this.pageTitle;
        ArrayList<ConfigModel> arrayList = new ArrayList();
        ArrayList<ConfigModel> arrayList2 = new ArrayList();
        for (ConfigModel configModel : configDataModel.configModels) {
            if (configModel.logicPagesSet != null) {
                if (configModel.logicPagesSet.get(str) != null) {
                    arrayList.add(configModel);
                } else if (configModel.logicPagesSet.get(str2) != null) {
                    arrayList2.add(configModel);
                }
            }
        }
        String str3 = TextUtils.isEmpty(this.pageTitle) ? null : str + this.pageTitle + this.viewId.substring(str.length());
        if (arrayList2.size() > 0 && !TextUtils.isEmpty(str3)) {
            for (ConfigModel configModel2 : arrayList2) {
                for (ConfigModel.TrackEvent trackEvent2 : configModel2.trackEvens) {
                    if (str3.equals(trackEvent2.viewId)) {
                        this.pageName = configModel2.pageName;
                        this.pageId = configModel2.pageId;
                        this.viewId = trackEvent2.viewId;
                        trackEvent = trackEvent2;
                        break;
                    }
                }
            }
        }
        if (trackEvent == null && arrayList.size() > 0) {
            for (ConfigModel configModel3 : arrayList) {
                for (ConfigModel.TrackEvent trackEvent3 : configModel3.trackEvens) {
                    if (this.viewId.equals(trackEvent3.viewId)) {
                        this.pageName = configModel3.pageName;
                        this.pageId = configModel3.pageId;
                        trackEvent = trackEvent3;
                        break;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("寻找配置项：\n");
        sb.append(trackEvent == null ? "没有找到相关的配置项 viewid: " + this.viewId : trackEvent.toString());
        f.d("FindConfig", sb.toString());
        return trackEvent;
    }

    public void findAndParseScrollEvent(ConfigDataModel configDataModel) throws Exception {
        ConfigModel.TrackEvent trackEventFindScrollEventConfig = findScrollEventConfig();
        if (trackEventFindScrollEventConfig != null) {
            parseViewTraceData(trackEventFindScrollEventConfig);
        }
    }

    public ConfigModel.TrackEvent findScrollEventConfig() throws Exception {
        ConfigDataModel.PageScrollModel pageScrollModel;
        List<ConfigModel.Scroll> list;
        if (TextUtils.isEmpty(this.scrollViewId) || TextUtils.isEmpty(this.pageId) || (pageScrollModel = ConfigDataModel.pageScrollModels.get(this.pageId)) == null || (list = pageScrollModel.scrIncludeTrace.get(this.scrollViewId)) == null || list.size() == 0) {
            return null;
        }
        for (ConfigModel.Scroll scroll : list) {
            if (scroll.viewId.equals(this.viewId)) {
                this.pageName = pageScrollModel.pageName;
                this.pageId = pageScrollModel.pageId;
                return scroll;
            }
        }
        return null;
    }

    public void findAndParseDialogTraceEvent(ConfigDataModel configDataModel) {
        ConfigModel.TrackEvent trackEventFindDialogTrace = findDialogTrace(configDataModel);
        if (trackEventFindDialogTrace != null) {
            parseViewTraceData(trackEventFindDialogTrace);
        }
    }

    private ConfigModel.TrackEvent findDialogTrace(ConfigDataModel configDataModel) {
        if (configDataModel.dialogs == null || configDataModel.dialogs.size() == 0) {
            return null;
        }
        for (ConfigModel.DialogView dialogView : configDataModel.dialogs) {
            if (dialogView.path.equals(this.dialogId)) {
                if (dialogView.trackEvens == null) {
                    return null;
                }
                for (ConfigModel.TrackEvent trackEvent : dialogView.trackEvens) {
                    if (trackEvent.viewId.equals(this.viewId)) {
                        return trackEvent;
                    }
                }
            }
        }
        return null;
    }

    public void findAndParseDialogViewEvent(ConfigDataModel configDataModel) {
        if (configDataModel.dialogs == null || configDataModel.dialogs.size() == 0) {
            return;
        }
        for (ConfigModel.DialogView dialogView : configDataModel.dialogs) {
            if (dialogView.path.equals(this.dialogId) && dialogView.dialogExposure != null) {
                ConfigModel.DialogExposure dialogExposure = new ConfigModel.DialogExposure();
                dialogExposure.dataId = dialogView.dialogExposure.dataId;
                dialogExposure.metaId = dialogView.dialogExposure.metaId;
                dialogExposure.name = dialogView.dialogExposure.name;
                this.metaId = dialogExposure.metaId;
                this.dialogExposure = dialogExposure;
                if (dialogView.dialogExposure.exposureAttrs == null || dialogView.dialogExposure.exposureAttrs.size() <= 0) {
                    return;
                }
                checkCurrPageEvent(this);
                this.attrs = dialogView.dialogExposure.exposureAttrs;
                this.properties = (HashMap) parseTraceProperties(this.attrs);
                return;
            }
        }
    }

    public void parseViewTraceData(ConfigModel.TrackEvent trackEvent) {
        this.attrs = trackEvent.attrs;
        this.trackEvent = new ConfigModel.TrackEvent();
        this.metaId = trackEvent.metaId;
        partCloneTraceEvent(trackEvent, this.trackEvent);
        checkCurrPageEvent(this);
        List<ConfigModel.Attr> list = this.attrs;
        if (list != null && list.size() > 0) {
            this.properties = (HashMap) parseTraceProperties(this.attrs);
        }
        if (trackEvent.greses != null) {
            parseGSrc(true, trackEvent.greses);
        } else if (ConfigModel.GRes.greses != null) {
            this.greses = ConfigModel.GRes.greses;
        }
    }

    private void createExposureEvent(int i) {
        if (i == 0) {
            this.exposureEvent = new ConfigModel.Exposure();
        } else {
            this.exposureEvent = new ConfigModel.Departure();
        }
        this.exposureEvent.eventType = i;
    }

    private void partCloneTraceEvent(ConfigModel.TrackEvent trackEvent, ConfigModel.TrackEvent trackEvent2) {
        trackEvent2.desc = trackEvent.desc;
        trackEvent2.name = trackEvent.name;
        trackEvent2.type = trackEvent.type;
        trackEvent2.viewId = trackEvent.viewId;
        trackEvent2.dataId = trackEvent.dataId;
        trackEvent2.metaId = trackEvent.metaId;
    }

    private void partCloneExposureEvent(ConfigModel.ExposureEvent exposureEvent, ConfigModel.ExposureEvent exposureEvent2) {
        exposureEvent2.name = exposureEvent.name;
        exposureEvent2.eventType = exposureEvent.eventType;
        exposureEvent2.desc = exposureEvent.desc;
    }

    public void findPageEventConfigAndParseValue(ConfigDataModel configDataModel) throws Exception {
        ConfigModel.ExposureEvent exposureEventFindPageConfig = findPageConfig(configDataModel);
        if (exposureEventFindPageConfig != null) {
            parsePageTraceData(exposureEventFindPageConfig);
        }
    }

    public ConfigModel.ExposureEvent findPageConfig(ConfigDataModel configDataModel) {
        String str;
        ConfigModel configModel;
        ConfigModel configModel2;
        ConfigModel.ExposureEvent exposureEvent;
        String string;
        if (configDataModel == null || configDataModel.configModels == null) {
            return null;
        }
        int size = configDataModel.configModels.size();
        if (TextUtils.isEmpty(this.pageTitle)) {
            str = null;
        } else {
            str = this.pageId + this.pageTitle;
        }
        int i = 0;
        if (str != null) {
            configModel = null;
            while (true) {
                if (i >= size) {
                    configModel2 = null;
                    break;
                }
                ConfigModel configModel3 = configDataModel.configModels.get(i);
                if (configModel3.pageId.equals(str)) {
                    this.pageId = configModel3.pageId;
                    configModel2 = configModel3;
                    break;
                }
                if (configModel == null && configModel3.pageId.equals(this.pageId)) {
                    configModel = configModel3;
                }
                i++;
            }
        } else {
            while (true) {
                if (i >= size) {
                    configModel2 = null;
                    break;
                }
                configModel2 = configDataModel.configModels.get(i);
                if (configModel2.pageId.equals(this.pageId)) {
                    break;
                }
                i++;
            }
            configModel = null;
        }
        if (configModel2 == null) {
            configModel2 = configModel;
        }
        if (configModel2 == null) {
            return null;
        }
        if (this.exposureEvent.eventType == 0) {
            exposureEvent = configModel2.exposureEvent;
        } else {
            exposureEvent = configModel2.departureEvent;
        }
        this.pageName = configModel2.pageName;
        StringBuilder sb = new StringBuilder();
        sb.append("寻找页面：\n");
        if (exposureEvent == null) {
            string = "没有找到相关的配置项 pageId: " + this.pageId;
        } else {
            string = exposureEvent.toString();
        }
        sb.append(string);
        f.d("FindConfig", sb.toString());
        return exposureEvent;
    }

    public void parsePageTraceData(ConfigModel.ExposureEvent exposureEvent) {
        if (exposureEvent == null) {
            return;
        }
        this.attrs = exposureEvent.attrs;
        this.exposureEvent.name = exposureEvent.name;
        this.exposureEvent.dataId = exposureEvent.dataId;
        this.exposureEvent.desc = exposureEvent.desc;
        this.exposureEvent.metaId = exposureEvent.metaId;
        this.metaId = exposureEvent.metaId;
        if (this.exposureEvent.eventType == 0) {
            currPageEvent = new CachePageEvent(com.ximalaya.ting.android.d.a.currentTimeMillis(), this);
            externalCurrPage = null;
            checkSrcModule();
            savePageShowEventForStayTime();
            checkPrePageLeftEvent(this);
            updatePageShowNum();
            checkPageShowNum();
            putPageShow(new PageShowStack(this.pageObjStringValue, this.pageName, this.pageId, PageShowStack.PageState.PAGE_SHOWING));
            checkCurrPageEvent(this);
        } else {
            this.specialProperty.currPage = this.pageName;
            checkPageStayTime();
        }
        List<ConfigModel.Attr> list = this.attrs;
        if (list != null && list.size() > 0) {
            if (this.specialProperty.currPage == null) {
                this.specialProperty.currPage = this.pageName;
            }
            AutoTraceHelper.IDataProvider dataProvider = getDataProvider();
            if (this.pageAppendData == null && dataProvider != null) {
                this.pageAppendData = dataProvider.getData();
                if (this.pageAppendData == null) {
                    this.exposureEvent.setNeedWaiting(true);
                    letupPageShowNum();
                    return;
                }
                this.exposureEvent.setNeedWaiting(false);
            } else {
                this.exposureEvent.setNeedWaiting(false);
            }
            this.properties = (HashMap) parsePageProperties(this.attrs);
        }
        if (exposureEvent.greses != null) {
            parseGSrc(false, exposureEvent.greses);
        } else if (ConfigModel.GRes.greses != null) {
            this.greses = ConfigModel.GRes.greses;
        }
    }

    private Map<String, String> parseTraceProperties(List<ConfigModel.Attr> list) {
        Object data;
        String str;
        int i;
        HashMap<String, String> map = this.properties;
        if (map == null) {
            map = new HashMap<>();
        }
        Object obj = this.data;
        if (obj instanceof AutoTraceHelper.DataWrap) {
            this.specialProperty.index = ((AutoTraceHelper.DataWrap) this.data).getIndex() + "";
            data = ((AutoTraceHelper.DataWrap) this.data).getData();
        } else {
            data = obj;
        }
        for (ConfigModel.Attr attr : list) {
            String str2 = attr.type;
            String str3 = attr.name;
            String str4 = attr.express;
            HashMap map2 = new HashMap(3);
            try {
                if ("2".equals(str2)) {
                    getFinalAttValue(attr, map);
                } else if (VALUE_TYPE_SOURCE_MODULE.equals(str2)) {
                    saveSrcModule(attr, map);
                } else {
                    if (str4.contains(Constants.COLON_SEPARATOR)) {
                        String[] strArrSplit = str4.split(Constants.COLON_SEPARATOR);
                        String str5 = strArrSplit[0];
                        str = strArrSplit[1];
                    } else {
                        str = str4;
                    }
                    try {
                        if (str.startsWith(DATA_TYPE_SPECIAL)) {
                            parseSpecialValue(str, str3, map, this.error);
                        } else if (str.startsWith(DATA_TYPE_PAGE)) {
                            if (this.dialogData != null && (this.eventType == 3 || this.eventType == 4)) {
                                parsePageData(this.dialogData, str, str3, map, this.error);
                            } else {
                                parsePageData(getPageDataObj(), str, str3, map, this.error);
                            }
                        } else {
                            String[] strArrSplit2 = str.substring(6, str.length()).split("\\.");
                            Object propertyValue = data;
                            while (i < strArrSplit2.length) {
                                propertyValue = getPropertyValue(propertyValue, strArrSplit2[i], this.error);
                                i = (i == strArrSplit2.length - 1 || propertyValue == null) ? 0 : i + 1;
                                map.put(str3, checkValueType(propertyValue, str3, this.error));
                            }
                        }
                    } catch (IllegalAccessException e) {
                        e = e;
                        str4 = str;
                        e.printStackTrace();
                        setError(str3, 3);
                        map2.put("metaId", Integer.valueOf(this.metaId));
                        map2.put("viewId", this.viewId);
                        map2.put("type", str4 + ": " + e.getMessage());
                        map2.put("dataObj", data != null ? data.getClass().getSimpleName() : "data is null");
                        map2.put("oex", attr.express);
                    } catch (NoSuchFieldException e2) {
                        e = e2;
                        str4 = str;
                        e.printStackTrace();
                        setError(str3, 2);
                        map2.put("metaId", Integer.valueOf(this.metaId));
                        map2.put("viewId", this.viewId);
                        map2.put("type", str4 + ": no such field ");
                        map2.put("dataObj", data != null ? data.getClass().getSimpleName() : "data is null");
                        map2.put("oex", attr.express);
                    } catch (Exception e3) {
                        e = e3;
                        str4 = str;
                        e.printStackTrace();
                        setError(str3, 3);
                        map2.put("metaId", Integer.valueOf(this.metaId));
                        map2.put("viewId", this.viewId);
                        map2.put("type", str4 + ": " + e.getMessage());
                        map2.put("dataObj", data != null ? data.getClass().getSimpleName() : "data is null");
                        map2.put("oex", attr.express);
                    }
                    if (map2.size() > 0) {
                        g.asD().R(map2);
                    }
                }
            } catch (IllegalAccessException e4) {
                e = e4;
            } catch (NoSuchFieldException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        }
        return map;
    }

    private void getFinalAttValue(ConfigModel.Attr attr, Map<String, String> map) throws Exception {
        map.put(attr.name, attr.express);
    }

    private Map<String, String> parsePageProperties(List<ConfigModel.Attr> list) {
        HashMap map = new HashMap();
        for (ConfigModel.Attr attr : list) {
            String str = attr.type;
            String str2 = attr.name;
            String str3 = attr.express;
            try {
                if ("2".equals(str)) {
                    getFinalAttValue(attr, map);
                } else {
                    if (str3.contains(Constants.COLON_SEPARATOR)) {
                        String[] strArrSplit = str3.split(Constants.COLON_SEPARATOR);
                        String str4 = strArrSplit[0];
                        str3 = strArrSplit[1];
                    }
                    if (str3.startsWith(DATA_TYPE_SPECIAL)) {
                        parseSpecialValue(str3, str2, map, this.error);
                    } else {
                        if (this.pageDataObj == null && this.pageAppendData == null) {
                            return map;
                        }
                        parsePageData(this.pageDataObj, str3, str2, map, this.error);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof NoSuchFieldException) {
                    setError(str2, 2);
                } else {
                    setError(str2, 3);
                }
            }
        }
        return map;
    }

    private void parseGSrc(boolean z, List<ConfigModel.GRes> list) {
        Map<String, String> pageProperties;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.greses == null) {
            this.greses = new ArrayList();
        }
        for (ConfigModel.GRes gRes : list) {
            String str = gRes.name;
            if (gRes.attrs != null && gRes.attrs.size() > 0) {
                if (z) {
                    pageProperties = parseTraceProperties(gRes.attrs);
                } else {
                    pageProperties = parsePageProperties(gRes.attrs);
                }
                ConfigModel.GRes gRes2 = new ConfigModel.GRes();
                gRes2.name = str;
                gRes2.props = pageProperties;
                this.greses.add(gRes2);
            }
        }
        ConfigModel.GRes.greses = this.greses;
    }

    private void parsePageData(Object obj, String str, String str2, Map<String, String> map, ErrorInfo errorInfo) throws Exception {
        boolean z;
        if (str.startsWith(DATA_TYPE_PAGE)) {
            str = str.substring(9, str.length());
        }
        if (str.contains(".")) {
            if (str.startsWith(DATA_PRE_PAGE)) {
                str = str.substring(12);
                z = true;
            } else {
                z = false;
            }
            String[] strArrSplit = str.split("\\.");
            if (z) {
                obj = this.pageAppendData;
            } else if (obj instanceof Bundle) {
                obj = ((Bundle) obj).get(strArrSplit[0]);
                if (strArrSplit.length == 1) {
                    map.put(str2, checkValueType(obj, strArrSplit[0], errorInfo));
                    return;
                }
                strArrSplit[0] = null;
            }
            if (obj == null) {
                return;
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i] != null) {
                    obj = getPropertyValue(obj, strArrSplit[i], errorInfo);
                    if (i == strArrSplit.length - 1 || obj == null) {
                        map.put(str2, checkValueType(obj, str2, errorInfo));
                        return;
                    }
                }
            }
            return;
        }
        if (obj instanceof Bundle) {
            map.put(str2, checkValueType(((Bundle) obj).get(str), str2, errorInfo));
        } else {
            map.put(str2, checkValueType(getPropertyValue(obj, str, errorInfo), str2, errorInfo));
        }
    }

    private String checkValueType(Object obj, String str, ErrorInfo errorInfo) {
        String strValueOf;
        try {
            if (obj == null) {
                strValueOf = null;
                setError(str, 0);
            } else {
                strValueOf = String.valueOf(obj);
            }
            return strValueOf;
        } catch (Exception unused) {
            setError(str, 1);
            return "errorValue";
        }
    }

    private void parseSpecialValue(String str, String str2, Map<String, String> map, ErrorInfo errorInfo) throws IllegalAccessException, NoSuchFieldException {
        String str3;
        String strSubstring = str.substring(8, str.length());
        if (strSubstring.contains(".")) {
            String[] strArrSplit = strSubstring.split("\\.");
            String str4 = strArrSplit[0];
            str3 = strArrSplit[1];
            strSubstring = str4;
        } else {
            str3 = null;
        }
        Field declaredField = this.specialProperty.getClass().getDeclaredField(strSubstring);
        declaredField.setAccessible(true);
        Object obj = declaredField.get(this.specialProperty);
        if (obj != null) {
            if ((obj instanceof Map) && str3 != null) {
                obj = ((Map) obj).get(str3);
            }
            map.put(str2, checkValueType(obj, str2, errorInfo));
        }
    }

    private Object getPropertyValue(Object obj, String str, ErrorInfo errorInfo) throws Exception {
        String strSubstring;
        if (str.endsWith("]")) {
            strSubstring = str.substring(str.indexOf(91) + 1, str.indexOf(93));
            str = str.substring(0, str.indexOf(91));
        } else {
            strSubstring = null;
        }
        if (strSubstring != null && TextUtils.isDigitsOnly(strSubstring)) {
            int iIntValue = Integer.valueOf(strSubstring).intValue();
            Field propertyFiled = getPropertyFiled(obj, str);
            propertyFiled.setAccessible(true);
            Object obj2 = propertyFiled.get(obj);
            if (obj2 instanceof List) {
                List list = (List) obj2;
                if (iIntValue >= 0 && iIntValue < list.size()) {
                    return list.get(iIntValue);
                }
                if (list.size() > 0) {
                    return list.get(0);
                }
                return null;
            }
            if (!obj2.getClass().isArray()) {
                return null;
            }
            if (iIntValue >= 0 && iIntValue < Array.getLength(obj2)) {
                return Array.get(obj2, iIntValue);
            }
            if (Array.getLength(obj2) > 0) {
                return Array.get(obj2, 0);
            }
            return null;
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        Field propertyFiled2 = getPropertyFiled(obj, str);
        if (propertyFiled2 == null) {
            throw new NoSuchFieldException();
        }
        propertyFiled2.setAccessible(true);
        return propertyFiled2.get(obj);
    }

    private Field getPropertyFiled(Object obj, String str) {
        try {
            return obj.getClass().getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Class<?> superclass = obj.getClass(); superclass.getSuperclass() != null; superclass = superclass.getSuperclass()) {
                try {
                    return superclass.getSuperclass().getDeclaredField(str);
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    private void checkPrePageLeftEvent(Event event) {
        String str = this.currPage;
        if (str != null) {
            this.specialProperty.currPage = str;
        } else {
            this.specialProperty.currPage = this.pageName;
        }
        PageShowInfo pageShowInfo = pageShowInfoMap.get(this.pageObjStringValue);
        if (pageShowInfo == null) {
            pageShowInfo = new PageShowInfo(null, 0);
            pageShowInfoMap.put(this.pageObjStringValue, pageShowInfo);
        }
        String str2 = this.prePage;
        if (str2 != null) {
            this.specialProperty.prePage = str2;
            prePageStr = str2;
        } else if (pageShowInfo.getPrePage() != null) {
            this.specialProperty.prePage = pageShowInfo.getPrePage();
        } else if (!TextUtils.isEmpty(externalPrePageStr)) {
            SpecialProperty specialProperty = this.specialProperty;
            String str3 = externalPrePageStr;
            specialProperty.prePage = str3;
            prePageStr = str3;
            externalPrePageStr = null;
        } else {
            PageShowStack pageShowStackPopPageShowStack = popPageShowStack();
            if (pageShowStackPopPageShowStack != null) {
                this.specialProperty.prePage = pageShowStackPopPageShowStack.getPageName();
                pageShowInfo.setPrePage(this.specialProperty.prePage);
            }
        }
        prePageStr = this.specialProperty.prePage;
    }

    public static String getPrePageStr(String str, String str2) {
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent != null && cachePageEvent.pageEvent != null && currPageEvent.pageEvent.pageId != null) {
            if (currPageEvent.pageEvent.pageId.contains(Constants.COLON_SEPARATOR)) {
                if (TextUtils.isEmpty(str2)) {
                    return currPageEvent.pageEvent.pageName;
                }
                if (currPageEvent.pageEvent.pageId.equals(str + str2)) {
                    return prePageStr;
                }
            } else if (!currPageEvent.pageEvent.pageId.equals(str)) {
                return currPageEvent.pageEvent.pageName;
            }
        }
        return prePageStr;
    }

    public static void setExternalPrePageStr(String str) {
        externalPrePageStr = str;
    }

    public static String getCurrPageStr() {
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent != null) {
            return cachePageEvent.pageEvent.pageName;
        }
        return null;
    }

    public static String getSrcModuleStr() {
        SrcModule srcModule2 = srcModule;
        if (srcModule2 == null) {
            return null;
        }
        String str = srcModule2.moduleValue;
        srcModule = null;
        return str;
    }

    public static void setSrcModuleStr(String str) {
        if (str == null) {
            srcModule = null;
        } else {
            srcModule = new SrcModule(b.SRC_MODULE, str);
        }
    }

    private void checkAndHandleIfPageShowAheadOfLastPageExit(Event event) {
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent == null || cachePageEvent.pageEvent == null || currPageEvent.pageEvent.pageName.equals(event.pageName)) {
            return;
        }
        event.clientTime = currPageEvent.pageEvent.clientTime - 1;
    }

    private void checkCurrPageEvent(Event event) {
        String str = this.currPage;
        if (str != null) {
            this.specialProperty.currPage = str;
            return;
        }
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent != null) {
            this.specialProperty.currPage = cachePageEvent.pageEvent.pageName;
            return;
        }
        String str2 = this.pageName;
        if (str2 != null) {
            this.specialProperty.currPage = str2;
            return;
        }
        String str3 = externalCurrPage;
        if (str3 != null) {
            this.specialProperty.currPage = str3;
        }
    }

    private Bundle getCurrPageDataObj() {
        Bundle bundle = this.pageDataObj;
        if (bundle != null) {
            return bundle;
        }
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent != null) {
            return cachePageEvent.pageEvent.pageDataObj;
        }
        return null;
    }

    private Object getCurrPageAppendDataObj() {
        Object obj = this.pageAppendData;
        if (obj != null) {
            return obj;
        }
        CachePageEvent cachePageEvent = currPageEvent;
        if (cachePageEvent != null) {
            return cachePageEvent.pageEvent.pageAppendData;
        }
        return null;
    }

    private void saveSrcModule(ConfigModel.Attr attr, Map<String, String> map) {
        if (attr == null || TextUtils.isEmpty(attr.express)) {
            return;
        }
        srcModule = new SrcModule(attr.name, attr.express);
        map.put(attr.name, attr.express);
    }

    private void clearSrcModule() {
        srcModule = null;
    }

    private void checkSrcModule() {
        SrcModule srcModule2 = sSrcModuleMap.get(this.pageId);
        if (srcModule2 != null && !TextUtils.isEmpty(srcModule2.moduleValue)) {
            this.specialProperty.srcModule = srcModule2.moduleValue;
            return;
        }
        SrcModule srcModule3 = srcModule;
        if (srcModule3 != null) {
            this.specialProperty.srcModule = srcModule3.moduleValue;
            sSrcModuleMap.put(this.pageId, srcModule);
            srcModule = null;
        }
    }

    private void savePageShowEventForStayTime() {
        sPageStayTimeMap.put(this.pageObjStringValue, Long.valueOf(this.cpuTime));
    }

    private void checkPageStayTime() {
        long jComputePageStayTime = computePageStayTime(this.pageObjStringValue, this.cpuTime);
        this.specialProperty.pageStayTime = String.valueOf(jComputePageStayTime);
        f.d("Event", "页面停留时间： " + this.pageObjStringValue + "  " + jComputePageStayTime);
    }

    public static void removeSrcModule(String str) {
        sSrcModuleMap.remove(str);
    }

    private void checkPageShowNum() {
        PageShowInfo pageShowInfo = pageShowInfoMap.get(this.pageObjStringValue);
        if (pageShowInfo != null) {
            this.specialProperty.pageShowNum = pageShowInfo.getShowNum() + "";
        }
    }

    private void updatePageShowNum() {
        PageShowInfo pageShowInfo = pageShowInfoMap.get(this.pageObjStringValue);
        if (pageShowInfo == null || this.error != null) {
            return;
        }
        pageShowInfo.addShowNum();
    }

    private void letupPageShowNum() {
        PageShowInfo pageShowInfo = pageShowInfoMap.get(this.pageObjStringValue);
        if (pageShowInfo != null) {
            pageShowInfo.letUp();
        }
    }

    public static PageShowStack popPageShowStack() {
        List<PageShowStack> list = pageShowStacks;
        if (list == null || list.size() <= 0) {
            return null;
        }
        List<PageShowStack> list2 = pageShowStacks;
        return list2.remove(list2.size() - 1);
    }

    public static void putPageShow(PageShowStack pageShowStack) {
        List<PageShowStack> list = pageShowStacks;
        if (list != null) {
            list.add(pageShowStack);
        }
    }

    public static void removePageShowInfo(String str) {
        pageShowInfoMap.remove(str);
    }

    public static void setPrePageNameWhenFromBack(String str) {
        PageShowStack pageShowStackPopPageShowStack = popPageShowStack();
        if (pageShowStackPopPageShowStack != null) {
            PageShowInfo pageShowInfo = pageShowInfoMap.get(pageShowStackPopPageShowStack.getPageObjStringValue());
            if (pageShowInfo != null) {
                pageShowInfo.setPrePage(str);
            } else {
                pageShowStackPopPageShowStack.setPageName(str);
                putPageShow(pageShowStackPopPageShowStack);
            }
        }
    }

    public long computePageStayTime(String str, long j) {
        Long lRemove = sPageStayTimeMap.remove(str);
        if (lRemove != null) {
            long jLongValue = lRemove.longValue();
            if (jLongValue > 0) {
                double d = j - jLongValue;
                Double.isNaN(d);
                return (long) Math.ceil(d / 1000.0d);
            }
        }
        return 0L;
    }

    public String getPageName() {
        return this.pageName;
    }

    public void setPageName(String str) {
        this.pageName = str;
    }

    public String getPageId() {
        return this.pageId;
    }

    public void setPageId(String str) {
        this.pageId = str;
    }

    public String getViewId() {
        return this.viewId;
    }

    public void setViewId(String str) {
        this.viewId = str;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public int getEventType() {
        return this.eventType;
    }

    public void setClientTime(long j) {
        this.clientTime = j;
    }

    public long getClientTime() {
        return this.clientTime;
    }

    public void setProperties(HashMap<String, String> map) {
        this.properties = map;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public void setDataId(int i) {
        this.dataId = i;
    }

    public void setCid(int i) {
        this.cid = i;
    }

    public int getCid() {
        return this.cid;
    }

    public void setSeq(long j) {
        this.seq = j;
    }

    public HashMap<String, String> getProperties() {
        return this.properties;
    }

    public static class SrcModule {
        public String moduleName;
        public String moduleValue;

        public SrcModule(String str, String str2) {
            this.moduleName = str;
            this.moduleValue = str2;
        }
    }

    public static class PageStayTime {
        public String pageId;
        public long startTime;

        public PageStayTime(String str, long j) {
            this.pageId = str;
            this.startTime = j;
        }
    }

    public static class CachePageEvent {
        public long leftTime;
        public Event pageEvent;

        public Event getPageEvent() {
            return this.pageEvent;
        }

        public CachePageEvent(long j, Event event) {
            this.leftTime = j;
            this.pageEvent = event;
        }
    }

    public static class PageShowInfo {
        private String prePage;
        private int showNum;

        public PageShowInfo(String str, int i) {
            this.prePage = str;
            this.showNum = i;
        }

        public String getPrePage() {
            return this.prePage;
        }

        public void setPrePage(String str) {
            this.prePage = str;
        }

        public int getShowNum() {
            return this.showNum;
        }

        public void setShowNum(int i) {
            this.showNum = i;
        }

        public void addShowNum() {
            this.showNum++;
        }

        public void letUp() {
            int i = this.showNum;
            if (i > 0) {
                this.showNum = i - 1;
            }
        }
    }

    public static class PageShowStack {
        private String pageClassName;
        private String pageName;
        private String pageObjStringValue;
        private int pageState;

        /* JADX INFO: loaded from: classes.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface PageState {
            public static final int PAGE_HIDDEN = 4113;
            public static final int PAGE_SHOWING = 4112;
        }

        public PageShowStack(String str, String str2, String str3, int i) {
            this.pageObjStringValue = str;
            this.pageName = str2;
            this.pageClassName = str3;
            this.pageState = i;
        }

        public String getPageObjStringValue() {
            return this.pageObjStringValue;
        }

        public void setPageObjStringValue(String str) {
            this.pageObjStringValue = str;
        }

        public String getPageName() {
            return this.pageName;
        }

        public void setPageName(String str) {
            this.pageName = str;
        }

        public String getPageClassName() {
            return this.pageClassName;
        }

        public void setPageClassName(String str) {
            this.pageClassName = str;
        }

        public int getPageState() {
            return this.pageState;
        }

        public void setPageState(int i) {
            this.pageState = i;
        }
    }

    private void setError(String str, int i) {
        ErrorInfo errorInfo = this.error;
        if (errorInfo != null) {
            errorInfo.putError(str, i);
        }
    }

    public String toString() {
        return "eventType: " + this.eventType + " viewId: " + this.viewId + " pageId: " + this.pageId + " pageTitle: " + this.pageTitle + " pageName: " + this.pageName + " seq: " + this.seq;
    }
}
