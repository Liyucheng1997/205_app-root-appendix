package com.ghosun.ecreader.p035d;

import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0497c;
import com.tencent.p037mm.sdk.platformtools.Util;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;

/* JADX INFO: renamed from: com.ghosun.ecreader.d.c */
/* JADX INFO: loaded from: classes.dex */
public class C0615c implements Serializable {

    /* JADX INFO: renamed from: A */
    private static C0615c f2449A;

    /* JADX INFO: renamed from: a */
    byte[] f2450a;

    /* JADX INFO: renamed from: b */
    byte[] f2451b;

    /* JADX INFO: renamed from: c */
    int[] f2452c;

    /* JADX INFO: renamed from: d */
    int[] f2453d;

    /* JADX INFO: renamed from: e */
    int[] f2454e;

    /* JADX INFO: renamed from: f */
    int[] f2455f;

    /* JADX INFO: renamed from: h */
    int[] f2457h;

    /* JADX INFO: renamed from: i */
    int[] f2458i;

    /* JADX INFO: renamed from: j */
    int[] f2459j;

    /* JADX INFO: renamed from: k */
    int[] f2460k;

    /* JADX INFO: renamed from: l */
    int[] f2461l;

    /* JADX INFO: renamed from: m */
    int[] f2462m;

    /* JADX INFO: renamed from: n */
    int[] f2463n;

    /* JADX INFO: renamed from: o */
    int[] f2464o;

    /* JADX INFO: renamed from: p */
    int[] f2465p;

    /* JADX INFO: renamed from: z */
    RandomAccessFile f2475z;

    /* JADX INFO: renamed from: g */
    int f2456g = 0;

    /* JADX INFO: renamed from: q */
    public int f2466q = 0;

    /* JADX INFO: renamed from: r */
    public int f2467r = 0;

    /* JADX INFO: renamed from: s */
    public int f2468s = 0;

    /* JADX INFO: renamed from: t */
    public int f2469t = 0;

    /* JADX INFO: renamed from: u */
    public int f2470u = 0;

    /* JADX INFO: renamed from: v */
    public int f2471v = 0;

    /* JADX INFO: renamed from: w */
    public int f2472w = 0;

    /* JADX INFO: renamed from: x */
    public int f2473x = 0;

    /* JADX INFO: renamed from: y */
    public int f2474y = 0;

    private C0615c() {
        m1518b();
    }

    /* JADX INFO: renamed from: a */
    public static C0615c m1517a() {
        if (f2449A == null) {
            f2449A = new C0615c();
        }
        return f2449A;
    }

