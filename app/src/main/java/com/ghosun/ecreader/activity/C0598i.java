package com.ghosun.ecreader.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0553aj;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.i */
/* JADX INFO: loaded from: classes.dex */
class C0598i extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordListActivity f2393a;

    /* JADX INFO: renamed from: b */
    private List f2394b = new ArrayList();

    C0598i(SpecialWordListActivity specialWordListActivity) {
        this.f2393a = specialWordListActivity;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0553aj getItem(int i) {
        return (C0553aj) this.f2394b.get(i);
    }

    /* JADX INFO: renamed from: a */
    public void m1483a(List list) {
        this.f2394b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2394b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0599j c0599j;
        if (view == null) {
            c0599j = new C0599j(this);
            view = this.f2393a.f2370h.inflate(R.layout.listview_specialwordlist, (ViewGroup) null);
            c0599j.f2395a = (TextView) view.findViewById(R.id.textView1);
            view.setTag(c0599j);
        } else {
            c0599j = (C0599j) view.getTag();
        }
        C0553aj c0553aj = (C0553aj) this.f2394b.get(i);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(c0553aj.f2230b);
        stringBuffer.append("-出现");
        stringBuffer.append(c0553aj.f2231c.size());
        stringBuffer.append("次");
        c0599j.f2395a.setText(stringBuffer.toString());
        return view;
    }
}
