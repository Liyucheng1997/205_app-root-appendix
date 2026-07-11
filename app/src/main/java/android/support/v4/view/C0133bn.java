package android.support.v4.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: android.support.v4.view.bn */
/* JADX INFO: loaded from: classes.dex */
public class C0133bn extends ViewGroup.LayoutParams {

    /* JADX INFO: renamed from: a */
    public boolean f396a;

    /* JADX INFO: renamed from: b */
    public int f397b;

    /* JADX INFO: renamed from: c */
    float f398c;

    /* JADX INFO: renamed from: d */
    boolean f399d;

    /* JADX INFO: renamed from: e */
    int f400e;

    /* JADX INFO: renamed from: f */
    int f401f;

    public C0133bn() {
        super(-1, -1);
        this.f398c = 0.0f;
    }

    public C0133bn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f398c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f315a);
        this.f397b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
    }
}
