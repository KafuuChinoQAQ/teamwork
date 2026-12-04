package android.support.v4.content.a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: android.support.v4.content.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0015a {
    }

    public static final class d implements InterfaceC0015a {
        private final android.support.v4.d.a Hc;
        private final int Hd;
        private final int He;

        public d(android.support.v4.d.a aVar, int i, int i2) {
            this.Hc = aVar;
            this.He = i;
            this.Hd = i2;
        }

        public android.support.v4.d.a gv() {
            return this.Hc;
        }

        public int gw() {
            return this.He;
        }

        public int getTimeout() {
            return this.Hd;
        }
    }

    public static final class c {
        private final String GY;
        private int GZ;
        private boolean Ha;
        private int Hb;

        public c(String str, int i, boolean z, int i2) {
            this.GY = str;
            this.GZ = i;
            this.Ha = z;
            this.Hb = i2;
        }

        public String getFileName() {
            return this.GY;
        }

        public int getWeight() {
            return this.GZ;
        }

        public boolean isItalic() {
            return this.Ha;
        }

        public int gu() {
            return this.Hb;
        }
    }

    public static final class b implements InterfaceC0015a {
        private final c[] GX;

        public b(c[] cVarArr) {
            this.GX = cVarArr;
        }

        public c[] gt() {
            return this.GX;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static InterfaceC0015a a(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        return b(xmlPullParser, resources);
    }

    private static InterfaceC0015a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return c(xmlPullParser, resources);
        }
        c(xmlPullParser);
        return null;
    }

    private static InterfaceC0015a c(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), android.support.a.a.f.FontFamily);
        String string = typedArrayObtainAttributes.getString(android.support.a.a.f.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(android.support.a.a.f.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(android.support.a.a.f.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(android.support.a.a.f.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(android.support.a.a.f.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(android.support.a.a.f.FontFamily_fontProviderFetchTimeout, 500);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                c(xmlPullParser);
            }
            return new d(new android.support.v4.d.a(string, string2, string3, a(resources, resourceId)), integer, integer2);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(d(xmlPullParser, resources));
                } else {
                    c(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((c[]) arrayList.toArray(new c[arrayList.size()]));
    }

    public static List<List<byte[]>> a(Resources resources, int i) {
        ArrayList arrayList = null;
        if (i != 0) {
            TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
            if (typedArrayObtainTypedArray.length() > 0) {
                arrayList = new ArrayList();
                if (typedArrayObtainTypedArray.getResourceId(0, 0) != 0) {
                    for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                        arrayList.add(b(resources.getStringArray(typedArrayObtainTypedArray.getResourceId(i2, 0))));
                    }
                } else {
                    arrayList.add(b(resources.getStringArray(i)));
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }

    private static List<byte[]> b(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    private static c d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), android.support.a.a.f.FontFamilyFont);
        int i = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(android.support.a.a.f.FontFamilyFont_fontWeight) ? android.support.a.a.f.FontFamilyFont_fontWeight : android.support.a.a.f.FontFamilyFont_android_fontWeight, TbsListener.ErrorCode.INFO_CODE_BASE);
        boolean z = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(android.support.a.a.f.FontFamilyFont_fontStyle) ? android.support.a.a.f.FontFamilyFont_fontStyle : android.support.a.a.f.FontFamilyFont_android_fontStyle, 0);
        int i2 = typedArrayObtainAttributes.hasValue(android.support.a.a.f.FontFamilyFont_font) ? android.support.a.a.f.FontFamilyFont_font : android.support.a.a.f.FontFamilyFont_android_font;
        int resourceId = typedArrayObtainAttributes.getResourceId(i2, 0);
        String string = typedArrayObtainAttributes.getString(i2);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            c(xmlPullParser);
        }
        return new c(string, i, z, resourceId);
    }

    private static void c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            switch (xmlPullParser.next()) {
                case 2:
                    i++;
                    break;
                case 3:
                    i--;
                    break;
            }
        }
    }
}
