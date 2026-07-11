package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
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
import com.ghosun.dict.p030e.C0535s;
import com.ghosun.dict.p030e.C0536t;
import com.ghosun.dict.p031f.C0571k;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SynonymListActivity extends Activity implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f976a;

    /* JADX INFO: renamed from: b */
    private Context f977b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f978c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f979d;

    /* JADX INFO: renamed from: e */
    private TextView f980e;

    /* JADX INFO: renamed from: f */
    private ImageButton f981f;

    /* JADX INFO: renamed from: g */
    private Button f982g;

    /* JADX INFO: renamed from: h */
    private ListView f983h;

    /* JADX INFO: renamed from: i */
    private C0206a f984i;

    /* JADX INFO: renamed from: j */
    private String f985j;

    /* JADX INFO: renamed from: k */
    private String f986k;

    /* JADX INFO: renamed from: l */
    private Map f987l = new HashMap();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f986k = getIntent().getStringExtra("synonyms");
        this.f985j = getIntent().getStringExtra("word");
        this.f976a = (MyApplication) getApplicationContext();
        this.f977b = this;
        setContentView(R.layout.activity_titlebar_imgbtn_tv_btn_listview);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f978c = (LinearLayout) findViewById(R.id.background);
        this.f978c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f979d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f979d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f980e = (TextView) findViewById(R.id.titlebar_center);
        this.f980e.setText("同义词-");
        this.f980e.append(this.f985j);
        this.f980e.setVisibility(0);
        this.f981f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f981f.setVisibility(0);
        this.f981f.setOnClickListener(this);
        this.f982g = (Button) findViewById(R.id.titlebar_right);
        this.f982g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f982g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f982g.setVisibility(8);
        this.f982g.setOnClickListener(this);
        this.f983h = (ListView) findViewById(R.id.ListView1);
        this.f984i = new C0206a(this, this.f983h, 2);
        this.f983h.setAdapter((ListAdapter) this.f984i);
        this.f983h.setOnItemClickListener(this);
        this.f983h.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f983h.setDividerHeight(1);
        String[] strArrSplit = this.f986k.split(";");
        for (int i = 0; i < strArrSplit.length; i++) {
            List arrayList = (List) this.f987l.get(Integer.valueOf(i));
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f987l.put(Integer.valueOf(i), arrayList);
            }
            this.f984i.m675a(String.valueOf(i + 1), C0535s.class);
            for (String str : strArrSplit[i].split(",")) {
                int iM1308c = myApplication.m760d().m1308c(str.getBytes());
                C0571k c0571kM1312d = myApplication.m760d().m1312d(iM1308c);
                c0571kM1312d.f0id = iM1308c;
                this.f984i.m675a(c0571kM1312d, C0536t.class);
                arrayList.add(Integer.valueOf(iM1308c));
            }
        }
        this.f984i.notifyDataSetChanged();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2;
        ArrayList<Integer> arrayList;
        if (this.f984i.m671a(i) != C0536t.class) {
            return;
        }
        Object item = this.f984i.getItem(i);
        if (item instanceof C0571k) {
            C0571k c0571k = (C0571k) item;
            Iterator it = this.f987l.keySet().iterator();
            while (it.hasNext()) {
                arrayList = (ArrayList) this.f987l.get((Integer) it.next());
                int iIndexOf = arrayList.indexOf(Integer.valueOf(c0571k.f0id));
                if (iIndexOf != -1) {
                    i2 = iIndexOf;
                    Intent intent = new Intent(this.f977b, (Class<?>) WordMeaning.class);
                    intent.putExtra("wordId", i2);
                    intent.putExtra("insertIntoDao", false);
                    intent.putIntegerArrayListExtra("src_list", arrayList);
                    intent.putExtra("meaningType", 6);
                    startActivity(intent);
                }
            }
            i2 = -1;
            arrayList = null;
            Intent intent2 = new Intent(this.f977b, (Class<?>) WordMeaning.class);
            intent2.putExtra("wordId", i2);
            intent2.putExtra("insertIntoDao", false);
            intent2.putIntegerArrayListExtra("src_list", arrayList);
            intent2.putExtra("meaningType", 6);
            startActivity(intent2);
        }
    }
}
