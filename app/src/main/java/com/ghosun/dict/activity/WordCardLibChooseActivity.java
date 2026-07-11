package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0508ab;
import com.ghosun.dict.p031f.C0555al;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: loaded from: classes.dex */
public class WordCardLibChooseActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1205a;

    /* JADX INFO: renamed from: b */
    Context f1206b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1207c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1208d;

    /* JADX INFO: renamed from: e */
    private TextView f1209e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1210f;

    /* JADX INFO: renamed from: g */
    private Button f1211g;

    /* JADX INFO: renamed from: h */
    private ListView f1212h;

    /* JADX INFO: renamed from: i */
    private C0206a f1213i;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1205a = (MyApplication) getApplication();
        this.f1206b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_vertical_tv_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1207c = (LinearLayout) findViewById(R.id.background);
        this.f1207c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1208d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1209e = (TextView) findViewById(R.id.titlebar_center);
        this.f1209e.setText("选择词库");
        this.f1209e.setVisibility(0);
        this.f1210f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1210f.setVisibility(0);
        this.f1210f.setOnClickListener(this);
        this.f1211g = (Button) findViewById(R.id.titlebar_right);
        this.f1211g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1211g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1211g.setVisibility(8);
        this.f1211g.setOnClickListener(this);
        this.f1212h = (ListView) findViewById(R.id.ListView1);
        this.f1213i = new C0206a(this, this.f1212h, C0508ab.class);
        this.f1212h.setChoiceMode(1);
        this.f1213i.m688f(1);
        this.f1212h.setAdapter((ListAdapter) this.f1213i);
        this.f1212h.setOnItemClickListener(this);
        this.f1208d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1212h.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1212h.setDividerHeight(1);
        String[] strArr = {"大学英语四级", "大学英语六级", "专业四级", "专业八级", "研究生英语入学考试", "托福", "GRE", "高考", "雅思"};
        int[] iArr = {myApplication.m760d().f1963p, myApplication.m760d().f1964q, myApplication.m760d().f1965r, myApplication.m760d().f1966s, myApplication.m760d().f1967t, myApplication.m760d().f1968u, myApplication.m760d().f1969v, myApplication.m760d().f1971x, myApplication.m760d().f1970w};
        for (int i = 0; i < strArr.length; i++) {
            C0555al c0555al = new C0555al();
            c0555al.title = strArr[i];
            c0555al.count = iArr[i];
            this.f1213i.m674a(c0555al);
        }
        C0555al c0555al2 = new C0555al();
        c0555al2.title = "生词本(全部)";
        c0555al2.count = 0;
        c0555al2.type = 1;
        this.f1213i.m674a(c0555al2);
        C0555al c0555al3 = new C0555al();
        c0555al3.title = "自定义";
        c0555al3.count = 0;
        c0555al3.type = 2;
        this.f1213i.m674a(c0555al3);
        C0555al c0555al4 = new C0555al();
        c0555al4.title = "清空记录";
        c0555al4.count = 0;
        c0555al4.type = 3;
        this.f1213i.m674a(c0555al4);
        this.f1213i.m687e(MyApplication.f546b.getInt("last_choose", -1));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0555al c0555al = (C0555al) this.f1213i.getItem(i);
        if (this.f1213i.m686d(i) && c0555al.type == 0) {
            return;
        }
        if (c0555al.type == 3) {
            new AlertDialog.Builder(this.f1206b).setCancelable(true).setTitle("确定清除全部背单词记录么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0329de(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
            return;
        }
        this.f1213i.m687e(i);
        MyApplication.f546b.edit().putInt("last_choose", i).commit();
        if (c0555al.type == 2) {
            startActivity(new Intent(this.f1206b, (Class<?>) WordCardLibChooseCustomActivity.class));
        } else if (c0555al.type == 1) {
            new AlertDialog.Builder(this.f1206b).setCancelable(true).setTitle("确定将生词本添加到词库么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0330df(this, c0555al)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        } else {
            new AlertDialog.Builder(this.f1206b).setCancelable(true).setTitle("确定添加词库么?").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0331dg(this, c0555al, i)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }
    }
}
