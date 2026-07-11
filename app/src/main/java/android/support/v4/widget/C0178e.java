package android.support.v4.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: android.support.v4.widget.e */
/* JADX INFO: loaded from: classes.dex */
public class C0178e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public int f502a;

    /* JADX INFO: renamed from: b */
    float f503b;

    /* JADX INFO: renamed from: c */
    boolean f504c;

    /* JADX INFO: renamed from: d */
    boolean f505d;

    public C0178e(int i, int i2) {
        super(i, i2);
        this.f502a = 0;
    }

    public C0178e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f502a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f425a);
        this.f502a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public C0178e(C0178e c0178e) {
        super((ViewGroup.MarginLayoutParams) c0178e);
        this.f502a = 0;
        this.f502a = c0178e.f502a;
    }

    public C0178e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f502a = 0;
    }

    public C0178e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f502a = 0;
    }
}
