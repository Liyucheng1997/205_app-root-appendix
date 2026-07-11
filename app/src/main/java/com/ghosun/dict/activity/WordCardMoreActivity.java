package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0500f;

/* JADX INFO: loaded from: classes.dex */
public class WordCardMoreActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1252a;

    /* JADX INFO: renamed from: d */
    private Context f1255d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f1256e;

    /* JADX INFO: renamed from: f */
    private RelativeLayout f1257f;

    /* JADX INFO: renamed from: g */
    private TextView f1258g;

    /* JADX INFO: renamed from: h */
    private ImageButton f1259h;

    /* JADX INFO: renamed from: i */
    private Button f1260i;

    /* JADX INFO: renamed from: k */
    private RadioGroup f1262k;

    /* JADX INFO: renamed from: m */
    private Button f1264m;

    /* JADX INFO: renamed from: n */
    int f1265n;

    /* JADX INFO: renamed from: o */
    int f1266o;

    /* JADX INFO: renamed from: j */
    CheckBox[] f1261j = new CheckBox[5];

    /* JADX INFO: renamed from: l */
    CheckBox[] f1263l = new CheckBox[5];

    /* JADX INFO: renamed from: b */
    CompoundButton.OnCheckedChangeListener f1253b = new C0342dr(this);

    /* JADX INFO: renamed from: c */
    CompoundButton.OnCheckedChangeListener f1254c = new C0343ds(this);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int i2;
        Class cls;
        int i3 = 2;
        boolean z = false;
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                C0235l c0235l = new C0235l(this.f1255d);
                if (c0235l.m859m(MyApplication.f617n.gu_id) <= 0) {
                    c0235l.m842b();
                }
                switch (this.f1265n) {
                    case R.id.CheckBox0 /* 2131099776 */:
                        i = 0;
                        break;
                    case R.id.CheckBox1 /* 2131099777 */:
                        i = 1;
                        break;
                    case R.id.CheckBox2 /* 2131099778 */:
                        i = 2;
                        break;
                    case R.id.CheckBox3 /* 2131099779 */:
                        i = 3;
                        break;
                    case R.id.CheckBox4 /* 2131099780 */:
                        i = 4;
                        break;
                    default:
                        i = 0;
                        break;
                }
                MyApplication.f546b.edit().putInt("type_fanwei_check_id", i).commit();
                switch (this.f1262k.getCheckedRadioButtonId()) {
                    case R.id.radio0 /* 2131099727 */:
                        i2 = 0;
                        break;
                    case R.id.radio1 /* 2131099728 */:
                        i2 = 1;
                        break;
                    case R.id.radio2 /* 2131099729 */:
                        i2 = 2;
                        break;
                    default:
                        i2 = 0;
                        break;
                }
                MyApplication.f546b.edit().putInt("type_paixu_check_id", i2).commit();
                switch (this.f1266o) {
                    case R.id.CheckBox5 /* 2131099781 */:
                        cls = WordCardSelectActivity.class;
                        i3 = 0;
                        break;
                    case R.id.CheckBox6 /* 2131099782 */:
                        i3 = 1;
                        cls = WordCardLineActivity.class;
                        break;
                    case R.id.CheckBox7 /* 2131099783 */:
                        cls = WordCardLineActivity.class;
                        z = true;
                        break;
                    case R.id.CheckBox8 /* 2131099784 */:
                        cls = WordCardSpellWordActivity.class;
                        i3 = 3;
                        break;
                    case R.id.CheckBox9 /* 2131099785 */:
                        cls = WordCardSpellSentenceActivity.class;
                        i3 = 4;
                        break;
                    default:
                        cls = WordCardSelectActivity.class;
                        i3 = 0;
                        break;
                }
                MyApplication.f546b.edit().putInt("type_fangshi_check_id", i3).commit();
                Intent intent = new Intent(this.f1255d, (Class<?>) cls);
                intent.putExtra("type_fanwei", i);
                intent.putExtra("type_paixu", i2);
                intent.putExtra("type", z);
                startActivity(intent);
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (MyApplication.f617n.gu_id <= 0) {
            finish();
            return;
        }
        this.f1252a = (MyApplication) getApplication();
        this.f1255d = this;
        setContentView(R.layout.activity_wordcardmore);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1256e = (LinearLayout) findViewById(R.id.background);
        this.f1256e.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1257f = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1257f.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1258g = (TextView) findViewById(R.id.titlebar_center);
        this.f1258g.setText("复习单词");
        this.f1258g.setVisibility(0);
        this.f1259h = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1259h.setVisibility(0);
        this.f1259h.setOnClickListener(this);
        this.f1260i = (Button) findViewById(R.id.titlebar_right);
        this.f1260i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1260i.setVisibility(8);
        this.f1260i.setOnClickListener(this);
        this.f1261j[0] = (CheckBox) findViewById(R.id.CheckBox0);
        this.f1261j[1] = (CheckBox) findViewById(R.id.CheckBox1);
        this.f1261j[2] = (CheckBox) findViewById(R.id.CheckBox2);
        this.f1261j[3] = (CheckBox) findViewById(R.id.CheckBox3);
        this.f1261j[4] = (CheckBox) findViewById(R.id.CheckBox4);
        for (int i = 0; i < this.f1261j.length; i++) {
            this.f1261j[i].setOnCheckedChangeListener(this.f1253b);
        }
        this.f1261j[MyApplication.f546b.getInt("type_fanwei_check_id", 0)].setChecked(true);
        this.f1262k = (RadioGroup) findViewById(R.id.radioGroup1);
        switch (MyApplication.f546b.getInt("type_paixu_check_id", 0)) {
            case 0:
                this.f1262k.check(R.id.radio0);
                break;
            case 1:
                this.f1262k.check(R.id.radio1);
                break;
            case 2:
                this.f1262k.check(R.id.radio2);
                break;
        }
        this.f1263l[0] = (CheckBox) findViewById(R.id.CheckBox5);
        this.f1263l[1] = (CheckBox) findViewById(R.id.CheckBox6);
        this.f1263l[2] = (CheckBox) findViewById(R.id.CheckBox7);
        this.f1263l[3] = (CheckBox) findViewById(R.id.CheckBox8);
        this.f1263l[4] = (CheckBox) findViewById(R.id.CheckBox9);
        for (int i2 = 0; i2 < this.f1263l.length; i2++) {
            this.f1263l[i2].setOnCheckedChangeListener(this.f1254c);
        }
        this.f1263l[MyApplication.f546b.getInt("type_fangshi_check_id", 0)].setChecked(true);
        this.f1264m = (Button) findViewById(R.id.button1);
        this.f1264m.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1264m.setOnClickListener(this);
        if (myApplication.m759c().m1385b()) {
            ((LinearLayout) findViewById(R.id.bkView1)).setBackgroundResource(R.color.selectedbackground);
            ((LinearLayout) findViewById(R.id.bkView2)).setBackgroundResource(R.color.selectedbackground);
            for (int i3 = 0; i3 < this.f1261j.length; i3++) {
                this.f1261j[i3].setTextColor(getResources().getColor(R.color.listtextcolor));
            }
            ((RadioButton) findViewById(R.id.radio0)).setTextColor(getResources().getColor(R.color.listtextcolor));
            ((RadioButton) findViewById(R.id.radio1)).setTextColor(getResources().getColor(R.color.listtextcolor));
            ((RadioButton) findViewById(R.id.radio2)).setTextColor(getResources().getColor(R.color.listtextcolor));
            for (int i4 = 0; i4 < this.f1263l.length; i4++) {
                this.f1263l[i4].setTextColor(getResources().getColor(R.color.listtextcolor));
            }
        }
    }
}
