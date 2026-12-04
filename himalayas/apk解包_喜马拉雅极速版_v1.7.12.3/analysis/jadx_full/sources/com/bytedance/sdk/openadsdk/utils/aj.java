package com.bytedance.sdk.openadsdk.utils;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import javax.security.cert.Certificate;
import javax.security.cert.CertificateException;
import javax.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public class aj {
    public static boolean a(Certificate[] certificateArr) {
        if (certificateArr == null) {
            return true;
        }
        int length = certificateArr.length;
        int length2 = 0;
        while (length2 < length) {
            X509Certificate[] x509CertificateArrA = a(certificateArr, length2);
            if (!a(x509CertificateArrA)) {
                return false;
            }
            length2 += x509CertificateArrA.length;
        }
        return true;
    }

    private static X509Certificate[] a(Certificate[] certificateArr, int i) {
        int i2 = i;
        while (i2 < certificateArr.length - 1) {
            int i3 = i2 + 1;
            if (!((X509Certificate) certificateArr[i2]).getIssuerDN().equals(((X509Certificate) certificateArr[i3]).getSubjectDN())) {
                break;
            }
            i2 = i3;
        }
        int i4 = (i2 - i) + 1;
        X509Certificate[] x509CertificateArr = new X509Certificate[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            x509CertificateArr[i5] = (X509Certificate) certificateArr[i + i5];
        }
        return x509CertificateArr;
    }

    private static boolean a(X509Certificate[] x509CertificateArr) {
        int length = x509CertificateArr.length;
        int i = 0;
        while (i < length - 1) {
            X509Certificate x509Certificate = x509CertificateArr[i];
            i++;
            try {
                x509Certificate.verify(x509CertificateArr[i].getPublicKey());
            } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }
}
