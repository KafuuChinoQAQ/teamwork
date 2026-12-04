package com.huawei.hms.update.a;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2895a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2896b = "";
    private String c = "";
    private String d = "";
    private String e = "";
    private String f = "";
    private String g = "";
    private int h = 0;

    d() {
    }

    public String a() {
        return this.f2896b;
    }

    public int b() {
        try {
            return Integer.parseInt(this.c);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.h;
    }

    public String toString() {
        return "{Name: " + this.f2895a + ", File: " + this.f2896b + ", Size: " + this.c + ", Hash: " + this.d + ", PackageName: " + this.e + ", PackageType: " + this.f + ", VersionName: " + this.g + ", VersionCode: " + this.h + '}';
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d a(String str) {
        d dVar = new d();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes(Charset.defaultCharset()));
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(byteArrayInputStream, "UTF-8");
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        a(dVar, xmlPullParserNewPullParser);
                    }
                }
                return dVar;
            } finally {
                com.huawei.hms.c.c.a((InputStream) byteArrayInputStream);
            }
        } catch (IOException | XmlPullParserException e) {
            com.huawei.hms.support.log.a.d("FilelistResponse", "In parseResponse, Failed to parse xml for get-filelist response." + e.getMessage());
            d dVar2 = new d();
            com.huawei.hms.c.c.a((InputStream) byteArrayInputStream);
            return dVar2;
        }
    }

    private static void a(d dVar, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (xmlPullParser.getDepth() == 3 && "name".equals(name)) {
            dVar.f2895a = xmlPullParser.nextText();
        }
        if (xmlPullParser.getDepth() == 4) {
            if ("spath".equals(name)) {
                dVar.f2896b = xmlPullParser.nextText();
                return;
            }
            if ("size".equals(name)) {
                dVar.c = xmlPullParser.nextText();
                return;
            }
            if ("sha256".equals(name)) {
                dVar.d = xmlPullParser.nextText();
                return;
            }
            if ("packageName".equals(name)) {
                dVar.e = xmlPullParser.nextText();
                return;
            }
            if ("packageType".equals(name)) {
                dVar.f = xmlPullParser.nextText();
            } else if ("versionName".equals(name)) {
                dVar.g = xmlPullParser.nextText();
            } else if ("versionCode".equals(name)) {
                dVar.h = b(xmlPullParser.nextText());
            }
        }
    }

    private static int b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
