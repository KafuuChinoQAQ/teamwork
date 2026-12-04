package com.ximalaya.ting.android.xmtrace.model;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SpecialProperty {
    public String cateGoryName;
    public String contentDescription;
    public String currPage = "currPage";
    public String dragStartValue;
    public String dragStopValue;
    public String exploreType;
    public String index;
    public String pageShowNum;
    public String pageStayTime;
    public String position;
    public String prePage;
    public String srcModule;
    public Map<String, String> subText;
    public String switchButton;
    public String text;
    public String vpIndex;

    public SpecialProperty copyNotEmptyValue() {
        SpecialProperty specialProperty = new SpecialProperty();
        specialProperty.vpIndex = null;
        specialProperty.text = this.text;
        specialProperty.contentDescription = this.contentDescription;
        specialProperty.position = this.position;
        specialProperty.index = this.index;
        specialProperty.cateGoryName = this.cateGoryName;
        specialProperty.currPage = this.currPage;
        specialProperty.prePage = this.prePage;
        specialProperty.switchButton = this.switchButton;
        specialProperty.dragStartValue = this.dragStartValue;
        specialProperty.dragStopValue = this.dragStopValue;
        specialProperty.srcModule = this.srcModule;
        specialProperty.pageStayTime = this.pageStayTime;
        specialProperty.pageShowNum = this.pageShowNum;
        specialProperty.subText = this.subText;
        return specialProperty;
    }
}
