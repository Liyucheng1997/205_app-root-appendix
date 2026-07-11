package com.ghosun.dict.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0500f;
import com.ghosun.dict.p031f.C0545ab;
import com.ghosun.dict.p031f.C0547ad;
import com.ghosun.dict.p031f.C0586z;
import com.p013a.C0201b;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class WordCardExamActivity extends Activity implements View.OnClickListener, View.OnTouchListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: A */
    Button f1122A;

    /* JADX INFO: renamed from: B */
    private int f1123B;

    /* JADX INFO: renamed from: C */
    private String f1124C;

    /* JADX INFO: renamed from: D */
    C0545ab f1125D;

    /* JADX INFO: renamed from: E */
    long f1126E;

    /* JADX INFO: renamed from: G */
    String f1128G;

    /* JADX INFO: renamed from: H */
    private RelativeLayout.LayoutParams f1129H;

    /* JADX INFO: renamed from: I */
    private int f1130I;

    /* JADX INFO: renamed from: J */
    List f1131J;

    /* JADX INFO: renamed from: K */
    C0547ad f1132K;

    /* JADX INFO: renamed from: a */
    public MyApplication f1134a;

    /* JADX INFO: renamed from: b */
    int f1135b;

    /* JADX INFO: renamed from: c */
    int f1136c;

    /* JADX INFO: renamed from: e */
    int f1138e;

    /* JADX INFO: renamed from: f */
    int f1139f;

    /* JADX INFO: renamed from: g */
    int f1140g;

    /* JADX INFO: renamed from: h */
    int f1141h;

    /* JADX INFO: renamed from: k */
    Context f1144k;

    /* JADX INFO: renamed from: l */
    private LayoutInflater f1145l;

    /* JADX INFO: renamed from: m */
    private LinearLayout f1146m;

    /* JADX INFO: renamed from: n */
    private RelativeLayout f1147n;

    /* JADX INFO: renamed from: o */
    TextView f1148o;

    /* JADX INFO: renamed from: p */
    private ImageButton f1149p;

    /* JADX INFO: renamed from: q */
    private Button f1150q;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f1151r;

    /* JADX INFO: renamed from: s */
    private ScrollView f1152s;

    /* JADX INFO: renamed from: t */
    TextView f1153t;

    /* JADX INFO: renamed from: u */
    private TextView f1154u;

    /* JADX INFO: renamed from: v */
    private TextView f1155v;

    /* JADX INFO: renamed from: w */
    LinearLayout f1156w;

    /* JADX INFO: renamed from: x */
    TextView f1157x;

    /* JADX INFO: renamed from: y */
    HorizontalScrollView f1158y;

    /* JADX INFO: renamed from: z */
    RadioGroup f1159z;

    /* JADX INFO: renamed from: F */
    boolean f1127F = false;

    /* JADX INFO: renamed from: d */
    View.OnTouchListener f1137d = new ViewOnTouchListenerC0309cl(this);

    /* JADX INFO: renamed from: L */
    boolean f1133L = false;

    /* JADX INFO: renamed from: i */
    Handler f1142i = new HandlerC0310cm(this);

    /* JADX INFO: renamed from: j */
    final View.OnClickListener f1143j = new ViewOnClickListenerC0311cn(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public StateListDrawable m1052a(int i) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, getResources().getDrawable(com.ghosun.dict.R.drawable.wordcardexam_rb_bg1));
        stateListDrawable.addState(new int[0], getResources().getDrawable(i));
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1055a() {
        int size = this.f1125D.questions.size();
        for (int i = 0; i < size; i++) {
            C0547ad c0547ad = (C0547ad) this.f1125D.questions.get(i);
            ((RadioButton) this.f1159z.getChildAt(i)).setBackgroundDrawable(m1052a(C0204e.m665a(String.valueOf(c0547ad.answer + 1), c0547ad.q_answer) ? com.ghosun.dict.R.drawable.wordcardexam_rb_bg4 : com.ghosun.dict.R.drawable.wordcardexam_rb_bg3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m1060a(String str, int i) {
        AsyncTaskC0316cs asyncTaskC0316cs = new AsyncTaskC0316cs(this, this.f1144k, false, i);
        asyncTaskC0316cs.m708a("user_id", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0316cs.m708a("passage_id", String.valueOf(this.f1125D.p_id));
        asyncTaskC0316cs.m708a("passage_title", this.f1124C);
        asyncTaskC0316cs.m708a("passage_type", String.valueOf(this.f1125D.p_type));
        asyncTaskC0316cs.m708a("er_result", str);
        asyncTaskC0316cs.m708a("er_result_flag", String.valueOf(i));
        asyncTaskC0316cs.m708a("er_seconds", String.valueOf(this.f1126E));
        asyncTaskC0316cs.f565i = "http://192.168.1.121:83/service/Qdb/PostResult.svc";
        asyncTaskC0316cs.m710a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1062b() {
        this.f1133L = true;
        new AlertDialog.Builder(this.f1144k).setTitle("测试完成，交卷么？").setPositiveButton("确定", new DialogInterfaceOnClickListenerC0314cq(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m1063b(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("本次答题共 ");
        stringBuffer.append(this.f1125D.questions.size());
        stringBuffer.append("道，正确");
        stringBuffer.append(this.f1125D.questions.size() - i);
        stringBuffer.append("道, 用时");
        stringBuffer.append(new C0201b(this.f1126E).m658a("mm分ss秒"));
        new AlertDialog.Builder(this.f1144k).setTitle("答完题啦，分享一下！").setMessage(stringBuffer.toString()).setPositiveButton("分享", new DialogInterfaceOnClickListenerC0315cr(this)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m1067c() {
        this.f1159z.removeAllViews();
        int size = this.f1125D.questions.size();
        this.f1131J = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            C0547ad c0547ad = (C0547ad) this.f1125D.questions.get(i);
            c0547ad.f0id = i;
            this.f1131J.add(Integer.valueOf(i));
            RadioButton radioButton = (RadioButton) this.f1145l.inflate(com.ghosun.dict.R.layout.radiogroup_wordcardexam, (ViewGroup) null);
            this.f1159z.addView(radioButton);
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
            layoutParams.leftMargin = 5;
            layoutParams.rightMargin = 5;
            radioButton.setLayoutParams(layoutParams);
            radioButton.setTag(Integer.valueOf(i));
            radioButton.setId(c0547ad.q_id);
            radioButton.setText(String.valueOf(i + 1));
            radioButton.setOnCheckedChangeListener(this);
        }
        if (this.f1127F) {
            m1055a();
        }
        this.f1159z.check(((C0547ad) this.f1125D.questions.get(0)).q_id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m1068d() {
        TextView textView;
        this.f1133L = false;
        if (C0204e.m666a(this.f1132K.q_title)) {
            this.f1155v.setText(ConstantsUI.PREF_FILE_PATH);
            this.f1155v.setVisibility(8);
        } else {
            this.f1155v.setText(this.f1132K.q_title);
            this.f1155v.setVisibility(0);
        }
        int size = this.f1132K.options.size();
        for (int i = 0; i < size; i++) {
            C0586z c0586z = (C0586z) this.f1132K.options.get(i);
            if (i < this.f1156w.getChildCount()) {
                textView = (TextView) this.f1156w.getChildAt(i);
            } else {
                textView = (TextView) this.f1145l.inflate(com.ghosun.dict.R.layout.layout_wordcardexam, (ViewGroup) null);
                this.f1156w.addView(textView);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
                layoutParams.bottomMargin = 6;
                textView.setLayoutParams(layoutParams);
                textView.setOnClickListener(this.f1143j);
            }
            textView.setTag(Integer.valueOf(i));
            textView.setId(c0586z.o_id);
            textView.setText(c0586z.o_title);
            if (this.f1127F && C0204e.m665a(String.valueOf(i + 1), this.f1132K.q_answer)) {
                textView.setTextColor(-16711936);
            } else if (this.f1132K.answer == i) {
                textView.setTextColor(-65536);
            } else {
                textView.setTextColor(-16777216);
            }
            textView.setVisibility(0);
        }
        int childCount = this.f1156w.getChildCount();
        for (int size2 = this.f1132K.options.size(); size2 < childCount; size2++) {
            this.f1156w.getChildAt(size2).setVisibility(8);
        }
        if (this.f1127F) {
            this.f1157x.setText(this.f1132K.q_analysis);
        }
        this.f1133L = true;
    }

    /* JADX INFO: renamed from: e */
    private void m1070e() {
        AsyncTaskC0317ct asyncTaskC0317ct = new AsyncTaskC0317ct(this, this.f1144k, false);
        asyncTaskC0317ct.m708a("p_id", String.valueOf(this.f1123B));
        asyncTaskC0317ct.f565i = "http://192.168.1.121:83/service/Qdb/GetPassage.svc";
        asyncTaskC0317ct.m710a();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            this.f1132K = (C0547ad) this.f1125D.questions.get(((Integer) compoundButton.getTag()).intValue());
            m1068d();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case com.ghosun.dict.R.id.button1 /* 2131099661 */:
                if (this.f1131J.size() <= 0) {
                    m1062b();
                } else {
                    Toast.makeText(this.f1144k, "请作答全部题后提交！", 0).show();
                }
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1124C = getIntent().getStringExtra("title");
        this.f1127F = getIntent().getBooleanExtra("isFinish", false);
        this.f1123B = getIntent().getIntExtra("p_id", 0);
        this.f1128G = getIntent().getStringExtra("er_result");
        this.f1134a = (MyApplication) getApplicationContext();
        this.f1144k = this;
        this.f1145l = LayoutInflater.from(this.f1144k);
        this.f1130I = MyApplication.f546b.getInt("wcx_h", 0);
        if (this.f1130I <= 0) {
            this.f1130I = MyApplication.f545a.heightPixels / 2;
        }
        setContentView(com.ghosun.dict.R.layout.activity_wordcardexam);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1146m = (LinearLayout) findViewById(com.ghosun.dict.R.id.background);
        this.f1146m.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1147n = (RelativeLayout) findViewById(com.ghosun.dict.R.id.titlebar_bg);
        this.f1147n.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1148o = (TextView) findViewById(com.ghosun.dict.R.id.titlebar_center);
        this.f1148o.setText("答题");
        this.f1148o.setVisibility(0);
        this.f1149p = (ImageButton) findViewById(com.ghosun.dict.R.id.titlebar_left);
        this.f1149p.setVisibility(0);
        this.f1149p.setOnClickListener(this);
        this.f1150q = (Button) findViewById(com.ghosun.dict.R.id.titlebar_right);
        this.f1150q.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1150q.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1150q.setVisibility(8);
        this.f1150q.setOnClickListener(this);
        this.f1151r = (RelativeLayout) findViewById(com.ghosun.dict.R.id.relativeLayout1);
        this.f1151r.setOnTouchListener(this);
        this.f1152s = (ScrollView) findViewById(com.ghosun.dict.R.id.scrollView1);
        this.f1129H = (RelativeLayout.LayoutParams) this.f1152s.getLayoutParams();
        this.f1129H.height = this.f1130I;
        this.f1152s.setLayoutParams(this.f1129H);
        this.f1153t = (TextView) findViewById(com.ghosun.dict.R.id.textView1);
        this.f1153t.setOnTouchListener(this.f1137d);
        this.f1153t.setCustomSelectionActionModeCallback(new ActionModeCallbackC0312co(this));
        this.f1154u = (TextView) findViewById(com.ghosun.dict.R.id.textView2);
        this.f1155v = (TextView) findViewById(com.ghosun.dict.R.id.textView3);
        this.f1156w = (LinearLayout) findViewById(com.ghosun.dict.R.id.linearLayout1);
        this.f1157x = (TextView) findViewById(com.ghosun.dict.R.id.textView4);
        this.f1157x.setVisibility(this.f1127F ? 0 : 8);
        this.f1158y = (HorizontalScrollView) findViewById(com.ghosun.dict.R.id.horizontalScrollView1);
        this.f1158y.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1159z = (RadioGroup) findViewById(com.ghosun.dict.R.id.radioGroup1);
        this.f1159z.setOnCheckedChangeListener(new C0313cp(this));
        findViewById(com.ghosun.dict.R.id.linearLayout2).setBackgroundResource(myApplication.m759c().f2039b);
        this.f1122A = (Button) findViewById(com.ghosun.dict.R.id.button1);
        this.f1122A.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1122A.setOnClickListener(this);
        m1070e();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        switch (motionEvent.getAction()) {
            case 0:
                if (y >= this.f1154u.getTop() && y <= this.f1154u.getBottom()) {
                    this.f1140g = (int) motionEvent.getX();
                    this.f1141h = y;
                    this.f1138e = y - this.f1130I;
                    this.f1139f = (this.f1151r.getHeight() - this.f1154u.getHeight()) - 10;
                    return true;
                }
                break;
            case 1:
                if (Math.abs(y - this.f1141h) < 10 && Math.abs(motionEvent.getX() - this.f1140g) < 10.0f) {
                    this.f1130I = this.f1151r.getHeight() - this.f1130I;
                    if (this.f1130I < 10) {
                        this.f1130I = 10;
                    }
                    if (this.f1130I > this.f1139f) {
                        this.f1130I = this.f1139f;
                    }
                    this.f1129H.height = this.f1130I;
                    this.f1152s.setLayoutParams(this.f1129H);
                }
                MyApplication.f546b.edit().putInt("wcx_h", this.f1130I).commit();
                break;
            case 2:
                if (Math.abs(y - this.f1141h) >= 10 || Math.abs(motionEvent.getX() - this.f1140g) >= 10.0f) {
                    this.f1130I = y - this.f1138e;
                    if (this.f1130I < 10) {
                        this.f1130I = 10;
                    }
                    if (this.f1130I > this.f1139f) {
                        this.f1130I = this.f1139f;
                    }
                    this.f1129H.height = this.f1130I;
                    this.f1152s.setLayoutParams(this.f1129H);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
