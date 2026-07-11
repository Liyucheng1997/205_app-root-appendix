package com.ghosun.dict.p027d;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ghosun.dict.d.g */
/* JADX INFO: loaded from: classes.dex */
public class C0501g {

    /* JADX INFO: renamed from: a */
    private final boolean f2053a;

    /* JADX INFO: renamed from: b */
    private final boolean f2054b;

    /* JADX INFO: renamed from: c */
    private final int f2055c;

    /* JADX INFO: renamed from: d */
    private final int f2056d;

    /* JADX INFO: renamed from: e */
    private final boolean f2057e;

    /* JADX INFO: renamed from: f */
    private final int f2058f;

    /* JADX INFO: renamed from: g */
    private final int f2059g;

    /* JADX INFO: renamed from: h */
    private final boolean f2060h;

    /* JADX INFO: renamed from: i */
    private final float f2061i;

    private C0501g(Activity activity, boolean z, boolean z2) {
        Resources resources = activity.getResources();
        this.f2060h = resources.getConfiguration().orientation == 1;
        this.f2061i = m1394a(activity);
        this.f2055c = m1396a(resources, "status_bar_height");
        this.f2056d = m1395a((Context) activity);
        this.f2058f = m1397b(activity);
        this.f2059g = m1398c(activity);
        this.f2057e = this.f2058f > 0;
        this.f2053a = z;
        this.f2054b = z2;
    }

    /* synthetic */ C0501g(Activity activity, boolean z, boolean z2, C0501g c0501g) {
        this(activity, z, z2);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private float m1394a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        return Math.min(displayMetrics.widthPixels / displayMetrics.density, displayMetrics.heightPixels / displayMetrics.density);
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: a */
    private int m1395a(Context context) {
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    private int m1396a(Resources resources, String str) {
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: b */
    private int m1397b(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m1399d(context)) {
            return 0;
        }
        return m1396a(resources, this.f2060h ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: c */
    private int m1398c(Context context) {
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT < 14 || !m1399d(context)) {
            return 0;
        }
        return m1396a(resources, "navigation_bar_width");
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: d */
    private boolean m1399d(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier == 0) {
            return !ViewConfiguration.get(context).hasPermanentMenuKey();
        }
        boolean z = resources.getBoolean(identifier);
        if ("1".equals(C0500f.f2045a)) {
            return false;
        }
        if ("0".equals(C0500f.f2045a)) {
            return true;
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1400a() {
        return this.f2061i >= 600.0f || this.f2060h;
    }

    /* JADX INFO: renamed from: b */
    public int m1401b() {
        return this.f2055c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m1402c() {
        return this.f2057e;
    }

    /* JADX INFO: renamed from: d */
    public int m1403d() {
        return this.f2058f;
    }

    /* JADX INFO: renamed from: e */
    public int m1404e() {
        return this.f2059g;
    }
}
