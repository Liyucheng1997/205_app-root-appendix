package com.ghosun.dict.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0577q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cv */
/* JADX INFO: loaded from: classes.dex */
public class C0319cv extends BaseExpandableListAdapter {

    /* JADX INFO: renamed from: a */
    Map f1688a = new HashMap();

    /* JADX INFO: renamed from: b */
    List f1689b = new ArrayList();

    /* JADX INFO: renamed from: c */
    final /* synthetic */ WordCardExamLibActivity f1690c;

    public C0319cv(WordCardExamLibActivity wordCardExamLibActivity) {
        this.f1690c = wordCardExamLibActivity;
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0545ab getChild(int i, int i2) {
        return (C0545ab) ((C0577q) this.f1689b.get(i)).passages.get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0577q getGroup(int i) {
        return (C0577q) this.f1689b.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        C0321cx c0321cx;
        if (view == null) {
            C0321cx c0321cx2 = new C0321cx(this);
            view = this.f1690c.f1164e.inflate(R.layout.item_son, (ViewGroup) null);
            c0321cx2.f1694a = (TextView) view.findViewById(R.id.TextView1);
            view.setTag(c0321cx2);
            c0321cx = c0321cx2;
        } else {
            c0321cx = (C0321cx) view.getTag();
        }
        c0321cx.f1694a.setText(getChild(i, i2).p_title);
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int i) {
        C0577q c0577q = (C0577q) this.f1689b.get(i);
        if (c0577q.passages == null) {
            return 0;
        }
        return c0577q.passages.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f1689b.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        C0320cw c0320cw;
        if (view == null) {
            c0320cw = new C0320cw(this);
            view = this.f1690c.f1164e.inflate(R.layout.item_far, (ViewGroup) null);
            c0320cw.f1691a = (TextView) view.findViewById(R.id.TextView1);
            c0320cw.f1692b = (ImageView) view.findViewById(R.id.ImageView1);
            view.setTag(c0320cw);
        } else {
            c0320cw = (C0320cw) view.getTag();
        }
        Boolean bool = (Boolean) this.f1688a.get(Integer.valueOf(i));
        if (bool == null || !bool.booleanValue()) {
            c0320cw.f1692b.setImageLevel(1);
        } else {
            c0320cw.f1692b.setImageLevel(0);
        }
        c0320cw.f1691a.setText(getGroup(i).e_title);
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
        this.f1688a.put(Integer.valueOf(i), false);
    }

    @Override // android.widget.BaseExpandableListAdapter, android.widget.ExpandableListAdapter
    public void onGroupExpanded(int i) {
        super.onGroupExpanded(i);
        this.f1688a.put(Integer.valueOf(i), true);
    }
}
