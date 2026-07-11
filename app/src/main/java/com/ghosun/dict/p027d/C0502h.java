package com.ghosun.dict.p027d;

/* JADX INFO: renamed from: com.ghosun.dict.d.h */
/* JADX INFO: loaded from: classes.dex */
public class C0502h {
    /* JADX INFO: renamed from: a */
    public static int m1405a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        for (int i = 0; i < length && i < length2; i++) {
            byte b = bArr[i];
            int i2 = bArr2[i];
            if (i2 >= 65 && i2 <= 90) {
                i2 += 32;
            }
            if (b > i2) {
                return 1;
            }
            if (b < i2) {
                return -1;
            }
        }
        if (length2 > length) {
            return -1;
        }
        return length <= length2 ? 0 : 1;
    }
}
