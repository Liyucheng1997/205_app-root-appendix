package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0539w;
import com.ghosun.dict.p031f.C0559ap;
import com.p013a.C0201b;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WordBookOperationActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public MyApplication f1044a;

    /* JADX INFO: renamed from: b */
    private Context f1045b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1046c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1047d;

    /* JADX INFO: renamed from: e */
    private TextView f1048e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1049f;

    /* JADX INFO: renamed from: g */
    private Button f1050g;

    /* JADX INFO: renamed from: h */
    private EditText f1051h;

    /* JADX INFO: renamed from: i */
    private Button f1052i;

    /* JADX INFO: renamed from: j */
    private Button f1053j;

    /* JADX INFO: renamed from: k */
    private Button f1054k;

    /* JADX INFO: renamed from: l */
    private ListView f1055l;

    /* JADX INFO: renamed from: m */
    private C0206a f1056m;

    /* JADX INFO: renamed from: n */
    private boolean f1057n = false;

    /* JADX INFO: renamed from: o */
    private boolean f1058o = false;

    /* JADX INFO: renamed from: p */
    private String f1059p = null;

    /* JADX INFO: renamed from: a */
    private String[] m1005a(String str) {
        String[] strArrSplit;
        this.f1059p = str;
        if (C0204e.m666a(this.f1059p) || (strArrSplit = this.f1059p.split(",")) == null || strArrSplit.length <= 0) {
            return null;
        }
        return strArrSplit;
    }

    /* JADX INFO: renamed from: b */
    private String m1006b(String str) {
        byte[] bArrM1316f;
        int iM1308c = this.f1044a.m760d().m1308c(str.toLowerCase().getBytes());
        if (iM1308c < 0 || this.f1044a.m760d().m1314e(iM1308c) == null || (bArrM1316f = this.f1044a.m760d().m1316f(iM1308c)) == null) {
            return ConstantsUI.PREF_FILE_PATH;
        }
        String str2 = new String(bArrM1316f);
        int iIndexOf = str2.indexOf("<hr>");
        return iIndexOf > 0 ? str2.substring(0, iIndexOf) : str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 0;
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                this.f1056m.m672a();
                String[] strArrM1005a = m1005a(this.f1051h.getText().toString().trim());
                if (strArrM1005a != null) {
                    this.f1057n = this.f1057n ? false : true;
                    if (this.f1057n) {
                        for (int i2 = 0; i2 < strArrM1005a.length; i2++) {
                            if (!C0204e.m666a(strArrM1005a[i2])) {
                                C0559ap c0559ap = new C0559ap();
                                c0559ap.group_id = 0;
                                c0559ap.word = strArrM1005a[i2];
                                c0559ap.meaning = m1006b(c0559ap.word);
                                c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                                this.f1056m.m674a(c0559ap);
                            }
                        }
                        this.f1056m.notifyDataSetChanged();
                    } else {
                        this.f1056m.m677b();
                    }
                }
                break;
            case R.id.button2 /* 2131099741 */:
                String[] strArrM1005a2 = m1005a(this.f1051h.getText().toString().trim());
                if (strArrM1005a2 != null) {
                    this.f1058o = this.f1058o ? false : true;
                    if (this.f1058o) {
                        this.f1051h.setText(ConstantsUI.PREF_FILE_PATH);
                        while (i < strArrM1005a2.length) {
                            if (!C0204e.m666a(strArrM1005a2[i])) {
                                this.f1051h.append(strArrM1005a2[i]);
                                this.f1051h.append(m1006b(strArrM1005a2[i]));
                                this.f1051h.append(SpecilApiUtil.LINE_SEP);
                            }
                            i++;
                        }
                    } else {
                        this.f1051h.setText(this.f1059p);
                    }
                }
                break;
            case R.id.button4 /* 2131099742 */:
                this.f1059p = ConstantsUI.PREF_FILE_PATH;
                this.f1057n = false;
                this.f1058o = false;
                this.f1051h.setText(ConstantsUI.PREF_FILE_PATH);
                int size = this.f1044a.m758b().f2066e.size();
                while (i < size) {
                    C0559ap c0559ap2 = (C0559ap) this.f1044a.m758b().f2066e.get(i);
                    this.f1051h.append(c0559ap2.word);
                    this.f1051h.append(c0559ap2.meaning);
                    this.f1051h.append(SpecilApiUtil.LINE_SEP);
                    i++;
                }
                break;
            case R.id.button3 /* 2131099743 */:
                String[] strArrM1005a3 = m1005a(this.f1051h.getText().toString().trim());
                if (strArrM1005a3 != null) {
                    C0236m c0236m = new C0236m(this.f1045b);
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < strArrM1005a3.length; i3++) {
                        if (!C0204e.m666a(strArrM1005a3[i3]) && this.f1044a.m760d().m1308c(strArrM1005a3[i3].getBytes()) >= 0) {
                            C0559ap c0559ap3 = new C0559ap();
                            if (this.f1044a.m758b().f2064a == 0) {
                                c0559ap3.group_id = this.f1044a.m758b().f2065b == -1 ? 0 : this.f1044a.m758b().f2065b;
                            } else {
                                c0559ap3.group_id = 0;
                            }
                            c0559ap3.word = strArrM1005a3[i3];
                            c0559ap3.meaning = m1006b(c0559ap3.word);
                            c0559ap3.inDate = new C0201b().m658a("yyyy-MM-dd");
                            arrayList.add(c0559ap3);
                        }
                    }
                    c0236m.m864a(arrayList);
                    Toast.makeText(this.f1045b, "操作成功", 0).show();
                    this.f1044a.m757a();
                }
                break;
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                this.f1059p = ConstantsUI.PREF_FILE_PATH;
                this.f1057n = false;
                this.f1058o = false;
                this.f1051h.setText(ConstantsUI.PREF_FILE_PATH);
                this.f1056m.m677b();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1044a = (MyApplication) getApplication();
        this.f1045b = this;
        setContentView(R.layout.activity_wordbookoperation);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1046c = (LinearLayout) findViewById(R.id.background);
        this.f1046c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1047d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1047d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1048e = (TextView) findViewById(R.id.titlebar_center);
        this.f1048e.setText("导入/导出");
        this.f1048e.setVisibility(0);
        this.f1049f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1049f.setVisibility(0);
        this.f1049f.setOnClickListener(this);
        this.f1050g = (Button) findViewById(R.id.titlebar_right);
        this.f1050g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1050g.setText("清  空");
        this.f1050g.setVisibility(0);
        this.f1050g.setOnClickListener(this);
        this.f1051h = (EditText) findViewById(R.id.editText1);
        this.f1052i = (Button) findViewById(R.id.button1);
        this.f1052i.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1052i.setOnClickListener(this);
        this.f1053j = (Button) findViewById(R.id.button3);
        this.f1053j.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1053j.setOnClickListener(this);
        this.f1054k = (Button) findViewById(R.id.button4);
        this.f1054k.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1054k.setOnClickListener(this);
        this.f1055l = (ListView) findViewById(R.id.listView1);
        this.f1056m = new C0206a(this, this.f1055l, C0539w.class);
        this.f1055l.setAdapter((ListAdapter) this.f1056m);
        this.f1055l.setDivider(getResources().getDrawable(myApplication.m759c().m1386c()));
        this.f1055l.setDividerHeight(1);
        if (myApplication.m759c().m1385b()) {
            this.f1051h.setBackgroundColor(-7829368);
        }
    }
}
