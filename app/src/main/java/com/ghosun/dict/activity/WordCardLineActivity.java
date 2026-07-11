package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0556am;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordCardLineActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    int f1223A;

    /* JADX INFO: renamed from: a */
    public MyApplication f1226a;

    /* JADX INFO: renamed from: d */
    int f1229d;

    /* JADX INFO: renamed from: e */
    private Context f1230e;

    /* JADX INFO: renamed from: f */
    private LayoutInflater f1231f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f1232g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f1233h;

    /* JADX INFO: renamed from: i */
    private TextView f1234i;

    /* JADX INFO: renamed from: j */
    private ImageButton f1235j;

    /* JADX INFO: renamed from: k */
    private Button f1236k;

    /* JADX INFO: renamed from: l */
    LinearLayout f1237l;

    /* JADX INFO: renamed from: m */
    private LinearLayout f1238m;

    /* JADX INFO: renamed from: n */
    private TextView[] f1239n;

    /* JADX INFO: renamed from: o */
    private TextView[] f1240o;

    /* JADX INFO: renamed from: r */
    private List f1243r;

    /* JADX INFO: renamed from: s */
    private C0476a f1244s;

    /* JADX INFO: renamed from: t */
    C0235l f1245t;

    /* JADX INFO: renamed from: u */
    private int f1246u;

    /* JADX INFO: renamed from: v */
    private int f1247v;

    /* JADX INFO: renamed from: w */
    private boolean f1248w;

    /* JADX INFO: renamed from: y */
    private int f1250y;

    /* JADX INFO: renamed from: z */
    int f1251z;

    /* JADX INFO: renamed from: p */
    private int f1241p = 0;

    /* JADX INFO: renamed from: q */
    Map f1242q = new java.util.HashMap();

    /* JADX INFO: renamed from: x */
    private int f1249x = 0;

    /* JADX INFO: renamed from: B */
    TextView f1224B = null;

    /* JADX INFO: renamed from: b */
    View.OnClickListener f1227b = new ViewOnClickListenerC0338dn(this);

    /* JADX INFO: renamed from: c */
    View.OnClickListener f1228c = new ViewOnClickListenerC0339do(this);

    /* JADX INFO: renamed from: C */
    private Random f1225C = new Random();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m1101a() {
        if (this.f1251z != 0 && this.f1223A != 0) {
            int i = this.f1251z % this.f1223A;
            this.f1241p = this.f1251z / this.f1223A;
            this.f1241p--;
            int i2 = ((i + this.f1223A) / this.f1241p) / 2;
            this.f1239n = new TextView[this.f1241p];
            this.f1240o = new TextView[this.f1241p];
            this.f1239n[0] = (TextView) findViewById(R.id.TextView1);
            this.f1239n[0].setOnClickListener(this.f1227b);
            this.f1240o[0] = (TextView) findViewById(R.id.TextView2);
            this.f1240o[0].setOnClickListener(this.f1228c);
            if (this.f1226a.m759c().m1385b()) {
                this.f1239n[0].setTextColor(getResources().getColor(R.color.listtextcolor));
                this.f1239n[0].setBackgroundResource(R.color.selectedbackground);
                this.f1240o[0].setTextColor(getResources().getColor(R.color.listtextcolor));
                this.f1240o[0].setBackgroundResource(R.color.selectedbackground);
            } else {
                this.f1239n[0].setBackgroundResource(R.color.gray);
                this.f1240o[0].setBackgroundResource(R.color.gray);
            }
            ((LinearLayout.LayoutParams) this.f1239n[0].getLayoutParams()).setMargins(5, i2, 10, i2);
            ((LinearLayout.LayoutParams) this.f1240o[0].getLayoutParams()).setMargins(10, i2, 5, i2);
            for (int i3 = 1; i3 < this.f1241p; i3++) {
                this.f1239n[i3] = (TextView) this.f1231f.inflate(R.layout.layout_wordcardlinetv, (ViewGroup) null);
                this.f1239n[i3].setOnClickListener(this.f1227b);
                this.f1237l.addView(this.f1239n[i3]);
                if (this.f1226a.m759c().m1385b()) {
                    this.f1239n[i3].setTextColor(getResources().getColor(R.color.listtextcolor));
                    this.f1239n[i3].setBackgroundResource(R.color.selectedbackground);
                } else {
                    this.f1239n[i3].setBackgroundResource(R.color.gray);
                }
                this.f1240o[i3] = (TextView) this.f1231f.inflate(R.layout.layout_wordcardlinetv, (ViewGroup) null);
                this.f1240o[i3].setOnClickListener(this.f1228c);
                this.f1238m.addView(this.f1240o[i3]);
                if (this.f1226a.m759c().m1385b()) {
                    this.f1240o[i3].setTextColor(getResources().getColor(R.color.listtextcolor));
                    this.f1240o[i3].setBackgroundResource(R.color.selectedbackground);
                } else {
                    this.f1240o[i3].setBackgroundResource(R.color.gray);
                }
                ((LinearLayout.LayoutParams) this.f1239n[i3].getLayoutParams()).setMargins(5, i2, 10, i2);
                ((LinearLayout.LayoutParams) this.f1240o[i3].getLayoutParams()).setMargins(10, i2, 5, i2);
            }
            m1106b();
        }
    }

    /* JADX INFO: renamed from: a */
    private String[] m1104a(int i) {
        String strSubstring;
        String str;
        String strSubstring2;
        String str2;
        int iLastIndexOf;
        int iIndexOf;
        int iIndexOf2;
        String strTrim = new String(this.f1244s.m1314e(i)).toLowerCase().trim();
        String str3 = new String(this.f1244s.m1316f(i));
        int iIndexOf3 = str3.indexOf("<hr>");
        if (iIndexOf3 > 0) {
            str3 = str3.substring(0, iIndexOf3);
        }
        if (!str3.startsWith("英[") || (iIndexOf2 = str3.indexOf("]") + 1) <= 0) {
            strSubstring = str3;
            str = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring3 = str3.substring(0, iIndexOf2);
            strSubstring = str3.substring(iIndexOf2);
            str = strSubstring3;
        }
        if (!strSubstring.startsWith("美[") || (iIndexOf = strSubstring.indexOf("]") + 1) <= 0) {
            strSubstring2 = strSubstring;
            str2 = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring4 = strSubstring.substring(0, iIndexOf);
            strSubstring2 = strSubstring.substring(iIndexOf);
            str2 = strSubstring4;
        }
        if (strSubstring2.endsWith("】") && (iLastIndexOf = strSubstring2.lastIndexOf("【")) > 0) {
            strSubstring2 = strSubstring2.substring(0, iLastIndexOf);
        }
        int length = strSubstring2.length() - 1;
        if (strSubstring2.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
            strSubstring2 = strSubstring2.substring(0, length);
        }
        return new String[]{strTrim, String.valueOf(str) + str2, strSubstring2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1106b() {
        this.f1229d = this.f1243r.size();
        if (this.f1229d <= 0) {
            Toast.makeText(this.f1230e, "恭喜您，完成今天的目标了！", 0).show();
            finish();
            return;
        }
        this.f1224B = null;
        this.f1242q.clear();
        if (this.f1241p < this.f1229d) {
            this.f1229d = this.f1241p;
        }
        this.f1250y += this.f1229d;
        if (this.f1248w) {
            this.f1234i.setText("汉英连线-");
        } else {
            this.f1234i.setText("英汉连线-");
        }
        this.f1234i.append(String.valueOf(this.f1250y));
        this.f1234i.append(FilePathGenerator.ANDROID_DIR_SEP);
        this.f1234i.append(String.valueOf(this.f1249x));
        ArrayList arrayList = new ArrayList(this.f1229d);
        for (int i = 0; i < this.f1241p; i++) {
            this.f1239n[i].setText(ConstantsUI.PREF_FILE_PATH);
            this.f1239n[i].setVisibility(8);
            this.f1239n[i].setClickable(false);
            if (this.f1226a.m759c().m1385b()) {
                this.f1239n[i].setBackgroundResource(R.color.selectedbackground);
            } else {
                this.f1239n[i].setBackgroundResource(R.color.gray);
            }
            this.f1240o[i].setText(ConstantsUI.PREF_FILE_PATH);
            this.f1240o[i].setVisibility(8);
            this.f1240o[i].setClickable(false);
            if (this.f1226a.m759c().m1385b()) {
                this.f1240o[i].setBackgroundResource(R.color.selectedbackground);
            } else {
                this.f1240o[i].setBackgroundResource(R.color.gray);
            }
            if (i < this.f1229d) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        for (int i2 = 0; i2 < this.f1229d; i2++) {
            this.f1239n[i2].setVisibility(0);
            this.f1239n[i2].setClickable(true);
            this.f1240o[i2].setVisibility(0);
            this.f1240o[i2].setClickable(true);
            C0556am c0556am = (C0556am) this.f1243r.get(0);
            this.f1243r.remove(0);
            c0556am.word_pos = this.f1226a.m760d().m1308c(c0556am.wc_word.getBytes());
            String[] strArrM1104a = m1104a(c0556am.word_pos);
            String str = strArrM1104a[this.f1248w ? (char) 2 : (char) 0];
            String str2 = strArrM1104a[this.f1248w ? (char) 0 : (char) 2];
            int iNextInt = this.f1225C.nextInt(arrayList.size());
            int iIntValue = ((Integer) arrayList.get(iNextInt)).intValue();
            arrayList.remove(iNextInt);
            this.f1239n[i2].setTag(c0556am);
            this.f1239n[i2].setText(str);
            this.f1240o[iIntValue].setText(str2);
            this.f1242q.put(str, str2);
        }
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
        if (MyApplication.f617n.gu_id <= 0) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.f1246u = intent.getIntExtra("type_fanwei", 0);
        this.f1247v = intent.getIntExtra("type_paixu", 0);
        this.f1248w = intent.getBooleanExtra("type", false);
        this.f1226a = (MyApplication) getApplication();
        this.f1230e = this;
        this.f1231f = LayoutInflater.from(this.f1230e);
        this.f1244s = this.f1226a.m760d();
        this.f1245t = new C0235l(this.f1230e);
        this.f1243r = this.f1245t.m850d(MyApplication.f617n.gu_id, this.f1246u);
        this.f1249x = this.f1243r.size();
        if (this.f1249x < 2) {
            Toast.makeText(this.f1230e, "少于两道题无法使用", 0).show();
            finish();
            return;
        }
        switch (this.f1247v) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int size = this.f1243r.size() - 1; size >= 0; size--) {
                    arrayList.add(this.f1243r.get(size));
                }
                this.f1243r = arrayList;
                break;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                Random random = new Random();
                while (this.f1243r.size() > 0) {
                    int iNextInt = random.nextInt(this.f1243r.size());
                    arrayList2.add(this.f1243r.get(iNextInt));
                    this.f1243r.remove(iNextInt);
                }
                this.f1243r = arrayList2;
                break;
        }
        setContentView(R.layout.activity_wordcardline);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1232g = (LinearLayout) findViewById(R.id.background);
        this.f1232g.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1233h = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1233h.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1234i = (TextView) findViewById(R.id.titlebar_center);
        this.f1234i.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1234i.setVisibility(0);
        this.f1235j = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1235j.setVisibility(0);
        this.f1235j.setOnClickListener(this);
        this.f1236k = (Button) findViewById(R.id.titlebar_right);
        this.f1236k.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1236k.setVisibility(8);
        this.f1236k.setOnClickListener(this);
        this.f1237l = (LinearLayout) findViewById(R.id.LinearLayout1);
        this.f1238m = (LinearLayout) findViewById(R.id.LinearLayout2);
        if (this.f1248w) {
            this.f1234i.setText("汉英连线");
            ((LinearLayout.LayoutParams) this.f1237l.getLayoutParams()).weight = 1.0f;
            ((LinearLayout.LayoutParams) this.f1238m.getLayoutParams()).weight = 2.0f;
        } else {
            this.f1234i.setText("英汉连线");
            ((LinearLayout.LayoutParams) this.f1237l.getLayoutParams()).weight = 2.0f;
            ((LinearLayout.LayoutParams) this.f1238m.getLayoutParams()).weight = 1.0f;
        }
        this.f1237l.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0340dp(this));
        TextView textView = (TextView) findViewById(R.id.TextView1);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0341dq(this, textView));
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
