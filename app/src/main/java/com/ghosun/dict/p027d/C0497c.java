package com.ghosun.dict.p027d;

/* JADX INFO: renamed from: com.ghosun.dict.d.c */
/* JADX INFO: loaded from: classes.dex */
public class C0497c {
    /* JADX INFO: renamed from: a */
    public static final int m1374a(byte[] bArr) {
        return ((bArr[0] << 8) + (bArr[1] & 255)) & 65535;
    }

    /* JADX INFO: renamed from: a */
    public static final short m1375a(byte[] bArr, int i) {
        return (short) ((bArr[i] << 8) + (bArr[i + 1] & 255));
    }

    /* JADX INFO: renamed from: b */
    public static final int m1376b(byte[] bArr) {
        return (bArr[0] << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
    }

    /* JADX INFO: renamed from: b */
    public static final int m1377b(byte[] bArr, int i) {
        return (bArr[i + 0] << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }
}
