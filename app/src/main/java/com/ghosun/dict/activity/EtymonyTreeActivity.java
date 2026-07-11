package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AbsoluteLayout;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p027d.p028a.C0480d;
import com.ghosun.dict.p031f.C0559ap;
import com.ghosun.dict.p031f.C0571k;
import com.ghosun.dict.p031f.C0575o;
import com.ghosun.dict.p031f.C0576p;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class EtymonyTreeActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: j */
    private static int f728j = 250;

    /* JADX INFO: renamed from: k */
    private static int f729k = 90;

    /* JADX INFO: renamed from: l */
    private static int f730l = 30;

    /* JADX INFO: renamed from: a */
    public MyApplication f731a;

    /* JADX INFO: renamed from: b */
    Context f732b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f733c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f734d;

    /* JADX INFO: renamed from: e */
    private TextView f735e;

    /* JADX INFO: renamed from: f */
    private ImageButton f736f;

    /* JADX INFO: renamed from: g */
    private Button f737g;

    /* JADX INFO: renamed from: h */
    private ScrollView f738h;

    /* JADX INFO: renamed from: i */
    AbsoluteLayout f739i;

    /* JADX INFO: renamed from: m */
    int f740m;

    /* JADX INFO: renamed from: n */
    int f741n;

    /* JADX INFO: renamed from: o */
    C0559ap f742o;

    /* JADX INFO: renamed from: p */
    private int f743p;

    /* JADX INFO: renamed from: q */
    private int f744q;

    /* JADX INFO: renamed from: a */
    void m902a(C0559ap c0559ap) {
        if (c0559ap.typeId == 5) {
            return;
        }
        if (c0559ap.typeId != 4) {
            int i = c0559ap.typeId;
            return;
        }
        int iM1354a = this.f731a.m761e().m1354a(c0559ap.word.toLowerCase());
        if (iM1354a != -1) {
            this.f731a.m761e().m1357a(iM1354a);
            c0559ap.preWords = new ArrayList();
            int i2 = 0;
            while (true) {
                int i3 = i2;
                if (i3 >= C0495b.f1997q.size()) {
                    break;
                }
                C0559ap c0559ap2 = new C0559ap();
                C0575o c0575o = (C0575o) C0495b.f1997q.get(i3);
                if (c0575o.getEtymaId() > 10000) {
                    c0575o.setWord(this.f731a.m760d().m1314e(c0575o.getEtymaId() - 12589));
                    c0559ap2.typeId = 4;
                } else {
                    c0559ap2.typeId = c0575o.getType();
                }
                c0559ap2.word = new String(c0575o.getWord());
                c0559ap2.f0id = c0575o.getEtymaId();
                c0559ap.preWords.add(c0559ap2);
                i2 = i3 + 1;
            }
            for (C0559ap c0559ap3 : (Iterable<C0559ap>) (Object) c0559ap.preWords) {
                if (c0559ap3.typeId == 4) {
                    c0559ap3.f0id -= 12589;
                    m902a(c0559ap3);
                }
            }
            if (c0559ap.preWords.size() <= 0) {
                c0559ap.preWords = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m903b(C0559ap c0559ap) {
        String str;
        int iA;
        if (c0559ap.typeId != 4) {
            if (c0559ap.typeId != 5) {
                c0559ap.nextWords = new ArrayList();
                this.f731a.m761e().m1361b(c0559ap.getId());
                for (C0576p c0576p : (Iterable<C0576p>) (Object) C0495b.f1998r) {
                    int iM1308c = this.f731a.m760d().m1308c(c0576p.getWord());
                    if (iM1308c >= 0) {
                        C0559ap c0559ap2 = new C0559ap();
                        c0559ap2.typeId = 4;
                        c0559ap2.f0id = iM1308c;
                        c0559ap2.word = new String(c0576p.getWord());
                        c0559ap.nextWords.add(c0559ap2);
                        m903b(c0559ap2);
                    }
                }
                if (c0559ap.nextWords.size() <= 0) {
                    c0559ap.nextWords = null;
                    return;
                }
                return;
            }
            return;
        }
        C0480d c0480dM769m = this.f731a.m769m();
        if (c0480dM769m == null || (iA = c0480dM769m.m1338a(String.format("%06d", Integer.valueOf(c0559ap.f0id + 1)).getBytes())) == -1) {
            str = null;
        } else {
            str = new String(c0480dM769m.m1346c(iA));
            System.out.println(str);
        }
        if (str == null || str.length() <= 0) {
            return;
        }
        c0559ap.nextWords = new ArrayList();
        for (String str2 : str.split(",")) {
            int iIntValue = Integer.valueOf(str2).intValue();
            C0571k c0571kM1312d = this.f731a.m760d().m1312d(iIntValue - 1);
            if (c0571kM1312d != null && c0571kM1312d.level != 0) {
                C0559ap c0559ap3 = new C0559ap();
                c0559ap3.f0id = iIntValue - 1;
                c0559ap3.word = new String(c0571kM1312d.getWord());
                c0559ap3.typeId = 4;
                c0559ap.nextWords.add(c0559ap3);
                m903b(c0559ap3);
            }
        }
        if (c0559ap.nextWords.size() <= 0) {
            c0559ap.nextWords = null;
        }
    }

    /* JADX INFO: renamed from: c */
    void m904c(C0559ap c0559ap) {
        if (c0559ap.preWords == null || c0559ap.preWords.size() <= 0) {
            c0559ap.pCount = 0;
            return;
        }
        for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.preWords) {
            m904c(c0559ap2);
            if (c0559ap2.pCount == 0) {
                c0559ap.pCount++;
            } else {
                c0559ap.pCount = c0559ap2.pCount + c0559ap.pCount;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m905d(C0559ap c0559ap) {
        if (c0559ap.nextWords == null || c0559ap.nextWords.size() <= 0) {
            c0559ap.cCount = 0;
            return;
        }
        for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.nextWords) {
            m905d(c0559ap2);
            if (c0559ap2.cCount == 0) {
                c0559ap.cCount++;
            } else {
                c0559ap.cCount = c0559ap2.cCount + c0559ap.cCount;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m906e(C0559ap c0559ap) {
        if (c0559ap.preWords == null || c0559ap.preWords.size() <= 0) {
            c0559ap.pCount = 0;
            return;
        }
        int i = c0559ap.diffCount;
        Iterator it = c0559ap.preWords.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return;
            }
            C0559ap c0559ap2 = (C0559ap) it.next();
            c0559ap2.diffCount = i2;
            if (c0559ap2.preWords == null) {
                i = i2 + 1;
            } else {
                m906e(c0559ap2);
                if (c0559ap.preWords.size() <= 0) {
                    i = i2 + 1;
                } else if (c0559ap.preWords.size() == 1) {
                    i = ((C0559ap) c0559ap2.preWords.get(0)).diffCount + 1 + i2;
                } else {
                    i = (((C0559ap) c0559ap2.preWords.get(c0559ap2.preWords.size() - 1)).diffCount - ((C0559ap) c0559ap2.preWords.get(0)).diffCount) + 1 + i2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    void m907f(C0559ap c0559ap) {
        if (c0559ap.nextWords == null || c0559ap.nextWords.size() <= 0) {
            c0559ap.cCount = 0;
            return;
        }
        int i = c0559ap.diffCount;
        Iterator it = c0559ap.nextWords.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return;
            }
            C0559ap c0559ap2 = (C0559ap) it.next();
            c0559ap2.diffCount = i2;
            if (c0559ap2.nextWords == null) {
                i = i2 + 1;
            } else {
                m907f(c0559ap2);
                if (c0559ap.nextWords.size() <= 0) {
                    i = i2 + 1;
                } else if (c0559ap.nextWords.size() == 1) {
                    i = ((C0559ap) c0559ap2.nextWords.get(0)).diffCount + 1 + i2;
                } else {
                    i = (((C0559ap) c0559ap2.nextWords.get(c0559ap2.nextWords.size() - 1)).diffCount - ((C0559ap) c0559ap2.nextWords.get(0)).diffCount) + 1 + i2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m908g(C0559ap c0559ap) {
        if (c0559ap.preWords != null) {
            for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.preWords) {
                c0559ap2.deep = c0559ap.deep - 1;
                if (c0559ap2.deep < this.f740m) {
                    this.f740m = c0559ap2.deep;
                }
                m908g(c0559ap2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m909h(C0559ap c0559ap) {
        if (c0559ap.nextWords != null) {
            for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.nextWords) {
                c0559ap2.deep = c0559ap.deep + 1;
                if (c0559ap2.deep > this.f741n) {
                    this.f741n = c0559ap2.deep;
                }
                m909h(c0559ap2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    void m910i(C0559ap c0559ap) {
        if (c0559ap.preWords != null) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.preWords) {
                int i4 = ((c0559ap2.deep - this.f740m) * (f728j + f730l)) + 10;
                int i5 = (c0559ap2.diffCount * (f729k + 10)) + 10;
                int i6 = i2 == 0 ? i5 : i2;
                int i7 = i5 - i6;
                String str = c0559ap2.word;
                Button button = new Button(this.f732b);
                button.setPadding(0, 0, 0, 0);
                button.setId((c0559ap2.f0id * 10) + c0559ap2.typeId);
                button.setTextSize(0, 35.0f);
                button.setText(str);
                if (c0559ap2.typeId == 4) {
                    button.setBackgroundColor(Color.rgb(250, 219, 243));
                } else {
                    button.setBackgroundColor(Color.rgb(235, 235, 235));
                }
                button.setLayoutParams(new AbsoluteLayout.LayoutParams(f728j, f729k, i4, i5));
                this.f739i.addView(button);
                button.setOnClickListener(this);
                ImageView imageView = new ImageView(this.f732b);
                imageView.setBackgroundColor(Color.rgb(150, 150, 150));
                imageView.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, f728j + i4, (f729k / 2) + i5));
                this.f739i.addView(imageView);
                if (c0559ap2.preWords != null) {
                    ImageView imageView2 = new ImageView(this.f732b);
                    imageView2.setBackgroundColor(Color.rgb(150, 150, 150));
                    imageView2.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, i4 - (f730l / 2), i5 + (f729k / 2)));
                    this.f739i.addView(imageView2);
                }
                m910i(c0559ap2);
                i3 = i7;
                i2 = i6;
                i = i4;
            }
            ImageView imageView3 = new ImageView(this.f732b);
            imageView3.setBackgroundColor(Color.rgb(150, 150, 150));
            imageView3.setLayoutParams(new AbsoluteLayout.LayoutParams(1, i3, i + f728j + (f730l / 2), i2 + (f729k / 2)));
            this.f739i.addView(imageView3);
        }
    }

    /* JADX INFO: renamed from: j */
    void m911j(C0559ap c0559ap) {
        if (c0559ap.nextWords != null) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (C0559ap c0559ap2 : (Iterable<C0559ap>) (Object) c0559ap.nextWords) {
                int i4 = ((c0559ap2.deep - this.f740m) * (f728j + f730l)) + 10;
                int i5 = (c0559ap2.diffCount * (f729k + 10)) + 10;
                String str = c0559ap2.word;
                if (c0559ap2.word.length() > 18) {
                    str = String.valueOf(c0559ap2.word.substring(0, 15)) + "...";
                }
                Button button = new Button(this.f732b);
                button.setPadding(0, 0, 0, 0);
                button.setTextSize(0, 35.0f);
                button.setText(str);
                button.setId((c0559ap2.f0id * 10) + c0559ap2.typeId);
                if (c0559ap2.typeId == 4) {
                    button.setBackgroundColor(Color.rgb(250, 219, 243));
                } else {
                    button.setBackgroundColor(Color.rgb(235, 235, 235));
                }
                button.setLayoutParams(new AbsoluteLayout.LayoutParams(f728j, f729k, i4, i5));
                this.f739i.addView(button);
                button.setOnClickListener(this);
                int i6 = i2 == 0 ? i5 : i2;
                int i7 = i5 - i6;
                ImageView imageView = new ImageView(this.f732b);
                imageView.setBackgroundColor(Color.rgb(150, 150, 150));
                imageView.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, i4 - (f730l / 2), (f729k / 2) + i5));
                this.f739i.addView(imageView);
                if (c0559ap2.nextWords != null && c0559ap2.nextWords.size() > 0) {
                    ImageView imageView2 = new ImageView(this.f732b);
                    imageView2.setBackgroundColor(Color.rgb(150, 150, 150));
                    imageView2.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, f728j + i4, i5 + (f729k / 2)));
                    this.f739i.addView(imageView2);
                }
                m911j(c0559ap2);
                i3 = i7;
                i2 = i6;
                i = i4;
            }
            ImageView imageView3 = new ImageView(this.f732b);
            imageView3.setBackgroundColor(Color.rgb(150, 150, 150));
            imageView3.setLayoutParams(new AbsoluteLayout.LayoutParams(1, i3, i - (f730l / 2), i2 + (f729k / 2)));
            this.f739i.addView(imageView3);
        }
    }

    /* JADX INFO: renamed from: k */
    void m912k(C0559ap c0559ap) {
        int i = ((c0559ap.deep - this.f740m) * (f728j + f730l)) + 10;
        String str = c0559ap.word;
        if (c0559ap.word.length() > 18) {
            str = String.valueOf(c0559ap.word.substring(0, 15)) + "...";
        }
        Button button = new Button(this.f732b);
        button.setPadding(0, 0, 0, 0);
        button.setBackgroundColor(Color.rgb(219, 243, 250));
        button.setTextSize(0, 35.0f);
        button.setText(str);
        button.setId((c0559ap.f0id * 10) + c0559ap.typeId);
        button.setLayoutParams(new AbsoluteLayout.LayoutParams(f728j, f729k, i, 10));
        this.f739i.addView(button);
        button.setOnClickListener(this);
        if (c0559ap.preWords != null) {
            ImageView imageView = new ImageView(this);
            imageView.setBackgroundColor(Color.rgb(150, 150, 150));
            imageView.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, i - (f730l / 2), (f729k / 2) + 10));
            this.f739i.addView(imageView);
        }
        if (c0559ap.nextWords != null) {
            ImageView imageView2 = new ImageView(this);
            imageView2.setBackgroundColor(Color.rgb(150, 150, 150));
            imageView2.setLayoutParams(new AbsoluteLayout.LayoutParams(f730l / 2, 1, i + f728j, 10 + (f729k / 2)));
            this.f739i.addView(imageView2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.titlebar_left /* 2131099806 */:
                finish();
                break;
            case R.id.titlebar_right /* 2131099909 */:
                Intent intent = new Intent(this.f732b, (Class<?>) Browser.class);
                intent.putExtra("url", "file:///android_asset/readme_tree.html");
                intent.putExtra("title", "说 明");
                intent.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                startActivity(intent);
                break;
            default:
                int id = view.getId();
                int i = id % 10;
                int i2 = id / 10;
                String string = ((Button) view).getText().toString();
                String str = i == 4 ? new String(this.f731a.m760d().m1316f(i2)) : new String(this.f731a.m761e().m1366e(i2 - 1).getMeaning());
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setIcon(R.drawable.icon);
                builder.setTitle(string);
                builder.setMessage(str);
                builder.setPositiveButton("词源树", new DialogInterfaceOnClickListenerC0430k(this, i, i2));
                builder.setNegativeButton("详细...", new DialogInterfaceOnClickListenerC0431l(this, i, i2));
                builder.show();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f743p = getIntent().getIntExtra("wordType", 0);
        this.f744q = getIntent().getIntExtra("wordId", 0);
        this.f731a = (MyApplication) getApplicationContext();
        this.f732b = this;
        setContentView(R.layout.activity_etymony_tree);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f733c = (LinearLayout) findViewById(R.id.background);
        this.f733c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f734d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f734d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f735e = (TextView) findViewById(R.id.titlebar_center);
        this.f735e.setText("词源树");
        this.f735e.setVisibility(0);
        this.f736f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f736f.setVisibility(0);
        this.f736f.setOnClickListener(this);
        this.f737g = (Button) findViewById(R.id.titlebar_right);
        this.f737g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f737g.setText("说明");
        this.f737g.setVisibility(0);
        this.f737g.setOnClickListener(this);
        this.f738h = (ScrollView) findViewById(R.id.scrollView);
        this.f739i = (AbsoluteLayout) findViewById(R.id.parentLayout);
        this.f740m = 0;
        this.f741n = 0;
        this.f742o = new C0559ap();
        if (this.f743p == 0) {
            this.f742o.word = new String(myApplication.m760d().m1314e(this.f744q));
            this.f742o.f0id = this.f744q;
            this.f742o.typeId = 4;
        } else if (this.f743p == 1) {
            C0575o c0575oM1366e = myApplication.m761e().m1366e(this.f744q - 1);
            this.f742o.f0id = this.f744q;
            this.f742o.typeId = c0575oM1366e.getType();
            this.f742o.word = new String(c0575oM1366e.getWord());
        }
        m903b(this.f742o);
        m902a(this.f742o);
        m904c(this.f742o);
        m905d(this.f742o);
        m908g(this.f742o);
        m909h(this.f742o);
        m906e(this.f742o);
        m907f(this.f742o);
        m910i(this.f742o);
        m911j(this.f742o);
        m912k(this.f742o);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
