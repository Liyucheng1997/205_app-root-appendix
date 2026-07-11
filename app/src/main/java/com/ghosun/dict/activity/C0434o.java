package com.ghosun.dict.activity;

import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0579s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.activity.o */
/* JADX INFO: loaded from: classes.dex */
public class C0434o extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a */
    Map f1858a = new HashMap();

    /* JADX INFO: renamed from: b */
    List f1859b = new ArrayList();

    /* JADX INFO: renamed from: c */
    final /* synthetic */ GrammerActivity f1860c;

    public C0434o(GrammerActivity grammerActivity) {
        this.f1860c = grammerActivity;
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0579s getGroup(int i) {
        return (C0579s) this.f1859b.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0579s getChild(int i, int i2) {
        return (C0579s) ((C0579s) this.f1859b.get(i)).subMenus.get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C0436q c0436q;
        if (view == null) {
            C0436q c0436q2 = new C0436q(this);
            view = this.f1860c.f747c.inflate(R.layout.item_son, (ViewGroup) null);
            c0436q2.f1865a = (TextView) view.findViewById(R.id.TextView1);
            view.setTag(c0436q2);
            c0436q = c0436q2;
        } else {
            c0436q = (C0436q) view.getTag();
        }
        c0436q.f1865a.setText(getChild(i, i2).g_title);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        List list = ((C0579s) this.f1860c.f754j.f1859b.get(i)).subMenus;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f1859b.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        C0435p c0435p;
        if (view == null) {
            c0435p = new C0435p(this);
            view = this.f1860c.f747c.inflate(R.layout.item_far_pb, (ViewGroup) null);
            c0435p.f1861a = (TextView) view.findViewById(R.id.TextView1);
            c0435p.f1862b = (ProgressBar) view.findViewById(R.id.processBar);
            c0435p.f1863c = (ImageView) view.findViewById(R.id.ImageView1);
            view.setTag(c0435p);
        } else {
            c0435p = (C0435p) view.getTag();
        }
        Boolean bool = (Boolean) this.f1858a.get(Integer.valueOf(i));
        if (bool == null || !bool.booleanValue()) {
            c0435p.f1863c.setImageLevel(1);
        } else {
            c0435p.f1863c.setImageLevel(0);
        }
        c0435p.f1862b.setVisibility(4);
        c0435p.f1861a.setText(Html.fromHtml(getGroup(i).g_title));
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i, int i2) {
        return true;
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupCollapsed(int i) {
        super.onGroupCollapsed(i);
        this.f1858a.put(Integer.valueOf(i), false);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        super.onGroupExpanded(i);
        this.f1858a.put(Integer.valueOf(i), true);
    }
}
