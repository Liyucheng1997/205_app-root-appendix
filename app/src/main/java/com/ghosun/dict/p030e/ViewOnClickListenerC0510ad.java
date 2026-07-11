package com.ghosun.dict.p030e;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.ImageShowActivity;
import com.ghosun.dict.activity.WordNotePersonActivity;
import com.ghosun.dict.p031f.C0558ao;

/* JADX INFO: renamed from: com.ghosun.dict.e.ad */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0510ad extends AbstractC0207b implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    LinearLayout f2082d;

    /* JADX INFO: renamed from: e */
    TextView f2083e;

    /* JADX INFO: renamed from: f */
    ImageView f2084f;

    /* JADX INFO: renamed from: g */
    ImageView f2085g;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordnoteperson;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        WordNotePersonActivity wordNotePersonActivity = (WordNotePersonActivity) this.f542a.f532a;
        this.f2082d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2083e = (TextView) view.findViewById(R.id.TextView02);
        this.f2084f = (ImageView) view.findViewById(R.id.ImageView02);
        ((RelativeLayout.LayoutParams) this.f2084f.getLayoutParams()).height = wordNotePersonActivity.f1535c;
        this.f2084f.setVisibility(8);
        this.f2084f.setOnClickListener(this);
        this.f2085g = (ImageView) view.findViewById(R.id.ImageView0right);
        this.f2083e.setTextColor(-7829368);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0558ao c0558ao = (C0558ao) this.f544c;
        WordNotePersonActivity wordNotePersonActivity = (WordNotePersonActivity) this.f542a.f532a;
        this.f2083e.setText(c0558ao.nb_title);
        switch (c0558ao.nb_type) {
            case 2:
                this.f2085g.setVisibility(4);
                this.f2084f.setVisibility(0);
                String str = String.valueOf(c0558ao.nb_url) + this.f543b;
                this.f2084f.setTag(str);
                this.f2084f.setImageResource(R.drawable.icon);
                new AsyncTaskC0511ae(this, this.f542a.f532a, c0558ao.nb_url, 0, wordNotePersonActivity.f1535c, 0, str).m740a();
                break;
            case 3:
                this.f2085g.setVisibility(0);
                this.f2084f.setVisibility(8);
                break;
            default:
                this.f2085g.setVisibility(4);
                this.f2084f.setVisibility(8);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0558ao c0558ao = (C0558ao) this.f544c;
        Intent intent = new Intent(this.f542a.f532a, (Class<?>) ImageShowActivity.class);
        intent.putExtra("IMGPATH", c0558ao.nb_url);
        this.f542a.f532a.startActivity(intent);
    }
}
