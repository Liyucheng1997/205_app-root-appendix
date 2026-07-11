package com.ghosun.dict.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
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
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0521e;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EtymaFreqActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public MyApplication f697b;

    /* JADX INFO: renamed from: c */
    public Map f698c;

    /* JADX INFO: renamed from: d */
    public Map f699d;

    /* JADX INFO: renamed from: e */
    public Map f700e;

    /* JADX INFO: renamed from: f */
    List f701f;

    /* JADX INFO: renamed from: g */
    List f702g;

    /* JADX INFO: renamed from: h */
    List f703h;

    /* JADX INFO: renamed from: i */
    public Handler f704i = new HandlerC0378f(this);

    /* JADX INFO: renamed from: j */
    private Context f705j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f706k;

    /* JADX INFO: renamed from: l */
    private RelativeLayout f707l;

    /* JADX INFO: renamed from: m */
    TextView f708m;

    /* JADX INFO: renamed from: n */
    private ImageButton f709n;

    /* JADX INFO: renamed from: o */
    private Button f710o;

    /* JADX INFO: renamed from: p */
    private ListView f711p;

    /* JADX INFO: renamed from: q */
    C0206a f712q;

    /* JADX INFO: renamed from: r */
    CheckBox f713r;

    /* JADX INFO: renamed from: s */
    CheckBox f714s;

    /* JADX INFO: renamed from: t */
    CheckBox f715t;

    /* JADX INFO: renamed from: u */
    CheckBox f716u;

    /* JADX INFO: renamed from: v */
    CheckBox f717v;

    @Override // com.android.ui.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo746a(Object... objArr) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 0;
        switch (view.getId()) {
            case R.id.cbRoot1 /* 2131099709 */:
                MyApplication.f546b.edit().putInt("etyma_frequency_type", 1).commit();
                this.f713r.setChecked(true);
                this.f714s.setChecked(false);
                this.f715t.setChecked(false);
                this.f716u.setChecked(false);
                this.f717v.setChecked(false);
                ArrayList arrayList = new ArrayList();
                int size = this.f698c.size() < 100 ? this.f698c.size() : 100;
                for (Map.Entry entry : (Iterable<Map.Entry>) (Object) this.f701f) {
                    i++;
                    if (i > size) {
                        this.f712q.m676a((List) arrayList);
                        this.f708m.setText("高频词根1");
                    } else {
                        arrayList.add(Integer.valueOf(((Integer) entry.getKey()).intValue()));
                    }
                    break;
                }
                this.f712q.m676a((List) arrayList);
                this.f708m.setText("高频词根1");
                break;
            case R.id.View00 /* 2131099710 */:
            default:
                finish();
                break;
            case R.id.cbRoot2 /* 2131099711 */:
                MyApplication.f546b.edit().putInt("etyma_frequency_type", 2).commit();
                this.f713r.setChecked(false);
                this.f714s.setChecked(true);
                this.f715t.setChecked(false);
                this.f716u.setChecked(false);
                this.f717v.setChecked(false);
                ArrayList arrayList2 = new ArrayList();
                int size2 = this.f698c.size() < 200 ? this.f698c.size() : 200;
                for (Map.Entry entry2 : (Iterable<Map.Entry>) (Object) this.f701f) {
                    i++;
                    if (i > 100) {
                        if (i > size2) {
                            this.f712q.m676a((List) arrayList2);
                            this.f708m.setText("高频词根2");
                        } else {
                            arrayList2.add(Integer.valueOf(((Integer) entry2.getKey()).intValue()));
                        }
                        break;
                    }
                }
                this.f712q.m676a((List) arrayList2);
                this.f708m.setText("高频词根2");
                break;
            case R.id.cbRoot3 /* 2131099712 */:
                MyApplication.f546b.edit().putInt("etyma_frequency_type", 3).commit();
                this.f713r.setChecked(false);
                this.f714s.setChecked(false);
                this.f715t.setChecked(true);
                this.f716u.setChecked(false);
                this.f717v.setChecked(false);
                ArrayList arrayList3 = new ArrayList();
                int size3 = this.f698c.size() < 300 ? this.f698c.size() : 300;
                for (Map.Entry entry3 : (Iterable<Map.Entry>) (Object) this.f701f) {
                    i++;
                    if (i > 200) {
                        if (i > size3) {
                            this.f712q.m676a((List) arrayList3);
                            this.f708m.setText("高频词根3");
                        } else {
                            arrayList3.add(Integer.valueOf(((Integer) entry3.getKey()).intValue()));
                        }
                        break;
                    }
                }
                this.f712q.m676a((List) arrayList3);
                this.f708m.setText("高频词根3");
                break;
            case R.id.cbPrefix /* 2131099713 */:
                MyApplication.f546b.edit().putInt("etyma_frequency_type", 4).commit();
                this.f713r.setChecked(false);
                this.f714s.setChecked(false);
                this.f715t.setChecked(false);
                this.f716u.setChecked(true);
                this.f717v.setChecked(false);
                ArrayList arrayList4 = new ArrayList();
                int size4 = this.f700e.size() < 30 ? this.f700e.size() : 30;
                for (Map.Entry entry4 : (Iterable<Map.Entry>) (Object) this.f703h) {
                    i++;
                    if (i > size4) {
                        this.f712q.m676a((List) arrayList4);
                        this.f708m.setText("高频前缀" + this.f700e.size());
                    } else {
                        arrayList4.add(Integer.valueOf(((Integer) entry4.getKey()).intValue()));
                    }
                    break;
                }
                this.f712q.m676a((List) arrayList4);
                this.f708m.setText("高频前缀" + this.f700e.size());
                break;
            case R.id.cbPostfix /* 2131099714 */:
                MyApplication.f546b.edit().putInt("etyma_frequency_type", 5).commit();
                this.f713r.setChecked(false);
                this.f714s.setChecked(false);
                this.f715t.setChecked(false);
                this.f716u.setChecked(false);
                this.f717v.setChecked(true);
                ArrayList arrayList5 = new ArrayList();
                int size5 = this.f699d.size() < 30 ? this.f699d.size() : 30;
                for (Map.Entry entry5 : (Iterable<Map.Entry>) (Object) this.f702g) {
                    i++;
                    if (i > size5) {
                        this.f712q.m676a((List) arrayList5);
                        this.f708m.setText("高频后缀" + this.f699d.size());
                    } else {
                        arrayList5.add(Integer.valueOf(((Integer) entry5.getKey()).intValue()));
                    }
                    break;
                }
                this.f712q.m676a((List) arrayList5);
                this.f708m.setText("高频后缀" + this.f699d.size());
                break;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f697b = (MyApplication) getApplicationContext();
        this.f705j = this;
        setContentView(R.layout.activity_etyma_frequency);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f706k = (LinearLayout) findViewById(R.id.background);
        this.f706k.setBackgroundResource(myApplication.m759c().m1380a());
        this.f707l = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f707l.setBackgroundResource(myApplication.m759c().f2039b);
        this.f708m = (TextView) findViewById(R.id.titlebar_center);
        this.f708m.setText("高频词根");
        this.f708m.setVisibility(0);
        this.f709n = (ImageButton) findViewById(R.id.titlebar_left);
        this.f709n.setVisibility(0);
        this.f709n.setOnClickListener(this);
        this.f710o = (Button) findViewById(R.id.titlebar_right);
        this.f710o.setBackgroundResource(myApplication.m759c().f2041d);
        this.f710o.setText(ConstantsUI.PREF_FILE_PATH);
        this.f710o.setVisibility(8);
        this.f710o.setOnClickListener(this);
        this.f711p = (ListView) findViewById(R.id.ListView1);
        this.f712q = new C0206a(this, this.f711p, C0521e.class);
        this.f711p.setChoiceMode(1);
        this.f712q.m688f(1);
        this.f711p.setAdapter((ListAdapter) this.f712q);
        this.f711p.setOnItemClickListener(this);
        this.f713r = (CheckBox) findViewById(R.id.cbRoot1);
        this.f713r.setOnClickListener(this);
        this.f714s = (CheckBox) findViewById(R.id.cbRoot2);
        this.f714s.setOnClickListener(this);
        this.f715t = (CheckBox) findViewById(R.id.cbRoot3);
        this.f715t.setOnClickListener(this);
        this.f716u = (CheckBox) findViewById(R.id.cbPrefix);
        this.f716u.setOnClickListener(this);
        this.f717v = (CheckBox) findViewById(R.id.cbPostfix);
        this.f717v.setOnClickListener(this);
        this.f698c = new HashMap();
        this.f699d = new HashMap();
        this.f700e = new HashMap();
        if (myApplication.m759c().m1385b()) {
            this.f713r.setTextColor(-3355444);
            this.f714s.setTextColor(-3355444);
            this.f715t.setTextColor(-3355444);
            this.f716u.setTextColor(-3355444);
            this.f717v.setTextColor(-3355444);
        }
        this.f711p.setBackgroundResource(myApplication.m759c().m1380a());
        this.f707l.setBackgroundResource(myApplication.m759c().f2039b);
        this.f711p.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f711p.setDividerHeight(1);
        new Thread(new RunnableC0405g(this)).start();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Integer num = (Integer) this.f712q.getItem(i);
        Intent intent = new Intent(this.f705j, (Class<?>) EtymaWordsActivity.class);
        intent.putExtra("etymaId", num.intValue() - 1);
        startActivity(intent);
    }

    @Override // com.android.ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
