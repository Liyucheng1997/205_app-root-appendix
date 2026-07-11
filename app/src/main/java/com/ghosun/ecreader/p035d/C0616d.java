package com.ghosun.ecreader.p035d;

import android.graphics.Color;
import android.graphics.Point;
import com.android.application.RootApplication;

/* JADX INFO: renamed from: com.ghosun.ecreader.d.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0616d {

    /* JADX INFO: renamed from: a */
    public static final int f2476a = Color.rgb(128, 128, 128);

    /* JADX INFO: renamed from: b */
    public static final int f2477b = Color.rgb(28, 28, 28);

    /* JADX INFO: renamed from: c */
    public int f2478c;

    /* JADX INFO: renamed from: d */
    public int f2479d;

    /* JADX INFO: renamed from: e */
    public boolean f2480e;

    /* JADX INFO: renamed from: f */
    public Point f2481f = new Point();

    public C0616d() {
        this.f2478c = 40;
        this.f2479d = 10;
        this.f2480e = false;
        this.f2478c = RootApplication.f546b.getInt("text_size", 30);
        this.f2479d = RootApplication.f546b.getInt("screenBrightness", 10);
        this.f2480e = RootApplication.f546b.getBoolean("isTran", false);
        this.f2481f.x = RootApplication.f546b.getInt("ibtMarkDelx", 0);
        this.f2481f.y = RootApplication.f546b.getInt("ibtMarkDely", 20);
    }

    /* JADX INFO: renamed from: a */
    public void m1520a(int i) {
        this.f2478c = i;
        RootApplication.f546b.edit().putInt("text_size", this.f2478c).commit();
    }

    /* JADX INFO: renamed from: a */
    public void m1521a(int i, int i2) {
        this.f2481f.x = i;
        this.f2481f.y = i2;
        RootApplication.f546b.edit().putInt("ibtMarkDelx", i).putInt("ibtMarkDely", i2).commit();
    }

    /* JADX INFO: renamed from: a */
    public void m1522a(boolean z) {
        this.f2480e = z;
        RootApplication.f546b.edit().putBoolean("isTran", z).commit();
    }

    /* JADX INFO: renamed from: b */
    public void m1523b(int i) {
        this.f2479d = i;
        RootApplication.f546b.edit().putInt("screenBrightness", i).commit();
    }
}
