package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p014a.C0206a;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p030e.C0517ak;
import com.ghosun.dict.p031f.C0556am;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordCardSpellWordActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    C0235l f1377A;

    /* JADX INFO: renamed from: B */
    private int f1378B;

    /* JADX INFO: renamed from: C */
    private int f1379C;

    /* JADX INFO: renamed from: D */
    private boolean f1380D;

    /* JADX INFO: renamed from: F */
    String f1382F;

    /* JADX INFO: renamed from: a */
    public MyApplication f1383a;

    /* JADX INFO: renamed from: c */
    int f1385c;

    /* JADX INFO: renamed from: d */
    C0556am f1386d;

    /* JADX INFO: renamed from: e */
    String f1387e;

    /* JADX INFO: renamed from: g */
    Context f1389g;

    /* JADX INFO: renamed from: h */
    private LayoutInflater f1390h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f1391i;

    /* JADX INFO: renamed from: j */
    private RelativeLayout f1392j;

    /* JADX INFO: renamed from: k */
    private TextView f1393k;

    /* JADX INFO: renamed from: l */
    private ImageButton f1394l;

    /* JADX INFO: renamed from: m */
    private Button f1395m;

    /* JADX INFO: renamed from: n */
    private TextView f1396n;

    /* JADX INFO: renamed from: o */
    TextView f1397o;

    /* JADX INFO: renamed from: p */
    TextView f1398p;

    /* JADX INFO: renamed from: q */
    Button f1399q;

    /* JADX INFO: renamed from: r */
    Button f1400r;

    /* JADX INFO: renamed from: s */
    private Button f1401s;

    /* JADX INFO: renamed from: t */
    private GridView f1402t;

    /* JADX INFO: renamed from: u */
    private C0206a f1403u;

    /* JADX INFO: renamed from: v */
    private ImageButton f1404v;

    /* JADX INFO: renamed from: w */
    private ImageButton f1405w;

    /* JADX INFO: renamed from: x */
    private ImageButton f1406x;

    /* JADX INFO: renamed from: y */
    private List f1407y;

    /* JADX INFO: renamed from: z */
    private C0476a f1408z;

    /* JADX INFO: renamed from: E */
    private int f1381E = 0;

    /* JADX INFO: renamed from: b */
    public final View.OnClickListener f1384b = new ViewOnClickListenerC0360ei(this);

    /* JADX INFO: renamed from: f */
    MediaPlayer f1388f = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1154a(int i) {
        if (i >= this.f1407y.size()) {
            Toast.makeText(this.f1389g, "恭喜您，完成今天的目标了！", 0).show();
            finish();
            return;
        }
        this.f1397o.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1385c = i;
        this.f1386d = (C0556am) this.f1407y.get(i);
        this.f1386d.word_pos = this.f1383a.m760d().m1308c(this.f1386d.wc_word.getBytes());
        String[] strArrM1158b = m1158b(this.f1386d.word_pos);
        this.f1387e = strArrM1158b[0];
        this.f1393k.setText("听写单词-");
        this.f1393k.append(String.valueOf(this.f1385c + 1));
        this.f1393k.append(FilePathGenerator.ANDROID_DIR_SEP);
        this.f1393k.append(String.valueOf(this.f1381E));
        this.f1396n.setText(strArrM1158b[1]);
        this.f1398p.setText("点击获取翻译");
        this.f1398p.setTag(strArrM1158b[2]);
        this.f1403u.m672a();
        HashSet hashSet = new HashSet();
        hashSet.add("a");
        hashSet.add("e");
        hashSet.add("i");
        hashSet.add("o");
        hashSet.add("u");
        for (int i2 = 0; i2 < this.f1387e.length(); i2++) {
            hashSet.add(String.valueOf(this.f1387e.charAt(i2)));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.f1403u.m674a((String) it.next());
        }
        this.f1403u.notifyDataSetChanged();
        m1156a(this.f1387e);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m1156a(String str) {
        if (str != null) {
            String lowerCase = str.substring(0, 1).toLowerCase();
            String str2 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
            try {
                this.f1382F = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                this.f1382F = ConstantsUI.PREF_FILE_PATH;
            }
            if (C0204e.m666a(this.f1382F)) {
                Toast.makeText(getBaseContext(), "未知错误", 0).show();
            } else {
                boolean zExists = new File(this.f1382F).exists();
                if (!zExists) {
                    str2 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
                    try {
                        this.f1382F = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f1382F = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1382F)) {
                        Toast.makeText(getBaseContext(), "未知错误", 0).show();
                    } else {
                        zExists = new File(this.f1382F).exists();
                    }
                }
                if (zExists) {
                    if (this.f1388f == null) {
                        this.f1388f = new MediaPlayer();
                    } else {
                        this.f1388f.reset();
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f1382F);
                        this.f1388f.setDataSource(fileInputStream.getFD());
                        fileInputStream.close();
                        this.f1388f.prepare();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    this.f1388f.start();
                } else if (C0217a.m728a(this.f1389g)) {
                    AsyncTaskC0362ek asyncTaskC0362ek = new AsyncTaskC0362ek(this, this.f1389g, false);
                    asyncTaskC0362ek.f560d = false;
                    asyncTaskC0362ek.f561e = false;
                    asyncTaskC0362ek.f562f = true;
                    asyncTaskC0362ek.f567k = this.f1382F;
                    asyncTaskC0362ek.f565i = str2;
                    asyncTaskC0362ek.m710a();
                } else {
                    Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String[] m1158b(int i) {
        String strSubstring;
        String str;
        int iIndexOf;
        int iIndexOf2;
        String strTrim = new String(this.f1408z.m1314e(i)).toLowerCase().trim();
        String str2 = new String(this.f1408z.m1316f(i));
        String strSubstring2 = ConstantsUI.PREF_FILE_PATH;
        if (str2.startsWith("英[") && (iIndexOf2 = str2.indexOf("]") + 1) > 0) {
            strSubstring2 = str2.substring(0, iIndexOf2);
            str2 = str2.substring(iIndexOf2);
        }
        if (!str2.startsWith("美[") || (iIndexOf = str2.indexOf("]") + 1) <= 0) {
            strSubstring = str2;
            str = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring3 = str2.substring(0, iIndexOf);
            strSubstring = str2.substring(iIndexOf);
            str = strSubstring3;
        }
        int length = strSubstring.length() - 1;
        if (strSubstring.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
            strSubstring = strSubstring.substring(0, length);
        }
        return new String[]{strTrim, String.valueOf(strSubstring2) + str, strSubstring};
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.TextView3 /* 2131099791 */:
                TextView textView = (TextView) view;
                textView.setText((String) textView.getTag());
                break;
            case R.id.Button3 /* 2131099799 */:
                this.f1386d.today_ecount++;
                this.f1386d.e_count++;
                this.f1386d.t_count++;
                long jM660b = new C0201b().m660b();
                this.f1386d.rem_date = jM660b;
                this.f1386d.err_date = jM660b;
                this.f1386d.remember_times = 0;
                this.f1386d.next_date = (long) (jM660b + 4.32E7d);
                this.f1377A.m844b(this.f1386d);
                m1154a(this.f1385c + 1);
                break;
            case R.id.ImageButton1 /* 2131099801 */:
                m1156a(this.f1387e);
                break;
            case R.id.ImageButton2 /* 2131099802 */:
                Intent intent = new Intent(this.f1389g, (Class<?>) WordMeaning.class);
                intent.putExtra("wordId", this.f1386d.word_pos);
                intent.putExtra("insertIntoDao", false);
                intent.putExtra("meaningType", 5);
                startActivity(intent);
                break;
            case R.id.ImageButton3 /* 2131099803 */:
                Intent intent2 = new Intent(this.f1389g, (Class<?>) WordNoteActivity.class);
                intent2.putExtra("wordId", this.f1386d.word_pos + 1);
                intent2.putExtra("word", this.f1387e);
                startActivity(intent2);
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
        Intent intent = getIntent();
        this.f1378B = intent.getIntExtra("type_fanwei", 0);
        this.f1379C = intent.getIntExtra("type_paixu", 0);
        this.f1380D = intent.getBooleanExtra("type", false);
        this.f1383a = (MyApplication) getApplication();
        this.f1389g = this;
        this.f1390h = LayoutInflater.from(this.f1389g);
        this.f1408z = this.f1383a.m760d();
        this.f1377A = new C0235l(this.f1389g);
        this.f1407y = this.f1377A.m850d(MyApplication.f617n.gu_id, this.f1378B);
        this.f1381E = this.f1407y.size();
        if (this.f1381E < 1) {
            Toast.makeText(this.f1389g, "少于一道题无法使用", 0).show();
            finish();
            return;
        }
        switch (this.f1379C) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int size = this.f1407y.size() - 1; size >= 0; size--) {
                    arrayList.add(this.f1407y.get(size));
                }
                this.f1407y = arrayList;
                break;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                Random random = new Random();
                while (this.f1407y.size() > 0) {
                    int iNextInt = random.nextInt(this.f1407y.size());
                    arrayList2.add(this.f1407y.get(iNextInt));
                    this.f1407y.remove(iNextInt);
                }
                this.f1407y = arrayList2;
                break;
        }
        setContentView(R.layout.activity_wordcardspellword);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1391i = (LinearLayout) findViewById(R.id.background);
        this.f1391i.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1392j = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1392j.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1393k = (TextView) findViewById(R.id.titlebar_center);
        this.f1393k.setText("听写单词");
        this.f1393k.setVisibility(0);
        this.f1394l = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1394l.setVisibility(0);
        this.f1394l.setOnClickListener(this);
        this.f1395m = (Button) findViewById(R.id.titlebar_right);
        this.f1395m.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1395m.setVisibility(8);
        this.f1395m.setOnClickListener(this);
        this.f1396n = (TextView) findViewById(R.id.TextView1);
        this.f1397o = (TextView) findViewById(R.id.TextView2);
        this.f1398p = (TextView) findViewById(R.id.TextView3);
        this.f1398p.setOnClickListener(this);
        this.f1399q = (Button) findViewById(R.id.Button1);
        this.f1399q.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1399q.setOnClickListener(this.f1384b);
        this.f1400r = (Button) findViewById(R.id.Button2);
        this.f1400r.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1400r.setOnClickListener(this.f1384b);
        this.f1401s = (Button) findViewById(R.id.Button3);
        this.f1401s.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1401s.setOnClickListener(this);
        this.f1404v = (ImageButton) findViewById(R.id.ImageButton1);
        this.f1404v.setOnClickListener(this);
        this.f1405w = (ImageButton) findViewById(R.id.ImageButton2);
        this.f1405w.setOnClickListener(this);
        this.f1406x = (ImageButton) findViewById(R.id.ImageButton3);
        this.f1406x.setOnClickListener(this);
        this.f1402t = (GridView) findViewById(R.id.gridView1);
        this.f1403u = new C0206a(this, this.f1402t, C0517ak.class);
        this.f1402t.setAdapter((ListAdapter) this.f1403u);
        m1154a(0);
        if (myApplication.m759c().m1385b()) {
            this.f1397o.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f1396n.setTextColor(getResources().getColor(R.color.listtextcolor));
            this.f1398p.setBackgroundResource(R.color.selectedbackground);
            this.f1398p.setTextColor(getResources().getColor(R.color.listtextcolor));
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
