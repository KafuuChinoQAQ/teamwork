package com.cmcm.cmgame.gamedata.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private transient boolean isFromRemote;

    @com.google.gson.a.c("order_version")
    private int orderVersion;

    @com.google.gson.a.c("tabs")
    private List<d> tabs;

    public e() {
        this(false, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e copy$default(e eVar, boolean z, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = eVar.isFromRemote;
        }
        if ((i2 & 2) != 0) {
            list = eVar.tabs;
        }
        if ((i2 & 4) != 0) {
            i = eVar.orderVersion;
        }
        return eVar.copy(z, list, i);
    }

    public final boolean component1() {
        return this.isFromRemote;
    }

    public final List<d> component2() {
        return this.tabs;
    }

    public final int component3() {
        return this.orderVersion;
    }

    public final e copy(boolean z, List<d> list, int i) {
        return new e(z, list, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if ((this.isFromRemote == eVar.isFromRemote) && a.b.b.c.m(this.tabs, eVar.tabs)) {
                    if (this.orderVersion == eVar.orderVersion) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.isFromRemote;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<d> list = this.tabs;
        return ((i + (list != null ? list.hashCode() : 0)) * 31) + this.orderVersion;
    }

    public String toString() {
        return "CmGameClassifyTabsInfo(isFromRemote=" + this.isFromRemote + ", tabs=" + this.tabs + ", orderVersion=" + this.orderVersion + ")";
    }

    public e(boolean z, List<d> list, int i) {
        this.isFromRemote = z;
        this.tabs = list;
        this.orderVersion = i;
    }

    public final boolean isFromRemote() {
        return this.isFromRemote;
    }

    public final void setFromRemote(boolean z) {
        this.isFromRemote = z;
    }

    public /* synthetic */ e(boolean z, List list, int i, int i2, a.b.b.a aVar) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? (List) null : list, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<d> getTabs() {
        return this.tabs;
    }

    public final void setTabs(List<d> list) {
        this.tabs = list;
    }

    public final int getOrderVersion() {
        return this.orderVersion;
    }

    public final void setOrderVersion(int i) {
        this.orderVersion = i;
    }
}
