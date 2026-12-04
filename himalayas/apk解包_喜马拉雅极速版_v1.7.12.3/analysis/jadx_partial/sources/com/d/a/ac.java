package com.d.a;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class ac {
    public final int Lj;
    public final long bbG;
    public final long bbH;
    public final long bbI;
    public final long bbJ;
    public final long bbK;
    public final long bbL;
    public final long bbM;
    public final long bbN;
    public final int bbO;
    public final int bbP;
    public final long bbR;
    public final int downloadCount;
    public final int size;

    public ac(int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, int i3, int i4, int i5, long j9) {
        this.Lj = i;
        this.size = i2;
        this.bbG = j;
        this.bbH = j2;
        this.bbI = j3;
        this.bbJ = j4;
        this.bbK = j5;
        this.bbL = j6;
        this.bbM = j7;
        this.bbN = j8;
        this.downloadCount = i3;
        this.bbO = i4;
        this.bbP = i5;
        this.bbR = j9;
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.Lj);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.size);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.size / this.Lj) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.bbG);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.bbH);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.downloadCount);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.bbI);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.bbL);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.bbO);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.bbJ);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.bbP);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.bbK);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.bbM);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.bbN);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.Lj + ", size=" + this.size + ", cacheHits=" + this.bbG + ", cacheMisses=" + this.bbH + ", downloadCount=" + this.downloadCount + ", totalDownloadSize=" + this.bbI + ", averageDownloadSize=" + this.bbL + ", totalOriginalBitmapSize=" + this.bbJ + ", totalTransformedBitmapSize=" + this.bbK + ", averageOriginalBitmapSize=" + this.bbM + ", averageTransformedBitmapSize=" + this.bbN + ", originalBitmapCount=" + this.bbO + ", transformedBitmapCount=" + this.bbP + ", timeStamp=" + this.bbR + '}';
    }
}
