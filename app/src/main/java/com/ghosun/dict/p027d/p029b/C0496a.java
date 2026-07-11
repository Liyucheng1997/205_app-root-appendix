package com.ghosun.dict.p027d.p029b;

import com.ghosun.dict.p031f.C0548ae;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

/* JADX INFO: renamed from: com.ghosun.dict.d.b.a */
/* JADX INFO: loaded from: classes.dex */
public class C0496a {
    /* JADX INFO: renamed from: a */
    public static List m1373a(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            Node firstChild = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str))).getFirstChild().getFirstChild();
            while (firstChild != null) {
                if (firstChild.getNodeName().equals("#text")) {
                    firstChild = firstChild.getNextSibling();
                } else {
                    if ("meanings".equals(firstChild.getNodeName())) {
                        Node firstChild2 = firstChild.getFirstChild();
                        while (firstChild2 != null) {
                            if (firstChild2.getNodeName().equals("#text")) {
                                firstChild2 = firstChild2.getNextSibling();
                            } else {
                                if ("meaning".equals(firstChild2.getNodeName())) {
                                    Node firstChild3 = firstChild2.getFirstChild();
                                    C0548ae c0548ae = new C0548ae();
                                    while (firstChild3 != null) {
                                        if (firstChild3.getNodeName().equals("#text")) {
                                            firstChild3 = firstChild3.getNextSibling();
                                        } else {
                                            if ("ewm_word_meaning".equals(firstChild3.getNodeName())) {
                                                c0548ae.word_meaning = firstChild3.getTextContent().replaceAll("&#xd;", "<br>").replaceAll("&#13;", "<br>").replaceAll("&amp;", "&").replaceAll("&quot;", "\"").replaceAll("&apos;", "'").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&gt;", ">").replaceAll(" ", "&nbsp;");
                                            } else if ("ewm_word_type".equals(firstChild3.getNodeName())) {
                                                c0548ae.word_type = Integer.valueOf(firstChild3.getTextContent()).intValue();
                                            } else if ("ewm_link_id".equals(firstChild3.getNodeName())) {
                                                c0548ae.link_id = firstChild3.getTextContent();
                                            } else if ("ewm_update_date".equals(firstChild3.getNodeName())) {
                                                c0548ae.update_date = firstChild3.getTextContent();
                                            }
                                            firstChild3 = firstChild3.getNextSibling();
                                        }
                                    }
                                    arrayList.add(c0548ae);
                                }
                                firstChild2 = firstChild2.getNextSibling();
                            }
                        }
                    }
                    firstChild = firstChild.getNextSibling();
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
