package com.ghosun.dict.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0556am;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class WordCardSelectActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private int f1314A;

    /* JADX INFO: renamed from: B */
    private boolean f1315B;

    /* JADX INFO: renamed from: C */
    String f1316C;

    /* JADX INFO: renamed from: a */
    public MyApplication f1317a;

    /* JADX INFO: renamed from: c */
    int f1319c;

    /* JADX INFO: renamed from: d */
    C0556am f1320d;

    /* JADX INFO: renamed from: e */
    String f1321e;

    /* JADX INFO: renamed from: g */
    private Context f1323g;

    /* JADX INFO: renamed from: h */
    private LinearLayout f1324h;

    /* JADX INFO: renamed from: i */
    private RelativeLayout f1325i;

    /* JADX INFO: renamed from: j */
    private TextView f1326j;

    /* JADX INFO: renamed from: k */
    private ImageButton f1327k;

    /* JADX INFO: renamed from: l */
    private Button f1328l;

    /* JADX INFO: renamed from: m */
    private TextView f1329m;

    /* JADX INFO: renamed from: n */
    private TextView f1330n;

    /* JADX INFO: renamed from: o */
    private ImageButton f1331o;

    /* JADX INFO: renamed from: p */
    private ImageButton f1332p;

    /* JADX INFO: renamed from: q */
    private ImageButton f1333q;

    /* JADX INFO: renamed from: r */
    private ProgressBar f1334r;

    /* JADX INFO: renamed from: s */
    private TextView f1335s;

    /* JADX INFO: renamed from: t */
    private List f1336t;

    /* JADX INFO: renamed from: u */
    private C0476a f1337u;

    /* JADX INFO: renamed from: v */
    private C0495b f1338v;

    /* JADX INFO: renamed from: w */
    C0235l f1339w;

    /* JADX INFO: renamed from: z */
    private int f1342z;

    /* JADX INFO: renamed from: x */
    private Random f1340x = new Random();

    /* JADX INFO: renamed from: y */
    private TextView[] f1341y = new TextView[4];

    /* JADX INFO: renamed from: b */
    View.OnClickListener f1318b = new ViewOnClickListenerC0354ec(this);

    /* JADX INFO: renamed from: f */
    MediaPlayer f1322f = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1133a(int i) {
        if (i >= this.f1336t.size()) {
            Toast.makeText(this.f1323g, "恭喜您，完成今天的目标了！", 0).show();
            finish();
            return;
        }
        this.f1319c = i;
        this.f1320d = (C0556am) this.f1336t.get(i);
        this.f1320d.word_pos = this.f1317a.m760d().m1308c(this.f1320d.wc_word.getBytes());
        String[] strArrM1137b = m1137b(this.f1320d.word_pos);
        this.f1321e = strArrM1137b[0];
        this.f1329m.setText(this.f1321e);
        this.f1330n.setText(strArrM1137b[1]);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(Integer.valueOf(this.f1319c));
        while (arrayList.size() < 4) {
            int iNextInt = this.f1340x.nextInt(this.f1336t.size());
            if (!arrayList.contains(Integer.valueOf(iNextInt))) {
                arrayList.add(Integer.valueOf(iNextInt));
            }
        }
        for (int i2 = 0; i2 < this.f1341y.length; i2++) {
            int iNextInt2 = this.f1340x.nextInt(arrayList.size());
            int iIntValue = ((Integer) arrayList.get(iNextInt2)).intValue();
            arrayList.remove(iNextInt2);
            String[] strArrM1137b2 = m1137b(((C0556am) this.f1336t.get(iIntValue)).word_pos);
            this.f1341y[i2].setText(strArrM1137b2[2].lastIndexOf(SpecilApiUtil.LINE_SEP) == strArrM1137b2[2].length() + (-1) ? strArrM1137b2[2].substring(0, strArrM1137b2[2].length() - 1) : strArrM1137b2[2]);
            this.f1341y[i2].setTag(Boolean.valueOf(iIntValue == this.f1319c));
        }
        this.f1335s.setText(String.valueOf(i + 1) + FilePathGenerator.ANDROID_DIR_SEP + this.f1336t.size());
        this.f1334r.setProgress(i);
        m1135a(this.f1321e);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m1135a(String str) {
        if (str != null) {
            String lowerCase = str.substring(0, 1).toLowerCase();
            String str2 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
            try {
                this.f1316C = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                this.f1316C = ConstantsUI.PREF_FILE_PATH;
            }
            if (C0204e.m666a(this.f1316C)) {
                Toast.makeText(getBaseContext(), "未知错误", 0).show();
            } else {
                boolean zExists = new File(this.f1316C).exists();
                if (!zExists) {
                    str2 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + str + ".mp3";
                    try {
                        this.f1316C = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str2.getBytes());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f1316C = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1316C)) {
                        Toast.makeText(getBaseContext(), "未知错误", 0).show();
                    } else {
                        zExists = new File(this.f1316C).exists();
                    }
                }
                if (zExists) {
                    if (this.f1322f == null) {
                        this.f1322f = new MediaPlayer();
                    } else {
                        this.f1322f.reset();
                    }
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f1316C);
                        this.f1322f.setDataSource(fileInputStream.getFD());
                        fileInputStream.close();
                        this.f1322f.prepare();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    this.f1322f.start();
                } else if (C0217a.m728a(this.f1323g)) {
                    AsyncTaskC0355ed asyncTaskC0355ed = new AsyncTaskC0355ed(this, this.f1323g, false);
                    asyncTaskC0355ed.f560d = false;
                    asyncTaskC0355ed.f561e = false;
                    asyncTaskC0355ed.f562f = true;
                    asyncTaskC0355ed.f567k = this.f1316C;
                    asyncTaskC0355ed.f565i = str2;
                    asyncTaskC0355ed.m710a();
                } else {
                    Toast.makeText(getBaseContext(), "无法连接到语音服务器.", 0).show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private String[] m1137b(int i) {
        String strSubstring;
        String str;
        int iLastIndexOf;
        int iIndexOf;
        int iIndexOf2;
        String str2 = new String(this.f1337u.m1314e(i));
        String str3 = new String(this.f1337u.m1316f(i));
        String strSubstring2 = ConstantsUI.PREF_FILE_PATH;
        if (str3.startsWith("英[") && (iIndexOf2 = str3.indexOf("]") + 1) > 0) {
            strSubstring2 = str3.substring(0, iIndexOf2);
            str3 = str3.substring(iIndexOf2);
        }
        if (!str3.startsWith("美[") || (iIndexOf = str3.indexOf("]") + 1) <= 0) {
            strSubstring = str3;
            str = ConstantsUI.PREF_FILE_PATH;
        } else {
            String strSubstring3 = str3.substring(0, iIndexOf);
            strSubstring = str3.substring(iIndexOf);
            str = strSubstring3;
        }
        if (strSubstring.endsWith("】") && (iLastIndexOf = strSubstring.lastIndexOf("【")) > 0) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        int length = strSubstring.length() - 1;
        if (strSubstring.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
            strSubstring = strSubstring.substring(0, length);
        }
        return new String[]{str2, String.valueOf(strSubstring2) + str, strSubstring};
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                m1135a(this.f1321e);
                break;
            case R.id.button2 /* 2131099741 */:
                Intent intent = new Intent(this.f1323g, (Class<?>) WordMeaning.class);
                intent.putExtra("wordId", this.f1320d.word_pos);
                intent.putExtra("insertIntoDao", false);
                intent.putExtra("meaningType", 5);
                startActivity(intent);
                break;
            case R.id.button3 /* 2131099743 */:
                Intent intent2 = new Intent(this.f1323g, (Class<?>) WordNoteActivity.class);
                intent2.putExtra("wordId", this.f1320d.word_pos + 1);
                intent2.putExtra("word", this.f1321e);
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
        this.f1342z = intent.getIntExtra("type_fanwei", 0);
        this.f1314A = intent.getIntExtra("type_paixu", 0);
        this.f1315B = intent.getBooleanExtra("type", false);
        this.f1317a = (MyApplication) getApplication();
        this.f1323g = this;
        this.f1339w = new C0235l(this.f1323g);
        this.f1336t = this.f1339w.m850d(MyApplication.f617n.gu_id, this.f1342z);
        if (this.f1336t.size() < 4) {
            Toast.makeText(this.f1323g, "少于四道题无法使用", 0).show();
            finish();
            return;
        }
        switch (this.f1314A) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int size = this.f1336t.size() - 1; size >= 0; size--) {
                    arrayList.add(this.f1336t.get(size));
                }
                this.f1336t = arrayList;
                break;
            case 2:
                ArrayList arrayList2 = new ArrayList();
                Random random = new Random();
                while (this.f1336t.size() > 0) {
                    int iNextInt = random.nextInt(this.f1336t.size());
                    arrayList2.add(this.f1336t.get(iNextInt));
                    this.f1336t.remove(iNextInt);
                }
                this.f1336t = arrayList2;
                break;
        }
        this.f1337u = this.f1317a.m760d();
        this.f1338v = this.f1317a.m761e();
        setContentView(R.layout.activity_wordcardselect);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1324h = (LinearLayout) findViewById(R.id.background);
        this.f1324h.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1325i = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1325i.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1326j = (TextView) findViewById(R.id.titlebar_center);
        this.f1326j.setText("汉译单选");
        this.f1326j.setVisibility(0);
        this.f1327k = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1327k.setVisibility(0);
        this.f1327k.setOnClickListener(this);
        this.f1328l = (Button) findViewById(R.id.titlebar_right);
        this.f1328l.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1328l.setVisibility(8);
        this.f1328l.setOnClickListener(this);
        this.f1329m = (TextView) findViewById(R.id.textView1);
        this.f1330n = (TextView) findViewById(R.id.textView2);
        this.f1331o = (ImageButton) findViewById(R.id.button1);
        this.f1331o.setOnClickListener(this);
        this.f1332p = (ImageButton) findViewById(R.id.button2);
        this.f1332p.setOnClickListener(this);
        this.f1333q = (ImageButton) findViewById(R.id.button3);
        this.f1333q.setOnClickListener(this);
        this.f1341y[0] = (TextView) findViewById(R.id.TextViewa);
        this.f1341y[1] = (TextView) findViewById(R.id.TextViewb);
        this.f1341y[2] = (TextView) findViewById(R.id.TextViewc);
        this.f1341y[3] = (TextView) findViewById(R.id.TextViewd);
        for (int i = 0; i < this.f1341y.length; i++) {
            this.f1341y[i].setOnClickListener(this.f1318b);
        }
        this.f1334r = (ProgressBar) findViewById(R.id.progressBar1);
        this.f1335s = (TextView) findViewById(R.id.TextView3);
        this.f1334r.setMax(this.f1336t.size() - 1);
        m1133a(0);
        if (myApplication.m759c().m1385b()) {
            for (int i2 = 0; i2 < this.f1341y.length; i2++) {
                this.f1329m.setTextColor(getResources().getColor(R.color.listtextcolor));
                this.f1341y[i2].setBackgroundResource(R.color.selectedbackground);
                this.f1341y[i2].setTextColor(getResources().getColor(R.color.listtextcolor));
            }
        }
    }
}
