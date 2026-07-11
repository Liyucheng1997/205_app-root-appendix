package com.ghosun.dict.p027d;

import com.ghosun.dict.MyApplication;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.ghosun.dict.d.d */
/* JADX INFO: loaded from: classes.dex */
public class C0498d {

    /* JADX INFO: renamed from: x */
    private static C0498d f2014x;

    /* JADX INFO: renamed from: a */
    byte[] f2015a;

    /* JADX INFO: renamed from: b */
    public int[] f2016b;

    /* JADX INFO: renamed from: c */
    public short[] f2017c;

    /* JADX INFO: renamed from: d */
    public int[] f2018d;

    /* JADX INFO: renamed from: e */
    public short[] f2019e;

    /* JADX INFO: renamed from: f */
    public int[] f2020f;

    /* JADX INFO: renamed from: g */
    public short[] f2021g;

    /* JADX INFO: renamed from: h */
    public byte[] f2022h;

    /* JADX INFO: renamed from: i */
    int f2023i = 0;

    /* JADX INFO: renamed from: j */
    public int f2024j = 0;

    /* JADX INFO: renamed from: k */
    public int f2025k = 0;

    /* JADX INFO: renamed from: l */
    public int f2026l = 0;

    /* JADX INFO: renamed from: m */
    public int f2027m;

    /* JADX INFO: renamed from: n */
    public int f2028n;

    /* JADX INFO: renamed from: o */
    public int f2029o;

    /* JADX INFO: renamed from: p */
    public int f2030p;

    /* JADX INFO: renamed from: q */
    public int f2031q;

    /* JADX INFO: renamed from: r */
    public int f2032r;

    /* JADX INFO: renamed from: s */
    public int f2033s;

    /* JADX INFO: renamed from: t */
    public int f2034t;

    /* JADX INFO: renamed from: u */
    public int f2035u;

    /* JADX INFO: renamed from: v */
    public int f2036v;

    /* JADX INFO: renamed from: w */
    RandomAccessFile f2037w;

    private C0498d() {
        m1379b();
    }

    /* JADX INFO: renamed from: a */
    public static C0498d m1378a() {
        if (f2014x == null) {
            f2014x = new C0498d();
        }
        return f2014x;
    }

    /* JADX INFO: renamed from: b */
    private void m1379b() {
        int i = 0;
        try {
            this.f2037w = new RandomAccessFile(new File(String.valueOf(MyApplication.f547c) + "/dictb"), "r");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        try {
            byte[] bArr = new byte[8192];
            InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/aa");
            this.f2015a = new byte[resourceAsStream.available()];
            int i2 = 0;
            while (true) {
                int i3 = resourceAsStream.read(bArr);
                if (i3 <= 0) {
                    break;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    bArr[i4] = (byte) (bArr[i4] ^ 36);
                }
                System.arraycopy(bArr, 0, this.f2015a, i2, i3);
                i2 += i3;
            }
            resourceAsStream.close();
            InputStream resourceAsStream2 = MyApplication.class.getResourceAsStream("/assets/a");
            byte[] bArr2 = new byte[resourceAsStream2.available()];
            int i5 = 0;
            while (true) {
                int i6 = resourceAsStream2.read(bArr);
                if (i6 <= 0) {
                    break;
                }
                System.arraycopy(bArr, 0, bArr2, i5, i6);
                i5 += i6;
            }
            resourceAsStream2.close();
            this.f2023i = C0497c.m1377b(bArr2, 0);
            this.f2016b = new int[this.f2023i];
            this.f2017c = new short[this.f2023i];
            this.f2018d = new int[this.f2023i];
            this.f2019e = new short[this.f2023i];
            this.f2020f = new int[this.f2023i];
            this.f2021g = new short[this.f2023i];
            this.f2022h = new byte[this.f2023i];
            int i7 = 0;
            for (int i8 = 0; i8 < this.f2023i; i8++) {
                this.f2021g[i8] = C0497c.m1375a(bArr2, (i8 * 9) + 4);
                if (((short) (this.f2021g[i8] & 4094)) != 0) {
                    this.f2027m++;
                }
                if ((this.f2021g[i8] & 16) != 0) {
                    this.f2028n++;
                }
                if ((this.f2021g[i8] & 8) != 0) {
                    this.f2029o++;
                }
                if ((this.f2021g[i8] & 4) != 0) {
                    this.f2030p++;
                }
                if ((this.f2021g[i8] & 2) != 0) {
                    this.f2031q++;
                }
                if ((this.f2021g[i8] & 32) != 0) {
                    this.f2032r++;
                }
                if ((this.f2021g[i8] & 128) != 0) {
                    this.f2033s++;
                }
                if ((this.f2021g[i8] & 64) != 0) {
                    this.f2034t++;
                }
                if ((this.f2021g[i8] & 256) != 0) {
                    this.f2035u++;
                }
                if ((this.f2021g[i8] & 512) != 0) {
                    this.f2036v++;
                }
                short sM1375a = (short) (C0497c.m1375a(bArr2, ((i8 * 9) + 4) + 2) - 9);
                short s = (short) (sM1375a & 16383);
                this.f2022h[i8] = (byte) ((sM1375a & 49152) >> 14);
                if (this.f2022h[i8] == 0) {
                    this.f2024j++;
                } else if (this.f2022h[i8] == 1) {
                    this.f2026l++;
                } else if (this.f2022h[i8] == 3) {
                    this.f2025k++;
                }
                this.f2020f[C0497c.m1377b(bArr2, ((i8 * 9) + 4) + 4) - 1] = i8;
                short s2 = (short) (bArr2[((i8 * 9) + 4) + 8] - 10);
                this.f2016b[i8] = i7;
                this.f2017c[i8] = s2;
                this.f2018d[i8] = i;
                this.f2019e[i8] = s;
                i7 += s2 + 1;
                i += s;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
