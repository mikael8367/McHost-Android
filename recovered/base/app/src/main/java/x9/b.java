package x9;

import android.util.Log;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.c8;
import com.google.android.gms.internal.measurement.e8;
import com.google.android.gms.internal.measurement.fa;
import com.google.android.gms.internal.measurement.g8;
import com.google.android.gms.internal.measurement.i8;
import com.google.android.gms.internal.measurement.j8;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.r9;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f35376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f35377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f35378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f35379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f35380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f35381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.f1 f35382i;

    public b(c cVar, String str, int i4, com.google.android.gms.internal.measurement.f1 f1Var, int i10) {
        this.f35380g = i10;
        this.f35381h = cVar;
        this.f35374a = str;
        this.f35375b = i4;
        this.f35382i = f1Var;
    }

    public static Boolean c(Boolean bool, boolean z2) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, j8 j8Var, t0 t0Var) {
        List listY;
        w8.z.h(j8Var);
        if (str != null && j8Var.t() && j8Var.B() != 1 && (j8Var.B() != 7 ? j8Var.u() : j8Var.z() != 0)) {
            int iB = j8Var.B();
            boolean zX = j8Var.x();
            String strV = (zX || iB == 2 || iB == 7) ? j8Var.v() : j8Var.v().toUpperCase(Locale.ENGLISH);
            if (j8Var.z() == 0) {
                listY = null;
            } else {
                listY = j8Var.y();
                if (!zX) {
                    ArrayList arrayList = new ArrayList(listY.size());
                    Iterator it = listY.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    listY = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = iB == 2 ? strV : null;
            if (iB != 7 ? strV != null : listY != null && !listY.isEmpty()) {
                if (!zX && iB != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (iB - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != zX ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (t0Var != null) {
                                    t0Var.E.f(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(strV));
                    case 3:
                        return Boolean.valueOf(str.endsWith(strV));
                    case 4:
                        return Boolean.valueOf(str.contains(strV));
                    case 5:
                        return Boolean.valueOf(str.equals(strV));
                    case 6:
                        if (listY != null) {
                            return Boolean.valueOf(listY.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    public static Boolean e(BigDecimal bigDecimal, g8 g8Var, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i4;
        w8.z.h(g8Var);
        if (g8Var.t()) {
            if (g8Var.D() != 1 && (g8Var.D() != 5 ? g8Var.w() : g8Var.y() && g8Var.A())) {
                int iD = g8Var.D();
                try {
                    if (g8Var.D() == 5) {
                        if (b4.d0(g8Var.z()) && b4.d0(g8Var.B())) {
                            BigDecimal bigDecimal5 = new BigDecimal(g8Var.z());
                            bigDecimal4 = new BigDecimal(g8Var.B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (iD == 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                                i4 = iD - 1;
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        if (i4 != 3) {
                                            if (i4 == 4 && bigDecimal3 != null) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d10 != 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                                            }
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (b4.d0(g8Var.x())) {
                        bigDecimal2 = new BigDecimal(g8Var.x());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (iD == 5) {
                            i4 = iD - 1;
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                        if (i4 == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d10 != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i4 = iD - 1;
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                        if (i4 == 4) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) < 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d10 != 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) <= 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                                        }
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0279  */
    /* JADX WARN: Code duplicated, block: B:105:0x0299  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02de  */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:131:0x030a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0310  */
    /* JADX WARN: Code duplicated, block: B:135:0x0324  */
    /* JADX WARN: Code duplicated, block: B:137:0x032a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0332  */
    /* JADX WARN: Code duplicated, block: B:141:0x033c  */
    /* JADX WARN: Code duplicated, block: B:150:0x035f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0368  */
    /* JADX WARN: Code duplicated, block: B:158:0x039f A[EDGE_INSN: B:158:0x039f->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac]] */
    /* JADX WARN: Code duplicated, block: B:159:0x03b2 A[EDGE_INSN: B:159:0x03b2->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac]] */
    /* JADX WARN: Code duplicated, block: B:199:0x0343 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x03c9 A[EDGE_INSN: B:234:0x03c9->B:161:0x03c9 BREAK  A[LOOP:1: B:59:0x0189->B:64:0x01ac], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0365 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x02c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x018f  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac A[LOOP:1: B:59:0x0189->B:64:0x01ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x0210  */
    /* JADX WARN: Code duplicated, block: B:86:0x021c  */
    /* JADX WARN: Code duplicated, block: B:91:0x024c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0260  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean a(Long l10, Long l11, o9 o9Var, long j, r rVar, boolean z2) {
        HashSet hashSet;
        Iterator it;
        q.e eVar;
        Iterator it2;
        Iterator it3;
        e8 e8Var;
        boolean z8;
        String strA;
        Object obj;
        Boolean boolE;
        Boolean boolE2;
        String str;
        g8 g8VarW;
        long j10;
        Boolean boolE3;
        r9 r9Var;
        Long lValueOf;
        Double dValueOf;
        e8 e8Var2;
        Boolean boolE4;
        int i4;
        com.google.android.gms.internal.measurement.y3.a();
        c cVar = this.f35381h;
        j1 j1Var = (j1) cVar.f20791a;
        g gVar = j1Var.f35597d;
        t0 t0Var = j1Var.f35599f;
        p0 p0Var = j1Var.F;
        d0 d0Var = e0.F0;
        String str2 = this.f35374a;
        boolean zK = gVar.K(str2, d0Var);
        c8 c8Var = (c8) this.f35382i;
        long j11 = c8Var.E() ? rVar.f35707e : j;
        j1.l(t0Var);
        xs xsVar = t0Var.J;
        xs xsVar2 = t0Var.E;
        boolean zIsLoggable = Log.isLoggable(t0Var.J(), 2);
        int i10 = this.f35375b;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (zIsLoggable) {
            j1.l(t0Var);
            xsVar.h("Evaluating filter. audience, filter, event", Integer.valueOf(i10), c8Var.t() ? Integer.valueOf(c8Var.u()) : null, p0Var.a(c8Var.v()));
            j1.l(t0Var);
            b4 b4Var = cVar.f35702b.C;
            z3.T(b4Var);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\nevent_filter {\n");
            if (c8Var.t()) {
                i4 = 0;
                b4.U(sb2, 0, "filter_id", Integer.valueOf(c8Var.u()));
            } else {
                i4 = 0;
            }
            b4.U(sb2, i4, "event_name", ((j1) b4Var.f20791a).F.a(c8Var.v()));
            String strQ = b4.Q(c8Var.B(), c8Var.C(), c8Var.E());
            if (!strQ.isEmpty()) {
                b4.U(sb2, 0, "filter_type", strQ);
            }
            if (c8Var.z()) {
                b4.V(sb2, 1, "event_count_filter", c8Var.A());
            }
            if (c8Var.x() > 0) {
                sb2.append("  filters {\n");
                Iterator it4 = c8Var.w().iterator();
                while (it4.hasNext()) {
                    b4Var.N(sb2, 2, (e8) it4.next());
                }
            }
            b4.O(1, sb2);
            sb2.append("}\n}\n");
            xsVar.f(sb2.toString(), "Filter definition");
        }
        if (!c8Var.t() || c8Var.u() > 256) {
            j1.l(t0Var);
            xsVar2.g("Invalid event filter ID. appId, id", t0.G(str2), String.valueOf(c8Var.t() ? Integer.valueOf(c8Var.u()) : null));
            return false;
        }
        boolean z10 = c8Var.B() || c8Var.C() || c8Var.E();
        if (z2 && !z10) {
            j1.l(t0Var);
            xsVar.g("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(i10), c8Var.t() ? Integer.valueOf(c8Var.u()) : null);
            return true;
        }
        String strY = o9Var.y();
        if (!c8Var.z()) {
            hashSet = new HashSet();
            it = c8Var.w().iterator();
            while (true) {
                if (it.hasNext()) {
                    eVar = new q.e(0);
                    it2 = o9Var.v().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = c8Var.w().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    zK = zK;
                                    t0Var = t0Var;
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                e8Var = (e8) it3.next();
                                if (e8Var.x()) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                strA = e8Var.A();
                                if (strA.isEmpty()) {
                                    obj = eVar.get(strA);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                zK = zK;
                                                t0Var = t0Var;
                                                if (obj == null) {
                                                    j1.l(t0Var);
                                                    xsVar2.g("Unknown param type. event, param", p0Var.a(strY), p0Var.b(strA));
                                                    break;
                                                }
                                                j1.l(t0Var);
                                                xsVar.g("Missing param for filter. event, param", p0Var.a(strY), p0Var.b(strA));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            if (e8Var.t()) {
                                                if (e8Var.v()) {
                                                    zK = zK;
                                                    t0Var = t0Var;
                                                    j1.l(t0Var);
                                                    xsVar2.g("No filter for String param. event, param", p0Var.a(strY), p0Var.b(strA));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (b4.d0(str)) {
                                                    zK = zK;
                                                    t0Var = t0Var;
                                                    j1.l(t0Var);
                                                    xsVar2.g("Invalid param value for number filter. event, param", p0Var.a(strY), p0Var.b(strA));
                                                    break;
                                                }
                                                g8VarW = e8Var.w();
                                                if (b4.d0(str)) {
                                                    zK = zK;
                                                    t0Var = t0Var;
                                                    j10 = 0;
                                                    boolE3 = e(new BigDecimal(str), g8VarW, 0.0d);
                                                } else {
                                                    boolE3 = null;
                                                }
                                                if (boolE3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolE3.booleanValue() == z8) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                t0Var = t0Var;
                                                zK = zK;
                                            } else {
                                                j8 j8VarU = e8Var.u();
                                                j1.l(t0Var);
                                                boolE3 = d((String) obj, j8VarU, t0Var);
                                            }
                                            j10 = 0;
                                            if (boolE3 != null) {
                                                break;
                                                break;
                                            }
                                            if (boolE3.booleanValue() == z8) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            t0Var = t0Var;
                                            zK = zK;
                                        } else if (e8Var.v()) {
                                            double dDoubleValue = ((Double) obj).doubleValue();
                                            boolE2 = e(new BigDecimal(dDoubleValue), e8Var.w(), Math.ulp(dDoubleValue));
                                            if (boolE2 != null) {
                                                if (boolE2.booleanValue() == z8) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        } else {
                                            j1.l(t0Var);
                                            xsVar2.g("No number filter for double param. event, param", p0Var.a(strY), p0Var.b(strA));
                                        }
                                    } else if (e8Var.v()) {
                                        boolE = e(new BigDecimal(((Long) obj).longValue()), e8Var.w(), 0.0d);
                                        if (boolE != null) {
                                            if (boolE.booleanValue() == z8) {
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    } else {
                                        j1.l(t0Var);
                                        xsVar2.g("No number filter for long param. event, param", p0Var.a(strY), p0Var.b(strA));
                                    }
                                } else {
                                    j1.l(t0Var);
                                    xsVar2.f(p0Var.a(strY), "Event has empty param name. event");
                                }
                            }
                        } else {
                            r9Var = (r9) it2.next();
                            if (!hashSet.contains(r9Var.u())) {
                                if (r9Var.x()) {
                                    String strU = r9Var.u();
                                    if (r9Var.x()) {
                                        lValueOf = Long.valueOf(r9Var.y());
                                    } else {
                                        lValueOf = null;
                                    }
                                    eVar.put(strU, lValueOf);
                                } else if (r9Var.B()) {
                                    String strU2 = r9Var.u();
                                    if (r9Var.B()) {
                                        dValueOf = Double.valueOf(r9Var.C());
                                    } else {
                                        dValueOf = null;
                                    }
                                    eVar.put(strU2, dValueOf);
                                } else if (r9Var.v()) {
                                    eVar.put(r9Var.u(), r9Var.w());
                                } else {
                                    j1.l(t0Var);
                                    xsVar2.g("Unknown value for param. event, param", p0Var.a(strY), p0Var.b(r9Var.u()));
                                }
                            }
                        }
                    }
                } else {
                    e8Var2 = (e8) it.next();
                    if (e8Var2.A().isEmpty()) {
                        j1.l(t0Var);
                        xsVar2.f(p0Var.a(strY), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(e8Var2.A());
                    }
                }
                zK = zK;
                t0Var = t0Var;
                break;
            }
        }
        try {
            boolE4 = e(new BigDecimal(j11), c8Var.A(), 0.0d);
        } catch (NumberFormatException unused) {
            boolE4 = null;
        }
        if (boolE4 != null) {
            if (boolE4.booleanValue()) {
                hashSet = new HashSet();
                it = c8Var.w().iterator();
                while (true) {
                    if (it.hasNext()) {
                        eVar = new q.e(0);
                        it2 = o9Var.v().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it3 = c8Var.w().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        zK = zK;
                                        t0Var = t0Var;
                                        bool = Boolean.TRUE;
                                        break;
                                    }
                                    e8Var = (e8) it3.next();
                                    if (e8Var.x() || !e8Var.y()) {
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    strA = e8Var.A();
                                    if (strA.isEmpty()) {
                                        obj = eVar.get(strA);
                                        if (obj instanceof Long) {
                                            if (obj instanceof Double) {
                                                if (obj instanceof String) {
                                                    zK = zK;
                                                    t0Var = t0Var;
                                                    if (obj == null) {
                                                        j1.l(t0Var);
                                                        xsVar2.g("Unknown param type. event, param", p0Var.a(strY), p0Var.b(strA));
                                                        break;
                                                    }
                                                    j1.l(t0Var);
                                                    xsVar.g("Missing param for filter. event, param", p0Var.a(strY), p0Var.b(strA));
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                if (e8Var.t()) {
                                                    if (e8Var.v()) {
                                                        zK = zK;
                                                        t0Var = t0Var;
                                                        j1.l(t0Var);
                                                        xsVar2.g("No filter for String param. event, param", p0Var.a(strY), p0Var.b(strA));
                                                        break;
                                                    }
                                                    str = (String) obj;
                                                    if (b4.d0(str)) {
                                                        zK = zK;
                                                        t0Var = t0Var;
                                                        j1.l(t0Var);
                                                        xsVar2.g("Invalid param value for number filter. event, param", p0Var.a(strY), p0Var.b(strA));
                                                        break;
                                                    }
                                                    g8VarW = e8Var.w();
                                                    if (b4.d0(str)) {
                                                        boolE3 = null;
                                                    } else {
                                                        try {
                                                            zK = zK;
                                                            t0Var = t0Var;
                                                            j10 = 0;
                                                            try {
                                                                boolE3 = e(new BigDecimal(str), g8VarW, 0.0d);
                                                            } catch (NumberFormatException unused2) {
                                                                boolE3 = null;
                                                            }
                                                        } catch (NumberFormatException unused3) {
                                                            zK = zK;
                                                            t0Var = t0Var;
                                                            j10 = 0;
                                                        }
                                                    }
                                                    if (boolE3 != null) {
                                                        break;
                                                    }
                                                    if (boolE3.booleanValue() == z8) {
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    t0Var = t0Var;
                                                    zK = zK;
                                                } else {
                                                    j8 j8VarU2 = e8Var.u();
                                                    j1.l(t0Var);
                                                    boolE3 = d((String) obj, j8VarU2, t0Var);
                                                }
                                                j10 = 0;
                                                if (boolE3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolE3.booleanValue() == z8) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                t0Var = t0Var;
                                                zK = zK;
                                            } else if (e8Var.v()) {
                                                j1.l(t0Var);
                                                xsVar2.g("No number filter for double param. event, param", p0Var.a(strY), p0Var.b(strA));
                                            } else {
                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                try {
                                                    boolE2 = e(new BigDecimal(dDoubleValue2), e8Var.w(), Math.ulp(dDoubleValue2));
                                                } catch (NumberFormatException unused4) {
                                                    boolE2 = null;
                                                }
                                                if (boolE2 != null) {
                                                    if (boolE2.booleanValue() == z8) {
                                                        bool = Boolean.FALSE;
                                                    }
                                                }
                                            }
                                        } else if (e8Var.v()) {
                                            j1.l(t0Var);
                                            xsVar2.g("No number filter for long param. event, param", p0Var.a(strY), p0Var.b(strA));
                                        } else {
                                            try {
                                                boolE = e(new BigDecimal(((Long) obj).longValue()), e8Var.w(), 0.0d);
                                            } catch (NumberFormatException unused5) {
                                                boolE = null;
                                            }
                                            if (boolE != null) {
                                                if (boolE.booleanValue() == z8) {
                                                    bool = Boolean.FALSE;
                                                }
                                            }
                                        }
                                    } else {
                                        j1.l(t0Var);
                                        xsVar2.f(p0Var.a(strY), "Event has empty param name. event");
                                    }
                                }
                            } else {
                                r9Var = (r9) it2.next();
                                if (!hashSet.contains(r9Var.u())) {
                                    if (r9Var.x()) {
                                        String strU3 = r9Var.u();
                                        if (r9Var.x()) {
                                            lValueOf = Long.valueOf(r9Var.y());
                                        } else {
                                            lValueOf = null;
                                        }
                                        eVar.put(strU3, lValueOf);
                                    } else if (r9Var.B()) {
                                        String strU4 = r9Var.u();
                                        if (r9Var.B()) {
                                            dValueOf = Double.valueOf(r9Var.C());
                                        } else {
                                            dValueOf = null;
                                        }
                                        eVar.put(strU4, dValueOf);
                                    } else if (r9Var.v()) {
                                        eVar.put(r9Var.u(), r9Var.w());
                                    } else {
                                        j1.l(t0Var);
                                        xsVar2.g("Unknown value for param. event, param", p0Var.a(strY), p0Var.b(r9Var.u()));
                                    }
                                }
                            }
                        }
                    } else {
                        e8Var2 = (e8) it.next();
                        if (e8Var2.A().isEmpty()) {
                            j1.l(t0Var);
                            xsVar2.f(p0Var.a(strY), "null or empty param name in filter. event");
                        } else {
                            hashSet.add(e8Var2.A());
                        }
                    }
                }
            } else {
                bool = Boolean.FALSE;
            }
        }
        zK = zK;
        t0Var = t0Var;
        break;
        j1.l(t0Var);
        xsVar.f(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f35376c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f35377d = bool2;
        if (!z10 || !o9Var.z()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(o9Var.A());
        if (c8Var.C()) {
            if (zK && c8Var.z()) {
                lValueOf2 = l10;
            }
            this.f35379f = lValueOf2;
            return true;
        }
        if (zK && c8Var.z()) {
            lValueOf2 = l11;
        }
        this.f35378e = lValueOf2;
        return true;
    }

    public boolean b(Long l10, Long l11, fa faVar, boolean z2) {
        boolean z8;
        Boolean boolC;
        Boolean boolE;
        Boolean boolE2;
        Boolean boolE3;
        com.google.android.gms.internal.measurement.y3.a();
        j1 j1Var = (j1) this.f35381h.f20791a;
        g gVar = j1Var.f35597d;
        p0 p0Var = j1Var.F;
        t0 t0Var = j1Var.f35599f;
        boolean zK = gVar.K(this.f35374a, e0.D0);
        i8 i8Var = (i8) this.f35382i;
        boolean zX = i8Var.x();
        boolean zY = i8Var.y();
        boolean zA = i8Var.A();
        boolean z10 = zX || zY || zA;
        if (z2 && !z10) {
            j1.l(t0Var);
            t0Var.J.g("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f35375b), i8Var.t() ? Integer.valueOf(i8Var.u()) : null);
            return true;
        }
        e8 e8VarW = i8Var.w();
        boolean zY2 = e8VarW.y();
        if (!faVar.y()) {
            z8 = zA;
            if (!faVar.C()) {
                if (!faVar.w()) {
                    j1.l(t0Var);
                    t0Var.E.f(p0Var.c(faVar.v()), "User property has no value, property");
                } else if (e8VarW.t()) {
                    String strX = faVar.x();
                    j8 j8VarU = e8VarW.u();
                    j1.l(t0Var);
                    boolC = c(d(strX, j8VarU, t0Var), zY2);
                } else if (!e8VarW.v()) {
                    j1.l(t0Var);
                    t0Var.E.f(p0Var.c(faVar.v()), "No string or number filter defined. property");
                } else if (b4.d0(faVar.x())) {
                    String strX2 = faVar.x();
                    g8 g8VarW = e8VarW.w();
                    if (b4.d0(strX2)) {
                        try {
                            boolE = e(new BigDecimal(strX2), g8VarW, 0.0d);
                        } catch (NumberFormatException unused) {
                            boolE = null;
                        }
                    } else {
                        boolE = null;
                    }
                    boolC = c(boolE, zY2);
                } else {
                    j1.l(t0Var);
                    t0Var.E.g("Invalid user property value for Numeric number filter. property, value", p0Var.c(faVar.v()), faVar.x());
                }
                boolC = null;
            } else if (e8VarW.v()) {
                double D = faVar.D();
                try {
                    boolE2 = e(new BigDecimal(D), e8VarW.w(), Math.ulp(D));
                } catch (NumberFormatException unused2) {
                    boolE2 = null;
                }
                boolC = c(boolE2, zY2);
            } else {
                j1.l(t0Var);
                t0Var.E.f(p0Var.c(faVar.v()), "No number filter for double property. property");
                boolC = null;
            }
        } else if (e8VarW.v()) {
            z8 = zA;
            try {
                boolE3 = e(new BigDecimal(faVar.z()), e8VarW.w(), 0.0d);
            } catch (NumberFormatException unused3) {
                boolE3 = null;
            }
            boolC = c(boolE3, zY2);
        } else {
            j1.l(t0Var);
            t0Var.E.f(p0Var.c(faVar.v()), "No number filter for long property. property");
            z8 = zA;
            boolC = null;
        }
        j1.l(t0Var);
        t0Var.J.f(boolC == null ? "null" : boolC, "Property filter result");
        if (boolC == null) {
            return false;
        }
        this.f35376c = Boolean.TRUE;
        if (!z8 || boolC.booleanValue()) {
            if (!z2 || i8Var.x()) {
                this.f35377d = boolC;
            }
            if (boolC.booleanValue() && z10 && faVar.t()) {
                long jU = faVar.u();
                if (l10 != null) {
                    jU = l10.longValue();
                }
                if (zK && i8Var.x() && !i8Var.y() && l11 != null) {
                    jU = l11.longValue();
                }
                if (i8Var.y()) {
                    this.f35379f = Long.valueOf(jU);
                } else {
                    this.f35378e = Long.valueOf(jU);
                }
            }
        }
        return true;
    }
}
