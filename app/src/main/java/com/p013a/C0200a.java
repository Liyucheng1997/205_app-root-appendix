package com.p013a;

/* JADX INFO: renamed from: com.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0200a {

    /* JADX INFO: renamed from: a */
    private static final byte[] f525a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b */
    private static final byte[] f526b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9};

    /* JADX INFO: renamed from: a */
    public static String m653a(byte[] bArr) {
        return m654a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public static String m654a(byte[] bArr, int i, int i2) {
        int i3 = (i2 * 4) / 3;
        byte[] bArr2 = new byte[(i2 % 3 > 0 ? 4 : 0) + i3 + (i3 / 76)];
        int i4 = i2 - 2;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i7 < i4) {
            m655a(bArr, i7, 3, bArr2, i6);
            i5 += 4;
            if (i5 == 76) {
                bArr2[i6 + 4] = 10;
                i6++;
                i5 = 0;
            }
            i7 += 3;
            i6 += 4;
        }
        if (i7 < i2) {
            m655a(bArr, i7, i2 - i7, bArr2, i6);
            i6 += 4;
        }
        return new String(bArr2, 0, i6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: a */
    private static byte[] m655a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = (i2 > 2 ? (bArr[i + 2] << 24) >>> 24 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0) | (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0);
        switch (i2) {
            case 1:
                bArr2[i3] = f525a[i4 >>> 18];
                bArr2[i3 + 1] = f525a[(i4 >>> 12) & 63];
                bArr2[i3 + 2] = 61;
                bArr2[i3 + 3] = 61;
                return bArr2;
            case 2:
                bArr2[i3] = f525a[i4 >>> 18];
                bArr2[i3 + 1] = f525a[(i4 >>> 12) & 63];
                bArr2[i3 + 2] = f525a[(i4 >>> 6) & 63];
                bArr2[i3 + 3] = 61;
                return bArr2;
            case 3:
                bArr2[i3] = f525a[i4 >>> 18];
                bArr2[i3 + 1] = f525a[(i4 >>> 12) & 63];
                bArr2[i3 + 2] = f525a[(i4 >>> 6) & 63];
                bArr2[i3 + 3] = f525a[i4 & 63];
                return bArr2;
            default:
                return bArr2;
        }
    }
}
