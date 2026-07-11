package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0577q;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordCardExamLibActivity extends Activity implements View.OnClickListener, AbsListView.OnScrollListener, ExpandableListView.OnChildClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1160a;

    /* JADX INFO: renamed from: b */
    int f1161b = 0;

    /* JADX INFO: renamed from: c */
    boolean f1162c = false;

    /* JADX INFO: renamed from: d */
    Context f1163d;

    /* JADX INFO: renamed from: e */
    LayoutInflater f1164e;

    /* JADX INFO: renamed from: f */
    private LinearLayout f1165f;

    /* JADX INFO: renamed from: g */
    private RelativeLayout f1166g;

    /* JADX INFO: renamed from: h */
    private TextView f1167h;

    /* JADX INFO: renamed from: i */
    private ImageButton f1168i;

    /* JADX INFO: renamed from: j */
    private Button f1169j;

    /* JADX INFO: renamed from: k */
    private ExpandableListView f1170k;

    /* JADX INFO: renamed from: l */
    C0319cv f1171l;

    /* JADX INFO: renamed from: a */
    private void m1087a() {
        AsyncTaskC0318cu asyncTaskC0318cu = new AsyncTaskC0318cu(this, this.f1163d, false);
        asyncTaskC0318cu.m708a("e_type", String.valueOf(5));
        asyncTaskC0318cu.m708a("start", String.valueOf(this.f1161b * 20));
        asyncTaskC0318cu.m708a("end", String.valueOf((this.f1161b * 20) + 20));
        asyncTaskC0318cu.f565i = "http://192.168.1.121:83/service/Qdb/GetExams.svc";
        asyncTaskC0318cu.m710a();
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        C0577q group = this.f1171l.getGroup(i);
        C0545ab child = this.f1171l.getChild(i, i2);
        Intent intent = new Intent(this.f1163d, (Class<?>) (child.p_type == 3 ? WordCardExam1Activity.class : WordCardExamActivity.class));
        intent.putExtra("p_id", child.p_id);
        intent.putExtra("isFinish", false);
        intent.putExtra("title", new StringBuffer().append(group.e_title).append("-").append(child.p_title).toString());
        intent.putExtra("er_result", ConstantsUI.PREF_FILE_PATH);
        startActivity(intent);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                Intent intent = new Intent(this.f1163d, (Class<?>) WordCardExamRecordListActivity.class);
                intent.putExtra("type", 0);
                startActivity(intent);
                break;
            case R.id.button2 /* 2131099741 */:
                Intent intent2 = new Intent(this.f1163d, (Class<?>) WordCardExamRecordListActivity.class);
                intent2.putExtra("type", 1);
                startActivity(intent2);
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1160a = (MyApplication) getApplicationContext();
        this.f1163d = this;
        this.f1164e = LayoutInflater.from(this.f1163d);
        setContentView(R.layout.activity_wordcardexamlib);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1165f = (LinearLayout) findViewById(R.id.background);
        this.f1165f.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1166g = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1166g.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1167h = (TextView) findViewById(R.id.titlebar_center);
        this.f1167h.setText("选择题库");
        this.f1167h.setVisibility(0);
        this.f1168i = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1168i.setVisibility(0);
        this.f1168i.setOnClickListener(this);
        this.f1169j = (Button) findViewById(R.id.titlebar_right);
        this.f1169j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1169j.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1169j.setVisibility(8);
        this.f1169j.setOnClickListener(this);
        Button button = (Button) findViewById(R.id.button1);
        button.setBackgroundResource(myApplication.m759c().f2041d);
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.button2);
        button2.setBackgroundResource(myApplication.m759c().f2041d);
        button2.setOnClickListener(this);
        this.f1170k = (ExpandableListView) findViewById(R.id.ExpandableListView1);
        this.f1170k.setGroupIndicator(null);
        this.f1171l = new C0319cv(this);
        this.f1170k.setAdapter(this.f1171l);
        this.f1170k.setOnChildClickListener(this);
        this.f1170k.setOnScrollListener(this);
        this.f1170k.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1170k.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1170k.setChildDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1170k.setDividerHeight(1);
        this.f1162c = false;
        m1087a();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1 && i == 0 && this.f1162c && this.f1161b >= 0) {
            this.f1162c = false;
            m1087a();
        }
    }
}
