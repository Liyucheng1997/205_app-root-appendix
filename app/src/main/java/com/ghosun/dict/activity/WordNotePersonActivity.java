package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0232i;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.ViewOnClickListenerC0510ad;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordNotePersonActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1533a;

    /* JADX INFO: renamed from: b */
    public int f1534b;

    /* JADX INFO: renamed from: c */
    public int f1535c;

    /* JADX INFO: renamed from: d */
    public int f1536d;

    /* JADX INFO: renamed from: e */
    public String f1537e;

    /* JADX INFO: renamed from: f */
    public String f1538f;

    /* JADX INFO: renamed from: g */
    AdapterView.OnItemClickListener f1539g = new C0422gq(this);

    /* JADX INFO: renamed from: h */
    int f1540h = 0;

    /* JADX INFO: renamed from: i */
    boolean f1541i = false;

    /* JADX INFO: renamed from: j */
    AbsListView.OnScrollListener f1542j = new C0423gr(this);

    /* JADX INFO: renamed from: k */
    Context f1543k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f1544l;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f1545m;

    /* JADX INFO: renamed from: n */
    private TextView f1546n;

    /* JADX INFO: renamed from: o */
    private ImageButton f1547o;

    /* JADX INFO: renamed from: p */
    private ImageButton f1548p;

    /* JADX INFO: renamed from: q */
    ImageView f1549q;

    /* JADX INFO: renamed from: r */
    private TextView f1550r;

    /* JADX INFO: renamed from: s */
    private ListView f1551s;

    /* JADX INFO: renamed from: t */
    C0206a f1552t;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1240a() {
        AsyncTaskC0425gt asyncTaskC0425gt = new AsyncTaskC0425gt(this, this.f1543k, false);
        asyncTaskC0425gt.m708a("userId", String.valueOf(this.f1536d));
        asyncTaskC0425gt.m708a("wordId ", ConstantsUI.PREF_FILE_PATH);
        asyncTaskC0425gt.m708a("start", String.valueOf(this.f1540h * 10));
        asyncTaskC0425gt.m708a("end", String.valueOf((this.f1540h * 10) + 10));
        if (MyApplication.f617n.gu_id <= 0 || this.f1536d != MyApplication.f617n.gu_id) {
            asyncTaskC0425gt.f565i = "http://dict.dicts.cn/dict/service/Dict/GetSysNotesByUser.svc";
        } else {
            asyncTaskC0425gt.f565i = "http://dict.dicts.cn/dict/service/Dict/GetNotes.svc";
        }
        asyncTaskC0425gt.m710a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1533a = (MyApplication) getApplication();
        this.f1543k = this;
        this.f1536d = getIntent().getIntExtra("user_id", 0);
        this.f1537e = getIntent().getStringExtra("user_name");
        this.f1538f = getIntent().getStringExtra("user_avatar");
        this.f1534b = (int) getResources().getDimension(R.dimen.wordnote_iv_w);
        this.f1535c = MyApplication.f545a.widthPixels / 4;
        setContentView(R.layout.activity_wordnoteperson);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1544l = (LinearLayout) findViewById(R.id.background);
        this.f1544l.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1545m = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1545m.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1546n = (TextView) findViewById(R.id.titlebar_center);
        this.f1546n.setText("单词笔记");
        this.f1546n.setVisibility(0);
        this.f1547o = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1547o.setVisibility(0);
        this.f1547o.setOnClickListener(this);
        this.f1548p = (ImageButton) findViewById(R.id.titlebar_right);
        this.f1548p.setImageResource(R.drawable.bt_next_1);
        this.f1548p.setVisibility(8);
        this.f1548p.setOnClickListener(this);
        this.f1549q = (ImageView) findViewById(R.id.ImageView01);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1549q.getLayoutParams();
        layoutParams.width = this.f1534b;
        layoutParams.height = this.f1534b;
        this.f1550r = (TextView) findViewById(R.id.TextView01);
        this.f1551s = (ListView) findViewById(R.id.listView1);
        this.f1552t = new C0206a(this, this.f1551s, ViewOnClickListenerC0510ad.class);
        this.f1551s.setAdapter((ListAdapter) this.f1552t);
        this.f1551s.setOnItemClickListener(this.f1539g);
        this.f1551s.setOnScrollListener(this.f1542j);
        this.f1551s.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1551s.setDividerHeight(1);
        this.f1550r.setText(this.f1537e);
        new AsyncTaskC0424gs(this, this.f1543k, this.f1538f, this.f1534b, this.f1534b, 0).m740a();
        if (this.f1536d == MyApplication.f617n.gu_id) {
            this.f1552t.m676a(new C0232i(this.f1543k).m821b(1));
        }
        this.f1541i = false;
        m1240a();
    }
}
