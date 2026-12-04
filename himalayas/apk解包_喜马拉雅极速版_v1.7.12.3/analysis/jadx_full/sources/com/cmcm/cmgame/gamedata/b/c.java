package com.cmcm.cmgame.gamedata.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @com.google.gson.a.c("back_to")
    private final String backTo;

    @com.google.gson.a.c("game_names")
    private final List<String> gameNames;

    @com.google.gson.a.c("go_to")
    private final String goTo;

    @com.google.gson.a.c("id")
    private final String id;

    @com.google.gson.a.c("max_show_number")
    private Integer maxShowNumber;

    @com.google.gson.a.c("name")
    private final String name;

    public c() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c copy$default(c cVar, String str, String str2, String str3, String str4, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cVar.name;
        }
        if ((i & 2) != 0) {
            str2 = cVar.id;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = cVar.goTo;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = cVar.backTo;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            num = cVar.maxShowNumber;
        }
        Integer num2 = num;
        if ((i & 32) != 0) {
            list = cVar.gameNames;
        }
        return cVar.copy(str, str5, str6, str7, num2, list);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.goTo;
    }

    public final String component4() {
        return this.backTo;
    }

    public final Integer component5() {
        return this.maxShowNumber;
    }

    public final List<String> component6() {
        return this.gameNames;
    }

    public final c copy(String str, String str2, String str3, String str4, Integer num, List<String> list) {
        a.b.b.c.i(str, "name");
        a.b.b.c.i(str2, "id");
        a.b.b.c.i(str3, "goTo");
        a.b.b.c.i(str4, "backTo");
        return new c(str, str2, str3, str4, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return a.b.b.c.m(this.name, cVar.name) && a.b.b.c.m(this.id, cVar.id) && a.b.b.c.m(this.goTo, cVar.goTo) && a.b.b.c.m(this.backTo, cVar.backTo) && a.b.b.c.m(this.maxShowNumber, cVar.maxShowNumber) && a.b.b.c.m(this.gameNames, cVar.gameNames);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.goTo;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.backTo;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.maxShowNumber;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        List<String> list = this.gameNames;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CmGameCategoryInfo(name=" + this.name + ", id=" + this.id + ", goTo=" + this.goTo + ", backTo=" + this.backTo + ", maxShowNumber=" + this.maxShowNumber + ", gameNames=" + this.gameNames + ")";
    }

    public c(String str, String str2, String str3, String str4, Integer num, List<String> list) {
        a.b.b.c.i(str, "name");
        a.b.b.c.i(str2, "id");
        a.b.b.c.i(str3, "goTo");
        a.b.b.c.i(str4, "backTo");
        this.name = str;
        this.id = str2;
        this.goTo = str3;
        this.backTo = str4;
        this.maxShowNumber = num;
        this.gameNames = list;
    }

    public final String getName() {
        return this.name;
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoTo() {
        return this.goTo;
    }

    public final String getBackTo() {
        return this.backTo;
    }

    public /* synthetic */ c(String str, String str2, String str3, String str4, Integer num, List list, int i, a.b.b.a aVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? (Integer) null : num, (i & 32) != 0 ? (List) null : list);
    }

    public final Integer getMaxShowNumber() {
        return this.maxShowNumber;
    }

    public final void setMaxShowNumber(Integer num) {
        this.maxShowNumber = num;
    }

    public final List<String> getGameNames() {
        return this.gameNames;
    }
}
