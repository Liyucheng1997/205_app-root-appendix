package com.ghosun.dict.activity.p024a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.WebReader;
import com.ghosun.dict.activity.WordMeaning;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0559ap;
import com.ghosun.dict.p031f.C0573m;
import com.ghosun.ecreader.p035d.C0616d;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.a.a */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0240a extends Dialog implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: g */
    public static boolean f1567g = false;

    /* JADX INFO: renamed from: a */
    public ImageButton f1568a;

    /* JADX INFO: renamed from: b */
    public int f1569b;

    /* JADX INFO: renamed from: c */
    public String f1570c;

    /* JADX INFO: renamed from: d */
    public int f1571d;

    /* JADX INFO: renamed from: e */
    String f1572e;

    /* JADX INFO: renamed from: f */
    MediaPlayer f1573f;

    /* JADX INFO: renamed from: h */
    Activity f1574h;

    /* JADX INFO: renamed from: i */
    private RadioButton f1575i;

    /* JADX INFO: renamed from: j */
    private RadioButton f1576j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f1577k;

    /* JADX INFO: renamed from: l */
    ScrollView f1578l;

    /* JADX INFO: renamed from: m */
    TextView f1579m;

    /* JADX INFO: renamed from: n */
    TextView f1580n;

    /* JADX INFO: renamed from: o */
    TextView f1581o;

    /* JADX INFO: renamed from: p */
    private ImageButton f1582p;

    /* JADX INFO: renamed from: q */
    private ImageButton f1583q;

    /* JADX INFO: renamed from: r */
    private FrameLayout f1584r;

    /* JADX INFO: renamed from: s */
    String f1585s;

    /* JADX INFO: renamed from: t */
    private int f1586t;

    public DialogC0240a(Activity activity) {
        super(activity, R.style.trunslatedialog);
        this.f1573f = null;
        this.f1586t = 0;
        this.f1574h = activity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (compoundButton.getId()) {
            case R.id.radioButton1 /* 2131099819 */:
                if (z) {
                    this.f1578l.setVisibility(8);
                    this.f1577k.setVisibility(0);
                }
                break;
            case R.id.radioButton2 /* 2131099820 */:
                if (z && this.f1569b >= 0) {
                    this.f1578l.setVisibility(0);
                    this.f1577k.setVisibility(8);
                    int lineCount = this.f1581o.getLineCount() - 1;
                    WebReader webReader = (WebReader) this.f1574h;
                    String str = ((C0573m) webReader.f1022d.get(this.f1569b)).chinese_section;
                    int iRgb = ((MyApplication) this.f1574h.getApplication()).m759c().m1385b() ? Color.rgb(0, 0, 0) : Color.rgb(160, 0, 0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(iRgb), 0, str.length(), 33);
                    this.f1581o.append(spannableStringBuilder);
                    this.f1581o.append(SpecilApiUtil.LINE_SEP);
                    int i = this.f1569b + 1;
                    int size = webReader.f1022d.size();
                    for (int i2 = i; i2 < size; i2++) {
                        this.f1581o.append(((C0573m) webReader.f1022d.get(i2)).chinese_section);
                        this.f1581o.append(SpecilApiUtil.LINE_SEP);
                    }
                    this.f1578l.post(new RunnableC0242c(this, lineCount));
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIndexOf;
        switch (view.getId()) {
            case R.id.imageButtonAdd /* 2131099821 */:
                if (!ConstantsUI.PREF_FILE_PATH.equals(this.f1570c) && this.f1585s != null && this.f1585s.length() > 0) {
                    C0236m c0236m = new C0236m(this.f1574h);
                    if (c0236m.m862a(this.f1570c) <= 0) {
                        C0559ap c0559ap = new C0559ap();
                        c0559ap.word = this.f1570c;
                        String str = ConstantsUI.PREF_FILE_PATH;
                        if (this.f1585s != null && (iIndexOf = (str = new String(this.f1585s)).indexOf("<hr>")) > 0) {
                            str = str.substring(0, iIndexOf);
                        }
                        c0559ap.meaning = str;
                        c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                        MyApplication myApplication = (MyApplication) this.f1574h.getApplication();
                        if (myApplication.m758b().f2064a == 0) {
                            c0559ap.group_id = myApplication.m758b().f2065b == -1 ? 0 : myApplication.m758b().f2065b;
                        } else {
                            c0559ap.group_id = 0;
                        }
                        c0236m.m861a(c0559ap);
                        myApplication.m758b().f2066e.add(0, c0559ap);
                        C0235l c0235l = new C0235l(this.f1574h);
                        if (c0235l.m834a(MyApplication.f617n.gu_id, this.f1571d) <= 0) {
                            C0556am c0556am = new C0556am();
                            c0556am.user_id = MyApplication.f617n.gu_id;
                            c0556am.word_pos = this.f1571d;
                            c0556am.remember_times = 0;
                            long jM660b = new C0201b().m660b();
                            c0556am.next_date = 0L;
                            c0556am.rem_date = jM660b;
                            c0556am.err_date = jM660b;
                            c0556am.wc_status = 2;
                            c0556am.t_count = 1;
                            c0556am.r_count = 0;
                            c0556am.e_count = 1;
                            c0556am.wc_word = c0559ap.word;
                            c0556am.wc_meaning = c0559ap.meaning;
                            c0235l.m839a(c0556am);
                        }
                        Toast.makeText(this.f1574h, "已经添加到生词本", 0).show();
                    } else {
                        Toast.makeText(this.f1574h, "无法进行重复添加", 0).show();
                        c0236m.close();
                    }
                    break;
                }
                break;
            case R.id.imageButtonVoice /* 2131099822 */:
                if (this.f1570c != null) {
                    String lowerCase = this.f1570c.substring(0, 1).toLowerCase();
                    String str2 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1570c + ".mp3";
                    try {
                        this.f1572e = String.valueOf(MyApplication.f551g) + C0203d.m662a(str2.getBytes());
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.f1572e = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (!C0204e.m666a(this.f1572e)) {
                        boolean zExists = new File(this.f1572e).exists();
                        if (!zExists) {
                            str2 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1570c + ".mp3";
                            try {
                                this.f1572e = String.valueOf(MyApplication.f551g) + C0203d.m662a(str2.getBytes());
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                this.f1572e = ConstantsUI.PREF_FILE_PATH;
                            }
                            if (!C0204e.m666a(this.f1572e)) {
                                zExists = new File(this.f1572e).exists();
                            }
                        }
                        if (zExists) {
                            if (this.f1573f == null) {
                                this.f1573f = new MediaPlayer();
                            } else {
                                this.f1573f.reset();
                            }
                            try {
                                FileInputStream fileInputStream = new FileInputStream(this.f1572e);
                                this.f1573f.setDataSource(fileInputStream.getFD());
                                fileInputStream.close();
                                this.f1573f.prepare();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            this.f1573f.start();
                        } else if (C0217a.m728a((Context) this.f1574h)) {
                            AsyncTaskC0241b asyncTaskC0241b = new AsyncTaskC0241b(this, this.f1574h, false);
                            asyncTaskC0241b.f560d = false;
                            asyncTaskC0241b.f561e = false;
                            asyncTaskC0241b.f562f = true;
                            asyncTaskC0241b.f567k = this.f1572e;
                            asyncTaskC0241b.f565i = str2;
                            asyncTaskC0241b.m710a();
                        }
                    }
                }
                break;
            case R.id.imageButtonEsc /* 2131099823 */:
                dismiss();
                break;
            case R.id.TextViewword /* 2131099826 */:
                if (!ConstantsUI.PREF_FILE_PATH.equals(this.f1570c) && this.f1585s != null && this.f1585s.length() > 0) {
                    Intent intent = new Intent(this.f1574h, (Class<?>) WordMeaning.class);
                    intent.putExtra("wordId", this.f1571d);
                    intent.putExtra("insertIntoDao", true);
                    intent.putExtra("meaningType", 5);
                    this.f1574h.startActivity(intent);
                    break;
                }
                break;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f1567g = true;
        setCancelable(true);
        setContentView(R.layout.dialog_translate);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = MyApplication.f545a.heightPixels / 2;
        window.setAttributes(attributes);
        this.f1584r = (FrameLayout) findViewById(R.id.FrameLayout);
        this.f1575i = (RadioButton) findViewById(R.id.radioButton1);
        this.f1576j = (RadioButton) findViewById(R.id.radioButton2);
        this.f1577k = (LinearLayout) findViewById(R.id.LinearLayouttranword);
        this.f1578l = (ScrollView) findViewById(R.id.ScrollView);
        this.f1579m = (TextView) findViewById(R.id.TextViewword);
        this.f1580n = (TextView) findViewById(R.id.TextViewwordTran);
        this.f1581o = (TextView) findViewById(R.id.TextView);
        this.f1568a = (ImageButton) findViewById(R.id.imageButtonAdd);
        this.f1582p = (ImageButton) findViewById(R.id.imageButtonVoice);
        this.f1583q = (ImageButton) findViewById(R.id.imageButtonEsc);
        this.f1568a.setOnClickListener(this);
        this.f1582p.setOnClickListener(this);
        this.f1583q.setOnClickListener(this);
        this.f1579m.setOnClickListener(this);
        this.f1575i.setOnCheckedChangeListener(this);
        this.f1576j.setOnCheckedChangeListener(this);
        this.f1579m.setTextSize(20);
        this.f1580n.setTextSize(20);
        this.f1581o.setTextSize(20);
        if (((MyApplication) this.f1574h.getApplication()).m759c().m1385b()) {
            this.f1579m.setTextColor(C0616d.f2476a);
            this.f1580n.setTextColor(C0616d.f2476a);
            this.f1581o.setTextColor(C0616d.f2476a);
            this.f1584r.setBackgroundResource(R.drawable.td_n_back);
            this.f1575i.setBackgroundResource(R.drawable.td_night_left_selector);
            this.f1576j.setBackgroundResource(R.drawable.td_night_middle_selector);
            ColorStateList colorStateList = this.f1574h.getResources().getColorStateList(android.R.color.white);
            this.f1575i.setTextColor(colorStateList);
            this.f1576j.setTextColor(colorStateList);
            this.f1568a.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f1582p.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f1583q.setBackgroundResource(R.drawable.td_night_right_selector);
        } else {
            this.f1579m.setTextColor(C0616d.f2477b);
            this.f1580n.setTextColor(C0616d.f2477b);
            this.f1581o.setTextColor(C0616d.f2477b);
            this.f1584r.setBackgroundResource(R.drawable.td_l_back);
            this.f1575i.setBackgroundResource(R.drawable.td_night_left_selector);
            this.f1576j.setBackgroundResource(R.drawable.td_night_middle_selector);
            ColorStateList colorStateList2 = this.f1574h.getResources().getColorStateList(R.drawable.td_light_textselector);
            this.f1575i.setTextColor(colorStateList2);
            this.f1576j.setTextColor(colorStateList2);
            this.f1568a.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f1582p.setBackgroundResource(R.drawable.td_night_middle_selector);
            this.f1583q.setBackgroundResource(R.drawable.td_night_right_selector);
        }
        this.f1580n.setText(ConstantsUI.PREF_FILE_PATH);
        if (this.f1569b >= 0) {
            this.f1576j.setClickable(true);
            this.f1576j.setVisibility(0);
            WebReader webReader = (WebReader) this.f1574h;
            for (int i = 0; i < this.f1569b; i++) {
                this.f1581o.append(((C0573m) webReader.f1022d.get(i)).chinese_section);
                this.f1581o.append(SpecilApiUtil.LINE_SEP);
            }
        } else {
            this.f1576j.setClickable(false);
            this.f1576j.setVisibility(8);
        }
        this.f1575i.setChecked(true);
        this.f1577k.setVisibility(0);
        this.f1578l.setVisibility(4);
        new AsyncTaskC0243d(this).execute(1);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            dismiss();
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        f1567g = false;
        if (this.f1573f != null) {
            this.f1573f.release();
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (((int) motionEvent.getRawY()) >= attributes.height + attributes.y) {
            dismiss();
        }
        if (motionEvent.getAction() == 0) {
            this.f1586t = (int) motionEvent.getRawY();
        }
        int rawY = (int) motionEvent.getRawY();
        attributes.y += rawY - this.f1586t;
        getWindow().setAttributes(attributes);
        this.f1586t = rawY;
        return super.onTouchEvent(motionEvent);
    }
}
