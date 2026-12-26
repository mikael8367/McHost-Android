package sg;

import af.p2;
import cf.j5;
import cf.l3;
import cf.th;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends j5 {
    public static String H(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return rg.l.F(rg.l.G(k.w0(str), new p2("    ", 19)), "\n");
    }

    public static String I(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        List listX0 = k.x0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX0) {
            if (!k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!l3.F(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) wf.m.y0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listX0.size();
        int iB = th.B(listX0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = listX0.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb2 = new StringBuilder(length3);
                wf.m.r0(arrayList3, sb2, "\n", null, 124);
                return sb2.toString();
            }
            Object next = it.next();
            int i11 = i4 + 1;
            if (i4 < 0) {
                th.N();
                throw null;
            }
            String str3 = (String) next;
            String strG0 = ((i4 == 0 || i4 == iB) && k.s0(str3)) ? null : k.g0(iIntValue, str3);
            if (strG0 != null) {
                arrayList3.add(strG0);
            }
            i4 = i11;
        }
    }

    public static String J(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (k.s0("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listX0 = k.x0(str);
        int length = str.length();
        listX0.size();
        int iB = th.B(listX0);
        ArrayList arrayList = new ArrayList();
        Iterator it = listX0.iterator();
        int i4 = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb2 = new StringBuilder(length);
                wf.m.r0(arrayList, sb2, "\n", null, 124);
                return sb2.toString();
            }
            Object next = it.next();
            int i10 = i4 + 1;
            if (i4 < 0) {
                th.N();
                throw null;
            }
            String str2 = (String) next;
            if ((i4 != 0 && i4 != iB) || !k.s0(str2)) {
                int length2 = str2.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        i11 = -1;
                        break;
                    }
                    if (!l3.F(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1 && r.X(str2, i11, "|", false)) {
                    strSubstring = str2.substring("|".length() + i11);
                    kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i4 = i10;
        }
    }
}
