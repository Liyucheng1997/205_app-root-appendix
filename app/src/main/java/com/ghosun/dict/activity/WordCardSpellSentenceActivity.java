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
import com.ghosun.dict.p025b.C0472z;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0492p;
import com.ghosun.dict.p031f.C0551ah;
import com.ghosun.dict.p031f.C0556am;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordCardSpellSentenceActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: D */
    int f1346D;

    /* JADX INFO: renamed from: a */
    public MyApplication f1351a;

    /* JADX INFO: renamed from: c */
    int f1353c;

    /* JADX INFO: renamed from: d */
    String f1354d;

    /* JADX INFO: renamed from: e */
    String f1355e;

    /* JADX INFO: renamed from: g */
    Context f1357g;

    /* JADX INFO: renamed from: h */
    private LayoutInflater f1358h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f1359i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f1360j;

    /* JADX INFO: renamed from: k */
    private TextView f1361k;

    /* JADX INFO: renamed from: l */
    private ImageButton f1362l;

    /* JADX INFO: renamed from: m */
    private Button f1363m;

    /* JADX INFO: renamed from: n */
    TextView f1364n;

    /* JADX INFO: renamed from: o */
    private TextView f1365o;

    /* JADX INFO: renamed from: p */
    RelativeLayout f1366p;

    /* JADX INFO: renamed from: q */
    Button f1367q;

    /* JADX INFO: renamed from: r */
    Button f1368r;

    /* JADX INFO: renamed from: s */
    Button f1369s;

    /* JADX INFO: renamed from: t */
    private List f1370t;

    /* JADX INFO: renamed from: u */
    private C0476a f1371u;

    /* JADX INFO: renamed from: v */
    private C0492p f1372v;

    /* JADX INFO: renamed from: w */
    private C0235l f1373w;

    /* JADX INFO: renamed from: x */
    private int f1374x;

    /* JADX INFO: renamed from: y */
    private int f1375y;

    /* JADX INFO: renamed from: z */
    private boolean f1376z;

    /* JADX INFO: renamed from: A */
    private int f1343A = 0;

    /* JADX INFO: renamed from: B */
    List f1344B = new java.util.ArrayList();

    /* JADX INFO: renamed from: C */
    List f1345C = new java.util.ArrayList();

    /* JADX INFO: renamed from: b */
    View.OnClickListener f1352b = new ViewOnClickListenerC0356ee(this);

    /* JADX INFO: renamed from: E */
    int f1347E = 0;

    /* JADX INFO: renamed from: F */
    private int f1348F = 0;

    /* JADX INFO: renamed from: G */
    private int f1349G = 0;

    /* JADX INFO: renamed from: H */
    Map f1350H = new java.util.HashMap();

    /* JADX INFO: renamed from: f */
    Random f1356f = new Random();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5  */
    /* JADX INFO: renamed from: a */
    public void m1139a(int i) {
        int i2 = 0;
        this.f1353c++;
        if (this.f1353c >= this.f1370t.size()) {
            Toast.makeText(this.f1357g, "恭喜您，完成今天的目标了！", 0).show();
            finish();
            return;
        }
        this.f1353c = i;
        C0556am c0556am = (C0556am) this.f1370t.get(this.f1353c);
        c0556am.word_pos = this.f1351a.m760d().m1308c(c0556am.wc_word.getBytes());
        byte[] bArrM1314e = this.f1371u.m1314e(c0556am.word_pos);
        if (bArrM1314e == null) {
            m1139a(this.f1353c + 1);
            return;
        }
        if (this.f1372v == null) {
            m1139a(this.f1353c + 1);
            return;
        }
        int iA = this.f1372v.m1338a(bArrM1314e);
        if (iA == -1) {
            m1139a(this.f1353c + 1);
            return;
        }
        boolean z = true;
        C0551ah c0551ah = null;
        int i3 = iA;
        while (true) {
            try {
                String strReplaceAll = new String(this.f1372v.m1346c(i3), "utf-8").replaceAll("\r", "</br>");
                C0472z c0472z = new C0472z();
                try {
                    c0472z.m1285a(strReplaceAll);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (c0472z.f1913c == null || c0472z.f1913c.size() <= 0) {
                    m1139a(this.f1353c + 1);
                    return;
                }
                c0551ah = (C0551ah) c0472z.f1913c.get(this.f1356f.nextInt(c0472z.f1913c.size()));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
            int i4 = z ? i3 + 1 : i3 - 1;
            if (!this.f1372v.m1340a(i4, bArrM1314e)) {
                if (!z) {
                    break;
                }
                int i5 = iA - 1;
                if (!this.f1372v.m1340a(i5, bArrM1314e)) {
                    break;
                }
                z = false;
                i3 = i5;
            } else {
                i3 = i4;
            }
        }
        this.f1354d = new String(bArrM1314e);
        this.f1361k.setText(this.f1354d);
        this.f1361k.append("-");
        this.f1361k.append(String.valueOf(this.f1353c + 1));
        this.f1361k.append(FilePathGenerator.ANDROID_DIR_SEP);
        this.f1361k.append(String.valueOf(this.f1343A));
        this.f1348F = 0;
        this.f1349G = 0;
        this.f1344B.clear();
        this.f1350H.clear();
        int childCount = this.f1366p.getChildCount() - 1;
        for (int i6 = 0; i6 < childCount; i6++) {
            this.f1366p.removeViewAt(0);
        }
        this.f1364n.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1355e = c0551ah.f2188e;
        c0551ah.f2188e = c0551ah.f2188e.toLowerCase().trim();
        this.f1365o.setText(c0551ah.f2187c);
        HashSet<String> hashSet = new HashSet();
        int length = c0551ah.f2188e.length() - 1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 <= length) {
            char cCharAt = c0551ah.f2188e.charAt(i7);
            if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '\'')) {
                if (i9 == i7) {
                    i9 = i7 + 1;
                } else {
                    String strSubstring = c0551ah.f2188e.substring(i9, i7);
                    this.f1350H.put(Integer.valueOf(i8), strSubstring);
                    hashSet.add(strSubstring);
                    i8++;
                    i9 = i7 + 1;
                }
            } else if (i7 == length) {
                i7++;
                if (i9 == i7) {
                    i9 = i7 + 1;
                } else {
                    String strSubstring2 = c0551ah.f2188e.substring(i9, i7);
                    this.f1350H.put(Integer.valueOf(i8), strSubstring2);
                    hashSet.add(strSubstring2);
                    i8++;
                    i9 = i7 + 1;
                }
            }
            i7++;
        }
        for (String str : hashSet) {
            Button button = (Button) this.f1358h.inflate(R.layout.layout_wordcardspellsentencebtn, (ViewGroup) null);
            button.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0358eg(this, button));
            button.setText(str);
            button.setBackgroundResource(this.f1351a.m759c().f2041d);
            button.setOnClickListener(this.f1352b);
            this.f1366p.addView(button, i2);
            i2++;
        }
        this.f1368r.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0359eh(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1140a(Button button) {
        int width = button.getWidth();
        int height = button.getHeight();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) button.getLayoutParams();
        if (this.f1346D < this.f1348F + width + this.f1347E) {
            this.f1348F = 0;
            this.f1349G = height + this.f1349G + this.f1347E;
        }
        layoutParams.leftMargin = this.f1348F + this.f1347E;
        layoutParams.topMargin = this.f1349G;
        button.setLayoutParams(layoutParams);
        this.f1348F = layoutParams.leftMargin + width;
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
        this.f1374x = intent.getIntExtra("type_fanwei", 0);
        this.f1375y = intent.getIntExtra("type_paixu", 0);
        this.f1376z = intent.getBooleanExtra("type", false);
        this.f1351a = (MyApplication) getApplication();
        this.f1357g = this;
        this.f1358h = LayoutInflater.from(this.f1357g);
        this.f1371u = this.f1351a.m760d();
        this.f1372v = this.f1351a.m773q();
        this.f1373w = new C0235l(this.f1357g);
        this.f1370t = this.f1373w.m850d(MyApplication.f617n.gu_id, this.f1374x);
        this.f1343A = this.f1370t.size();
        if (this.f1343A < 1) {
            Toast.makeText(this.f1357g, "少于一道题无法使用", 0).show();
            finish();
            return;
        }
        switch (this.f1375y) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int size = this.f1370t.size() - 1; size >= 0; size--) {
                    arrayList.add(this.f1370t.get(size));
                }
                this.f1370t = arrayList;
                break;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                Random random = new Random();
                while (this.f1370t.size() > 0) {
                    int iNextInt = random.nextInt(this.f1370t.size());
                    arrayList2.add(this.f1370t.get(iNextInt));
                    this.f1370t.remove(iNextInt);
                }
                this.f1370t = arrayList2;
                break;
        }
        setContentView(R.layout.activity_wordcardspellsentence);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1359i = (LinearLayout) findViewById(R.id.background);
        this.f1359i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1360j = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1360j.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1361k = (TextView) findViewById(R.id.titlebar_center);
        this.f1361k.setText("单词背句");
        this.f1361k.setVisibility(0);
        this.f1362l = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1362l.setVisibility(0);
        this.f1362l.setOnClickListener(this);
        this.f1363m = (Button) findViewById(R.id.titlebar_right);
        this.f1363m.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1363m.setVisibility(8);
        this.f1363m.setOnClickListener(this);
        this.f1364n = (TextView) findViewById(R.id.TextView1);
        this.f1365o = (TextView) findViewById(R.id.TextView2);
        this.f1366p = (RelativeLayout) findViewById(R.id.RelativeLayout);
        this.f1367q = (Button) findViewById(R.id.Button1);
        this.f1367q.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1367q.setOnClickListener(this.f1352b);
        this.f1368r = (Button) findViewById(R.id.Button2);
        this.f1368r.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1368r.setOnClickListener(this.f1352b);
        this.f1369s = (Button) findViewById(R.id.Button3);
        this.f1369s.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1369s.setOnClickListener(this.f1352b);
        this.f1366p.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0357ef(this));
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
