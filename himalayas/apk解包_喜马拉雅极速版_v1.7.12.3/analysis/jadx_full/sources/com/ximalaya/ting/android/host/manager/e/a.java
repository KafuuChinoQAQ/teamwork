package com.ximalaya.ting.android.host.manager.e;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private int caA;
    private List<Object> caB;
    private long cal;
    private String cam;
    private int can;
    private String cao;
    private String cap;
    private int caq;
    private int car;
    private int cas;
    private int cat;
    private String cau;
    private String cav;
    private int caw;
    private int cax;
    private String cay;
    private String caz;
    private String description;
    private String duration;
    private long end;
    private long id;
    private long start;
    private int status;
    private String title;

    a() {
    }

    public a(String str, String str2, String str3, long j, long j2, int i, String str4) {
        this.title = str;
        this.description = str2;
        this.cam = str3;
        this.start = j;
        this.end = j2;
        this.caA = i;
        this.cau = str4;
    }

    public int Ve() {
        return this.caA;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String Vf() {
        return this.cam;
    }

    public long Vg() {
        return this.start;
    }

    public long Vh() {
        return this.end;
    }

    public String Vi() {
        return this.cau;
    }

    public String toString() {
        return "CalendarEvent{\n id=" + this.id + "\n calID=" + this.cal + "\n title='" + this.title + "'\n description='" + this.description + "'\n eventLocation='" + this.cam + "'\n displayColor=" + this.can + "\n status=" + this.status + "\n start=" + this.start + "\n end=" + this.end + "\n duration='" + this.duration + "'\n eventTimeZone='" + this.cao + "'\n eventEndTimeZone='" + this.cap + "'\n allDay=" + this.caq + "\n accessLevel=" + this.car + "\n availability=" + this.cas + "\n hasAlarm=" + this.cat + "\n rRule='" + this.cau + "'\n rDate='" + this.cav + "'\n hasAttendeeData=" + this.caw + "\n lastDate=" + this.cax + "\n organizer='" + this.cay + "'\n isOrganizer='" + this.caz + "'\n reminders=" + this.caB + '}';
    }

    public int hashCode() {
        return (int) ((this.id * 37) + this.cal);
    }
}
