package com.ghosun.dict.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p027d.C0500f;
import com.p013a.C0200a;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import java.io.ByteArrayOutputStream;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class WordNoteAddActivity extends Activity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    MyApplication f1518a;

    /* JADX INFO: renamed from: b */
    Context f1519b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f1520c;

    /* JADX INFO: renamed from: d */
    private RelativeLayout f1521d;

    /* JADX INFO: renamed from: e */
    private TextView f1522e;

    /* JADX INFO: renamed from: f */
    private ImageButton f1523f;

    /* JADX INFO: renamed from: g */
    private Button f1524g;

    /* JADX INFO: renamed from: h */
    ImageView f1525h;

    /* JADX INFO: renamed from: i */
    int f1526i;

    /* JADX INFO: renamed from: j */
    private CheckBox f1527j;

    /* JADX INFO: renamed from: k */
    private EditText f1528k;

    /* JADX INFO: renamed from: l */
    private Button f1529l;

    /* JADX INFO: renamed from: m */
    String f1530m;

    /* JADX INFO: renamed from: n */
    int f1531n;

    /* JADX INFO: renamed from: o */
    String f1532o;

    /* JADX INFO: renamed from: a */
    private void m1229a() {
        new AlertDialog.Builder(this.f1519b).setTitle("设置头像").setItems(new String[]{"相机", "相册"}, new DialogInterfaceOnClickListenerC0419gn(this)).show();
    }

    /* JADX INFO: renamed from: a */
    private void m1230a(View view, String str) {
        AsyncTaskC0421gp asyncTaskC0421gp = new AsyncTaskC0421gp(this, this.f1519b, false, str);
        if (view != null) {
            asyncTaskC0421gp.f558b = view;
        }
        String strM658a = new C0201b().m658a("yyyyMMddHHmmss");
        String str2 = String.valueOf("20170808gwd888") + strM658a;
        String str3 = String.valueOf(this.f1532o) + "20170808gwd888";
        asyncTaskC0421gp.m708a("version", "1");
        try {
            System.out.println(C0203d.m662a(str3.getBytes()));
            asyncTaskC0421gp.m708a("securities", C0203d.m662a(str2.getBytes()));
            asyncTaskC0421gp.m708a("word", C0203d.m662a(str3.getBytes()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        asyncTaskC0421gp.m708a("pubkey", strM658a);
        asyncTaskC0421gp.m708a("wordId", String.valueOf(this.f1531n));
        asyncTaskC0421gp.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0421gp.m708a("userName", MyApplication.f617n.gu_login_name);
        asyncTaskC0421gp.m708a("userAvatar", MyApplication.f617n.gu_avatar);
        asyncTaskC0421gp.m708a("content", str);
        asyncTaskC0421gp.m708a("url", this.f1530m);
        asyncTaskC0421gp.m708a("isPublic", this.f1527j.isChecked() ? "0" : "1");
        asyncTaskC0421gp.m708a("type", C0204e.m666a(this.f1530m) ? "1" : "2");
        asyncTaskC0421gp.f565i = "http://dict.dicts.cn/dict/service/Dict/PostNote.svc";
        asyncTaskC0421gp.m710a();
    }

    /* JADX INFO: renamed from: a */
    public void m1238a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 30, byteArrayOutputStream);
        String strM653a = C0200a.m653a(byteArrayOutputStream.toByteArray());
        AsyncTaskC0420go asyncTaskC0420go = new AsyncTaskC0420go(this, this.f1519b, false, bitmap);
        asyncTaskC0420go.m708a("type", "imagebrowser");
        asyncTaskC0420go.m708a("image", strM653a);
        asyncTaskC0420go.m708a("userId", String.valueOf(MyApplication.f617n.gu_id));
        asyncTaskC0420go.f565i = "http://resource.dicts.cn/dict/service/Resource/UploadImage.svc";
        asyncTaskC0420go.m710a();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        Bitmap bitmap = null;
        try {
            switch (i) {
                case 1:
                    bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), intent.getData());
                    break;
                case 2:
                    bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), Uri.fromFile(new File(String.valueOf(MyApplication.f549e) + "/photo.jpg")));
                    break;
            }
            if (bitmap != null) {
                m1238a(bitmap);
            }
        } catch (Exception e) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button1 /* 2131099661 */:
                String strTrim = this.f1528k.getText().toString().trim();
                if (C0204e.m666a(this.f1530m) && C0204e.m666a(strTrim)) {
                    Toast.makeText(this.f1519b, "请填写笔记内容", 0).show();
                } else {
                    m1230a(view, strTrim);
                }
                break;
            case R.id.buttonImg /* 2131099702 */:
                m1229a();
                break;
            default:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1518a = (MyApplication) getApplication();
        this.f1519b = this;
        this.f1531n = getIntent().getIntExtra("wordId", 0);
        this.f1532o = getIntent().getStringExtra("word");
        setContentView(R.layout.activity_addwordnote);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f1520c = (LinearLayout) findViewById(R.id.background);
        this.f1520c.setBackgroundResource(myApplication.m759c().m1380a());
        this.f1521d = (RelativeLayout) findViewById(R.id.titlebar_bg);
        this.f1521d.setBackgroundResource(myApplication.m759c().f2039b);
        this.f1522e = (TextView) findViewById(R.id.titlebar_center);
        this.f1522e.setText("单词笔记");
        this.f1522e.setVisibility(0);
        this.f1523f = (ImageButton) findViewById(R.id.titlebar_left);
        this.f1523f.setVisibility(0);
        this.f1523f.setOnClickListener(this);
        this.f1524g = (Button) findViewById(R.id.titlebar_right);
        this.f1524g.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1524g.setText(ConstantsUI.PREF_FILE_PATH);
        this.f1524g.setVisibility(8);
        this.f1524g.setOnClickListener(this);
        this.f1525h = (ImageView) findViewById(R.id.buttonImg);
        this.f1525h.setOnClickListener(this);
        this.f1527j = (CheckBox) findViewById(R.id.checkBox1);
        this.f1528k = (EditText) findViewById(R.id.editText1);
        this.f1529l = (Button) findViewById(R.id.button1);
        this.f1529l.setOnClickListener(this);
        this.f1525h.setBackgroundResource(myApplication.m759c().f2041d);
        this.f1529l.setBackgroundResource(myApplication.m759c().f2041d);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
