package com.ghosun.ecreader.p033b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0581u;
import com.ghosun.ecreader.p035d.C0616d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.b */
/* JADX INFO: loaded from: classes.dex */
class C0604b extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    LayoutInflater f2407a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ DialogC0603a f2408b;

    /* JADX INFO: renamed from: c */
    Context f2409c;

    /* JADX INFO: renamed from: d */
    List f2410d;

    public C0604b(DialogC0603a dialogC0603a, Context context, List list) {
        this.f2408b = dialogC0603a;
        this.f2410d = null;
        this.f2409c = context;
        this.f2407a = LayoutInflater.from(context);
        this.f2410d = list == null ? new ArrayList() : list;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0581u getItem(int i) {
        return (C0581u) this.f2410d.get(i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2410d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0606d c0606d;
        if (view == null) {
            view = this.f2407a.inflate(R.layout.listview_mark, (ViewGroup) null);
            c0606d = new C0606d(this);
            c0606d.f2413a = (TextView) view.findViewById(R.id.TextViewText);
            c0606d.f2414b = (TextView) view.findViewById(R.id.TextViewDate);
            c0606d.f2415c = (ImageView) view.findViewById(R.id.ImageViewDel);
            c0606d.f2416d = new ViewOnClickListenerC0605c(this);
            c0606d.f2415c.setOnClickListener(c0606d.f2416d);
            view.setTag(c0606d);
        } else {
            c0606d = (C0606d) view.getTag();
        }
        c0606d.f2413a.setTextColor(!this.f2408b.f2403b.f2327a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        c0606d.f2414b.setTextColor(!this.f2408b.f2403b.f2327a.m759c().m1385b() ? C0616d.f2477b : C0616d.f2476a);
        C0581u c0581u = (C0581u) this.f2410d.get(i);
        c0606d.f2416d.m1491a(i);
        c0606d.f2413a.setText(c0581u.lineText);
        c0606d.f2414b.setText(c0581u.markTime.substring(0, 16));
        return view;
    }
}
