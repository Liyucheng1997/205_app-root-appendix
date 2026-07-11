package com.android.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes.dex */
public class ObservableScrollView extends ScrollView {

    /* JADX INFO: renamed from: a */
    private InterfaceC0221c f613a;

    public ObservableScrollView(Context context) {
        super(context);
        this.f613a = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f613a = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f613a = null;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.f613a != null) {
            this.f613a.mo750a(this, i, i2, i3, i4);
        }
    }

    public void setScrollViewListener(InterfaceC0221c interfaceC0221c) {
        this.f613a = interfaceC0221c;
    }
}
