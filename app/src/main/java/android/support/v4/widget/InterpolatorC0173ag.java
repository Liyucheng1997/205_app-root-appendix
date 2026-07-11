package android.support.v4.widget;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: android.support.v4.widget.ag */
/* JADX INFO: loaded from: classes.dex */
final class InterpolatorC0173ag implements Interpolator {
    InterpolatorC0173ag() {
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
