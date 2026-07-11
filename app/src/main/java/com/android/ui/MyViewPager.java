package com.android.ui;

import android.content.Context;
import android.graphics.Point;
import android.support.v4.view.AbstractC0097ae;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MyViewPager extends ViewPager {

    /* JADX INFO: renamed from: a */
    public boolean f606a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0220b f607b;

    /* JADX INFO: renamed from: c */
    public boolean f608c;

    /* JADX INFO: renamed from: d */
    public final MyPagerAdapter f609d;

    /* JADX INFO: renamed from: e */
    private Point f610e;

    public final class MyPagerAdapter extends AbstractC0097ae {

        /* JADX INFO: renamed from: a */
        public final List f611a = new ArrayList();

        public MyPagerAdapter() {
        }

        @Override // android.support.v4.view.AbstractC0097ae
        /* JADX INFO: renamed from: a */
        public int mo358a() {
            return this.f611a.size();
        }

        @Override // android.support.v4.view.AbstractC0097ae
        /* JADX INFO: renamed from: a */
        public int mo359a(Object obj) {
            return -2;
        }

        @Override // android.support.v4.view.AbstractC0097ae
        /* JADX INFO: renamed from: a */
        public Object mo361a(View view, int i) {
            View view2 = ((C0219a) this.f611a.get(i)).f615b;
            try {
                if (view2.getParent() == null) {
                    ((ViewPager) view).addView(view2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return view2;
        }

        @Override // android.support.v4.view.AbstractC0097ae
        /* JADX INFO: renamed from: a */
        public void mo368a(ViewGroup viewGroup, int i, Object obj) {
            ((ViewPager) viewGroup).removeView((View) obj);
        }

        /* JADX INFO: renamed from: a */
        public void m747a(C0219a c0219a) {
            this.f611a.add(c0219a);
            m377c();
        }

        @Override // android.support.v4.view.AbstractC0097ae
        /* JADX INFO: renamed from: a */
        public boolean mo369a(View view, Object obj) {
            return view == obj;
        }

        /* JADX INFO: renamed from: d */
        public void m748d() {
            this.f611a.clear();
            m377c();
        }
    }

    public MyViewPager(Context context) {
        super(context, null);
        this.f606a = true;
        this.f610e = new Point();
        this.f608c = true;
        this.f609d = new MyPagerAdapter();
    }

    public MyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f606a = true;
        this.f610e = new Point();
        this.f608c = true;
        this.f609d = new MyPagerAdapter();
        setAdapter(this.f609d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f608c = false;
        switch (motionEvent.getAction()) {
            case 0:
                if (!this.f606a) {
                    return false;
                }
                this.f610e.x = (int) motionEvent.getX();
                this.f610e.y = (int) motionEvent.getY();
                break;
            case 2:
                if (this.f607b != null && !this.f607b.m749a(this.f610e, motionEvent)) {
                    this.f608c = true;
                    return onInterceptTouchEvent(motionEvent);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 2:
                if (this.f608c) {
                    return false;
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
