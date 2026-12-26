package aj;

import bb.m;
import cf.ie;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1010b;

    public /* synthetic */ g() {
        this.f1009a = 3;
    }

    @Override // aj.c
    public final Object b(hj.d dVar) {
        int i4;
        String strSubstring;
        TimeZone timeZone;
        switch (this.f1009a) {
            case 0:
                ie ieVar = (ie) this.f1010b;
                String strReplace = ((hj.g) dVar).j.replace("_", "");
                if (strReplace.isEmpty()) {
                    bj.a aVar = dVar.f23478b;
                    throw new d("while constructing an int", aVar, "found empty value", aVar, null);
                }
                char cCharAt = strReplace.charAt(0);
                if (cCharAt == '-') {
                    strReplace = strReplace.substring(1);
                    i4 = -1;
                } else {
                    if (cCharAt == '+') {
                        strReplace = strReplace.substring(1);
                    }
                    i4 = 1;
                }
                if ("0".equals(strReplace)) {
                    return 0;
                }
                int i10 = 2;
                if (strReplace.startsWith("0b")) {
                    strSubstring = strReplace.substring(2);
                } else if (strReplace.startsWith("0x")) {
                    strSubstring = strReplace.substring(2);
                    i10 = 16;
                } else {
                    if (!strReplace.startsWith("0")) {
                        if (strReplace.indexOf(58) == -1) {
                            return i.d(ieVar, i4, strReplace, 10);
                        }
                        String[] strArrSplit = strReplace.split(":");
                        int length = strArrSplit.length;
                        int i11 = 0;
                        int i12 = 1;
                        for (int i13 = 0; i13 < length; i13++) {
                            i11 = (int) ((Long.parseLong(strArrSplit[(length - i13) - 1]) * ((long) i12)) + ((long) i11));
                            i12 *= 60;
                        }
                        return i.d(ieVar, i4, String.valueOf(i11), 10);
                    }
                    strSubstring = strReplace.substring(1);
                    i10 = 8;
                }
                return i.d(ieVar, i4, strSubstring, i10);
            case 1:
                ie ieVar2 = (ie) this.f1010b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!(dVar instanceof hj.h)) {
                    throw new d("while constructing an ordered map", dVar.f23478b, "expected a sequence, but found " + dVar.a(), dVar.f23478b, null);
                }
                bj.a aVar2 = dVar.f23478b;
                ArrayList arrayList = ((hj.h) dVar).j;
                int size = arrayList.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj = arrayList.get(i14);
                    i14++;
                    hj.d dVar2 = (hj.d) obj;
                    if (!(dVar2 instanceof hj.c)) {
                        throw new d("while constructing an ordered map", aVar2, "expected a mapping of length 1, but found " + dVar2.a(), dVar2.f23478b, null);
                    }
                    hj.c cVar = (hj.c) dVar2;
                    if (cVar.j.size() != 1) {
                        throw new d("while constructing an ordered map", aVar2, "expected a single mapping item, but found " + cVar.j.size() + " items", cVar.f23478b, null);
                    }
                    linkedHashMap.put(ieVar2.a(((hj.f) cVar.j.get(0)).f23491a), ieVar2.a(((hj.f) cVar.j.get(0)).f23492b));
                }
                return linkedHashMap;
            case 2:
                ie ieVar3 = (ie) this.f1010b;
                if (!(dVar instanceof hj.h)) {
                    throw new d("while constructing pairs", dVar.f23478b, "expected a sequence, but found " + dVar.a(), dVar.f23478b, null);
                }
                bj.a aVar3 = dVar.f23478b;
                ArrayList arrayList2 = ((hj.h) dVar).j;
                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                int size2 = arrayList2.size();
                int i15 = 0;
                while (i15 < size2) {
                    Object obj2 = arrayList2.get(i15);
                    i15++;
                    hj.d dVar3 = (hj.d) obj2;
                    if (!(dVar3 instanceof hj.c)) {
                        throw new d("while constructingpairs", aVar3, "expected a mapping of length 1, but found " + dVar3.a(), dVar3.f23478b, null);
                    }
                    hj.c cVar2 = (hj.c) dVar3;
                    if (cVar2.j.size() != 1) {
                        throw new d("while constructing pairs", aVar3, "expected a single mapping item, but found " + cVar2.j.size() + " items", cVar2.f23478b, null);
                    }
                    arrayList3.add(new Object[]{ieVar3.a(((hj.f) cVar2.j.get(0)).f23491a), ieVar3.a(((hj.f) cVar2.j.get(0)).f23492b)});
                }
                return arrayList3;
            default:
                String str = ((hj.g) dVar).j;
                Matcher matcher = i.f1017t.matcher(str);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    String strGroup3 = matcher.group(3);
                    Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                    this.f1010b = calendar;
                    calendar.clear();
                    ((Calendar) this.f1010b).set(1, Integer.parseInt(strGroup));
                    ((Calendar) this.f1010b).set(2, Integer.parseInt(strGroup2) - 1);
                    ((Calendar) this.f1010b).set(5, Integer.parseInt(strGroup3));
                    return ((Calendar) this.f1010b).getTime();
                }
                Matcher matcher2 = i.f1016s.matcher(str);
                if (!matcher2.matches()) {
                    throw new m(l.c.h("Unexpected timestamp: ", str), 1);
                }
                String strGroup4 = matcher2.group(1);
                String strGroup5 = matcher2.group(2);
                String strGroup6 = matcher2.group(3);
                String strGroup7 = matcher2.group(4);
                String strGroup8 = matcher2.group(5);
                String strGroup9 = matcher2.group(6);
                String strGroup10 = matcher2.group(7);
                if (strGroup10 != null) {
                    strGroup9 = l.c.i(strGroup9, ".", strGroup10);
                }
                double d10 = Double.parseDouble(strGroup9);
                int iRound = (int) Math.round(Math.floor(d10));
                int iRound2 = (int) Math.round((d10 - ((double) iRound)) * 1000.0d);
                String strGroup11 = matcher2.group(8);
                String strGroup12 = matcher2.group(9);
                if (strGroup11 != null) {
                    timeZone = TimeZone.getTimeZone("GMT" + strGroup11 + (strGroup12 != null ? ":".concat(strGroup12) : "00"));
                } else {
                    timeZone = TimeZone.getTimeZone("UTC");
                }
                Calendar calendar2 = Calendar.getInstance(timeZone);
                this.f1010b = calendar2;
                calendar2.set(1, Integer.parseInt(strGroup4));
                ((Calendar) this.f1010b).set(2, Integer.parseInt(strGroup5) - 1);
                ((Calendar) this.f1010b).set(5, Integer.parseInt(strGroup6));
                ((Calendar) this.f1010b).set(11, Integer.parseInt(strGroup7));
                ((Calendar) this.f1010b).set(12, Integer.parseInt(strGroup8));
                ((Calendar) this.f1010b).set(13, iRound);
                ((Calendar) this.f1010b).set(14, iRound2);
                return ((Calendar) this.f1010b).getTime();
        }
    }

    public /* synthetic */ g(ie ieVar, int i4) {
        this.f1009a = i4;
        this.f1010b = ieVar;
    }
}
