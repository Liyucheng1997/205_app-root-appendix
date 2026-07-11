package com.ghosun.dict.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.android.ui.BaseActivity;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0509ac;
import com.ghosun.dict.p031f.C0556am;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WordCardWordListActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f1433b;

    /* JADX INFO: renamed from: c */
    private Context f1434c;

    /* JADX INFO: renamed from: d */
    private LinearLayout f1435d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f1436e;

    /* JADX INFO: renamed from: f */
    private TextView f1437f;

    /* JADX INFO: renamed from: g */
    private ImageButton f1438g;

    /* JADX INFO: renamed from: h */
    private Button f1439h;

    /* JADX INFO: renamed from: i */
    private ListView f1440i;

    /* JADX INFO: renamed from: j */
    private C0206a f1441j;

    /* JADX INFO: renamed from: k */
    private CheckBox f1442k;

    /* JADX INFO: renamed from: l */
    private CheckBox f1443l;

    /* JADX INFO: renamed from: m */
    private CheckBox f1444m;

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.cbWordUnknown /* 2131099766 */:
                MyApplication.f546b.edit().putInt("word_card_show_level", 2).commit();
                this.f1443l.setChecked(false);
                this.f1442k.setChecked(true);
                this.f1444m.setChecked(false);
                List listM846c = new C0235l(this.f1434c).m846c(MyApplication.f617n.gu_id, 2);
                this.f1441j.m676a(listM846c);
                this.f1441j.notifyDataSetChanged();
                this.f1437f.setText("单 词 表:" + listM846c.size());
                break;
            case R.id.cbWordKnown /* 2131099767 */:
                MyApplication.f546b.edit().putInt("word_card_show_level", 3).commit();
                this.f1443l.setChecked(true);
                this.f1442k.setChecked(false);
                this.f1444m.setChecked(false);
                List listM846c2 = new C0235l(this.f1434c).m846c(MyApplication.f617n.gu_id, 3);
                this.f1441j.m676a(listM846c2);
                this.f1441j.notifyDataSetChanged();
                this.f1437f.setText("单 词 表:" + listM846c2.size());
                break;
            case R.id.cbWordToday /* 2131099768 */:
                MyApplication.f546b.edit().putInt("word_card_show_level", 1).commit();
                this.f1442k.setChecked(false);
                this.f1443l.setChecked(false);
                this.f1444m.setChecked(true);
                List listM846c3 = new C0235l(this.f1434c).m846c(MyApplication.f617n.gu_id, 1);
                this.f1441j.m676a(listM846c3);
                this.f1441j.notifyDataSetChanged();
                this.f1437f.setText("单 词 表:" + listM846c3.size());
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1433b = (MyApplication) getApplicationContext();
        this.f1434c = this;
        setContentView(R.layout.activity_wordcard_wordlist);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1435d = (LinearLayout) findViewById(R.id.background);
        this.f1435d.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1436e = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1436e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1437f = (TextView) findViewById(R.id.titlebar_center);
        this.f1437f.setText("单 词 表");
        this.f1437f.setVisibility(0);
        this.f1438g = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1438g.setVisibility(0);
        this.f1438g.setOnClickListener(this);
        this.f1439h = (Button) findViewById(R.id.titlebar_right);
        this.f1439h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1439h.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1439h.setVisibility(8);
        this.f1439h.setOnClickListener(this);
        this.f1440i = (ListView) findViewById(R.id.ListView1);
        this.f1441j = new C0206a(this, this.f1440i, C0509ac.class);
        this.f1440i.setChoiceMode(1);
        this.f1441j.m688f(1);
        this.f1440i.setAdapter((ListAdapter) this.f1441j);
        this.f1440i.setOnItemClickListener(this);
        this.f1442k = (CheckBox) findViewById(R.id.cbWordUnknown);
        this.f1442k.setOnClickListener(this);
        this.f1443l = (CheckBox) findViewById(R.id.cbWordKnown);
        this.f1443l.setOnClickListener(this);
        this.f1444m = (CheckBox) findViewById(R.id.cbWordToday);
        this.f1444m.setOnClickListener(this);
        int i = MyApplication.f546b.getInt("word_card_show_level", 1);
        List listM846c = new C0235l(this.f1434c).m846c(MyApplication.f617n.gu_id, i);
        this.f1441j.m676a(listM846c);
        if (i == 1) {
            this.f1444m.setChecked(true);
        } else {
            this.f1444m.setChecked(false);
        }
        if (i == 2) {
            this.f1442k.setChecked(true);
        } else {
            this.f1442k.setChecked(false);
        }
        if (i == 3) {
            this.f1443l.setChecked(true);
        } else {
            this.f1443l.setChecked(false);
        }
        this.f1437f.setText("单 词 表:" + listM846c.size());
        if (myApplication.m759c().m1385b()) {
            this.f1444m.setTextColor(-3355444);
            this.f1443l.setTextColor(-3355444);
            this.f1442k.setTextColor(-3355444);
        }
        this.f1440i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1436e.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1440i.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1440i.setDividerHeight(1);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0556am c0556am = (C0556am) this.f1441j.getItem(i);
        Intent intent = new Intent(this.f1434c, (Class<?>) WordMeaning.class);
        intent.putExtra("wordId", c0556am.word_pos);
        intent.putExtra("insertIntoDao", true);
        intent.putExtra("meaningType", 5);
        startActivity(intent);
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
