package ki;

import java.util.ArrayDeque;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f26093a;

    public h(String str) {
        String strSubstring;
        g gVar = new g();
        gVar.f26091a = str;
        gVar.f26092b = new d();
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        d dVar = gVar.f26092b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(dVar);
        int i4 = 0;
        boolean z2 = false;
        for (int i10 = 0; i10 < lowerCase.length(); i10++) {
            char cCharAt = lowerCase.charAt(i10);
            b bVar = b.f26084b;
            if (cCharAt == '.') {
                if (i10 == i4) {
                    dVar.add(bVar);
                } else {
                    dVar.add(g.a(lowerCase.substring(i4, i10), z2));
                }
                i4 = i10 + 1;
            } else if (cCharAt == '-') {
                if (i10 == i4) {
                    dVar.add(bVar);
                } else {
                    dVar.add(g.a(lowerCase.substring(i4, i10), z2));
                }
                i4 = i10 + 1;
                d dVar2 = new d();
                dVar.add(dVar2);
                arrayDeque.push(dVar2);
                dVar = dVar2;
            } else if (Character.isDigit(cCharAt)) {
                if (!z2 && i10 > i4) {
                    dVar.add(new f(lowerCase.substring(i4, i10), true));
                    d dVar3 = new d();
                    dVar.add(dVar3);
                    arrayDeque.push(dVar3);
                    dVar = dVar3;
                    i4 = i10;
                }
                z2 = true;
            } else {
                if (z2 && i10 > i4) {
                    dVar.add(g.a(lowerCase.substring(i4, i10), true));
                    d dVar4 = new d();
                    dVar.add(dVar4);
                    arrayDeque.push(dVar4);
                    dVar = dVar4;
                    i4 = i10;
                }
                z2 = false;
            }
        }
        if (lowerCase.length() > i4) {
            dVar.add(g.a(lowerCase.substring(i4), z2));
        }
        while (!arrayDeque.isEmpty()) {
            d dVar5 = (d) arrayDeque.pop();
            for (int size = dVar5.size() - 1; size >= 0; size--) {
                c cVar = (c) dVar5.get(size);
                if (!cVar.d()) {
                    if (!(cVar instanceof d)) {
                        break;
                    }
                } else {
                    dVar5.remove(size);
                }
            }
        }
        this.f26093a = gVar;
        int iIndexOf = str.indexOf(45);
        if (iIndexOf < 0) {
            strSubstring = null;
        } else {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            str = strSubstring2;
        }
        if (strSubstring != null && (strSubstring.length() == 1 || !strSubstring.startsWith("0"))) {
            c(strSubstring);
        }
        if (!str.contains(".") && !str.startsWith("0")) {
            c(str);
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ".");
        if (stringTokenizer.hasMoreTokens()) {
            b(stringTokenizer);
        }
        if (stringTokenizer.hasMoreTokens()) {
            b(stringTokenizer);
        }
        if (stringTokenizer.hasMoreTokens()) {
            b(stringTokenizer);
        }
        if (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int i11 = ji.a.f25117a;
            if (strNextToken != null && strNextToken.length() != 0) {
                int length = strNextToken.length();
                for (int i12 = 0; i12 < length && Character.isDigit(strNextToken.charAt(i12)); i12++) {
                }
            }
        }
        if (str.contains("..") || str.startsWith(".")) {
            return;
        }
        str.endsWith(".");
    }

    public static Integer b(StringTokenizer stringTokenizer) {
        String strNextToken = stringTokenizer.nextToken();
        if (strNextToken.length() <= 1 || !strNextToken.startsWith("0")) {
            return c(strNextToken);
        }
        return null;
    }

    public static Integer c(String str) {
        int i4 = ji.a.f25117a;
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isDigit(str.charAt(i10))) {
                return null;
            }
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return null;
            }
            return Integer.valueOf((int) j);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        if (hVar == null) {
            return compareTo(new h(hVar.f26093a.f26091a));
        }
        return this.f26093a.f26092b.b(hVar.f26093a.f26092b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && compareTo((h) obj) == 0;
    }

    public final int hashCode() {
        return this.f26093a.f26092b.hashCode() + 11;
    }

    public final String toString() {
        return this.f26093a.f26091a;
    }
}
