package com.ghosun.ecreader.activity;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.ghosun.dict.R;
import com.ghosun.dict.p031f.C0554ak;
import com.ghosun.dict.p031f.C0566f;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.ecreader.activity.l */
/* JADX INFO: loaded from: classes.dex */
class C0601l extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ SpecialWordPostiontListActivity f2398a;

    /* JADX INFO: renamed from: b */
    private List f2399b = new ArrayList();

    C0601l(SpecialWordPostiontListActivity specialWordPostiontListActivity) {
        this.f2398a = specialWordPostiontListActivity;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0554ak getItem(int i) {
        return (C0554ak) this.f2399b.get(i);
    }

    /* JADX INFO: renamed from: a */
    public void m1485a(List list) {
        this.f2399b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2399b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0602m c0602m;
        if (view == null) {
            C0602m c0602m2 = new C0602m(this);
            view = this.f2398a.f2377b.inflate(R.layout.listview_specialwordlist, (ViewGroup) null);
            c0602m2.f2400a = (TextView) view.findViewById(R.id.textView1);
            view.setTag(c0602m2);
            c0602m = c0602m2;
        } else {
            c0602m = (C0602m) view.getTag();
        }
        C0554ak c0554ak = (C0554ak) this.f2399b.get(i);
        float f = (1.0f * c0554ak.f2234b) / ((C0566f) this.f2398a.f2378c.f629m.chapterList.get(c0554ak.f2233a)).eLenght;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("第");
        stringBuffer.append(c0554ak.f2233a + 1);
        stringBuffer.append("章  ");
        stringBuffer.append(new DecimalFormat("#0.0").format(f * 100.0f));
        stringBuffer.append("%");
        c0602m.f2400a.setText(stringBuffer.toString());
        return view;
    }
}
