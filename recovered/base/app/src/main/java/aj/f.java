package aj;

import java.util.Base64;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1008a;

    @Override // aj.c
    public final Object b(hj.d node) {
        int i4;
        switch (this.f1008a) {
            case 0:
                throw new d(null, null, "could not determine a constructor for the tag " + node.f23477a, node.f23478b, null);
            case 1:
                return Base64.getDecoder().decode(((hj.g) node).j.replaceAll("\\s", ""));
            case 2:
                return i.f1014q.get(((hj.g) node).j.toLowerCase());
            case 3:
                String strReplaceAll = ((hj.g) node).j.replaceAll("_", "");
                if (strReplaceAll.isEmpty()) {
                    bj.a aVar = node.f23478b;
                    throw new d("while constructing a float", aVar, "found empty value", aVar, null);
                }
                char cCharAt = strReplaceAll.charAt(0);
                if (cCharAt == '-') {
                    strReplaceAll = strReplaceAll.substring(1);
                    i4 = -1;
                } else {
                    if (cCharAt == '+') {
                        strReplaceAll = strReplaceAll.substring(1);
                    }
                    i4 = 1;
                }
                String lowerCase = strReplaceAll.toLowerCase();
                if (".inf".equals(lowerCase)) {
                    return Double.valueOf(i4 == -1 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                }
                if (".nan".equals(lowerCase)) {
                    return Double.valueOf(Double.NaN);
                }
                if (strReplaceAll.indexOf(58) == -1) {
                    return Double.valueOf(Double.valueOf(strReplaceAll).doubleValue() * ((double) i4));
                }
                String[] strArrSplit = strReplaceAll.split(":");
                int length = strArrSplit.length;
                double d10 = 0.0d;
                int i10 = 1;
                for (int i11 = 0; i11 < length; i11++) {
                    d10 += Double.parseDouble(strArrSplit[(length - i11) - 1]) * ((double) i10);
                    i10 *= 60;
                }
                return Double.valueOf(((double) i4) * d10);
            case 4:
                if (node == null) {
                    return null;
                }
                return null;
            case 5:
                return ((hj.g) node).j;
            default:
                m.f(node, "node");
                return "UTF8";
        }
    }
}
