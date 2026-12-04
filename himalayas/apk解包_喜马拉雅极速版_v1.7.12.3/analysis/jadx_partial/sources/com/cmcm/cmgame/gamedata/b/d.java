package com.cmcm.cmgame.gamedata.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @com.google.gson.a.c("categories")
    private List<c> categories;

    @com.google.gson.a.c("id")
    private final String id;

    @com.google.gson.a.c("name")
    private final String name;

    @com.google.gson.a.c("sort_last_play")
    private final boolean sortLastPlay;

    public d() {
        this(null, false, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ d copy$default(d dVar, List list, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dVar.categories;
        }
        if ((i & 2) != 0) {
            z = dVar.sortLastPlay;
        }
        if ((i & 4) != 0) {
            str = dVar.name;
        }
        if ((i & 8) != 0) {
            str2 = dVar.id;
        }
        return dVar.copy(list, z, str, str2);
    }

    public final List<c> component1() {
        return this.categories;
    }

    public final boolean component2() {
        return this.sortLastPlay;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.id;
    }

    public final d copy(List<c> list, boolean z, String str, String str2) {
        a.b.b.c.i(str, "name");
        a.b.b.c.i(str2, "id");
        return new d(list, z, str, str2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (a.b.b.c.m(this.categories, dVar.categories)) {
                    if (!(this.sortLastPlay == dVar.sortLastPlay) || !a.b.b.c.m(this.name, dVar.name) || !a.b.b.c.m(this.id, dVar.id)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        List<c> list = this.categories;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        boolean z = this.sortLastPlay;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        String str = this.name;
        int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.id;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CmGameClassifyTabInfo(categories=" + this.categories + ", sortLastPlay=" + this.sortLastPlay + ", name=" + this.name + ", id=" + this.id + ")";
    }

    public d(List<c> list, boolean z, String str, String str2) {
        a.b.b.c.i(str, "name");
        a.b.b.c.i(str2, "id");
        this.categories = list;
        this.sortLastPlay = z;
        this.name = str;
        this.id = str2;
    }

    public /* synthetic */ d(List list, boolean z, String str, String str2, int i, a.b.b.a aVar) {
        this((i & 1) != 0 ? (List) null : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2);
    }

    public final List<c> getCategories() {
        return this.categories;
    }

    public final void setCategories(List<c> list) {
        this.categories = list;
    }

    public final boolean getSortLastPlay() {
        return this.sortLastPlay;
    }

    public final String getName() {
        return this.name;
    }

    public final String getId() {
        return this.id;
    }
}
