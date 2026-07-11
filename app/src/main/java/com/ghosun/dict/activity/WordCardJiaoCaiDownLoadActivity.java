package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0225b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0562b;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class WordCardJiaoCaiDownLoadActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, ExpandableListView.OnChildClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1193a;

    /* JADX INFO: renamed from: b */
    int f1194b = 0;

    /* JADX INFO: renamed from: c */
    boolean f1195c = false;

    /* JADX INFO: renamed from: d */
    Context f1196d;

    /* JADX INFO: renamed from: e */
    LayoutInflater f1197e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f1198f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f1199g;

    /* JADX INFO: renamed from: h */
    private TextView f1200h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1201i;

    /* JADX INFO: renamed from: j */
    private Button f1202j;

    /* JADX INFO: renamed from: k */
    private ExpandableListView f1203k;

    /* JADX INFO: renamed from: l */
    C0326db f1204l;

    /* JADX INFO: renamed from: a */
    private void m1095a() {
        AsyncTaskC0325da asyncTaskC0325da = new AsyncTaskC0325da(this, this.f1196d, false);
        asyncTaskC0325da.m708a("start", String.valueOf(this.f1194b * 20));
        asyncTaskC0325da.m708a("end", String.valueOf((this.f1194b * 20) + 20));
        asyncTaskC0325da.f565i = "http://dict.dicts.cn/dict/service/Dict/GetModules.svc";
        asyncTaskC0325da.m710a();
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        C0562b group = this.f1204l.getGroup(i);
        group.now_lesson = i2;
        Set hashSet = (Set) this.f1204l.f1702a.get(Integer.valueOf(group.wwb_id));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f1204l.f1702a.put(Integer.valueOf(group.wwb_id), hashSet);
        }
        if (!hashSet.contains(Integer.valueOf(i2))) {
            new C0225b(this.f1196d).m789a(group);
            hashSet.add(Integer.valueOf(i2));
            this.f1204l.notifyDataSetChanged();
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1193a = (MyApplication) getApplicationContext();
        this.f1196d = this;
        this.f1197e = LayoutInflater.from(this.f1196d);
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_vertical_tv_expandablelistview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1198f = (LinearLayout) findViewById(R.id.background);
        this.f1198f.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1199g = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1199g.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1200h = (TextView) findViewById(R.id.titlebar_center);
        this.f1200h.setText("选择教材");
        this.f1200h.setVisibility(0);
        this.f1201i = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1201i.setVisibility(0);
        this.f1201i.setOnClickListener(this);
        this.f1202j = (Button) findViewById(R.id.titlebar_right);
        this.f1202j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1202j.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1202j.setVisibility(8);
        this.f1202j.setOnClickListener(this);
        this.f1203k = (ExpandableListView) findViewById(R.id.ExpandableListView1);
        this.f1203k.setGroupIndicator(null);
        this.f1204l = new C0326db(this);
        this.f1203k.setAdapter(this.f1204l);
        this.f1203k.setOnChildClickListener(this);
        this.f1203k.setOnScrollListener(this);
        this.f1203k.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1203k.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1203k.setChildDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1203k.setDividerHeight(1);
        List listM788a = new C0225b(this.f1196d).m788a();
        for (int i = 0; i < listM788a.size(); i++) {
            C0562b c0562b = (C0562b) listM788a.get(i);
            Set hashSet = (Set) this.f1204l.f1702a.get(Integer.valueOf(c0562b.wwb_id));
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f1204l.f1702a.put(Integer.valueOf(c0562b.wwb_id), hashSet);
            }
            hashSet.add(Integer.valueOf(c0562b.now_lesson));
        }
        this.f1195c = false;
        m1095a();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1195c && this.f1194b >= 0) {
            this.f1195c = false;
            m1095a();
        }
    }
}
