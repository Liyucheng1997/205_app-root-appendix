package com.ghosun.dict.p027d;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ghosun.dict.d.f */
/* JADX INFO: loaded from: classes.dex */
public class C0500f {

    /* JADX INFO: renamed from: a */
    static String f2045a;

    /* JADX INFO: renamed from: b */
    private final C0501g f2046b;

    /* JADX INFO: renamed from: c */
    private boolean f2047c;

    /* JADX INFO: renamed from: d */
    private boolean f2048d;

    /* JADX INFO: renamed from: e */
    private boolean f2049e;

    /* JADX INFO: renamed from: f */
    private boolean f2050f;

    /* JADX INFO: renamed from: g */
    private View f2051g;

    /* JADX INFO: renamed from: h */
    private View f2052h;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
                declaredMethod.setAccessible(true);
                f2045a = (String) declaredMethod.invoke(null, "qemu.hw.mainkeys");
            } catch (Throwable th) {
                f2045a = null;
            }
        }
    }

    @TargetApi(19)
    public C0500f(Activity activity) {
        Window window = activity.getWindow();
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        if (Build.VERSION.SDK_INT >= 19) {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(new int[]{R.attr.windowTranslucentStatus, R.attr.windowTranslucentNavigation});
            try {
                this.f2047c = typedArrayObtainStyledAttributes.getBoolean(0, false);
                this.f2048d = typedArrayObtainStyledAttributes.getBoolean(1, false);
                typedArrayObtainStyledAttributes.recycle();
                WindowManager.LayoutParams attributes = window.getAttributes();
                if ((67108864 & attributes.flags) != 0) {
                    this.f2047c = true;
                }
                if ((attributes.flags & 134217728) != 0) {
                    this.f2048d = true;
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f2046b = new C0501g(activity, this.f2047c, this.f2048d, null);
        if (!this.f2046b.m1402c()) {
            this.f2048d = false;
        }
        if (this.f2047c) {
            m1389a(activity, viewGroup);
        }
        if (this.f2048d) {
            m1390b(activity, viewGroup);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1389a(Context context, ViewGroup viewGroup) {
        this.f2051g = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f2046b.m1401b());
        layoutParams.gravity = 48;
        if (this.f2048d && !this.f2046b.m1400a()) {
            layoutParams.rightMargin = this.f2046b.m1404e();
        }
        this.f2051g.setLayoutParams(layoutParams);
        this.f2051g.setBackgroundColor(-1728053248);
        this.f2051g.setVisibility(8);
        viewGroup.addView(this.f2051g);
    }

    /* JADX INFO: renamed from: b */
    private void m1390b(Context context, ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams;
        this.f2052h = new View(context);
        if (this.f2046b.m1400a()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f2046b.m1403d());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f2046b.m1404e(), -1);
            layoutParams.gravity = 5;
        }
        this.f2052h.setLayoutParams(layoutParams);
        this.f2052h.setBackgroundColor(-1728053248);
        this.f2052h.setVisibility(8);
        viewGroup.addView(this.f2052h);
    }

    /* JADX INFO: renamed from: a */
    public void m1391a(int i) {
        if (this.f2047c) {
            this.f2051g.setBackgroundResource(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1392a(boolean z) {
        this.f2049e = z;
        if (this.f2047c) {
            this.f2051g.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1393b(boolean z) {
        this.f2050f = z;
        if (this.f2048d) {
            this.f2052h.setVisibility(z ? 0 : 8);
        }
    }
}