    /* JADX INFO: renamed from: b */
    private void m1518b() {
        int i;
        int i2 = 0;
        try {
            File file = new File(MyApplication.f547c, "dictb");
            if (!file.exists()) {
                try {
                    InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/b");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[Util.BYTE_OF_KB];
                    while (true) {
                        int i3 = resourceAsStream.read(bArr);
                        if (i3 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i3);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    resourceAsStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.f2475z = new RandomAccessFile(file, "r");
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        try {
            byte[] bArr2 = new byte[8192];
            InputStream resourceAsStream2 = MyApplication.class.getResourceAsStream("/assets/aa");
            this.f2450a = new byte[resourceAsStream2.available()];
            int i4 = 0;
            while (true) {
                int i5 = resourceAsStream2.read(bArr2);
                if (i5 <= 0) {
                    break;
                }
                for (int i6 = 0; i6 < i5; i6++) {
                    bArr2[i6] = (byte) (bArr2[i6] ^ 36);
                }
                System.arraycopy(bArr2, 0, this.f2450a, i4, i5);
                i4 += i5;
            }
            resourceAsStream2.close();
            InputStream resourceAsStream3 = MyApplication.class.getResourceAsStream("/assets/a");
            byte[] bArr3 = new byte[resourceAsStream3.available()];
            int i7 = 0;
            while (true) {
                int i8 = resourceAsStream3.read(bArr2);
                if (i8 <= 0) {
                    break;
                }
                System.arraycopy(bArr2, 0, bArr3, i7, i8);
                i7 += i8;
            }
            resourceAsStream3.close();
            byte[] bArr4 = new byte[4];
            System.arraycopy(bArr3, 0, bArr4, 0, 4);
            this.f2456g = C0497c.m1376b(bArr4);
            byte[] bArr5 = new byte[this.f2456g * 8];
            this.f2452c = new int[this.f2456g];
            this.f2453d = new int[this.f2456g];
            this.f2454e = new int[this.f2456g];
            this.f2455f = new int[this.f2456g];
            this.f2451b = new byte[this.f2456g];
            System.arraycopy(bArr3, 4, bArr5, 0, bArr5.length);
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < this.f2456g; i11++) {
                byte b = bArr5[i11 * 8];
                int iM1375a = (C0497c.m1375a(bArr5, (i11 * 8) + 1) - 9) & 16383;
                int i12 = bArr5[(i11 * 8) + 7] - 10;
                if ((b & 128) != 0) {
                    this.f2466q++;
                }
                if ((b & 64) != 0) {
                    this.f2467r++;
                }
                if ((b & 32) != 0) {
                    this.f2468s++;
                }
                if ((b & 16) != 0) {
                    this.f2469t++;
                }
                if ((b & 8) != 0) {
                    this.f2470u++;
                }
                if ((b & 4) != 0) {
                    this.f2471v++;
                }
                if ((b & 2) != 0) {
                    this.f2472w++;
                }
                if ((b & 256) != 0) {
                    this.f2474y++;
                }
                if ((b & 512) != 0) {
                    this.f2473x++;
                }
                this.f2451b[i11] = b;
                this.f2452c[i11] = i10;
                this.f2453d[i11] = i12;
                this.f2454e[i11] = i9;
                this.f2455f[i11] = iM1375a;
                i10 += i12 + 1;
                i9 += iM1375a;
            }
            this.f2457h = new int[this.f2466q];
            this.f2458i = new int[this.f2467r];
            this.f2459j = new int[this.f2468s];
            this.f2460k = new int[this.f2469t];
            this.f2461l = new int[this.f2470u];
            this.f2462m = new int[this.f2471v];
            this.f2463n = new int[this.f2472w];
            this.f2464o = new int[this.f2473x];
            this.f2465p = new int[this.f2474y];
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i13 < this.f2456g) {
                byte b2 = this.f2451b[i13];
                if ((b2 & 128) != 0) {
                    this.f2457h[i21] = i13;
                    i21++;
                }
                if ((b2 & 64) != 0) {
                    this.f2458i[i20] = i13;
                    i20++;
                }
                if ((b2 & 32) != 0) {
                    this.f2459j[i19] = i13;
                    i19++;
                }
                if ((b2 & 16) != 0) {
                    this.f2460k[i18] = i13;
                    i18++;
                }
                if ((b2 & 8) != 0) {
                    this.f2461l[i17] = i13;
                    i17++;
                }
                if ((b2 & 4) != 0) {
                    this.f2462m[i16] = i13;
                    i16++;
                }
                if ((b2 & 2) != 0) {
                    this.f2463n[i15] = i13;
                    i15++;
                }
                if ((b2 & 512) != 0) {
                    this.f2464o[i14] = i13;
                    i14++;
                }
                if ((b2 & 256) != 0) {
                    i = i2 + 1;
                    this.f2465p[i2] = i13;
                } else {
                    i = i2;
                }
                i13++;
                i2 = i;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m1519a(int i, int i2) {
        if (i >= 0 && i < this.f2456g && (this.f2451b[i] & i2) != 0) {
            return new String(this.f2450a, this.f2452c[i], this.f2453d[i]);
        }
        return null;
    }
}
