package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0543a;
import com.ghosun.dict.p031f.C0563c;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;

/* JADX INFO: loaded from: classes.dex */
public class WordInBookSectionActivity extends Activity implements View.OnClickListener, ExpandableListView.OnChildClickListener, ExpandableListView.OnGroupClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1445a;

    /* JADX INFO: renamed from: b */
    Context f1446b;

    /* JADX INFO: renamed from: c */
    LayoutInflater f1447c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f1448d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f1449e;

    /* JADX INFO: renamed from: f */
    private TextView f1450f;

    /* JADX INFO: renamed from: g */
    private ImageButton f1451g;

    /* JADX INFO: renamed from: h */
    private Button f1452h;

    /* JADX INFO: renamed from: i */
    private ExpandableListView f1453i;

    /* JADX INFO: renamed from: j */
    C0368eq f1454j;

    /* JADX INFO: renamed from: k */
    int f1455k;

    /* JADX INFO: renamed from: l */
    private String f1456l;

    /* JADX INFO: renamed from: a */
    private void m1172a() {
        AsyncTaskC0366eo asyncTaskC0366eo = new AsyncTaskC0366eo(this, this.f1446b, true);
        asyncTaskC0366eo.m708a("word", this.f1456l);
        asyncTaskC0366eo.m708a("wordId", String.valueOf(this.f1455k));
        asyncTaskC0366eo.f565i = "http://dict.dicts.cn/dict/service/Dict/GetBooksByWord.svc";
        asyncTaskC0366eo.m710a();
    }

    /* JADX INFO: renamed from: a */
    private void m1173a(String str, String str2) {
        this.f1454j.f1775b.put(Integer.valueOf(str2), 1);
        AsyncTaskC0367ep asyncTaskC0367ep = new AsyncTaskC0367ep(this, this.f1446b, false);
        asyncTaskC0367ep.m708a("word", this.f1456l);
        asyncTaskC0367ep.m708a("wordId", String.valueOf(this.f1455k));
        asyncTaskC0367ep.m708a("bookId", str);
        asyncTaskC0367ep.f563g = str2;
        asyncTaskC0367ep.f565i = "http://dict.dicts.cn/dict/service/Dict/GetWordList.svc";
        asyncTaskC0367ep.m712a(true);
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView expandableListView, View view, int i, int i2, long j) {
        C0543a c0543aM1268a = this.f1454j.getGroup(i);
        C0563c c0563cM1269a = this.f1454j.getChild(i, i2);
        if (c0563cM1269a != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("http://datas.dicts.cn/book_paragraph/");
            stringBuffer.append(c0543aM1268a.bookId);
            stringBuffer.append(FilePathGenerator.ANDROID_DIR_SEP);
            stringBuffer.append(c0563cM1269a.chapter);
            stringBuffer.append(FilePathGenerator.ANDROID_DIR_SEP);
            stringBuffer.append(c0563cM1269a.filename);
            stringBuffer.append(".html?pos=");
            stringBuffer.append(c0563cM1269a.position);
            stringBuffer.append(",");
            stringBuffer.append(c0563cM1269a.length);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("看看[");
            stringBuffer2.append(this.f1456l);
            stringBuffer2.append("]在《");
            stringBuffer2.append(c0543aM1268a.bookName);
            stringBuffer2.append("》中是怎么用的");
            Intent intent = new Intent(this.f1446b, (Class<?>) Browser.class);
            intent.putExtra("url", stringBuffer.toString());
            intent.putExtra("title", ConstantsUI.PREF_FILE_PATH);
            intent.putExtra("wx_share_title", stringBuffer2.toString());
            startActivity(intent);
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
        this.f1455k = getIntent().getIntExtra("wordId", -1);
        this.f1456l = getIntent().getStringExtra("word");
        this.f1445a = (MyApplication) getApplicationContext();
        this.f1446b = this;
        this.f1447c = LayoutInflater.from(this.f1446b);
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_expandablelistview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1448d = (LinearLayout) findViewById(R.id.background);
        this.f1448d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1449e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1449e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1450f = (TextView) findViewById(R.id.titlebar_center);
        this.f1450f.setText("上下文");
        this.f1450f.setVisibility(0);
        this.f1451g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1451g.setVisibility(0);
        this.f1451g.setOnClickListener(this);
        this.f1452h = (Button) findViewById(R.id.titlebar_right);
        this.f1452h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1452h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1452h.setVisibility(8);
        this.f1452h.setOnClickListener(this);
        this.f1453i = (ExpandableListView) findViewById(R.id.ExpandableListView1);
        this.f1453i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1453i.setDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1453i.setChildDivider(getResources().getDrawable(myApplication.m759c().f2039b));
        this.f1453i.setDividerHeight(1);
        this.f1453i.setGroupIndicator(null);
        this.f1454j = new C0368eq(this);
        this.f1453i.setAdapter(this.f1454j);
        this.f1453i.setOnChildClickListener(this);
        this.f1453i.setOnGroupClickListener(this);
        m1172a();
    }

    @Override // android.widget.ExpandableListView.OnGroupClickListener
    public boolean onGroupClick(ExpandableListView expandableListView, View view, int i, long j) {
        Integer num = (Integer) this.f1454j.f1775b.get(Integer.valueOf(i));
        if (num == null) {
            num = 0;
            this.f1454j.f1775b.put(Integer.valueOf(i), num);
        }
        C0543a c0543aM1268a = this.f1454j.getGroup(i);
        if (num.intValue() != 1 && num.intValue() != 2) {
            m1173a(c0543aM1268a.bookId, String.valueOf(i));
            this.f1454j.notifyDataSetChanged();
        }
        return false;
    }
}
