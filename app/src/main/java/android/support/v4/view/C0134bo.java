package android.support.v4.view;

import android.os.Bundle;
import android.support.v4.view.p012a.C0079a;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.p037mm.sdk.platformtools.LVBuffer;

/* JADX INFO: renamed from: android.support.v4.view.bo */
/* JADX INFO: loaded from: classes.dex */
class C0134bo extends C0078a {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ViewPager f402b;

    C0134bo(ViewPager viewPager) {
        this.f402b = viewPager;
    }

    @Override // android.support.v4.view.C0078a
    /* JADX INFO: renamed from: a */
    public void mo322a(View view, C0079a c0079a) {
        super.mo322a(view, c0079a);
        c0079a.m331a(ViewPager.class.getName());
        c0079a.m332a(this.f402b.f354h != null && this.f402b.f354h.mo358a() > 1);
        if (this.f402b.f354h != null && this.f402b.f355i >= 0 && this.f402b.f355i < this.f402b.f354h.mo358a() - 1) {
            c0079a.m330a(LVBuffer.LENGTH_ALLOC_PER_NEW);
        }
        if (this.f402b.f354h == null || this.f402b.f355i <= 0 || this.f402b.f355i >= this.f402b.f354h.mo358a()) {
            return;
        }
        c0079a.m330a(8192);
    }

    @Override // android.support.v4.view.C0078a
    /* JADX INFO: renamed from: a */
    public boolean mo324a(View view, int i, Bundle bundle) {
        if (super.mo324a(view, i, bundle)) {
            return true;
        }
        switch (i) {
            case LVBuffer.LENGTH_ALLOC_PER_NEW /* 4096 */:
                if (this.f402b.f354h == null || this.f402b.f355i < 0 || this.f402b.f355i >= this.f402b.f354h.mo358a() - 1) {
                    return false;
                }
                this.f402b.setCurrentItem(this.f402b.f355i + 1);
                return true;
            case 8192:
                if (this.f402b.f354h == null || this.f402b.f355i <= 0 || this.f402b.f355i >= this.f402b.f354h.mo358a()) {
                    return false;
                }
                this.f402b.setCurrentItem(this.f402b.f355i - 1);
                return true;
            default:
                return false;
        }
    }

    @Override // android.support.v4.view.C0078a
    /* JADX INFO: renamed from: d */
    public void mo328d(View view, AccessibilityEvent accessibilityEvent) {
        super.mo328d(view, accessibilityEvent);
        accessibilityEvent.setClassName(ViewPager.class.getName());
    }
}
