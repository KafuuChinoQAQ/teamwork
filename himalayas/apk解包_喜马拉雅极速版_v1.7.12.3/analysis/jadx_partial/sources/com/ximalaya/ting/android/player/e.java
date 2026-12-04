package com.ximalaya.ting.android.player;

import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.opensdk.model.xdcs.CdnConfigModel;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.UUID;
import okhttp3.ac;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static long downloadedSize;
    private int Bq;
    private long bth;
    private long bti;
    private ByteBuffer cTH;
    private a cUh;
    private boolean cUi;

    public e(a aVar, int i) throws Throwable {
        m.f("dl_mp3", "======================DownloadThread Constructor(" + i + ")");
        this.cUh = aVar;
        this.Bq = i;
        this.cTH = ByteBuffer.allocate(65536);
        this.cUi = false;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02e6 A[Catch: all -> 0x036c, Throwable -> 0x036f, IOException -> 0x0372, FileNotFoundException -> 0x0375, IllegalArgumentException -> 0x0378, UnknownHostException -> 0x037b, SocketTimeoutException -> 0x037e, MalformedURLException -> 0x0381, TryCatch #35 {FileNotFoundException -> 0x0375, IllegalArgumentException -> 0x0378, MalformedURLException -> 0x0381, SocketTimeoutException -> 0x037e, UnknownHostException -> 0x037b, IOException -> 0x0372, all -> 0x036c, Throwable -> 0x036f, blocks: (B:143:0x02d5, B:146:0x02de, B:148:0x02e6, B:166:0x031d, B:194:0x0363), top: B:929:0x02d5 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:565:0x0952 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:568:0x095e A[Catch: all -> 0x0fc2, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:570:0x096a A[Catch: all -> 0x0fc2, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:574:0x09c0 A[Catch: all -> 0x0fc2, TRY_LEAVE, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:581:0x09fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:584:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:587:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:590:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:592:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:594:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:596:0x0a42 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:607:0x0a6b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:630:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:633:0x0b4b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:636:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:639:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:642:0x0b77  */
    /* JADX WARN: Code duplicated, block: B:644:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:646:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:648:0x0b8f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:658:0x0bb7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:661:0x0bc2 A[Catch: all -> 0x0fc2, TRY_LEAVE, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:668:0x0c0f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:671:0x0c1b  */
    /* JADX WARN: Code duplicated, block: B:674:0x0c29  */
    /* JADX WARN: Code duplicated, block: B:677:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:679:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:681:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:683:0x0c53 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:693:0x0c78 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:696:0x0c83 A[Catch: all -> 0x0fc2, TRY_LEAVE, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:703:0x0cd0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:706:0x0cdc  */
    /* JADX WARN: Code duplicated, block: B:709:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:712:0x0cfc  */
    /* JADX WARN: Code duplicated, block: B:714:0x0d08  */
    /* JADX WARN: Code duplicated, block: B:716:0x0d0f  */
    /* JADX WARN: Code duplicated, block: B:718:0x0d14 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:728:0x0d39 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:731:0x0d44 A[Catch: all -> 0x0fc2, TRY_LEAVE, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:740:0x0d97 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:743:0x0da3  */
    /* JADX WARN: Code duplicated, block: B:746:0x0db1  */
    /* JADX WARN: Code duplicated, block: B:749:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:751:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:753:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:755:0x0ddb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:765:0x0e00 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:768:0x0e10 A[Catch: all -> 0x0fc2, TRY_LEAVE, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:774:0x0e2b A[Catch: all -> 0x0fc2, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:775:0x0e4b A[Catch: all -> 0x0fc2, TryCatch #98 {all -> 0x0fc2, blocks: (B:566:0x0954, B:568:0x095e, B:570:0x096a, B:571:0x0976, B:572:0x09b7, B:574:0x09c0, B:578:0x09d1, B:579:0x09e2, B:608:0x0a6d, B:610:0x0a77, B:612:0x0a83, B:613:0x0a8f, B:615:0x0ad3, B:617:0x0adc, B:621:0x0aed, B:623:0x0af3, B:625:0x0aff, B:627:0x0b0b, B:629:0x0b20, B:631:0x0b2f, B:628:0x0b1b, B:659:0x0bb9, B:661:0x0bc2, B:665:0x0bd3, B:666:0x0bf3, B:694:0x0c7a, B:696:0x0c83, B:700:0x0c94, B:701:0x0cb4, B:729:0x0d3b, B:731:0x0d44, B:737:0x0d5b, B:738:0x0d7b, B:766:0x0e02, B:768:0x0e10, B:772:0x0e21, B:774:0x0e2b, B:776:0x0e57, B:775:0x0e4b, B:777:0x0e6a, B:808:0x0ef8, B:810:0x0f01, B:817:0x0f18, B:819:0x0f3b), top: B:903:0x0954 }] */
    /* JADX WARN: Code duplicated, block: B:779:0x0e86 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:782:0x0e92  */
    /* JADX WARN: Code duplicated, block: B:785:0x0ea0  */
    /* JADX WARN: Code duplicated, block: B:788:0x0eb2  */
    /* JADX WARN: Code duplicated, block: B:790:0x0ebe  */
    /* JADX WARN: Code duplicated, block: B:792:0x0ec5  */
    /* JADX WARN: Code duplicated, block: B:794:0x0eca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:799:0x0ee0 A[PHI: r15 r16 r18 r20 r29 r30 r31 r34
      0x0ee0: PHI (r15v22 float) = (r15v7 float), (r15v13 float), (r15v14 float), (r15v23 float) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r16v26 long) = (r16v17 long), (r16v19 long), (r16v20 long), (r16v27 long) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r18v30 long) = (r18v7 long), (r18v15 long), (r18v19 long), (r18v32 long) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r20v12 long) = (r20v3 long), (r20v5 long), (r20v6 long), (r20v13 long) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r29v25 java.lang.String) = (r29v16 java.lang.String), (r29v18 java.lang.String), (r29v19 java.lang.String), (r29v26 java.lang.String) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r30v25 int) = (r30v16 int), (r30v18 int), (r30v19 int), (r30v26 int) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r31v26 float) = (r31v17 float), (r31v19 float), (r31v20 float), (r31v27 float) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]
      0x0ee0: PHI (r34v11 okhttp3.ac) = (r34v2 okhttp3.ac), (r34v4 okhttp3.ac), (r34v5 okhttp3.ac), (r34v12 okhttp3.ac) binds: [B:722:0x0d28, B:759:0x0def, B:798:0x0ede, B:687:0x0c67] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:807:0x0ef6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:818:0x0f39  */
    /* JADX WARN: Code duplicated, block: B:821:0x0f57 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:824:0x0f63  */
    /* JADX WARN: Code duplicated, block: B:827:0x0f71  */
    /* JADX WARN: Code duplicated, block: B:830:0x0f83  */
    /* JADX WARN: Code duplicated, block: B:832:0x0f8f  */
    /* JADX WARN: Code duplicated, block: B:834:0x0f96  */
    /* JADX WARN: Code duplicated, block: B:836:0x0f9b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:848:0x0fcb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:851:0x0fd7  */
    /* JADX WARN: Code duplicated, block: B:854:0x0fe5  */
    /* JADX WARN: Code duplicated, block: B:857:0x0ff7  */
    /* JADX WARN: Code duplicated, block: B:859:0x1003  */
    /* JADX WARN: Code duplicated, block: B:861:0x100a  */
    /* JADX WARN: Code duplicated, block: B:863:0x1011  */
    /* JADX WARN: Code duplicated, block: B:864:0x1014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:865:0x1016  */
    /* JADX WARN: Code duplicated, block: B:867:0x102c  */
    /* JADX WARN: Code duplicated, block: B:868:0x105a  */
    /* JADX WARN: Code duplicated, block: B:870:0x1061  */
    /* JADX WARN: Code duplicated, block: B:871:0x1091  */
    /* JADX WARN: Code duplicated, block: B:873:0x1094  */
    /* JADX WARN: Code duplicated, block: B:875:0x10aa  */
    /* JADX WARN: Code duplicated, block: B:876:0x10d7  */
    /* JADX WARN: Code duplicated, block: B:878:0x10de  */
    /* JADX WARN: Code duplicated, block: B:880:0x110e  */
    /* JADX WARN: Code duplicated, block: B:882:0x1113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:951:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:774:0x0e2b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:867:0x102c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:870:0x1061, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:875:0x10aa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:878:0x10de, please report this as an issue */
    /* JADX WARN: Type inference failed for: r3v134 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    public int aqo() {
        a aVar;
        float f;
        UnknownHostException unknownHostException;
        SocketTimeoutException socketTimeoutException;
        MalformedURLException malformedURLException;
        IllegalArgumentException illegalArgumentException;
        FileNotFoundException fileNotFoundException;
        Throwable th;
        IOException iOException;
        ac acVarA;
        Throwable th2;
        ac acVar;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        int netType;
        int i;
        int iAqr;
        long j;
        long j2;
        Throwable th3;
        Throwable th4;
        UnknownHostException e;
        SocketTimeoutException e2;
        IllegalArgumentException e3;
        IOException e4;
        MalformedURLException e5;
        FileNotFoundException e6;
        int i2;
        int i3;
        String str;
        String str2;
        char c;
        CdnConfigModel cdnConfigModelArh = com.ximalaya.ting.android.player.a.d.arh();
        if (this.cUi || (aVar = this.cUh) == null || this.Bq < 0 || TextUtils.isEmpty(aVar.getUrl())) {
            return -1;
        }
        ?? r3 = 0;
        int i4 = 1;
        boolean z = cdnConfigModelArh == null;
        int i5 = 3;
        String string = UUID.randomUUID().toString();
        com.ximalaya.ting.android.player.a.a aVar2 = null;
        int i6 = 0;
        float f2 = 0.0f;
        long jCurrentTimeMillis3 = 0;
        long jCurrentTimeMillis4 = 0;
        long jCurrentTimeMillis5 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int i7 = i5 - 1;
            if (i5 <= 0) {
                return -1;
            }
            if (!z) {
                aVar2 = new com.ximalaya.ting.android.player.a.a();
            }
            try {
                try {
                    jCurrentTimeMillis3 = System.currentTimeMillis();
                    try {
                        if (this.Bq == this.cUh.apX().aqq() - i4) {
                            try {
                                i = this.Bq * 65536;
                                iAqr = this.cUh.apX().aqr() - i4;
                            } catch (FileNotFoundException e7) {
                                fileNotFoundException = e7;
                                acVarA = null;
                            } catch (IllegalArgumentException e8) {
                                illegalArgumentException = e8;
                                acVarA = null;
                                if (!z) {
                                    if (aVar2.arg() <= 0.0f) {
                                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis6, false));
                                        jCurrentTimeMillis4 = jCurrentTimeMillis6;
                                    }
                                    aVar2.mr("dns_fail");
                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                    aVar2.mp("0.0");
                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mk("failed");
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i6 = i6;
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            } catch (MalformedURLException e9) {
                                malformedURLException = e9;
                                acVarA = null;
                                if (z) {
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i6 = i6;
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            } catch (SocketTimeoutException e10) {
                                socketTimeoutException = e10;
                                acVarA = null;
                                if (!z) {
                                    aVar2.mp("0.0");
                                    if (aVar2.arg() <= 0.0f) {
                                        long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis7, false));
                                        jCurrentTimeMillis4 = jCurrentTimeMillis7;
                                    }
                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                        aVar2.mr("cdn_socket_timeout");
                                        aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                    } else {
                                        aVar2.mr("cdn_connect_timeout");
                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                    }
                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mk("failed");
                                    aVar2.fB(true);
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i6 = i6;
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            } catch (UnknownHostException e11) {
                                unknownHostException = e11;
                                acVarA = null;
                                if (!z) {
                                    if (aVar2.arg() <= 0.0f) {
                                        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis8, false));
                                        jCurrentTimeMillis4 = jCurrentTimeMillis8;
                                    }
                                    aVar2.mr("dns_fail");
                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                    aVar2.mp("0.0");
                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                    aVar2.mk("failed");
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i6 = i6;
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            } catch (IOException e12) {
                                iOException = e12;
                                acVarA = null;
                                if (z) {
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            } catch (Throwable th5) {
                                th = th5;
                                acVarA = null;
                                if (!z) {
                                    try {
                                        if (TextUtils.isEmpty(aVar2.arb())) {
                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                            if (jCurrentTimeMillis2 != 0) {
                                                f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                            }
                                            aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                            aVar2.mi(i6 + "");
                                            aVar2.mj(jCurrentTimeMillis2 + "");
                                        }
                                        if (aVar2.arg() <= 0.0f) {
                                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                            try {
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis;
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                z3 = true;
                                                z2 = true;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        netType = cdnConfigModelArh.getNetType();
                                                        if (netType == -1) {
                                                            z = true;
                                                        } else if (netType == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        } else if (netType == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                        }
                                        aVar2.mi("failed");
                                        aVar2.mr("cdn_unknown_exception");
                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                    }
                                }
                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                if (!z) {
                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                        aVar2.mt(null);
                                    }
                                    if (TextUtils.isEmpty(aVar2.are())) {
                                        aVar2.ms("");
                                    }
                                    aVar2.setTimestamp(System.currentTimeMillis());
                                    if (aVar2.aqW() != null) {
                                        aVar2.mk("failed");
                                    } else {
                                        aVar2.mk("failed");
                                    }
                                    if (acVarA != null) {
                                        acVarA.close();
                                    }
                                }
                                if (aVar2 != null) {
                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                }
                                i5 = i7;
                                string = string;
                                r3 = 0;
                                i4 = 1;
                                z2 = true;
                                z3 = true;
                            }
                        } else {
                            i = this.Bq * 65536;
                            iAqr = ((this.Bq + i4) * 65536) - i4;
                        }
                        if (aVar2 != null) {
                            aVar2.ml(i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iAqr);
                            aVar2.mm(String.valueOf(this.cUh.apX().aqr()));
                        }
                        int i8 = (iAqr - i) + i4;
                        Object[] objArr = new Object[2];
                        objArr[r3] = Integer.valueOf(i);
                        objArr[i4] = Integer.valueOf(iAqr);
                        String str3 = String.format("bytes=%d-%d", objArr);
                        String[] strArr = new String[i4];
                        strArr[r3] = this.cUh.getUrl();
                        String host = TextUtils.isEmpty(this.cUh.getUrl()) ? "" : Uri.parse(this.cUh.getUrl()).getHost();
                        if (aVar2 != null) {
                            aVar2.mn(this.cUh.getUrl());
                            aVar2.setCdnDomain(host);
                            aVar2.mo(com.ximalaya.ting.android.player.a.d.co(this.cUh.getUrl()));
                            aVar2.setType("play");
                            aVar2.mu(string);
                        }
                        acVarA = p.a(strArr, str3, r3, r3, "GET");
                        try {
                            String url = this.cUh.getUrl();
                            try {
                                try {
                                    if (!n.ma(url).equals(n.ma(strArr[r3]))) {
                                        throw new IOException("DownloadThread fail getConnectionUseDnsCache 返回的地址和原来的地址不一致 oldUrl:" + url + " newUrl:" + strArr[0]);
                                    }
                                    this.cUh.setUrl(strArr[r3]);
                                    if (acVarA == null) {
                                        throw new IOException("DownloadThread fail httpUrlConnection connect fail httpUrlConnection==null");
                                    }
                                    int iADD = acVarA.aDD();
                                    if (aVar2 != null) {
                                        try {
                                            jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                            try {
                                                try {
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis4, (boolean) r3));
                                                    aVar2.mt(acVarA.ov("via"));
                                                    aVar2.ms(acVarA.aDD() + "");
                                                    if (acVarA.aCa() != null && acVarA.aCa().aBA() != null) {
                                                        aVar2.mn(acVarA.aCa().aBA().toString());
                                                    }
                                                } catch (IOException e13) {
                                                    iOException = e13;
                                                    string = string;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    if (z && aVar2 != null) {
                                                        if (TextUtils.isEmpty(aVar2.arb())) {
                                                            long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                            if (jCurrentTimeMillis9 != 0) {
                                                                f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis9 + 0.0f) / 1000.0f);
                                                            }
                                                            aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                            aVar2.mi(i6 + "");
                                                            aVar2.mj(jCurrentTimeMillis9 + "");
                                                        }
                                                        if (aVar2.arg() <= 0.0f) {
                                                            long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis10, false));
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis10;
                                                        }
                                                        if (iOException.getMessage() == null || !(iOException.getMessage().contains("ENOSPC") || iOException.getMessage().contains("EACCES"))) {
                                                            aVar2.mr("cdn_io_exception");
                                                        } else {
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mr("system_exception");
                                                        }
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(iOException));
                                                        aVar2.mk("failed");
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                    if (!z && aVar2 != null) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                }
                                            } catch (FileNotFoundException e14) {
                                                fileNotFoundException = e14;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                i6 = i6;
                                            } catch (IllegalArgumentException e15) {
                                                illegalArgumentException = e15;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                i6 = i6;
                                                if (!z) {
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis11 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis11;
                                                    }
                                                    aVar2.mr("dns_fail");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                    aVar2.mp("0.0");
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (MalformedURLException e16) {
                                                malformedURLException = e16;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                i6 = i6;
                                                if (z) {
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (SocketTimeoutException e17) {
                                                socketTimeoutException = e17;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                i6 = i6;
                                                if (!z) {
                                                    aVar2.mp("0.0");
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis12, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis12;
                                                    }
                                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                        aVar2.mr("cdn_socket_timeout");
                                                        aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    } else {
                                                        aVar2.mr("cdn_connect_timeout");
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    }
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                    aVar2.fB(true);
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (UnknownHostException e18) {
                                                unknownHostException = e18;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                i6 = i6;
                                                if (!z) {
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis13 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis13, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis13;
                                                    }
                                                    aVar2.mr("dns_fail");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                    aVar2.mp("0.0");
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                th2 = th;
                                                z3 = z3;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        netType = cdnConfigModelArh.getNetType();
                                                        if (netType == -1) {
                                                            z = true;
                                                        } else if (netType == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        } else if (netType == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                        } catch (FileNotFoundException e19) {
                                            fileNotFoundException = e19;
                                        } catch (IllegalArgumentException e20) {
                                            illegalArgumentException = e20;
                                        } catch (MalformedURLException e21) {
                                            malformedURLException = e21;
                                        } catch (SocketTimeoutException e22) {
                                            socketTimeoutException = e22;
                                        } catch (UnknownHostException e23) {
                                            unknownHostException = e23;
                                        } catch (IOException e24) {
                                            iOException = e24;
                                            string = string;
                                            if (z) {
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            string = string;
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arb())) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                    if (jCurrentTimeMillis2 != 0) {
                                                        f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                    }
                                                    aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                    aVar2.mi(i6 + "");
                                                    aVar2.mj(jCurrentTimeMillis2 + "");
                                                }
                                                if (aVar2.arg() <= 0.0f) {
                                                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                }
                                                aVar2.mi("failed");
                                                aVar2.mr("cdn_unknown_exception");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        }
                                    } else {
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                    }
                                    if (iADD != 206 && iADD != 200) {
                                        if (iADD == 416) {
                                            try {
                                                this.cUh.clearCache();
                                            } catch (IOException e25) {
                                                throw new IOException("DownloadThread fail responseCode:" + iADD + " AudioFile.clearCache exception cause:" + e25);
                                            }
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread fail responseCode:" + iADD);
                                        throw new IOException("DownloadThread fail responseCode:" + iADD);
                                    }
                                    try {
                                        j = Long.parseLong(acVarA.ov("content-length"));
                                    } catch (NumberFormatException e26) {
                                        try {
                                            try {
                                                e26.printStackTrace();
                                                j = 0;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                th2 = th;
                                                z3 = z3;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (!z2) {
                                                        netType = cdnConfigModelArh.getNetType();
                                                        if (netType == -1) {
                                                            z = true;
                                                        } else if (netType == 0) {
                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        } else if (netType == 1) {
                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                aVar2.mr("cdn_connected_too_slow");
                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                z3 = true;
                                                            } else if (this.bti > f2) {
                                                                aVar2.mr("cdn_download_too_slow");
                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    throw th2;
                                                }
                                                throw th2;
                                            }
                                        } catch (FileNotFoundException e27) {
                                            e = e27;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            fileNotFoundException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (!z) {
                                                if (aVar2.arg() <= 0.0f) {
                                                    long jCurrentTimeMillis14 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis14, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis14;
                                                }
                                                aVar2.mr("system_exception");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                aVar2.mp("0.0");
                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mk("failed");
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i6 = i6;
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (IllegalArgumentException e28) {
                                            e = e28;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            illegalArgumentException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (!z) {
                                                if (aVar2.arg() <= 0.0f) {
                                                    long jCurrentTimeMillis15 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis15, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis15;
                                                }
                                                aVar2.mr("dns_fail");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                aVar2.mp("0.0");
                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mk("failed");
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i6 = i6;
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (MalformedURLException e29) {
                                            e = e29;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            malformedURLException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (z) {
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i6 = i6;
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (SocketTimeoutException e30) {
                                            e = e30;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            socketTimeoutException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (!z) {
                                                aVar2.mp("0.0");
                                                if (aVar2.arg() <= 0.0f) {
                                                    long jCurrentTimeMillis16 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis16, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis16;
                                                }
                                                if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                    aVar2.mr("cdn_socket_timeout");
                                                    aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                } else {
                                                    aVar2.mr("cdn_connect_timeout");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                }
                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mk("failed");
                                                aVar2.fB(true);
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i6 = i6;
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (UnknownHostException e31) {
                                            e = e31;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            unknownHostException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (!z) {
                                                if (aVar2.arg() <= 0.0f) {
                                                    long jCurrentTimeMillis17 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis17, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis17;
                                                }
                                                aVar2.mr("dns_fail");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                aVar2.mp("0.0");
                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                aVar2.mk("failed");
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i6 = i6;
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (IOException e32) {
                                            e = e32;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            iOException = e;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (z) {
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            acVar = acVarA;
                                            i6 = i6;
                                            f = f2;
                                            th = th;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arb())) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                    if (jCurrentTimeMillis2 != 0) {
                                                        f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                    }
                                                    aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                    aVar2.mi(i6 + "");
                                                    aVar2.mj(jCurrentTimeMillis2 + "");
                                                }
                                                if (aVar2.arg() <= 0.0f) {
                                                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                }
                                                aVar2.mi("failed");
                                                aVar2.mr("cdn_unknown_exception");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        }
                                    }
                                    try {
                                        String strOv = acVarA.ov("Content-Range");
                                        if (TextUtils.isEmpty(strOv)) {
                                            string = string;
                                            i6 = i6;
                                            f = f2;
                                            j2 = 0;
                                        } else {
                                            string = string;
                                            try {
                                                try {
                                                    String[] strArrSplit = strOv.split("/");
                                                    String str4 = "";
                                                    i6 = i6;
                                                    if (strArrSplit.length >= 2) {
                                                        try {
                                                            if (TextUtils.isEmpty(strArrSplit[0])) {
                                                                f = f2;
                                                            } else {
                                                                String[] strArrSplit2 = strArrSplit[0].split(" ");
                                                                f = f2;
                                                                if (strArrSplit2.length >= 2) {
                                                                    try {
                                                                        str4 = strArrSplit2[1];
                                                                        c = 1;
                                                                    } catch (FileNotFoundException e33) {
                                                                        e6 = e33;
                                                                        fileNotFoundException = e6;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        f2 = f;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis18 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis18, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis18;
                                                                            }
                                                                            aVar2.mr("system_exception");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (IllegalArgumentException e34) {
                                                                        e3 = e34;
                                                                        illegalArgumentException = e3;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        f2 = f;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis19 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis19, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis19;
                                                                            }
                                                                            aVar2.mr("dns_fail");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (MalformedURLException e35) {
                                                                        e5 = e35;
                                                                        malformedURLException = e5;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        f2 = f;
                                                                        if (z) {
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (SocketTimeoutException e36) {
                                                                        e2 = e36;
                                                                        socketTimeoutException = e2;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        f2 = f;
                                                                        if (!z) {
                                                                            aVar2.mp("0.0");
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis110 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis110, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis110;
                                                                            }
                                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                                aVar2.mr("cdn_socket_timeout");
                                                                                aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            } else {
                                                                                aVar2.mr("cdn_connect_timeout");
                                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            }
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                            aVar2.fB(true);
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (UnknownHostException e37) {
                                                                        e = e37;
                                                                        unknownHostException = e;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        f2 = f;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis111 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis111;
                                                                            }
                                                                            aVar2.mr("dns_fail");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (IOException e38) {
                                                                        e4 = e38;
                                                                        iOException = e4;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        i6 = i6;
                                                                        f2 = f;
                                                                        if (z) {
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (Throwable th12) {
                                                                        th4 = th12;
                                                                        th = th4;
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                        i6 = i6;
                                                                        f2 = f;
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arb())) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                                if (jCurrentTimeMillis2 != 0) {
                                                                                    f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                                                }
                                                                                aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                                aVar2.mi(i6 + "");
                                                                                aVar2.mj(jCurrentTimeMillis2 + "");
                                                                            }
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                                            }
                                                                            aVar2.mi("failed");
                                                                            aVar2.mr("cdn_unknown_exception");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    }
                                                                }
                                                                if (TextUtils.isEmpty(strArrSplit[c])) {
                                                                    str = str4;
                                                                    str2 = "";
                                                                } else {
                                                                    String str5 = strArrSplit[c];
                                                                    str = str4;
                                                                    str2 = str5;
                                                                }
                                                            }
                                                            c = 1;
                                                            if (TextUtils.isEmpty(strArrSplit[c])) {
                                                                String str6 = strArrSplit[c];
                                                                str = str4;
                                                                str2 = str6;
                                                            } else {
                                                                str = str4;
                                                                str2 = "";
                                                            }
                                                        } catch (FileNotFoundException e39) {
                                                            e = e39;
                                                            f = f2;
                                                            fileNotFoundException = e;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            if (!z) {
                                                                if (aVar2.arg() <= 0.0f) {
                                                                    long jCurrentTimeMillis112 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis112, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis112;
                                                                }
                                                                aVar2.mr("system_exception");
                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                aVar2.mp("0.0");
                                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mk("failed");
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i6 = i6;
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (IllegalArgumentException e40) {
                                                            e = e40;
                                                            f = f2;
                                                            illegalArgumentException = e;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            if (!z) {
                                                                if (aVar2.arg() <= 0.0f) {
                                                                    long jCurrentTimeMillis113 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis113, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis113;
                                                                }
                                                                aVar2.mr("dns_fail");
                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                aVar2.mp("0.0");
                                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mk("failed");
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i6 = i6;
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (MalformedURLException e41) {
                                                            e = e41;
                                                            f = f2;
                                                            malformedURLException = e;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            if (z) {
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i6 = i6;
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (SocketTimeoutException e42) {
                                                            e = e42;
                                                            f = f2;
                                                            socketTimeoutException = e;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            if (!z) {
                                                                aVar2.mp("0.0");
                                                                if (aVar2.arg() <= 0.0f) {
                                                                    long jCurrentTimeMillis114 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis114, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis114;
                                                                }
                                                                if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                    aVar2.mr("cdn_socket_timeout");
                                                                    aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                } else {
                                                                    aVar2.mr("cdn_connect_timeout");
                                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                }
                                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mk("failed");
                                                                aVar2.fB(true);
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i6 = i6;
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (UnknownHostException e43) {
                                                            e = e43;
                                                            f = f2;
                                                            unknownHostException = e;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            if (!z) {
                                                                if (aVar2.arg() <= 0.0f) {
                                                                    long jCurrentTimeMillis115 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis115, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis115;
                                                                }
                                                                aVar2.mr("dns_fail");
                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                aVar2.mp("0.0");
                                                                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                aVar2.mk("failed");
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i6 = i6;
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (IOException e44) {
                                                            f = f2;
                                                            iOException = e44;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            i6 = i6;
                                                            if (z) {
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        } catch (Throwable th13) {
                                                            f = f2;
                                                            th = th13;
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                            i6 = i6;
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arb())) {
                                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                    if (jCurrentTimeMillis2 != 0) {
                                                                        f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                                    }
                                                                    aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                    aVar2.mi(i6 + "");
                                                                    aVar2.mj(jCurrentTimeMillis2 + "");
                                                                }
                                                                if (aVar2.arg() <= 0.0f) {
                                                                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                                }
                                                                aVar2.mi("failed");
                                                                aVar2.mr("cdn_unknown_exception");
                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                            }
                                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                            if (!z) {
                                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                                    aVar2.mt(null);
                                                                }
                                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                                    aVar2.ms("");
                                                                }
                                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                                if (aVar2.aqW() != null) {
                                                                    aVar2.mk("failed");
                                                                } else {
                                                                    aVar2.mk("failed");
                                                                }
                                                                if (acVarA != null) {
                                                                    acVarA.close();
                                                                }
                                                            }
                                                            if (aVar2 != null) {
                                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                            }
                                                            i5 = i7;
                                                            string = string;
                                                            r3 = 0;
                                                            i4 = 1;
                                                            z2 = true;
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        f = f2;
                                                        str = "";
                                                        str2 = "";
                                                    }
                                                    if (aVar2 != null) {
                                                        aVar2.ml(str);
                                                        aVar2.mm(str2);
                                                        j2 = 0;
                                                    } else {
                                                        j2 = 0;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th2 = th;
                                                    z3 = z3;
                                                    if (!z && aVar2 != null) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (!z2) {
                                                            netType = cdnConfigModelArh.getNetType();
                                                            if (netType == -1) {
                                                                z = true;
                                                            } else if (netType == 0) {
                                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    z3 = true;
                                                                } else if (this.bti > f2) {
                                                                    aVar2.mr("cdn_download_too_slow");
                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    z3 = true;
                                                                }
                                                            } else if (netType == 1) {
                                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    z3 = true;
                                                                } else if (this.bti > f2) {
                                                                    aVar2.mr("cdn_download_too_slow");
                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    z3 = true;
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null || !z3 || z || TextUtils.isEmpty(aVar2.ard()) || TextUtils.isEmpty(aVar2.arc())) {
                                                        throw th2;
                                                    }
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    throw th2;
                                                }
                                            } catch (FileNotFoundException e45) {
                                                e = e45;
                                                i6 = i6;
                                                f = f2;
                                                fileNotFoundException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (!z) {
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis116 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis116, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis116;
                                                    }
                                                    aVar2.mr("system_exception");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                    aVar2.mp("0.0");
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (IllegalArgumentException e46) {
                                                e = e46;
                                                i6 = i6;
                                                f = f2;
                                                illegalArgumentException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (!z) {
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis117 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis117, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis117;
                                                    }
                                                    aVar2.mr("dns_fail");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                    aVar2.mp("0.0");
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (MalformedURLException e47) {
                                                e = e47;
                                                i6 = i6;
                                                f = f2;
                                                malformedURLException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (z) {
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (SocketTimeoutException e48) {
                                                e = e48;
                                                i6 = i6;
                                                f = f2;
                                                socketTimeoutException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (!z) {
                                                    aVar2.mp("0.0");
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis118 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis118, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis118;
                                                    }
                                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                        aVar2.mr("cdn_socket_timeout");
                                                        aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    } else {
                                                        aVar2.mr("cdn_connect_timeout");
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                    }
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                    aVar2.fB(true);
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (UnknownHostException e49) {
                                                e = e49;
                                                i6 = i6;
                                                f = f2;
                                                unknownHostException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (!z) {
                                                    if (aVar2.arg() <= 0.0f) {
                                                        long jCurrentTimeMillis119 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis119, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis119;
                                                    }
                                                    aVar2.mr("dns_fail");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                    aVar2.mp("0.0");
                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                    aVar2.mk("failed");
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i6 = i6;
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (IOException e50) {
                                                e = e50;
                                                i6 = i6;
                                                f = f2;
                                                iOException = e;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (z) {
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            } catch (Throwable th15) {
                                                th = th15;
                                                i6 = i6;
                                                f = f2;
                                                th = th;
                                                jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arb())) {
                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                        if (jCurrentTimeMillis2 != 0) {
                                                            f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                        }
                                                        aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                        aVar2.mi(i6 + "");
                                                        aVar2.mj(jCurrentTimeMillis2 + "");
                                                    }
                                                    if (aVar2.arg() <= 0.0f) {
                                                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                    }
                                                    aVar2.mi("failed");
                                                    aVar2.mr("cdn_unknown_exception");
                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                }
                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                if (!z) {
                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                        aVar2.mt(null);
                                                    }
                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                        aVar2.ms("");
                                                    }
                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                    if (aVar2.aqW() != null) {
                                                        aVar2.mk("failed");
                                                    } else {
                                                        aVar2.mk("failed");
                                                    }
                                                    if (acVarA != null) {
                                                        acVarA.close();
                                                    }
                                                }
                                                if (aVar2 != null) {
                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                }
                                                i5 = i7;
                                                string = string;
                                                r3 = 0;
                                                i4 = 1;
                                                z2 = true;
                                                z3 = true;
                                            }
                                        }
                                        try {
                                            try {
                                                if (j <= j2) {
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread fail contentLength0:" + j);
                                                    throw new IOException("DownloadThread fail contentLength(" + j + ") <= 0");
                                                }
                                                if (j != i8 || j > 65536) {
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread fail contentLength1:" + j);
                                                    throw new IOException("DownloadThread fail contentLength:" + j + " != expectDataSize:" + i8);
                                                }
                                                try {
                                                    jCurrentTimeMillis5 = System.currentTimeMillis();
                                                    InputStream inputStreamByteStream = acVarA.aDE() != null ? acVarA.aDE().byteStream() : null;
                                                    if (inputStreamByteStream == null) {
                                                        throw new IOException("DownloadThread fail response.body().byteStream() is null");
                                                    }
                                                    long jCurrentTimeMillis20 = System.currentTimeMillis();
                                                    int i9 = 0;
                                                    while (true) {
                                                        i2 = iADD;
                                                        i3 = inputStreamByteStream.read(this.cTH.array(), i9, 65536 - i9);
                                                        if (i3 == -1) {
                                                            acVar = acVarA;
                                                            i9 = i6;
                                                            break;
                                                        }
                                                        i9 += i3;
                                                        acVar = acVarA;
                                                        downloadedSize += (long) i3;
                                                        if (65536 - i9 <= 0) {
                                                            break;
                                                        }
                                                        i6 = i9;
                                                        iADD = i2;
                                                        acVarA = acVar;
                                                    }
                                                    try {
                                                        StringBuilder sb = new StringBuilder();
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        try {
                                                            sb.append("Connection 789 == 读取流成功 ==  耗时=");
                                                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis20);
                                                            m.f("DownloadThread", sb.toString());
                                                            if (aVar2 != null) {
                                                                try {
                                                                    long jCurrentTimeMillis21 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                    f2 = jCurrentTimeMillis21 != 0 ? ((i9 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis21 + 0.0f) / 1000.0f) : f;
                                                                    try {
                                                                        aVar2.mi(i9 + "");
                                                                        aVar2.mj(jCurrentTimeMillis21 + "");
                                                                        if (i3 == -1 || i9 == 65536) {
                                                                            aVar2.mk("success");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                        aVar2.bo(j);
                                                                    } catch (FileNotFoundException e51) {
                                                                        e = e51;
                                                                        fileNotFoundException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis1110 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1110, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis1110;
                                                                            }
                                                                            aVar2.mr("system_exception");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (IllegalArgumentException e52) {
                                                                        e = e52;
                                                                        illegalArgumentException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis1111 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1111, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis1111;
                                                                            }
                                                                            aVar2.mr("dns_fail");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (MalformedURLException e53) {
                                                                        e = e53;
                                                                        malformedURLException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (z) {
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (SocketTimeoutException e54) {
                                                                        e = e54;
                                                                        socketTimeoutException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (!z) {
                                                                            aVar2.mp("0.0");
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis1112 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1112, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis1112;
                                                                            }
                                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                                aVar2.mr("cdn_socket_timeout");
                                                                                aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            } else {
                                                                                aVar2.mr("cdn_connect_timeout");
                                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                            }
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                            aVar2.fB(true);
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (UnknownHostException e55) {
                                                                        e = e55;
                                                                        unknownHostException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (!z) {
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                long jCurrentTimeMillis1113 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1113, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis1113;
                                                                            }
                                                                            aVar2.mr("dns_fail");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                            aVar2.mp("0.0");
                                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i6 = i6;
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (IOException e56) {
                                                                        e = e56;
                                                                        iOException = e;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (z) {
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    } catch (Throwable th16) {
                                                                        th = th16;
                                                                        th = th;
                                                                        i6 = i9;
                                                                        acVarA = acVar;
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arb())) {
                                                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                                if (jCurrentTimeMillis2 != 0) {
                                                                                    f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                                                }
                                                                                aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                                aVar2.mi(i6 + "");
                                                                                aVar2.mj(jCurrentTimeMillis2 + "");
                                                                            }
                                                                            if (aVar2.arg() <= 0.0f) {
                                                                                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                                                jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                                            }
                                                                            aVar2.mi("failed");
                                                                            aVar2.mr("cdn_unknown_exception");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                                        }
                                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                                        if (!z) {
                                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                                aVar2.mt(null);
                                                                            }
                                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                                aVar2.ms("");
                                                                            }
                                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                                            if (aVar2.aqW() != null) {
                                                                                aVar2.mk("failed");
                                                                            } else {
                                                                                aVar2.mk("failed");
                                                                            }
                                                                            if (acVarA != null) {
                                                                                acVarA.close();
                                                                            }
                                                                        }
                                                                        if (aVar2 != null) {
                                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                        }
                                                                        i5 = i7;
                                                                        string = string;
                                                                        r3 = 0;
                                                                        i4 = 1;
                                                                        z2 = true;
                                                                        z3 = true;
                                                                    }
                                                                } catch (FileNotFoundException e57) {
                                                                    e = e57;
                                                                    fileNotFoundException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (!z) {
                                                                        if (aVar2.arg() <= 0.0f) {
                                                                            long jCurrentTimeMillis1114 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1114, false));
                                                                            jCurrentTimeMillis4 = jCurrentTimeMillis1114;
                                                                        }
                                                                        aVar2.mr("system_exception");
                                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                        aVar2.mp("0.0");
                                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i6 = i6;
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (MalformedURLException e58) {
                                                                    e = e58;
                                                                    malformedURLException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (z) {
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i6 = i6;
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (IOException e59) {
                                                                    e = e59;
                                                                    iOException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (z) {
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (IllegalArgumentException e60) {
                                                                    e = e60;
                                                                    illegalArgumentException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (!z) {
                                                                        if (aVar2.arg() <= 0.0f) {
                                                                            long jCurrentTimeMillis1115 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1115, false));
                                                                            jCurrentTimeMillis4 = jCurrentTimeMillis1115;
                                                                        }
                                                                        aVar2.mr("dns_fail");
                                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                        aVar2.mp("0.0");
                                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i6 = i6;
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (SocketTimeoutException e61) {
                                                                    e = e61;
                                                                    socketTimeoutException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (!z) {
                                                                        aVar2.mp("0.0");
                                                                        if (aVar2.arg() <= 0.0f) {
                                                                            long jCurrentTimeMillis1116 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1116, false));
                                                                            jCurrentTimeMillis4 = jCurrentTimeMillis1116;
                                                                        }
                                                                        if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                            aVar2.mr("cdn_socket_timeout");
                                                                            aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                        } else {
                                                                            aVar2.mr("cdn_connect_timeout");
                                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                        }
                                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mk("failed");
                                                                        aVar2.fB(true);
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i6 = i6;
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (UnknownHostException e62) {
                                                                    e = e62;
                                                                    unknownHostException = e;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (!z) {
                                                                        if (aVar2.arg() <= 0.0f) {
                                                                            long jCurrentTimeMillis1117 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1117, false));
                                                                            jCurrentTimeMillis4 = jCurrentTimeMillis1117;
                                                                        }
                                                                        aVar2.mr("dns_fail");
                                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                        aVar2.mp("0.0");
                                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i6 = i6;
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                } catch (Throwable th17) {
                                                                    th = th17;
                                                                    th = th;
                                                                    i6 = i9;
                                                                    f2 = f;
                                                                    acVarA = acVar;
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arb())) {
                                                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                            if (jCurrentTimeMillis2 != 0) {
                                                                                f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                                            }
                                                                            aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                            aVar2.mi(i6 + "");
                                                                            aVar2.mj(jCurrentTimeMillis2 + "");
                                                                        }
                                                                        if (aVar2.arg() <= 0.0f) {
                                                                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                                            jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                                        }
                                                                        aVar2.mi("failed");
                                                                        aVar2.mr("cdn_unknown_exception");
                                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                                    }
                                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                    }
                                                                    i5 = i7;
                                                                    string = string;
                                                                    r3 = 0;
                                                                    i4 = 1;
                                                                    z2 = true;
                                                                    z3 = true;
                                                                }
                                                            } else {
                                                                f2 = f;
                                                            }
                                                            try {
                                                                inputStreamByteStream.close();
                                                                this.cUh.h(this.cTH);
                                                                if (!z && aVar2 != null) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() == null || !aVar2.aqW().contains("success")) {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (!z2) {
                                                                        int netType2 = cdnConfigModelArh.getNetType();
                                                                        if (netType2 == -1) {
                                                                            z = true;
                                                                        } else if (netType2 == 0) {
                                                                            this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                                aVar2.mr("cdn_connected_too_slow");
                                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                z3 = true;
                                                                            } else if (this.bti > f2) {
                                                                                aVar2.mr("cdn_download_too_slow");
                                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                z3 = true;
                                                                            }
                                                                        } else if (netType2 == 1) {
                                                                            this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                            this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                            if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                                aVar2.mr("cdn_connected_too_slow");
                                                                                aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                z3 = true;
                                                                            } else if (this.bti > f2) {
                                                                                aVar2.mr("cdn_download_too_slow");
                                                                                aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                z3 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (acVar != null) {
                                                                        acVar.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null && z3 && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                return i2;
                                                            } catch (FileNotFoundException e63) {
                                                                e = e63;
                                                                fileNotFoundException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (!z) {
                                                                    if (aVar2.arg() <= 0.0f) {
                                                                        long jCurrentTimeMillis1118 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1118, false));
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis1118;
                                                                    }
                                                                    aVar2.mr("system_exception");
                                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                                    aVar2.mp("0.0");
                                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mk("failed");
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i6 = i6;
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (MalformedURLException e64) {
                                                                e = e64;
                                                                malformedURLException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (z) {
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i6 = i6;
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (SocketTimeoutException e65) {
                                                                e = e65;
                                                                socketTimeoutException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (!z) {
                                                                    aVar2.mp("0.0");
                                                                    if (aVar2.arg() <= 0.0f) {
                                                                        long jCurrentTimeMillis1119 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis1119, false));
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis1119;
                                                                    }
                                                                    if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                        aVar2.mr("cdn_socket_timeout");
                                                                        aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                    } else {
                                                                        aVar2.mr("cdn_connect_timeout");
                                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                                    }
                                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mk("failed");
                                                                    aVar2.fB(true);
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i6 = i6;
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (UnknownHostException e66) {
                                                                e = e66;
                                                                unknownHostException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (!z) {
                                                                    if (aVar2.arg() <= 0.0f) {
                                                                        long jCurrentTimeMillis11110 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11110, false));
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis11110;
                                                                    }
                                                                    aVar2.mr("dns_fail");
                                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                                    aVar2.mp("0.0");
                                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mk("failed");
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i6 = i6;
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (IOException e67) {
                                                                e = e67;
                                                                iOException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (z) {
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (IllegalArgumentException e68) {
                                                                e = e68;
                                                                illegalArgumentException = e;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (!z) {
                                                                    if (aVar2.arg() <= 0.0f) {
                                                                        long jCurrentTimeMillis11111 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11111, false));
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis11111;
                                                                    }
                                                                    aVar2.mr("dns_fail");
                                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                                    aVar2.mp("0.0");
                                                                    aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                                    aVar2.mk("failed");
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i6 = i6;
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            } catch (Throwable th18) {
                                                                th = th18;
                                                                th = th;
                                                                i6 = i9;
                                                                acVarA = acVar;
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arb())) {
                                                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                                        if (jCurrentTimeMillis2 != 0) {
                                                                            f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                                        }
                                                                        aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                                        aVar2.mi(i6 + "");
                                                                        aVar2.mj(jCurrentTimeMillis2 + "");
                                                                    }
                                                                    if (aVar2.arg() <= 0.0f) {
                                                                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                        aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                                        jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                                    }
                                                                    aVar2.mi("failed");
                                                                    aVar2.mr("cdn_unknown_exception");
                                                                    aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                                                }
                                                                m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                                                if (!z) {
                                                                    if (TextUtils.isEmpty(aVar2.arf())) {
                                                                        aVar2.mt(null);
                                                                    }
                                                                    if (TextUtils.isEmpty(aVar2.are())) {
                                                                        aVar2.ms("");
                                                                    }
                                                                    aVar2.setTimestamp(System.currentTimeMillis());
                                                                    if (aVar2.aqW() != null) {
                                                                        aVar2.mk("failed");
                                                                    } else {
                                                                        aVar2.mk("failed");
                                                                    }
                                                                    if (acVarA != null) {
                                                                        acVarA.close();
                                                                    }
                                                                }
                                                                if (aVar2 != null) {
                                                                    com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                                }
                                                                i5 = i7;
                                                                string = string;
                                                                r3 = 0;
                                                                i4 = 1;
                                                                z2 = true;
                                                                z3 = true;
                                                            }
                                                        } catch (FileNotFoundException e69) {
                                                            e = e69;
                                                        } catch (IllegalArgumentException e70) {
                                                            e = e70;
                                                        } catch (MalformedURLException e71) {
                                                            e = e71;
                                                        } catch (SocketTimeoutException e72) {
                                                            e = e72;
                                                        } catch (UnknownHostException e73) {
                                                            e = e73;
                                                        } catch (IOException e74) {
                                                            e = e74;
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                        }
                                                    } catch (FileNotFoundException e75) {
                                                        fileNotFoundException = e75;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        f2 = f;
                                                        acVarA = acVar;
                                                        if (!z) {
                                                            if (aVar2.arg() <= 0.0f) {
                                                                long jCurrentTimeMillis11112 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11112, false));
                                                                jCurrentTimeMillis4 = jCurrentTimeMillis11112;
                                                            }
                                                            aVar2.mr("system_exception");
                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                            aVar2.mp("0.0");
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                        if (!z) {
                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                aVar2.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                aVar2.ms("");
                                                            }
                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                            if (aVar2.aqW() != null) {
                                                                aVar2.mk("failed");
                                                            } else {
                                                                aVar2.mk("failed");
                                                            }
                                                            if (acVarA != null) {
                                                                acVarA.close();
                                                            }
                                                        }
                                                        if (aVar2 != null) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                        }
                                                        i6 = i6;
                                                        i5 = i7;
                                                        string = string;
                                                        r3 = 0;
                                                        i4 = 1;
                                                        z2 = true;
                                                        z3 = true;
                                                    } catch (IllegalArgumentException e76) {
                                                        illegalArgumentException = e76;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        f2 = f;
                                                        acVarA = acVar;
                                                        if (!z && aVar2 != null) {
                                                            if (aVar2.arg() <= 0.0f) {
                                                                long jCurrentTimeMillis11113 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11113, false));
                                                                jCurrentTimeMillis4 = jCurrentTimeMillis11113;
                                                            }
                                                            aVar2.mr("dns_fail");
                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                            aVar2.mp("0.0");
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                        if (!z && aVar2 != null) {
                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                aVar2.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                aVar2.ms("");
                                                            }
                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                            if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                                aVar2.mk("failed");
                                                            }
                                                            if (acVarA != null) {
                                                                acVarA.close();
                                                            }
                                                        }
                                                        if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                        }
                                                        i6 = i6;
                                                        i5 = i7;
                                                        string = string;
                                                        r3 = 0;
                                                        i4 = 1;
                                                        z2 = true;
                                                        z3 = true;
                                                    } catch (MalformedURLException e77) {
                                                        malformedURLException = e77;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        f2 = f;
                                                        acVarA = acVar;
                                                        if (z && aVar2 != null) {
                                                            if (aVar2.arg() <= 0.0f) {
                                                                jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                try {
                                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis4, false));
                                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                                } catch (Throwable th20) {
                                                                    th2 = th20;
                                                                    z3 = true;
                                                                    z2 = true;
                                                                    if (!z) {
                                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                                            aVar2.mt(null);
                                                                        }
                                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                                            aVar2.ms("");
                                                                        }
                                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                                        if (aVar2.aqW() != null) {
                                                                            aVar2.mk("failed");
                                                                        } else {
                                                                            aVar2.mk("failed");
                                                                        }
                                                                        if (!z2) {
                                                                            netType = cdnConfigModelArh.getNetType();
                                                                            if (netType == -1) {
                                                                                z = true;
                                                                            } else if (netType == 0) {
                                                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    z3 = true;
                                                                                } else if (this.bti > f2) {
                                                                                    aVar2.mr("cdn_download_too_slow");
                                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    z3 = true;
                                                                                }
                                                                            } else if (netType == 1) {
                                                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                                    z3 = true;
                                                                                } else if (this.bti > f2) {
                                                                                    aVar2.mr("cdn_download_too_slow");
                                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                                    z3 = true;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (acVarA != null) {
                                                                            acVarA.close();
                                                                        }
                                                                    }
                                                                    if (aVar2 != null) {
                                                                        throw th2;
                                                                    }
                                                                    throw th2;
                                                                }
                                                            }
                                                            aVar2.mr("cdn_connect_fail ");
                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(malformedURLException));
                                                            aVar2.mp("0.0");
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                        if (!z && aVar2 != null) {
                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                aVar2.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                aVar2.ms("");
                                                            }
                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                            if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                                aVar2.mk("failed");
                                                            }
                                                            if (acVarA != null) {
                                                                acVarA.close();
                                                            }
                                                        }
                                                        if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                        }
                                                        i6 = i6;
                                                        i5 = i7;
                                                        string = string;
                                                        r3 = 0;
                                                        i4 = 1;
                                                        z2 = true;
                                                        z3 = true;
                                                    } catch (SocketTimeoutException e78) {
                                                        socketTimeoutException = e78;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        f2 = f;
                                                        acVarA = acVar;
                                                        if (!z && aVar2 != null) {
                                                            aVar2.mp("0.0");
                                                            if (aVar2.arg() <= 0.0f) {
                                                                long jCurrentTimeMillis11114 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11114, false));
                                                                jCurrentTimeMillis4 = jCurrentTimeMillis11114;
                                                            }
                                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                                aVar2.mr("cdn_socket_timeout");
                                                                aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            } else {
                                                                aVar2.mr("cdn_connect_timeout");
                                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                            }
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mk("failed");
                                                            aVar2.fB(true);
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                        if (!z && aVar2 != null) {
                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                aVar2.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                aVar2.ms("");
                                                            }
                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                            if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                                aVar2.mk("failed");
                                                            }
                                                            if (acVarA != null) {
                                                                acVarA.close();
                                                            }
                                                        }
                                                        if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                        }
                                                        i6 = i6;
                                                        i5 = i7;
                                                        string = string;
                                                        r3 = 0;
                                                        i4 = 1;
                                                        z2 = true;
                                                        z3 = true;
                                                    } catch (UnknownHostException e79) {
                                                        unknownHostException = e79;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                        f2 = f;
                                                        acVarA = acVar;
                                                        if (!z && aVar2 != null) {
                                                            if (aVar2.arg() <= 0.0f) {
                                                                long jCurrentTimeMillis11115 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11115, false));
                                                                jCurrentTimeMillis4 = jCurrentTimeMillis11115;
                                                            }
                                                            aVar2.mr("dns_fail");
                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                            aVar2.mp("0.0");
                                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                            aVar2.mk("failed");
                                                        }
                                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                        if (!z && aVar2 != null) {
                                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                                aVar2.mt(null);
                                                            }
                                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                                aVar2.ms("");
                                                            }
                                                            aVar2.setTimestamp(System.currentTimeMillis());
                                                            if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                                aVar2.mk("failed");
                                                            }
                                                            if (acVarA != null) {
                                                                acVarA.close();
                                                            }
                                                        }
                                                        if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                        }
                                                        i6 = i6;
                                                        i5 = i7;
                                                        string = string;
                                                        r3 = 0;
                                                        i4 = 1;
                                                        z2 = true;
                                                        z3 = true;
                                                    } catch (IOException e80) {
                                                        iOException = e80;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                        i6 = i9;
                                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    }
                                                } catch (FileNotFoundException e81) {
                                                    e6 = e81;
                                                    acVar = acVarA;
                                                    fileNotFoundException = e6;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    f2 = f;
                                                    if (!z) {
                                                        if (aVar2.arg() <= 0.0f) {
                                                            long jCurrentTimeMillis11116 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11116, false));
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis11116;
                                                        }
                                                        aVar2.mr("system_exception");
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                                        aVar2.mp("0.0");
                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mk("failed");
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i6 = i6;
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (MalformedURLException e82) {
                                                    e5 = e82;
                                                    acVar = acVarA;
                                                    malformedURLException = e5;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    f2 = f;
                                                    if (z) {
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i6 = i6;
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (IOException e83) {
                                                    e4 = e83;
                                                    acVar = acVarA;
                                                    iOException = e4;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    i6 = i6;
                                                    f2 = f;
                                                    if (z) {
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (IllegalArgumentException e84) {
                                                    e3 = e84;
                                                    acVar = acVarA;
                                                    illegalArgumentException = e3;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    f2 = f;
                                                    if (!z) {
                                                        if (aVar2.arg() <= 0.0f) {
                                                            long jCurrentTimeMillis11117 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11117, false));
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis11117;
                                                        }
                                                        aVar2.mr("dns_fail");
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                                        aVar2.mp("0.0");
                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mk("failed");
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i6 = i6;
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (SocketTimeoutException e85) {
                                                    e2 = e85;
                                                    acVar = acVarA;
                                                    socketTimeoutException = e2;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    f2 = f;
                                                    if (!z) {
                                                        aVar2.mp("0.0");
                                                        if (aVar2.arg() <= 0.0f) {
                                                            long jCurrentTimeMillis11118 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11118, false));
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis11118;
                                                        }
                                                        if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                            aVar2.mr("cdn_socket_timeout");
                                                            aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                        } else {
                                                            aVar2.mr("cdn_connect_timeout");
                                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                                        }
                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mk("failed");
                                                        aVar2.fB(true);
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i6 = i6;
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (UnknownHostException e86) {
                                                    e = e86;
                                                    acVar = acVarA;
                                                    unknownHostException = e;
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                                    f2 = f;
                                                    if (!z) {
                                                        if (aVar2.arg() <= 0.0f) {
                                                            long jCurrentTimeMillis11119 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                            aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis11119, false));
                                                            jCurrentTimeMillis4 = jCurrentTimeMillis11119;
                                                        }
                                                        aVar2.mr("dns_fail");
                                                        aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                                        aVar2.mp("0.0");
                                                        aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                                        aVar2.mk("failed");
                                                    }
                                                    m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                                    }
                                                    i6 = i6;
                                                    i5 = i7;
                                                    string = string;
                                                    r3 = 0;
                                                    i4 = 1;
                                                    z2 = true;
                                                    z3 = true;
                                                } catch (Throwable th22) {
                                                    th3 = th22;
                                                    th2 = th3;
                                                    z3 = z3;
                                                    f2 = f;
                                                    if (!z) {
                                                        if (TextUtils.isEmpty(aVar2.arf())) {
                                                            aVar2.mt(null);
                                                        }
                                                        if (TextUtils.isEmpty(aVar2.are())) {
                                                            aVar2.ms("");
                                                        }
                                                        aVar2.setTimestamp(System.currentTimeMillis());
                                                        if (aVar2.aqW() != null) {
                                                            aVar2.mk("failed");
                                                        } else {
                                                            aVar2.mk("failed");
                                                        }
                                                        if (!z2) {
                                                            netType = cdnConfigModelArh.getNetType();
                                                            if (netType == -1) {
                                                                z = true;
                                                            } else if (netType == 0) {
                                                                this.bth = cdnConfigModelArh.getCdnNotWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnNotWifiAlertRate();
                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    z3 = true;
                                                                } else if (this.bti > f2) {
                                                                    aVar2.mr("cdn_download_too_slow");
                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    z3 = true;
                                                                }
                                                            } else if (netType == 1) {
                                                                this.bth = cdnConfigModelArh.getCdnWifiConnectTimeout();
                                                                this.bti = cdnConfigModelArh.getCdnWifiAlertRate();
                                                                if (jCurrentTimeMillis4 > this.bth * 1000) {
                                                                    aVar2.mr("cdn_connected_too_slow");
                                                                    aVar2.mq("connected_time=" + (jCurrentTimeMillis4 / 1000.0f) + "s, connected_time_threshold=" + this.bth + com.umeng.commonsdk.proguard.e.ap);
                                                                    z3 = true;
                                                                } else if (this.bti > f2) {
                                                                    aVar2.mr("cdn_download_too_slow");
                                                                    aVar2.mq("download_speed=" + com.ximalaya.ting.android.player.a.d.a(f2, true) + "KB/s, download_speed_threshold=" + this.bti + "KB/s");
                                                                    z3 = true;
                                                                }
                                                            }
                                                        }
                                                        if (acVarA != null) {
                                                            acVarA.close();
                                                        }
                                                    }
                                                    if (aVar2 != null) {
                                                        throw th2;
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Throwable th23) {
                                                th = th23;
                                            }
                                        } catch (FileNotFoundException e87) {
                                            fileNotFoundException = e87;
                                        } catch (IllegalArgumentException e88) {
                                            illegalArgumentException = e88;
                                        } catch (MalformedURLException e89) {
                                            malformedURLException = e89;
                                        } catch (SocketTimeoutException e90) {
                                            socketTimeoutException = e90;
                                        } catch (UnknownHostException e91) {
                                            unknownHostException = e91;
                                        } catch (IOException e92) {
                                            iOException = e92;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            i6 = i6;
                                            f2 = f;
                                            acVarA = acVar;
                                            if (z) {
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                            if (!z) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null) {
                                                    aVar2.mk("failed");
                                                } else {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        } catch (Throwable th24) {
                                            th = th24;
                                            jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                            i6 = i6;
                                            f2 = f;
                                            acVarA = acVar;
                                            if (!z && aVar2 != null) {
                                                if (TextUtils.isEmpty(aVar2.arb())) {
                                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                    if (jCurrentTimeMillis2 != 0) {
                                                        f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                    }
                                                    aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                    aVar2.mi(i6 + "");
                                                    aVar2.mj(jCurrentTimeMillis2 + "");
                                                }
                                                if (aVar2.arg() <= 0.0f) {
                                                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                    jCurrentTimeMillis4 = jCurrentTimeMillis;
                                                }
                                                aVar2.mi("failed");
                                                aVar2.mr("cdn_unknown_exception");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                            }
                                            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                            if (!z && aVar2 != null) {
                                                if (TextUtils.isEmpty(aVar2.arf())) {
                                                    aVar2.mt(null);
                                                }
                                                if (TextUtils.isEmpty(aVar2.are())) {
                                                    aVar2.ms("");
                                                }
                                                aVar2.setTimestamp(System.currentTimeMillis());
                                                if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                                                    aVar2.mk("failed");
                                                }
                                                if (acVarA != null) {
                                                    acVarA.close();
                                                }
                                            }
                                            if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                                                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                            }
                                            i5 = i7;
                                            string = string;
                                            r3 = 0;
                                            i4 = 1;
                                            z2 = true;
                                            z3 = true;
                                        }
                                    } catch (FileNotFoundException e93) {
                                        e = e93;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        fileNotFoundException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (!z) {
                                            if (aVar2.arg() <= 0.0f) {
                                                long jCurrentTimeMillis111110 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111110, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis111110;
                                            }
                                            aVar2.mr("system_exception");
                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                                            aVar2.mp("0.0");
                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mk("failed");
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i6 = i6;
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (IllegalArgumentException e94) {
                                        e = e94;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        illegalArgumentException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (!z) {
                                            if (aVar2.arg() <= 0.0f) {
                                                long jCurrentTimeMillis111111 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111111, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis111111;
                                            }
                                            aVar2.mr("dns_fail");
                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(illegalArgumentException));
                                            aVar2.mp("0.0");
                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mk("failed");
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + illegalArgumentException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i6 = i6;
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (MalformedURLException e95) {
                                        e = e95;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        malformedURLException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (z) {
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + malformedURLException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i6 = i6;
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (SocketTimeoutException e96) {
                                        e = e96;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        socketTimeoutException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (!z) {
                                            aVar2.mp("0.0");
                                            if (aVar2.arg() <= 0.0f) {
                                                long jCurrentTimeMillis111112 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111112, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis111112;
                                            }
                                            if (TextUtils.isEmpty(socketTimeoutException.getMessage())) {
                                                aVar2.mr("cdn_socket_timeout");
                                                aVar2.mq(String.valueOf(socketTimeoutException) + com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                            } else {
                                                aVar2.mr("cdn_connect_timeout");
                                                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(socketTimeoutException));
                                            }
                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mk("failed");
                                            aVar2.fB(true);
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + socketTimeoutException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i6 = i6;
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (UnknownHostException e97) {
                                        e = e97;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        unknownHostException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (!z) {
                                            if (aVar2.arg() <= 0.0f) {
                                                long jCurrentTimeMillis111113 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111113, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis111113;
                                            }
                                            aVar2.mr("dns_fail");
                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(unknownHostException));
                                            aVar2.mp("0.0");
                                            aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                                            aVar2.mk("failed");
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + unknownHostException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i6 = i6;
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (IOException e98) {
                                        e = e98;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        iOException = e;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (z) {
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + iOException.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    } catch (Throwable th25) {
                                        th = th25;
                                        acVar = acVarA;
                                        i6 = i6;
                                        f = f2;
                                        th = th;
                                        jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arb())) {
                                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                                if (jCurrentTimeMillis2 != 0) {
                                                    f2 = ((i6 + 0.0f) / 1024.0f) / ((jCurrentTimeMillis2 + 0.0f) / 1000.0f);
                                                }
                                                aVar2.mp(com.ximalaya.ting.android.player.a.d.a(f2, true) + "");
                                                aVar2.mi(i6 + "");
                                                aVar2.mj(jCurrentTimeMillis2 + "");
                                            }
                                            if (aVar2.arg() <= 0.0f) {
                                                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                                                aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis, false));
                                                jCurrentTimeMillis4 = jCurrentTimeMillis;
                                            }
                                            aVar2.mi("failed");
                                            aVar2.mr("cdn_unknown_exception");
                                            aVar2.mq(com.ximalaya.ting.android.player.a.d.r(th));
                                        }
                                        m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + th.toString());
                                        if (!z) {
                                            if (TextUtils.isEmpty(aVar2.arf())) {
                                                aVar2.mt(null);
                                            }
                                            if (TextUtils.isEmpty(aVar2.are())) {
                                                aVar2.ms("");
                                            }
                                            aVar2.setTimestamp(System.currentTimeMillis());
                                            if (aVar2.aqW() != null) {
                                                aVar2.mk("failed");
                                            } else {
                                                aVar2.mk("failed");
                                            }
                                            if (acVarA != null) {
                                                acVarA.close();
                                            }
                                        }
                                        if (aVar2 != null) {
                                            com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
                                        }
                                        i5 = i7;
                                        string = string;
                                        r3 = 0;
                                        i4 = 1;
                                        z2 = true;
                                        z3 = true;
                                    }
                                } catch (Throwable th26) {
                                    th2 = th26;
                                    jCurrentTimeMillis4 = jCurrentTimeMillis4;
                                }
                            } catch (FileNotFoundException e99) {
                                fileNotFoundException = e99;
                            } catch (IllegalArgumentException e100) {
                                illegalArgumentException = e100;
                            } catch (MalformedURLException e101) {
                                malformedURLException = e101;
                            } catch (SocketTimeoutException e102) {
                                socketTimeoutException = e102;
                            } catch (UnknownHostException e103) {
                                unknownHostException = e103;
                            } catch (IOException e104) {
                                iOException = e104;
                            } catch (Throwable th27) {
                                th = th27;
                            }
                        } catch (FileNotFoundException e105) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            fileNotFoundException = e105;
                        } catch (MalformedURLException e106) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            malformedURLException = e106;
                        } catch (IOException e107) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            iOException = e107;
                        } catch (IllegalArgumentException e108) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            illegalArgumentException = e108;
                        } catch (SocketTimeoutException e109) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            socketTimeoutException = e109;
                        } catch (UnknownHostException e110) {
                            string = string;
                            acVar = acVarA;
                            i6 = i6;
                            f = f2;
                            unknownHostException = e110;
                        } catch (Throwable th28) {
                            th = th28;
                        }
                    } catch (FileNotFoundException e111) {
                        f = f2;
                        fileNotFoundException = e111;
                    } catch (IllegalArgumentException e112) {
                        f = f2;
                        illegalArgumentException = e112;
                    } catch (MalformedURLException e113) {
                        f = f2;
                        malformedURLException = e113;
                    } catch (SocketTimeoutException e114) {
                        f = f2;
                        socketTimeoutException = e114;
                    } catch (UnknownHostException e115) {
                        f = f2;
                        unknownHostException = e115;
                    }
                } catch (IOException e116) {
                    i6 = i6;
                    f = f2;
                    iOException = e116;
                } catch (Throwable th29) {
                    i6 = i6;
                    f = f2;
                    th = th29;
                }
            } catch (FileNotFoundException e117) {
                string = string;
                i6 = i6;
                f = f2;
                fileNotFoundException = e117;
            } catch (IllegalArgumentException e118) {
                string = string;
                i6 = i6;
                f = f2;
                illegalArgumentException = e118;
            } catch (MalformedURLException e119) {
                string = string;
                i6 = i6;
                f = f2;
                malformedURLException = e119;
            } catch (SocketTimeoutException e120) {
                string = string;
                i6 = i6;
                f = f2;
                socketTimeoutException = e120;
            } catch (UnknownHostException e121) {
                string = string;
                i6 = i6;
                f = f2;
                unknownHostException = e121;
            }
            if (!z && aVar2 != null) {
                if (aVar2.arg() <= 0.0f) {
                    long jCurrentTimeMillis111114 = System.currentTimeMillis() - jCurrentTimeMillis3;
                    aVar2.al(com.ximalaya.ting.android.player.a.d.a(jCurrentTimeMillis111114, false));
                    jCurrentTimeMillis4 = jCurrentTimeMillis111114;
                }
                aVar2.mr("system_exception");
                aVar2.mq(com.ximalaya.ting.android.player.a.d.r(fileNotFoundException));
                aVar2.mp("0.0");
                aVar2.mi(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                aVar2.mj(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                aVar2.mk("failed");
            }
            m.f(XMediaplayerJNI.ckV, "DownloadThread Exception:" + fileNotFoundException.toString());
            if (!z && aVar2 != null) {
                if (TextUtils.isEmpty(aVar2.arf())) {
                    aVar2.mt(null);
                }
                if (TextUtils.isEmpty(aVar2.are())) {
                    aVar2.ms("");
                }
                aVar2.setTimestamp(System.currentTimeMillis());
                if (aVar2.aqW() != null || !aVar2.aqW().contains("success")) {
                    aVar2.mk("failed");
                }
                if (acVarA != null) {
                    acVarA.close();
                }
            }
            if (aVar2 != null && !z && !TextUtils.isEmpty(aVar2.ard()) && !TextUtils.isEmpty(aVar2.arc())) {
                com.ximalaya.ting.android.player.a.d.a(aVar2, cdnConfigModelArh);
            }
            i6 = i6;
            i5 = i7;
            string = string;
            r3 = 0;
            i4 = 1;
            z2 = true;
            z3 = true;
        }
    }

    public void close() {
        this.cUi = true;
    }
}
