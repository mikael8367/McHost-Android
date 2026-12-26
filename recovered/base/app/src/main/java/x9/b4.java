package x9;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.measurement.b9;
import com.google.android.gms.internal.measurement.ba;
import com.google.android.gms.internal.measurement.da;
import com.google.android.gms.internal.measurement.e8;
import com.google.android.gms.internal.measurement.e9;
import com.google.android.gms.internal.measurement.ea;
import com.google.android.gms.internal.measurement.fa;
import com.google.android.gms.internal.measurement.g8;
import com.google.android.gms.internal.measurement.g9;
import com.google.android.gms.internal.measurement.i8;
import com.google.android.gms.internal.measurement.j8;
import com.google.android.gms.internal.measurement.j9;
import com.google.android.gms.internal.measurement.k9;
import com.google.android.gms.internal.measurement.m9;
import com.google.android.gms.internal.measurement.n9;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.q9;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.r9;
import com.google.android.gms.internal.measurement.u9;
import com.google.android.gms.internal.measurement.v9;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.z9;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b4 extends u3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f35397e;

    public static u B(com.google.android.gms.internal.measurement.b bVar) {
        Object obj;
        Bundle bundleD = D(bVar.f17059c, true);
        String string = (!bundleD.containsKey("_o") || (obj = bundleD.get("_o")) == null) ? "app" : obj.toString();
        String strG = w1.g(bVar.f17057a, w1.f35790a, w1.f35795f);
        if (strG == null) {
            strG = bVar.f17057a;
        }
        return new u(strG, new t(bundleD), string, bVar.f17058b, 0L);
    }

    public static Bundle D(Map map, boolean z2) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z2) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList2.add(D((Map) arrayList.get(i4), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void G(n9 n9Var, String str, Long l10) {
        List listI = n9Var.i();
        int i4 = 0;
        while (true) {
            if (i4 >= listI.size()) {
                i4 = -1;
                break;
            } else if (str.equals(((r9) listI.get(i4)).u())) {
                break;
            } else {
                i4++;
            }
        }
        q9 q9VarF = r9.F();
        q9VarF.i(str);
        q9VarF.l(l10.longValue());
        if (i4 < 0) {
            n9Var.n(q9VarF);
        } else {
            n9Var.c();
            ((o9) n9Var.f17106b).K(i4, (r9) q9VarF.f());
        }
    }

    public static final Bundle H(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r9 r9Var = (r9) it.next();
            String strU = r9Var.u();
            if (r9Var.B()) {
                bundle.putDouble(strU, r9Var.C());
            } else if (r9Var.z()) {
                bundle.putFloat(strU, r9Var.A());
            } else if (r9Var.v()) {
                bundle.putString(strU, r9Var.w());
            } else if (r9Var.x()) {
                bundle.putLong(strU, r9Var.y());
            }
        }
        return bundle;
    }

    public static final r9 J(o9 o9Var, String str) {
        for (r9 r9Var : o9Var.v()) {
            if (r9Var.u().equals(str)) {
                return r9Var;
            }
        }
        return null;
    }

    public static final String K(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final Serializable L(o9 o9Var, String str) {
        r9 r9VarJ = J(o9Var, str);
        if (r9VarJ == null) {
            return null;
        }
        return R(r9VarJ);
    }

    public static final void O(int i4, StringBuilder sb2) {
        for (int i10 = 0; i10 < i4; i10++) {
            sb2.append("  ");
        }
    }

    public static final void P(Uri.Builder builder, String str, String str2, HashSet hashSet) {
        if (hashSet.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static final String Q(boolean z2, boolean z8, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        if (z2) {
            sb2.append("Dynamic ");
        }
        if (z8) {
            sb2.append("Sequence ");
        }
        if (z10) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable R(r9 r9Var) {
        if (r9Var.v()) {
            return r9Var.w();
        }
        if (r9Var.x()) {
            return Long.valueOf(r9Var.y());
        }
        if (r9Var.B()) {
            return Double.valueOf(r9Var.C());
        }
        if (r9Var.E() > 0) {
            return m0(r9Var.D());
        }
        return null;
    }

    public static final void S(Uri.Builder builder, String[] strArr, Bundle bundle, HashSet hashSet) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                P(builder, str3, string, hashSet);
            }
        }
    }

    public static final void T(StringBuilder sb2, String str, z9 z9Var) {
        if (z9Var == null) {
            return;
        }
        O(3, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (z9Var.w() != 0) {
            O(4, sb2);
            sb2.append("results: ");
            int i4 = 0;
            for (Long l10 : z9Var.v()) {
                int i10 = i4 + 1;
                if (i4 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i4 = i10;
            }
            sb2.append('\n');
        }
        if (z9Var.u() != 0) {
            O(4, sb2);
            sb2.append("status: ");
            int i11 = 0;
            for (Long l11 : z9Var.t()) {
                int i12 = i11 + 1;
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i11 = i12;
            }
            sb2.append('\n');
        }
        if (z9Var.y() != 0) {
            O(4, sb2);
            sb2.append("dynamic_filter_timestamps: {");
            int i13 = 0;
            for (m9 m9Var : z9Var.x()) {
                int i14 = i13 + 1;
                if (i13 != 0) {
                    sb2.append(", ");
                }
                sb2.append(m9Var.t() ? Integer.valueOf(m9Var.u()) : null);
                sb2.append(":");
                sb2.append(m9Var.v() ? Long.valueOf(m9Var.w()) : null);
                i13 = i14;
            }
            sb2.append("}\n");
        }
        if (z9Var.A() != 0) {
            O(4, sb2);
            sb2.append("sequence_filter_timestamps: {");
            int i15 = 0;
            for (ba baVar : z9Var.z()) {
                int i16 = i15 + 1;
                if (i15 != 0) {
                    sb2.append(", ");
                }
                sb2.append(baVar.t() ? Integer.valueOf(baVar.u()) : null);
                sb2.append(": [");
                Iterator it = baVar.v().iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    int i18 = i17 + 1;
                    if (i17 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i17 = i18;
                }
                sb2.append("]");
                i15 = i16;
            }
            sb2.append("}\n");
        }
        O(3, sb2);
        sb2.append("}\n");
    }

    public static final void U(StringBuilder sb2, int i4, String str, Object obj) {
        if (obj == null) {
            return;
        }
        O(i4 + 1, sb2);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static final void V(StringBuilder sb2, int i4, String str, g8 g8Var) {
        String str2;
        if (g8Var == null) {
            return;
        }
        O(i4, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (g8Var.t()) {
            int iD = g8Var.D();
            if (iD == 1) {
                str2 = "UNKNOWN_COMPARISON_TYPE";
            } else if (iD == 2) {
                str2 = "LESS_THAN";
            } else if (iD != 3) {
                str2 = iD != 4 ? "BETWEEN" : "EQUAL";
            } else {
                str2 = "GREATER_THAN";
            }
            U(sb2, i4, "comparison_type", str2);
        }
        if (g8Var.u()) {
            U(sb2, i4, "match_as_float", Boolean.valueOf(g8Var.v()));
        }
        if (g8Var.w()) {
            U(sb2, i4, "comparison_value", g8Var.x());
        }
        if (g8Var.y()) {
            U(sb2, i4, "min_comparison_value", g8Var.z());
        }
        if (g8Var.A()) {
            U(sb2, i4, "max_comparison_value", g8Var.B());
        }
        O(i4, sb2);
        sb2.append("}\n");
    }

    public static boolean d0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean e0(com.google.android.gms.internal.measurement.o1 o1Var, int i4) {
        if (i4 < ((com.google.android.gms.internal.measurement.v1) o1Var).f17703c * 64) {
            return ((1 << (i4 % 64)) & ((Long) ((com.google.android.gms.internal.measurement.v1) o1Var).get(i4 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList f0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i4 = 0; i4 < length; i4++) {
            long j = 0;
            for (int i10 = 0; i10 < 64; i10++) {
                int i11 = (i4 * 64) + i10;
                if (i11 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i11)) {
                    j |= 1 << i10;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static com.google.android.gms.internal.measurement.d1 k0(com.google.android.gms.internal.measurement.d1 d1Var, byte[] bArr) throws com.google.android.gms.internal.measurement.r1 {
        com.google.android.gms.internal.measurement.x0 x0VarA = com.google.android.gms.internal.measurement.x0.a();
        if (x0VarA != null) {
            d1Var.getClass();
            d1Var.h(bArr, bArr.length, x0VarA);
            return d1Var;
        }
        d1Var.getClass();
        int length = bArr.length;
        int i4 = com.google.android.gms.internal.measurement.n0.f17470a;
        d1Var.h(bArr, length, com.google.android.gms.internal.measurement.x0.f17780b);
        return d1Var;
    }

    public static int l0(v9 v9Var, String str) {
        for (int i4 = 0; i4 < ((w9) v9Var.f17106b).a2(); i4++) {
            if (str.equals(((w9) v9Var.f17106b).b2(i4).v())) {
                return i4;
            }
        }
        return -1;
    }

    public static Bundle[] m0(com.google.android.gms.internal.measurement.p1 p1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = p1Var.iterator();
        while (it.hasNext()) {
            r9 r9Var = (r9) it.next();
            if (r9Var != null) {
                Bundle bundle = new Bundle();
                for (r9 r9Var2 : r9Var.D()) {
                    if (r9Var2.v()) {
                        bundle.putString(r9Var2.u(), r9Var2.w());
                    } else if (r9Var2.x()) {
                        bundle.putLong(r9Var2.u(), r9Var2.y());
                    } else if (r9Var2.B()) {
                        bundle.putDouble(r9Var2.u(), r9Var2.C());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static HashMap n0(Bundle bundle, boolean z2) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z8 = obj instanceof Parcelable[];
            if (z8 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z2) {
                    ArrayList arrayList = new ArrayList();
                    if (z8) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(n0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            Object obj2 = arrayList2.get(i4);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(n0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(n0((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public final void E(Map map) {
        long epochMilli;
        j1 j1Var = (j1) this.f20791a;
        String strK = K("Date", map);
        if (TextUtils.isEmpty(strK)) {
            return;
        }
        try {
            epochMilli = ZonedDateTime.parse(strK, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
        } catch (DateTimeParseException unused) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.f(strK, "Unable to parse header time, time");
            epochMilli = 0;
        }
        if (epochMilli > 0) {
            j1Var.G.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            x();
            if (this.f35397e == 0) {
                this.f35396d = jElapsedRealtime;
                this.f35397e = epochMilli;
            }
        }
    }

    public final long F(long j) {
        x();
        long j10 = this.f35397e;
        if (j10 == 0 || j == 0) {
            return 0L;
        }
        return (j10 - this.f35396d) + j;
    }

    public final void M(StringBuilder sb2, int i4, com.google.android.gms.internal.measurement.p1 p1Var) {
        if (p1Var == null) {
            return;
        }
        int i10 = i4 + 1;
        Iterator it = p1Var.iterator();
        while (it.hasNext()) {
            r9 r9Var = (r9) it.next();
            if (r9Var != null) {
                O(i10, sb2);
                sb2.append("param {\n");
                U(sb2, i10, MediationMetaData.KEY_NAME, r9Var.t() ? ((j1) this.f20791a).F.b(r9Var.u()) : null);
                U(sb2, i10, "string_value", r9Var.v() ? r9Var.w() : null);
                U(sb2, i10, "int_value", r9Var.x() ? Long.valueOf(r9Var.y()) : null);
                U(sb2, i10, "double_value", r9Var.B() ? Double.valueOf(r9Var.C()) : null);
                if (r9Var.E() > 0) {
                    M(sb2, i10, r9Var.D());
                }
                O(i10, sb2);
                sb2.append("}\n");
            }
        }
    }

    public final void N(StringBuilder sb2, int i4, e8 e8Var) {
        String str;
        if (e8Var == null) {
            return;
        }
        O(i4, sb2);
        sb2.append("filter {\n");
        if (e8Var.x()) {
            U(sb2, i4, "complement", Boolean.valueOf(e8Var.y()));
        }
        if (e8Var.z()) {
            U(sb2, i4, "param_name", ((j1) this.f20791a).F.b(e8Var.A()));
        }
        if (e8Var.t()) {
            int i10 = i4 + 1;
            j8 j8VarU = e8Var.u();
            if (j8VarU != null) {
                O(i10, sb2);
                sb2.append("string_filter {\n");
                if (j8VarU.t()) {
                    switch (j8VarU.B()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    U(sb2, i10, "match_type", str);
                }
                if (j8VarU.u()) {
                    U(sb2, i10, "expression", j8VarU.v());
                }
                if (j8VarU.w()) {
                    U(sb2, i10, "case_sensitive", Boolean.valueOf(j8VarU.x()));
                }
                if (j8VarU.z() > 0) {
                    O(i4 + 2, sb2);
                    sb2.append("expression_list {\n");
                    for (String str2 : j8VarU.y()) {
                        O(i4 + 3, sb2);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                O(i10, sb2);
                sb2.append("}\n");
            }
        }
        if (e8Var.v()) {
            V(sb2, i4 + 1, "number_filter", e8Var.w());
        }
        O(i4, sb2);
        sb2.append("}\n");
    }

    public final void W(ea eaVar, Object obj) {
        w8.z.h(obj);
        eaVar.c();
        ((fa) eaVar.f17106b).I();
        eaVar.c();
        ((fa) eaVar.f17106b).K();
        eaVar.c();
        ((fa) eaVar.f17106b).M();
        if (obj instanceof String) {
            eaVar.c();
            ((fa) eaVar.f17106b).H((String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            eaVar.c();
            ((fa) eaVar.f17106b).J(jLongValue);
        } else if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            eaVar.c();
            ((fa) eaVar.f17106b).L(dDoubleValue);
        } else {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final void X(q9 q9Var, Object obj) {
        q9Var.c();
        ((r9) q9Var.f17106b).I();
        q9Var.c();
        ((r9) q9Var.f17106b).K();
        q9Var.c();
        ((r9) q9Var.f17106b).M();
        q9Var.c();
        ((r9) q9Var.f17106b).P();
        if (obj instanceof String) {
            q9Var.j((String) obj);
            return;
        }
        if (obj instanceof Long) {
            q9Var.l(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            q9Var.c();
            ((r9) q9Var.f17106b).L(dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                q9 q9VarF = r9.F();
                for (String str : bundle.keySet()) {
                    q9 q9VarF2 = r9.F();
                    q9VarF2.i(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        q9VarF2.l(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        q9VarF2.j((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        q9VarF2.c();
                        ((r9) q9VarF2.f17106b).L(dDoubleValue2);
                    }
                    q9VarF.c();
                    ((r9) q9VarF.f17106b).N((r9) q9VarF2.f());
                }
                if (((r9) q9VarF.f17106b).E() > 0) {
                    arrayList.add((r9) q9VarF.f());
                }
            }
        }
        q9Var.c();
        ((r9) q9Var.f17106b).O(arrayList);
    }

    public final o3 Y(String str, v9 v9Var, n9 n9Var, String str2) {
        int iIndexOf;
        r4.a();
        j1 j1Var = (j1) this.f20791a;
        g gVar = j1Var.f35597d;
        if (!gVar.K(str, e0.O0)) {
            return null;
        }
        j1Var.G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet(Arrays.asList(gVar.F(str, e0.f35495t0).split(",")));
        z3 z3Var = this.f35702b;
        w3 w3Var = z3Var.F;
        d1 d1Var = z3Var.f35874a;
        d1 d1Var2 = w3Var.f35702b.f35874a;
        z3.T(d1Var2);
        String strM = d1Var2.M(str);
        Uri.Builder builder = new Uri.Builder();
        g gVar2 = ((j1) w3Var.f20791a).f35597d;
        builder.scheme(gVar2.F(str, e0.f35481m0));
        if (TextUtils.isEmpty(strM)) {
            builder.authority(gVar2.F(str, e0.f35483n0));
        } else {
            String strF = gVar2.F(str, e0.f35483n0);
            StringBuilder sb2 = new StringBuilder(s.f0.h(1, strM) + String.valueOf(strF).length());
            sb2.append(strM);
            sb2.append(".");
            sb2.append(strF);
            builder.authority(sb2.toString());
        }
        builder.path(gVar2.F(str, e0.f35485o0));
        P(builder, "gmp_app_id", ((w9) v9Var.f17106b).I(), hashSet);
        gVar.E();
        P(builder, "gmp_version", String.valueOf(161000L), hashSet);
        String strC = ((w9) v9Var.f17106b).C();
        d0 d0Var = e0.R0;
        if (gVar.K(str, d0Var)) {
            z3.T(d1Var);
            if (d1Var.T(str)) {
                strC = "";
            }
        }
        P(builder, "app_instance_id", strC, hashSet);
        P(builder, "rdid", ((w9) v9Var.f17106b).z(), hashSet);
        P(builder, "bundle_id", v9Var.q(), hashSet);
        String strP = n9Var.p();
        String strG = w1.g(strP, w1.f35795f, w1.f35790a);
        if (true != TextUtils.isEmpty(strG)) {
            strP = strG;
        }
        P(builder, "app_event_name", strP, hashSet);
        P(builder, "app_version", String.valueOf(((w9) v9Var.f17106b).O()), hashSet);
        String strN2 = ((w9) v9Var.f17106b).n2();
        if (gVar.K(str, d0Var)) {
            z3.T(d1Var);
            if (d1Var.S(str) && !TextUtils.isEmpty(strN2) && (iIndexOf = strN2.indexOf(".")) != -1) {
                strN2 = strN2.substring(0, iIndexOf);
            }
        }
        P(builder, "os_version", strN2, hashSet);
        P(builder, "timestamp", String.valueOf(n9Var.r()), hashSet);
        boolean zB = ((w9) v9Var.f17106b).B();
        String str3 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        if (zB) {
            P(builder, "lat", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, hashSet);
        }
        P(builder, "privacy_sandbox_version", String.valueOf(((w9) v9Var.f17106b).K0()), hashSet);
        P(builder, "trigger_uri_source", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, hashSet);
        P(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), hashSet);
        P(builder, "request_uuid", str2, hashSet);
        List<r9> listI = n9Var.i();
        Bundle bundle = new Bundle();
        for (r9 r9Var : listI) {
            String strU = r9Var.u();
            if (r9Var.B()) {
                bundle.putString(strU, String.valueOf(r9Var.C()));
            } else if (r9Var.z()) {
                bundle.putString(strU, String.valueOf(r9Var.A()));
            } else if (r9Var.v()) {
                bundle.putString(strU, r9Var.w());
            } else if (r9Var.x()) {
                bundle.putString(strU, String.valueOf(r9Var.y()));
            }
        }
        S(builder, gVar.F(str, e0.f35493s0).split("\\|"), bundle, hashSet);
        List<fa> listUnmodifiableList = Collections.unmodifiableList(((w9) v9Var.f17106b).Z1());
        Bundle bundle2 = new Bundle();
        for (fa faVar : listUnmodifiableList) {
            String strV = faVar.v();
            if (faVar.C()) {
                bundle2.putString(strV, String.valueOf(faVar.D()));
            } else if (faVar.A()) {
                bundle2.putString(strV, String.valueOf(faVar.B()));
            } else if (faVar.w()) {
                bundle2.putString(strV, faVar.x());
            } else if (faVar.y()) {
                bundle2.putString(strV, String.valueOf(faVar.z()));
            }
        }
        S(builder, gVar.F(str, e0.f35491r0).split("\\|"), bundle2, hashSet);
        if (true != ((w9) v9Var.f17106b).H0()) {
            str3 = "0";
        }
        P(builder, "dma", str3, hashSet);
        if (!((w9) v9Var.f17106b).J0().isEmpty()) {
            P(builder, "dma_cps", ((w9) v9Var.f17106b).J0(), hashSet);
        }
        if (((w9) v9Var.f17106b).P0()) {
            b9 b9VarQ0 = ((w9) v9Var.f17106b).Q0();
            if (!b9VarQ0.H().isEmpty()) {
                P(builder, "dl_gclid", b9VarQ0.H(), hashSet);
            }
            if (!b9VarQ0.J().isEmpty()) {
                P(builder, "dl_gbraid", b9VarQ0.J(), hashSet);
            }
            if (!b9VarQ0.L().isEmpty()) {
                P(builder, "dl_gs", b9VarQ0.L(), hashSet);
            }
            if (b9VarQ0.N() > 0) {
                P(builder, "dl_ss_ts", String.valueOf(b9VarQ0.N()), hashSet);
            }
            if (!b9VarQ0.P().isEmpty()) {
                P(builder, "mr_gclid", b9VarQ0.P(), hashSet);
            }
            if (!b9VarQ0.R().isEmpty()) {
                P(builder, "mr_gbraid", b9VarQ0.R(), hashSet);
            }
            if (!b9VarQ0.T().isEmpty()) {
                P(builder, "mr_gs", b9VarQ0.T(), hashSet);
            }
            if (b9VarQ0.V() > 0) {
                P(builder, "mr_click_ts", String.valueOf(b9VarQ0.V()), hashSet);
            }
        }
        return new o3(builder.build().toString(), jCurrentTimeMillis, 1);
    }

    public final o9 Z(q qVar) {
        n9 n9VarJ = o9.J();
        long j = qVar.f35693f;
        n9VarJ.c();
        ((o9) n9VarJ.f17106b).R(j);
        long j10 = qVar.f35692e;
        n9VarJ.c();
        ((o9) n9VarJ.f17106b).t(j10);
        t tVar = qVar.f35694g;
        Objects.requireNonNull(tVar);
        Bundle bundle = tVar.f35746a;
        for (String str : bundle.keySet()) {
            q9 q9VarF = r9.F();
            q9VarF.i(str);
            Object obj = bundle.get(str);
            w8.z.h(obj);
            X(q9VarF, obj);
            n9VarJ.n(q9VarF);
        }
        String str2 = qVar.f35690c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            q9 q9VarF2 = r9.F();
            q9VarF2.i("_o");
            q9VarF2.j(str2);
            n9VarJ.m((r9) q9VarF2.f());
        }
        return (o9) n9VarJ.f();
    }

    public final String a0(u9 u9Var) {
        String str;
        String str2;
        String str3;
        e9 e9VarM0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nbatch {\n");
        if (u9Var.y()) {
            U(sb2, 0, "upload_subdomain", u9Var.z());
        }
        if (u9Var.w()) {
            U(sb2, 0, "sgtm_join_id", u9Var.x());
        }
        for (w9 w9Var : u9Var.t()) {
            if (w9Var != null) {
                O(1, sb2);
                sb2.append("bundle {\n");
                if (w9Var.T()) {
                    U(sb2, 1, "protocol_version", Integer.valueOf(w9Var.T0()));
                }
                j1 j1Var = (j1) this.f20791a;
                g gVar = j1Var.f35597d;
                p0 p0Var = j1Var.F;
                if (gVar.K(w9Var.t(), e0.M0) && w9Var.z0()) {
                    U(sb2, 1, "session_stitching_token", w9Var.A0());
                }
                U(sb2, 1, "platform", w9Var.m2());
                if (w9Var.v()) {
                    U(sb2, 1, "gmp_version", Long.valueOf(w9Var.w()));
                }
                if (w9Var.x()) {
                    U(sb2, 1, "uploading_gmp_version", Long.valueOf(w9Var.y()));
                }
                if (w9Var.v0()) {
                    U(sb2, 1, "dynamite_version", Long.valueOf(w9Var.w0()));
                }
                if (w9Var.P()) {
                    U(sb2, 1, "config_version", Long.valueOf(w9Var.Q()));
                }
                U(sb2, 1, "gmp_app_id", w9Var.I());
                U(sb2, 1, "app_id", w9Var.t());
                U(sb2, 1, "app_version", w9Var.u());
                if (w9Var.N()) {
                    U(sb2, 1, "app_version_major", Integer.valueOf(w9Var.O()));
                }
                U(sb2, 1, "firebase_instance_id", w9Var.M());
                if (w9Var.D()) {
                    U(sb2, 1, "dev_cert_hash", Long.valueOf(w9Var.E()));
                }
                U(sb2, 1, "app_store", w9Var.s2());
                if (w9Var.c2()) {
                    U(sb2, 1, "upload_timestamp_millis", Long.valueOf(w9Var.d2()));
                }
                if (w9Var.e2()) {
                    U(sb2, 1, "start_timestamp_millis", Long.valueOf(w9Var.f2()));
                }
                if (w9Var.g2()) {
                    U(sb2, 1, "end_timestamp_millis", Long.valueOf(w9Var.h2()));
                }
                if (w9Var.i2()) {
                    U(sb2, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(w9Var.j2()));
                }
                if (w9Var.k2()) {
                    U(sb2, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(w9Var.l2()));
                }
                U(sb2, 1, "app_instance_id", w9Var.C());
                U(sb2, 1, "resettable_device_id", w9Var.z());
                U(sb2, 1, "ds_id", w9Var.S());
                if (w9Var.A()) {
                    U(sb2, 1, "limited_ad_tracking", Boolean.valueOf(w9Var.B()));
                }
                U(sb2, 1, "os_version", w9Var.n2());
                U(sb2, 1, "device_model", w9Var.o2());
                U(sb2, 1, "user_default_language", w9Var.p2());
                if (w9Var.q2()) {
                    U(sb2, 1, "time_zone_offset_minutes", Integer.valueOf(w9Var.r2()));
                }
                if (w9Var.F()) {
                    U(sb2, 1, "bundle_sequential_index", Integer.valueOf(w9Var.G()));
                }
                if (w9Var.N0()) {
                    U(sb2, 1, "delivery_index", Integer.valueOf(w9Var.O0()));
                }
                if (w9Var.J()) {
                    U(sb2, 1, "service_upload", Boolean.valueOf(w9Var.K()));
                }
                U(sb2, 1, "health_monitor", w9Var.H());
                if (w9Var.t0()) {
                    U(sb2, 1, "retry_counter", Integer.valueOf(w9Var.u0()));
                }
                if (w9Var.x0()) {
                    U(sb2, 1, "consent_signals", w9Var.y0());
                }
                if (w9Var.G0()) {
                    U(sb2, 1, "is_dma_region", Boolean.valueOf(w9Var.H0()));
                }
                if (w9Var.I0()) {
                    U(sb2, 1, "core_platform_services", w9Var.J0());
                }
                if (w9Var.E0()) {
                    U(sb2, 1, "consent_diagnostics", w9Var.F0());
                }
                if (w9Var.B0()) {
                    U(sb2, 1, "target_os_version", Long.valueOf(w9Var.C0()));
                }
                r4.a();
                if (gVar.K(w9Var.t(), e0.O0)) {
                    U(sb2, 1, "ad_services_version", Integer.valueOf(w9Var.K0()));
                    if (w9Var.L0() && (e9VarM0 = w9Var.M0()) != null) {
                        O(2, sb2);
                        sb2.append("attribution_eligibility_status {\n");
                        U(sb2, 2, "eligible", Boolean.valueOf(e9VarM0.t()));
                        U(sb2, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(e9VarM0.u()));
                        U(sb2, 2, "pre_r", Boolean.valueOf(e9VarM0.v()));
                        U(sb2, 2, "r_extensions_too_old", Boolean.valueOf(e9VarM0.w()));
                        U(sb2, 2, "adservices_extension_too_old", Boolean.valueOf(e9VarM0.x()));
                        U(sb2, 2, "ad_storage_not_allowed", Boolean.valueOf(e9VarM0.y()));
                        U(sb2, 2, "measurement_manager_disabled", Boolean.valueOf(e9VarM0.z()));
                        O(2, sb2);
                        sb2.append("}\n");
                    }
                }
                if (w9Var.P0()) {
                    b9 b9VarQ0 = w9Var.Q0();
                    O(2, sb2);
                    sb2.append("ad_campaign_info {\n");
                    if (b9VarQ0.G()) {
                        U(sb2, 2, "deep_link_gclid", b9VarQ0.H());
                    }
                    if (b9VarQ0.I()) {
                        U(sb2, 2, "deep_link_gbraid", b9VarQ0.J());
                    }
                    if (b9VarQ0.K()) {
                        U(sb2, 2, "deep_link_gad_source", b9VarQ0.L());
                    }
                    if (b9VarQ0.W()) {
                        U(sb2, 2, "deep_link_url", b9VarQ0.X());
                    }
                    if (b9VarQ0.M()) {
                        U(sb2, 2, "deep_link_session_millis", Long.valueOf(b9VarQ0.N()));
                    }
                    if (b9VarQ0.O()) {
                        U(sb2, 2, "market_referrer_gclid", b9VarQ0.P());
                    }
                    if (b9VarQ0.Q()) {
                        U(sb2, 2, "market_referrer_gbraid", b9VarQ0.R());
                    }
                    if (b9VarQ0.S()) {
                        U(sb2, 2, "market_referrer_gad_source", b9VarQ0.T());
                    }
                    if (b9VarQ0.U()) {
                        U(sb2, 2, "market_referrer_click_millis", Long.valueOf(b9VarQ0.V()));
                    }
                    O(2, sb2);
                    sb2.append("}\n");
                }
                if (w9Var.U()) {
                    U(sb2, 1, "batching_timestamp_millis", Long.valueOf(w9Var.V()));
                }
                if (w9Var.R0()) {
                    da daVarS0 = w9Var.S0();
                    O(2, sb2);
                    sb2.append("sgtm_diagnostics {\n");
                    int iX = daVarS0.x();
                    if (iX == 1) {
                        str2 = "UPLOAD_TYPE_UNKNOWN";
                    } else if (iX == 2) {
                        str2 = "GA_UPLOAD";
                    } else if (iX != 3) {
                        str2 = iX != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD";
                    } else {
                        str2 = "SDK_CLIENT_UPLOAD";
                    }
                    U(sb2, 2, "upload_type", str2);
                    U(sb2, 2, "client_upload_eligibility", hc.C(daVarS0.t()));
                    int iY = daVarS0.y();
                    if (iY == 1) {
                        str3 = "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN";
                    } else if (iY == 2) {
                        str3 = "SERVICE_UPLOAD_ELIGIBLE";
                    } else if (iY == 3) {
                        str3 = "NOT_IN_ROLLOUT";
                    } else if (iY != 4) {
                        str3 = iY != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO";
                    } else {
                        str3 = "MISSING_SGTM_SETTINGS";
                    }
                    U(sb2, 2, "service_upload_eligibility", str3);
                    O(2, sb2);
                    sb2.append("}\n");
                }
                if (w9Var.W()) {
                    k9 k9VarX = w9Var.X();
                    O(2, sb2);
                    sb2.append("consent_info_extra {\n");
                    for (j9 j9Var : k9VarX.t()) {
                        O(3, sb2);
                        sb2.append("limited_data_modes {\n");
                        int iU = j9Var.u();
                        if (iU == 1) {
                            str = "CONSENT_TYPE_UNSPECIFIED";
                        } else if (iU == 2) {
                            str = "AD_STORAGE";
                        } else if (iU != 3) {
                            str = iU != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA";
                        } else {
                            str = "ANALYTICS_STORAGE";
                        }
                        U(sb2, 3, HandleInvocationsFromAdViewer.KEY_AD_TYPE, str);
                        int iV = j9Var.v();
                        U(sb2, 3, "mode", iV != 1 ? iV != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        O(3, sb2);
                        sb2.append("}\n");
                    }
                    O(2, sb2);
                    sb2.append("}\n");
                }
                com.google.android.gms.internal.measurement.p1<fa> p1VarZ1 = w9Var.Z1();
                if (p1VarZ1 != null) {
                    for (fa faVar : p1VarZ1) {
                        if (faVar != null) {
                            O(2, sb2);
                            sb2.append("user_property {\n");
                            U(sb2, 2, "set_timestamp_millis", faVar.t() ? Long.valueOf(faVar.u()) : null);
                            U(sb2, 2, MediationMetaData.KEY_NAME, p0Var.c(faVar.v()));
                            U(sb2, 2, "string_value", faVar.x());
                            U(sb2, 2, "int_value", faVar.y() ? Long.valueOf(faVar.z()) : null);
                            U(sb2, 2, "double_value", faVar.C() ? Double.valueOf(faVar.D()) : null);
                            O(2, sb2);
                            sb2.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.p1<g9> p1VarL = w9Var.L();
                if (p1VarL != null) {
                    for (g9 g9Var : p1VarL) {
                        if (g9Var != null) {
                            O(2, sb2);
                            sb2.append("audience_membership {\n");
                            if (g9Var.t()) {
                                U(sb2, 2, "audience_id", Integer.valueOf(g9Var.u()));
                            }
                            if (g9Var.y()) {
                                U(sb2, 2, "new_audience", Boolean.valueOf(g9Var.z()));
                            }
                            T(sb2, "current_data", g9Var.v());
                            if (g9Var.w()) {
                                T(sb2, "previous_data", g9Var.x());
                            }
                            O(2, sb2);
                            sb2.append("}\n");
                        }
                    }
                }
                List<o9> listT1 = w9Var.T1();
                if (listT1 != null) {
                    for (o9 o9Var : listT1) {
                        if (o9Var != null) {
                            O(2, sb2);
                            sb2.append("event {\n");
                            U(sb2, 2, MediationMetaData.KEY_NAME, p0Var.a(o9Var.y()));
                            if (o9Var.z()) {
                                U(sb2, 2, "timestamp_millis", Long.valueOf(o9Var.A()));
                            }
                            if (gVar.K(null, e0.f35463e1) && o9Var.F()) {
                                U(sb2, 2, "corrected_timestamp_millis", Long.valueOf(o9Var.G()));
                            }
                            if (o9Var.B()) {
                                U(sb2, 2, "previous_timestamp_millis", Long.valueOf(o9Var.C()));
                            }
                            if (o9Var.D()) {
                                U(sb2, 2, "count", Integer.valueOf(o9Var.E()));
                            }
                            if (o9Var.w() != 0) {
                                M(sb2, 2, (com.google.android.gms.internal.measurement.p1) o9Var.v());
                            }
                            O(2, sb2);
                            sb2.append("}\n");
                        }
                    }
                }
                O(1, sb2);
                sb2.append("}\n");
            }
        }
        sb2.append("} // End-of-batch\n");
        return sb2.toString();
    }

    public final String b0(i8 i8Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\nproperty_filter {\n");
        if (i8Var.t()) {
            U(sb2, 0, "filter_id", Integer.valueOf(i8Var.u()));
        }
        U(sb2, 0, "property_name", ((j1) this.f20791a).F.c(i8Var.v()));
        String strQ = Q(i8Var.x(), i8Var.y(), i8Var.A());
        if (!strQ.isEmpty()) {
            U(sb2, 0, "filter_type", strQ);
        }
        N(sb2, 1, i8Var.w());
        sb2.append("}\n");
        return sb2.toString();
    }

    public final Parcelable c0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (x8.c unused) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Failed to load parcelable from buffer");
        } finally {
            parcelObtain.recycle();
        }
        return parcelable;
    }

    public final List g0(com.google.android.gms.internal.measurement.o1 o1Var, List list) {
        int i4;
        j1 j1Var = (j1) this.f20791a;
        ArrayList arrayList = new ArrayList(o1Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.E.f(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.E.g("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i10 = size2;
            i4 = size;
            size = i10;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i4);
    }

    public final boolean h0(long j, long j10) {
        if (j == 0 || j10 <= 0) {
            return true;
        }
        ((j1) this.f20791a).G.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j10;
    }

    public final long i0(byte[] bArr) {
        w8.z.h(bArr);
        j1 j1Var = (j1) this.f20791a;
        e4 e4Var = j1Var.E;
        j1.j(e4Var);
        e4Var.x();
        MessageDigest messageDigestS = e4.S();
        if (messageDigestS != null) {
            return e4.T(messageDigestS.digest(bArr));
        }
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.f35750f.e("Failed to get MD5");
        return 0L;
    }

    public final byte[] j0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(e10, "Failed to gzip content");
            throw e10;
        }
    }

    @Override // x9.u3
    public final void A() {
    }
}
