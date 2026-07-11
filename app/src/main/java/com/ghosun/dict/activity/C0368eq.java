package com.ghosun.dict.activity;

import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0543a;
import com.ghosun.dict.p031f.C0563c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.activity.eq */
/* JADX INFO: loaded from: classes.dex */
public class C0368eq extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a */
    Map f1774a = new HashMap();

    /* JADX INFO: renamed from: b */
    Map f1775b = new HashMap();

    /* JADX INFO: renamed from: c */
    List f1776c = new ArrayList();

    /* JADX INFO: renamed from: d */
    Map f1777d = new HashMap();

    /* JADX INFO: renamed from: e */
    final /* synthetic */ WordInBookSectionActivity f1778e;

    public C0368eq(WordInBookSectionActivity wordInBookSectionActivity) {
        this.f1778e = wordInBookSectionActivity;
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0543a getGroup(int i) {
        return (C0543a) this.f1776c.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0563c getChild(int i, int i2) {
        return (C0563c) ((List) this.f1777d.get(Integer.valueOf(i))).get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C0370es c0370es;
        if (view == null) {
            C0370es c0370es2 = new C0370es(this);
            view = this.f1778e.f1447c.inflate(R.layout.item_son, (ViewGroup) null);
            c0370es2.f1783a = (TextView) view.findViewById(R.id.TextView1);
            view.setTag(c0370es2);
            c0370es = c0370es2;
        } else {
            c0370es = (C0370es) view.getTag();
        }
        C0563c child = getChild(i, i2);
        c0370es.f1783a.setText(Html.fromHtml(new StringBuffer().append("出现在第").append(child.chapter + 1).append("章,第").append(child.section).append("段").toString()));
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        List list = (List) this.f1778e.f1454j.f1777d.get(Integer.valueOf(i));
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f1776c.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        C0369er c0369er;
        if (view == null) {
            c0369er = new C0369er(this);
            view = this.f1778e.f1447c.inflate(R.layout.item_far_pb, (ViewGroup) null);
            c0369er.f1779a = (TextView) view.findViewById(R.id.TextView1);
            c0369er.f1780b = (ProgressBar) view.findViewById(R.id.processBar);
            c0369er.f1781c = (ImageView) view.findViewById(R.id.ImageView1);
            view.setTag(c0369er);
        } else {
            c0369er = (C0369er) view.getTag();
        }
        Boolean bool = (Boolean) this.f1774a.get(Integer.valueOf(i));
        if (bool == null || !bool.booleanValue()) {
            c0369er.f1781c.setImageLevel(1);
        } else {
            c0369er.f1781c.setImageLevel(0);
        }
        Integer num = (Integer) this.f1775b.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
            this.f1775b.put(Integer.valueOf(i), num);
        }
        c0369er.f1780b.setVisibility(num.intValue() == 1 ? 0 : 4);
        c0369er.f1779a.setText(Html.fromHtml(getGroup(i).bookName));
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
        this.f1774a.put(Integer.valueOf(i), false);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        super.onGroupExpanded(i);
        this.f1774a.put(Integer.valueOf(i), true);
    }
}
