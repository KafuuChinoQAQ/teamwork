package com.ximalaya.ting.android.host.model.d;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements Serializable {
    private boolean isShowAnchorUpgradeDialog;
    private int newGrade;
    private String newGradeIcon;
    private List<Object> newPrivilege;
    private String upgradeTips;

    public boolean isShowAnchorUpgradeDialog() {
        return this.isShowAnchorUpgradeDialog;
    }

    public void setShowAnchorUpgradeDialog(boolean z) {
        this.isShowAnchorUpgradeDialog = z;
    }

    public int getNewGrade() {
        return this.newGrade;
    }

    public void setNewGrade(int i) {
        this.newGrade = i;
    }

    public List<Object> getList() {
        return this.newPrivilege;
    }

    public void setList(List<Object> list) {
        this.newPrivilege = list;
    }

    public String getNewGradeIcon() {
        return this.newGradeIcon;
    }

    public void setNewGradeIcon(String str) {
        this.newGradeIcon = str;
    }

    public String getUpgradeTips() {
        return this.upgradeTips;
    }

    public void setUpgradeTips(String str) {
        this.upgradeTips = str;
    }
}
