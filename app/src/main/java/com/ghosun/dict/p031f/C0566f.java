package com.ghosun.dict.p031f;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p000a.p001a.p002a.C0000a;

/* JADX INFO: renamed from: com.ghosun.dict.f.f */
/* JADX INFO: loaded from: classes.dex */
public class C0566f extends C0000a {
    public int cEnd;
    public int cStart;
    public String cTitle;
    public int chapterNum;
    public int eEnd;
    public int eLenght;
    public int eStart;
    public String eTitle;
    public int sectionCount;
    public int sectionInfoLen;
    public int sectionInfoStart;
    public int cLenght = 0;
    public List sectionList = new ArrayList();

    public void readSectionInfo(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        for (int i = 0; i < this.sectionCount; i++) {
            C0549af c0549af = new C0549af();
            c0549af.sectionNum = i;
            c0549af.eStart = byteBufferWrap.getInt();
            c0549af.eEnd = byteBufferWrap.getInt();
            c0549af.cStart = byteBufferWrap.getInt();
            c0549af.cEnd = byteBufferWrap.getInt();
            this.sectionList.add(c0549af);
        }
    }

    public void setPos(int i) {
        this.sectionInfoStart = i;
        this.eStart = this.sectionInfoLen + i;
        this.eEnd = this.eStart + this.eLenght;
        this.cStart = this.eEnd;
        this.cEnd = this.cStart + this.cLenght;
    }

    public void setSectionCount(int i) {
        this.sectionCount = i;
        this.sectionInfoLen = i * 16;
    }
}
