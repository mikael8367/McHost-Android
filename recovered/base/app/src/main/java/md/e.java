package md;

import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f28175a = Pattern.compile(",");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f28176b;

    static {
        EnumSet enumSetOf = EnumSet.of(id.a.H);
        EnumSet enumSetOf2 = EnumSet.of(id.a.f23839f);
        EnumSet enumSetOf3 = EnumSet.of(id.a.f23834a);
        EnumSet enumSetOf4 = EnumSet.of(id.a.G);
        EnumSet enumSetOf5 = EnumSet.of(id.a.K, id.a.L, id.a.D, id.a.C, id.a.I, id.a.J);
        EnumSet enumSetOf6 = EnumSet.of(id.a.f23836c, id.a.f23837d, id.a.f23838e, id.a.E, id.a.f23835b);
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetOf5);
        enumSetCopyOf.addAll(enumSetOf6);
        HashMap map = new HashMap();
        f28176b = map;
        map.put("ONE_D_MODE", enumSetCopyOf);
        map.put("PRODUCT_MODE", enumSetOf5);
        map.put("QR_CODE_MODE", enumSetOf);
        map.put("DATA_MATRIX_MODE", enumSetOf2);
        map.put("AZTEC_MODE", enumSetOf3);
        map.put("PDF417_MODE", enumSetOf4);
    }
}
