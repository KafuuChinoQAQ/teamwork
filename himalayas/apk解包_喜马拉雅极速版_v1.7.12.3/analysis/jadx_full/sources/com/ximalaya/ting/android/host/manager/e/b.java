package com.ximalaya.ting.android.host.manager.e;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.provider.CalendarContract;
import com.coloros.mcssdk.mode.Message;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static StringBuilder caC = new StringBuilder();
    private static String caD = "Ximalaya_Lite_C";
    private static String caE = "Ximalaya_Lite";
    private static String CALENDAR_DISPLAY_NAME = "Ximalaya_Lite的账户";

    public static long dx(Context context) {
        long jDy = dy(context);
        return jDy >= 0 ? jDy : dz(context);
    }

    private static long dy(Context context) {
        if (android.support.v4.app.a.o(context, "android.permission.READ_CALENDAR") == 0) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return -1L;
                }
                if (cursorQuery.getCount() <= 0) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return -1L;
                }
                cursorQuery.moveToFirst();
                long j = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return j;
            } catch (Exception unused) {
                if (0 != 0) {
                    cursor.close();
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
        return -1L;
    }

    private static long dz(Context context) {
        Uri uri = CalendarContract.Calendars.CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_type", "LOCAL");
        contentValues.put("name", caD);
        contentValues.put("account_name", caE);
        contentValues.put("calendar_displayName", CALENDAR_DISPLAY_NAME);
        contentValues.put("calendar_color", Integer.valueOf(Color.parseColor("#515bd4")));
        contentValues.put("calendar_access_level", (Integer) 700);
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_timezone", TimeZone.getDefault().getID());
        contentValues.put("canModifyTimeZone", (Integer) 1);
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("ownerAccount", caE);
        contentValues.put("canOrganizerRespond", (Integer) 1);
        contentValues.put("maxReminders", (Integer) 8);
        contentValues.put("allowedReminders", "0,1,2,3,4");
        contentValues.put("allowedAvailability", "0,1,2");
        contentValues.put("allowedAttendeeTypes", "0,1,2");
        Uri uriBuild = uri.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", caE).appendQueryParameter("account_type", "calendar_location").build();
        if (Build.VERSION.SDK_INT >= 23 && android.support.v4.app.a.o(context, "android.permission.WRITE_CALENDAR") != 0) {
            return -2L;
        }
        Uri uriInsert = context.getContentResolver().insert(uriBuild, contentValues);
        if (uriInsert == null) {
            return -1L;
        }
        return ContentUris.parseId(uriInsert);
    }

    public static int a(Context context, a aVar) throws Exception {
        c.dA(context);
        long jDx = dx(context);
        Uri uri = CalendarContract.Events.CONTENT_URI;
        Uri uri2 = CalendarContract.Reminders.CONTENT_URI;
        ContentValues contentValues = new ContentValues();
        contentValues.put("calendar_id", Long.valueOf(jDx));
        a(aVar, contentValues);
        if (Build.VERSION.SDK_INT >= 23 && android.support.v4.app.a.o(context, "android.permission.WRITE_CALENDAR") != 0) {
            return -2;
        }
        Uri uriInsert = context.getContentResolver().insert(uri, contentValues);
        if (uriInsert == null) {
            return -1;
        }
        if (-2 != aVar.Ve()) {
            long id = ContentUris.parseId(uriInsert);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("event_id", Long.valueOf(id));
            contentValues2.put("minutes", Integer.valueOf(aVar.Ve()));
            contentValues2.put("method", (Integer) 1);
            if (context.getContentResolver().insert(uri2, contentValues2) == null) {
                return 0;
            }
        }
        return 0;
    }

    private static void a(a aVar, ContentValues contentValues) {
        contentValues.put("dtstart", Long.valueOf(aVar.Vg()));
        contentValues.put("dtend", Long.valueOf(aVar.Vh()));
        contentValues.put(Message.TITLE, aVar.getTitle());
        contentValues.put(Message.DESCRIPTION, aVar.getDescription());
        contentValues.put("eventLocation", aVar.Vf());
        contentValues.put("eventTimezone", TimeZone.getDefault().getID());
        contentValues.put("accessLevel", (Integer) 0);
        contentValues.put("eventStatus", (Integer) 0);
        contentValues.put("hasAlarm", (Integer) 1);
        contentValues.put("availability", (Integer) 0);
        if (aVar.Vi() != null) {
            contentValues.put("rrule", c(aVar.Vi(), aVar.Vg(), aVar.Vh()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    private static String c(String str, long j, long j2) {
        StringBuilder sb = caC;
        byte b2 = 0;
        sb.delete(0, sb.length());
        switch (str.hashCode()) {
            case -2136408560:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=TH;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case -1183637066:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=SU;BYDAY=")) {
                    b2 = -1;
                } else {
                    b2 = 7;
                }
                break;
            case -954710685:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=TU;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case -501631347:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=2;WKST=SU;BYMONTHDAY =")) {
                    b2 = -1;
                } else {
                    b2 = 8;
                }
                break;
            case 97698934:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=WE;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            case 356275446:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=SA;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 5;
                }
                break;
            case 852743778:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=SU;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 1240608546:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=MO;UNTIL=")) {
                    b2 = -1;
                }
                break;
            case 1941351608:
                if (!str.equals("FREQ=WEEKLY;INTERVAL=1;WKST=MO;BYDAY=FR;UNTIL=")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                StringBuilder sb2 = caC;
                sb2.append(str);
                sb2.append(c.aJ(j2));
                return sb2.toString();
            case 7:
                StringBuilder sb3 = caC;
                sb3.append(str);
                sb3.append(c.aK(j));
                sb3.append("; UNTIL = ");
                sb3.append(c.aJ(j2));
                return sb3.toString();
            case 8:
                StringBuilder sb4 = caC;
                sb4.append(str);
                sb4.append(c.aL(j));
                sb4.append("; UNTIL = ");
                sb4.append(c.aJ(j2));
                return sb4.toString();
            default:
                return str;
        }
    }
}
