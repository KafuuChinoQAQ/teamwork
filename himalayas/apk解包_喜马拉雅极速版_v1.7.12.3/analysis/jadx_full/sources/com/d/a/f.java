package com.d.a;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
class f extends z {
    private static final UriMatcher aZJ = new UriMatcher(-1);
    private final Context context;

    static {
        aZJ.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        aZJ.addURI("com.android.contacts", "contacts/lookup/*", 1);
        aZJ.addURI("com.android.contacts", "contacts/#/photo", 2);
        aZJ.addURI("com.android.contacts", "contacts/#", 3);
        aZJ.addURI("com.android.contacts", "display_photo/#", 4);
    }

    f(Context context) {
        this.context = context;
    }

    @Override // com.d.a.z
    public boolean a(x xVar) {
        Uri uri = xVar.uri;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && aZJ.match(xVar.uri) != -1;
    }

    @Override // com.d.a.z
    public z.a a(x xVar, int i) throws IOException {
        InputStream inputStreamD = d(xVar);
        if (inputStreamD != null) {
            return new z.a(inputStreamD, u.d.DISK);
        }
        return null;
    }

    private InputStream d(x xVar) throws IOException {
        ContentResolver contentResolver = this.context.getContentResolver();
        Uri uriLookupContact = xVar.uri;
        switch (aZJ.match(uriLookupContact)) {
            case 1:
                uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
                if (uriLookupContact == null) {
                    return null;
                }
                break;
            case 2:
            case 4:
                return contentResolver.openInputStream(uriLookupContact);
            case 3:
                break;
            default:
                throw new IllegalStateException("Invalid uri: " + uriLookupContact);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact);
        }
        return a.a(contentResolver, uriLookupContact);
    }

    @TargetApi(14)
    private static class a {
        static InputStream a(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }
}
