package android.support.v4.app;

import android.view.animation.Animation;

/* JADX INFO: renamed from: android.support.v4.app.z */
/* JADX INFO: loaded from: classes.dex */
class AnimationAnimationListenerC0057z implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ComponentCallbacksC0044m f221a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0054w f222b;

    AnimationAnimationListenerC0057z(C0054w c0054w, ComponentCallbacksC0044m componentCallbacksC0044m) {
        this.f222b = c0054w;
        this.f221a = componentCallbacksC0044m;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (this.f221a.f163k != null) {
            this.f221a.f163k = null;
            this.f222b.m158a(this.f221a, this.f221a.f164l, 0, 0, false);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
