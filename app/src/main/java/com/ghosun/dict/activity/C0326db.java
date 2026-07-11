package com.ghosun.dict.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0562b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ghosun.dict.activity.db */
/* JADX INFO: loaded from: classes.dex */
public class C0326db extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a */
    Map f1702a = new HashMap();

    /* JADX INFO: renamed from: b */
    Map f1703b = new HashMap();

    /* JADX INFO: renamed from: c */
    List f1704c = new ArrayList();

    /* JADX INFO: renamed from: d */
    final /* synthetic */ WordCardJiaoCaiDownLoadActivity f1705d;

    public C0326db(WordCardJiaoCaiDownLoadActivity wordCardJiaoCaiDownLoadActivity) {
        this.f1705d = wordCardJiaoCaiDownLoadActivity;
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0562b getGroup(int i) {
        return (C0562b) this.f1704c.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getChild(int i, int i2) {
        return Integer.valueOf(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C0328dd c0328dd;
        if (view == null) {
            c0328dd = new C0328dd(this);
            view = this.f1705d.f1197e.inflate(R.layout.item_son, (ViewGroup) null);
            c0328dd.f1709a = (TextView) view.findViewById(R.id.TextView1);
            view.setTag(c0328dd);
        } else {
            c0328dd = (C0328dd) view.getTag();
        }
        C0562b group = getGroup(i);
        Integer child = getChild(i, i2);
        Set set = (Set) this.f1702a.get(Integer.valueOf(group.wwb_id));
        if (set != null && set.contains(child)) {
            c0328dd.f1709a.setTextColor(-65536);
        } else {
            c0328dd.f1709a.setTextColor(-16777216);
        }
        c0328dd.f1709a.setText("第");
        c0328dd.f1709a.append(String.valueOf(child.intValue() + 1));
        c0328dd.f1709a.append("课");
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        return ((C0562b) this.f1704c.get(i)).wwb_total;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f1704c.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        C0327dc c0327dc;
        if (view == null) {
            c0327dc = new C0327dc(this);
            view = this.f1705d.f1197e.inflate(R.layout.item_far, (ViewGroup) null);
            c0327dc.f1706a = (TextView) view.findViewById(R.id.TextView1);
            c0327dc.f1707b = (ImageView) view.findViewById(R.id.ImageView1);
            view.setTag(c0327dc);
        } else {
            c0327dc = (C0327dc) view.getTag();
        }
        Boolean bool = (Boolean) this.f1703b.get(Integer.valueOf(i));
        if (bool == null || !bool.booleanValue()) {
            c0327dc.f1707b.setImageLevel(1);
        } else {
            c0327dc.f1707b.setImageLevel(0);
        }
        C0562b group = getGroup(i);
        if (((Set) this.f1702a.get(Integer.valueOf(group.wwb_id))) == null) {
            c0327dc.f1706a.setTextColor(-16777216);
        } else {
            c0327dc.f1706a.setTextColor(-65536);
        }
        c0327dc.f1706a.setText(group.wwb_name);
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
        this.f1703b.put(Integer.valueOf(i), false);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        super.onGroupExpanded(i);
        this.f1703b.put(Integer.valueOf(i), true);
    }
}
