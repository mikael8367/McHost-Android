package mi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends rh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28185a = new ArrayList();

    public static String e(uh.d dVar) {
        List list = (List) dVar.f33637a.stream().flatMap(new hb.j(1)).flatMap(new hb.j(2)).sorted().distinct().map(new hb.j(3)).collect(Collectors.toList());
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            sb2.append((String) list.get(i4));
            int i10 = size - 2;
            if (i4 < i10) {
                sb2.append(", ");
            } else if (i4 == i10) {
                if (size >= 3) {
                    sb2.append(',');
                }
                sb2.append(" or ");
            }
        }
        return sb2.toString();
    }

    public static String f(rh.c cVar, String str) {
        String strA;
        char cCharAt;
        StringBuilder sb2 = new StringBuilder("Unexpected ");
        int i4 = cVar.f31637a;
        if (i4 == -1) {
            strA = "end of input";
        } else if (i4 != 16) {
            strA = cVar.a();
            int length = strA.length();
            if (length == 0 || ((cCharAt = strA.charAt(0)) != '\'' && cCharAt != '\"')) {
                strA = "'" + ((Object) t.c(cVar.a())) + '\'';
                break;
            }
            for (int i10 = 1; i10 < length; i10++) {
                if (strA.charAt(i10) != cCharAt) {
                    strA = "'" + ((Object) t.c(cVar.a())) + '\'';
                    break;
                }
            }
        } else {
            strA = "end of line";
        }
        return a4.a.j(sb2, strA, ", expected ", str);
    }

    @Override // rh.a
    public final void d(rh.p pVar, Object obj, int i4, int i10, String str, rh.n nVar) {
        int i11 = i10 + 1;
        if (i4 < 1) {
            throw new IllegalArgumentException("line must be >= 1");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("column must be >= 1");
        }
        x xVar = new x(i4, i11);
        if ((nVar instanceof rh.f) || (nVar instanceof rh.j)) {
            rh.c cVar = nVar.f31671d;
            rh.p pVar2 = nVar.f31668a;
            g(new w(f(cVar, e(pVar2 != null ? pVar2.a().b(nVar.f31672e, nVar.f31669b) : null)), xVar));
        } else if ((obj instanceof rh.c) && (pVar instanceof rh.l)) {
            g(new w(f((rh.c) obj, e(((rh.l) pVar).g())), xVar));
        } else {
            g(new w(str, xVar));
        }
    }

    public final void g(w wVar) {
        this.f28185a.add(wVar);
    }
}
