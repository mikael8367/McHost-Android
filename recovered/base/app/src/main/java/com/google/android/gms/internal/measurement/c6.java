package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f17093a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17094b;

    public c6(int i4) {
        this.f17094b = i4;
    }

    public static w5 c(w7 w7Var, List list) {
        g6 g6Var = g6.ADD;
        qg.f("FN", 2, list);
        x5 x5VarE = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0));
        x5 x5VarE2 = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(1));
        if (!(x5VarE2 instanceof j1)) {
            throw new IllegalArgumentException(l.c.h("FN requires an ArrayValue of parameter names found ", x5VarE2.getClass().getCanonicalName()));
        }
        List listF = ((j1) x5VarE2).f();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new w5(x5VarE.zzc(), (ArrayList) listF, arrayList, w7Var);
    }

    public static boolean d(x5 x5Var, x5 x5Var2) {
        if (x5Var instanceof t5) {
            x5Var = new a6(x5Var.zzc());
        }
        if (x5Var2 instanceof t5) {
            x5Var2 = new a6(x5Var2.zzc());
        }
        if ((x5Var instanceof a6) && (x5Var2 instanceof a6)) {
            return ((a6) x5Var).f17044a.compareTo(((a6) x5Var2).f17044a) < 0;
        }
        double dDoubleValue = x5Var.zzd().doubleValue();
        double dDoubleValue2 = x5Var2.zzd().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static x5 e(f6 f6Var, x5 x5Var, x5 x5Var2) {
        if (x5Var instanceof Iterable) {
            return g(f6Var, ((Iterable) x5Var).iterator(), x5Var2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static boolean f(x5 x5Var, x5 x5Var2) {
        if (x5Var.getClass().equals(x5Var2.getClass())) {
            if ((x5Var instanceof b6) || (x5Var instanceof v5)) {
                return true;
            }
            if (x5Var instanceof k3) {
                return (Double.isNaN(x5Var.zzd().doubleValue()) || Double.isNaN(x5Var2.zzd().doubleValue()) || x5Var.zzd().doubleValue() != x5Var2.zzd().doubleValue()) ? false : true;
            }
            if (x5Var instanceof a6) {
                return x5Var.zzc().equals(x5Var2.zzc());
            }
            if (x5Var instanceof z1) {
                return x5Var.zze().equals(x5Var2.zze());
            }
            return x5Var == x5Var2;
        }
        if (((x5Var instanceof b6) || (x5Var instanceof v5)) && ((x5Var2 instanceof b6) || (x5Var2 instanceof v5))) {
            return true;
        }
        boolean z2 = x5Var instanceof k3;
        if (z2 && (x5Var2 instanceof a6)) {
            return f(x5Var, new k3(x5Var2.zzd()));
        }
        boolean z8 = x5Var instanceof a6;
        if (z8 && (x5Var2 instanceof k3)) {
            return f(new k3(x5Var.zzd()), x5Var2);
        }
        if (x5Var instanceof z1) {
            return f(new k3(x5Var.zzd()), x5Var2);
        }
        if (x5Var2 instanceof z1) {
            return f(x5Var, new k3(x5Var2.zzd()));
        }
        if ((z8 || z2) && (x5Var2 instanceof t5)) {
            return f(x5Var, new a6(x5Var2.zzc()));
        }
        if ((x5Var instanceof t5) && ((x5Var2 instanceof a6) || (x5Var2 instanceof k3))) {
            return f(new a6(x5Var.zzc()), x5Var2);
        }
        return false;
    }

    public static x5 g(f6 f6Var, Iterator it, x5 x5Var) {
        w7 w7VarD;
        if (it != null) {
            while (it.hasNext()) {
                x5 x5Var2 = (x5) it.next();
                switch (f6Var.f17167a) {
                    case 0:
                        w7VarD = f6Var.f17168b.d();
                        String str = f6Var.f17169c;
                        w7VarD.g(str, x5Var2);
                        ((HashMap) w7VarD.f17754e).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        w7VarD = f6Var.f17168b.d();
                        w7VarD.g(f6Var.f17169c, x5Var2);
                        break;
                    default:
                        w7VarD = f6Var.f17168b;
                        w7VarD.g(f6Var.f17169c, x5Var2);
                        break;
                }
                x5 x5VarC = w7VarD.c((j1) x5Var);
                if (x5VarC instanceof p2) {
                    p2 p2Var = (p2) x5VarC;
                    String str2 = p2Var.f17537b;
                    if ("break".equals(str2)) {
                        return x5.f17787p;
                    }
                    if ("return".equals(str2)) {
                        return p2Var;
                    }
                }
            }
        }
        return x5.f17787p;
    }

    public static boolean h(x5 x5Var, x5 x5Var2) {
        if (x5Var instanceof t5) {
            x5Var = new a6(x5Var.zzc());
        }
        if (x5Var2 instanceof t5) {
            x5Var2 = new a6(x5Var2.zzc());
        }
        return (((x5Var instanceof a6) && (x5Var2 instanceof a6)) || !(Double.isNaN(x5Var.zzd().doubleValue()) || Double.isNaN(x5Var2.zzd().doubleValue()))) && !d(x5Var2, x5Var);
    }

    /* JADX WARN: Code duplicated, block: B:304:0x091c  */
    /* JADX WARN: Code duplicated, block: B:306:0x0927  */
    /* JADX WARN: Code duplicated, block: B:309:0x0934  */
    /* JADX WARN: Code duplicated, block: B:499:0x0931 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x090c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x093b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x093b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:504:? A[SYNTHETIC] */
    public final x5 a(String str, w7 w7Var, ArrayList arrayList) {
        boolean zF;
        boolean zF2;
        x5 x5VarC;
        p2 p2Var;
        String str2;
        x5 a6Var;
        x5 x5VarE;
        x5 x5VarE2;
        String str3;
        int i4 = 0;
        switch (this.f17094b) {
            case 0:
                g6 g6Var = g6.ADD;
                switch (qg.i(str).ordinal()) {
                    case 4:
                        qg.c("BITWISE_AND", 2, arrayList);
                        return new k3(Double.valueOf(qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) & qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())));
                    case 5:
                        qg.c("BITWISE_LEFT_SHIFT", 2, arrayList);
                        return new k3(Double.valueOf(qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) << ((int) (((long) qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 6:
                        qg.c("BITWISE_NOT", 1, arrayList);
                        return new k3(Double.valueOf(~qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue())));
                    case 7:
                        qg.c("BITWISE_OR", 2, arrayList);
                        return new k3(Double.valueOf(qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) | qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())));
                    case 8:
                        qg.c("BITWISE_RIGHT_SHIFT", 2, arrayList);
                        return new k3(Double.valueOf(qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) >> ((int) (((long) qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 9:
                        qg.c("BITWISE_UNSIGNED_RIGHT_SHIFT", 2, arrayList);
                        return new k3(Double.valueOf((((long) qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue())) & 4294967295L) >>> ((int) (((long) qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())) & 31))));
                    case 10:
                        qg.c("BITWISE_XOR", 2, arrayList);
                        return new k3(Double.valueOf(qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()) ^ qg.k(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())));
                    default:
                        b(str);
                        throw null;
                }
            case 1:
                qg.c(qg.i(str).name(), 2, arrayList);
                x5 x5VarE3 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                x5 x5VarE4 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                int iOrdinal = qg.i(str).ordinal();
                if (iOrdinal != 23) {
                    if (iOrdinal == 48) {
                        zF2 = f(x5VarE3, x5VarE4);
                    } else if (iOrdinal == 42) {
                        zF = d(x5VarE3, x5VarE4);
                    } else if (iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 37:
                                zF = d(x5VarE4, x5VarE3);
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                                zF = h(x5VarE4, x5VarE3);
                                break;
                            case 39:
                                zF = qg.j(x5VarE3, x5VarE4);
                                break;
                            case 40:
                                zF2 = qg.j(x5VarE3, x5VarE4);
                                break;
                            default:
                                b(str);
                                throw null;
                        }
                    } else {
                        zF = h(x5VarE3, x5VarE4);
                    }
                    zF = !zF2;
                } else {
                    zF = f(x5VarE3, x5VarE4);
                }
                return zF ? x5.f17792u : x5.f17793v;
            case 2:
                g6 g6Var2 = g6.ADD;
                int iOrdinal2 = qg.i(str).ordinal();
                if (iOrdinal2 == 2) {
                    qg.c("APPLY", 3, arrayList);
                    x5 x5Var = (x5) arrayList.get(0);
                    d6 d6Var = (d6) w7Var.f17752c;
                    d6 d6Var2 = (d6) w7Var.f17752c;
                    x5 x5VarE5 = d6Var.e(w7Var, x5Var);
                    String strZzc = d6Var2.e(w7Var, (x5) arrayList.get(1)).zzc();
                    x5 x5VarE6 = d6Var2.e(w7Var, (x5) arrayList.get(2));
                    if (!(x5VarE6 instanceof j1)) {
                        throw new IllegalArgumentException(l.c.h("Function arguments for Apply are not a list found ", x5VarE6.getClass().getCanonicalName()));
                    }
                    if (strZzc.isEmpty()) {
                        throw new IllegalArgumentException("Function name for apply is undefined");
                    }
                    return x5VarE5.d(strZzc, w7Var, (ArrayList) ((j1) x5VarE6).f());
                }
                if (iOrdinal2 == 15) {
                    qg.c("BREAK", 0, arrayList);
                    return x5.f17789r;
                }
                if (iOrdinal2 == 25) {
                    return c(w7Var, arrayList);
                }
                if (iOrdinal2 == 41) {
                    qg.f("IF", 2, arrayList);
                    x5 x5Var2 = (x5) arrayList.get(0);
                    d6 d6Var3 = (d6) w7Var.f17752c;
                    d6 d6Var4 = (d6) w7Var.f17752c;
                    x5 x5VarE7 = d6Var3.e(w7Var, x5Var2);
                    x5 x5VarE8 = d6Var4.e(w7Var, (x5) arrayList.get(1));
                    x5 x5VarE9 = arrayList.size() > 2 ? d6Var4.e(w7Var, (x5) arrayList.get(2)) : null;
                    x5 x5Var3 = x5.f17787p;
                    x5 x5VarC2 = x5VarE7.zze().booleanValue() ? w7Var.c((j1) x5VarE8) : x5VarE9 != null ? w7Var.c((j1) x5VarE9) : x5Var3;
                    return true != (x5VarC2 instanceof p2) ? x5Var3 : x5VarC2;
                }
                if (iOrdinal2 == 54) {
                    return new j1(arrayList);
                }
                if (iOrdinal2 == 57) {
                    if (arrayList.isEmpty()) {
                        return x5.f17791t;
                    }
                    qg.c("RETURN", 1, arrayList);
                    return new p2("return", ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)));
                }
                if (iOrdinal2 != 19) {
                    if (iOrdinal2 == 20) {
                        qg.f("DEFINE_FUNCTION", 2, arrayList);
                        w5 w5VarC = c(w7Var, arrayList);
                        String str4 = w5VarC.f17404a;
                        if (str4 == null) {
                            w7Var.f("", w5VarC);
                            return w5VarC;
                        }
                        w7Var.f(str4, w5VarC);
                        return w5VarC;
                    }
                    if (iOrdinal2 == 60) {
                        qg.c("SWITCH", 3, arrayList);
                        x5 x5Var4 = (x5) arrayList.get(0);
                        d6 d6Var5 = (d6) w7Var.f17752c;
                        d6 d6Var6 = (d6) w7Var.f17752c;
                        x5 x5VarE10 = d6Var5.e(w7Var, x5Var4);
                        x5 x5VarE11 = d6Var6.e(w7Var, (x5) arrayList.get(1));
                        x5 x5VarE12 = d6Var6.e(w7Var, (x5) arrayList.get(2));
                        if (!(x5VarE11 instanceof j1)) {
                            throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                        }
                        if (!(x5VarE12 instanceof j1)) {
                            throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                        }
                        j1 j1Var = (j1) x5VarE11;
                        j1 j1Var2 = (j1) x5VarE12;
                        boolean z2 = false;
                        for (int i10 = 0; i10 < j1Var.h(); i10++) {
                            if (z2 || x5VarE10.equals(d6Var6.e(w7Var, j1Var.j(i10)))) {
                                x5 x5VarE13 = d6Var6.e(w7Var, j1Var2.j(i10));
                                if (x5VarE13 instanceof p2) {
                                    return ((p2) x5VarE13).f17537b.equals("break") ? x5.f17787p : x5VarE13;
                                }
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (j1Var.h() + 1 == j1Var2.h()) {
                            x5 x5VarE14 = d6Var6.e(w7Var, j1Var2.j(j1Var.h()));
                            if (x5VarE14 instanceof p2) {
                                String str5 = ((p2) x5VarE14).f17537b;
                                if (str5.equals("return") || str5.equals("continue")) {
                                    return x5VarE14;
                                }
                            }
                        }
                        return x5.f17787p;
                    }
                    if (iOrdinal2 == 61) {
                        qg.c("TERNARY", 3, arrayList);
                        x5 x5Var5 = (x5) arrayList.get(0);
                        d6 d6Var7 = (d6) w7Var.f17752c;
                        d6 d6Var8 = (d6) w7Var.f17752c;
                        return d6Var7.e(w7Var, x5Var5).zze().booleanValue() ? d6Var8.e(w7Var, (x5) arrayList.get(1)) : d6Var8.e(w7Var, (x5) arrayList.get(2));
                    }
                    switch (iOrdinal2) {
                        case 11:
                            return w7Var.d().c(new j1(arrayList));
                        case 12:
                            qg.c("BREAK", 0, arrayList);
                            return x5.f17790s;
                        case 13:
                            break;
                        default:
                            b(str);
                            throw null;
                    }
                }
                if (arrayList.isEmpty()) {
                    return x5.f17787p;
                }
                x5 x5VarE15 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                return x5VarE15 instanceof j1 ? w7Var.c((j1) x5VarE15) : x5.f17787p;
            case 3:
                g6 g6Var3 = g6.ADD;
                int iOrdinal3 = qg.i(str).ordinal();
                if (iOrdinal3 == 1) {
                    qg.c("AND", 2, arrayList);
                    x5 x5VarE16 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                    if (x5VarE16.zze().booleanValue()) {
                        return ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                    }
                    return x5VarE16;
                }
                if (iOrdinal3 == 47) {
                    qg.c("NOT", 1, arrayList);
                    return new z1(Boolean.valueOf(!((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zze().booleanValue()));
                }
                if (iOrdinal3 != 50) {
                    b(str);
                    throw null;
                }
                qg.c("OR", 2, arrayList);
                x5 x5VarE17 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                if (x5VarE17.zze().booleanValue()) {
                    return x5VarE17;
                }
                return ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
            case 4:
                g6 g6Var4 = g6.ADD;
                int iOrdinal4 = qg.i(str).ordinal();
                if (iOrdinal4 != 65) {
                    switch (iOrdinal4) {
                        case 26:
                            qg.c("FOR_IN", 3, arrayList);
                            if (!(arrayList.get(0) instanceof a6)) {
                                throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                            }
                            String strZzc2 = ((x5) arrayList.get(0)).zzc();
                            x5 x5VarE18 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                            x5 x5VarE19 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2));
                            Iterator itZzf = x5VarE18.zzf();
                            if (itZzf != null) {
                                while (itZzf.hasNext()) {
                                    w7Var.g(strZzc2, (x5) itZzf.next());
                                    x5 x5VarC3 = w7Var.c((j1) x5VarE19);
                                    if (x5VarC3 instanceof p2) {
                                        p2Var = (p2) x5VarC3;
                                        String str6 = p2Var.f17537b;
                                        if ("break".equals(str6)) {
                                            return x5.f17787p;
                                        }
                                        if ("return".equals(str6)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            return x5.f17787p;
                        case 27:
                            qg.c("FOR_IN_CONST", 3, arrayList);
                            if (arrayList.get(0) instanceof a6) {
                                return g(new f6(w7Var, ((x5) arrayList.get(0)).zzc(), 0), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzf(), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2)));
                            }
                            throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                        case 28:
                            qg.c("FOR_IN_LET", 3, arrayList);
                            if (!(arrayList.get(0) instanceof a6)) {
                                throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                            }
                            String strZzc3 = ((x5) arrayList.get(0)).zzc();
                            x5 x5VarE20 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                            x5 x5VarE21 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2));
                            Iterator itZzf2 = x5VarE20.zzf();
                            if (itZzf2 != null) {
                                while (itZzf2.hasNext()) {
                                    x5 x5Var6 = (x5) itZzf2.next();
                                    w7 w7VarD = w7Var.d();
                                    w7VarD.g(strZzc3, x5Var6);
                                    x5 x5VarC4 = w7VarD.c((j1) x5VarE21);
                                    if (x5VarC4 instanceof p2) {
                                        p2Var = (p2) x5VarC4;
                                        String str7 = p2Var.f17537b;
                                        if ("break".equals(str7)) {
                                            return x5.f17787p;
                                        }
                                        if ("return".equals(str7)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            return x5.f17787p;
                        case 29:
                            qg.c("FOR_LET", 4, arrayList);
                            x5 x5Var7 = (x5) arrayList.get(0);
                            d6 d6Var9 = (d6) w7Var.f17752c;
                            d6 d6Var10 = (d6) w7Var.f17752c;
                            x5 x5VarE22 = d6Var9.e(w7Var, x5Var7);
                            if (!(x5VarE22 instanceof j1)) {
                                throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                            }
                            j1 j1Var3 = (j1) x5VarE22;
                            x5 x5Var8 = (x5) arrayList.get(1);
                            x5 x5Var9 = (x5) arrayList.get(2);
                            x5 x5VarE23 = d6Var10.e(w7Var, (x5) arrayList.get(3));
                            w7 w7VarD2 = w7Var.d();
                            for (int i11 = 0; i11 < j1Var3.h(); i11++) {
                                String strZzc4 = j1Var3.j(i11).zzc();
                                w7VarD2.f(strZzc4, w7Var.h(strZzc4));
                            }
                            while (d6Var10.e(w7Var, x5Var8).zze().booleanValue()) {
                                x5 x5VarC5 = w7Var.c((j1) x5VarE23);
                                if (x5VarC5 instanceof p2) {
                                    p2 p2Var2 = (p2) x5VarC5;
                                    String str8 = p2Var2.f17537b;
                                    if ("break".equals(str8)) {
                                        return x5.f17787p;
                                    }
                                    if ("return".equals(str8)) {
                                        return p2Var2;
                                    }
                                }
                                w7 w7VarD3 = w7Var.d();
                                for (int i12 = 0; i12 < j1Var3.h(); i12++) {
                                    String strZzc5 = j1Var3.j(i12).zzc();
                                    w7VarD3.f(strZzc5, w7VarD2.h(strZzc5));
                                }
                                w7VarD3.a(x5Var9);
                                w7VarD2 = w7VarD3;
                            }
                            return x5.f17787p;
                        case 30:
                            qg.c("FOR_OF", 3, arrayList);
                            if (arrayList.get(0) instanceof a6) {
                                return e(new f6(w7Var, ((x5) arrayList.get(0)).zzc(), 2), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2)));
                            }
                            throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                        case 31:
                            qg.c("FOR_OF_CONST", 3, arrayList);
                            if (arrayList.get(0) instanceof a6) {
                                return e(new f6(w7Var, ((x5) arrayList.get(0)).zzc(), 0), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2)));
                            }
                            throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                        case 32:
                            qg.c("FOR_OF_LET", 3, arrayList);
                            if (arrayList.get(0) instanceof a6) {
                                return e(new f6(w7Var, ((x5) arrayList.get(0)).zzc(), 1), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)), ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(2)));
                            }
                            throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                        default:
                            b(str);
                            throw null;
                    }
                }
                qg.c("WHILE", 4, arrayList);
                x5 x5Var10 = (x5) arrayList.get(0);
                x5 x5Var11 = (x5) arrayList.get(1);
                x5 x5Var12 = (x5) arrayList.get(2);
                x5 x5Var13 = (x5) arrayList.get(3);
                d6 d6Var11 = (d6) w7Var.f17752c;
                d6 d6Var12 = (d6) w7Var.f17752c;
                x5 x5VarE24 = d6Var11.e(w7Var, x5Var13);
                if (!d6Var12.e(w7Var, x5Var12).zze().booleanValue()) {
                    while (d6Var12.e(w7Var, x5Var10).zze().booleanValue()) {
                        x5VarC = w7Var.c((j1) x5VarE24);
                        if (x5VarC instanceof p2) {
                            p2Var = (p2) x5VarC;
                            str2 = p2Var.f17537b;
                            if ("break".equals(str2)) {
                                return x5.f17787p;
                            }
                            if ("return".equals(str2)) {
                            }
                        }
                        w7Var.a(x5Var11);
                    }
                    return x5.f17787p;
                }
                x5 x5VarC6 = w7Var.c((j1) x5VarE24);
                if (!(x5VarC6 instanceof p2)) {
                    while (d6Var12.e(w7Var, x5Var10).zze().booleanValue()) {
                        x5VarC = w7Var.c((j1) x5VarE24);
                        if (x5VarC instanceof p2) {
                            p2Var = (p2) x5VarC;
                            str2 = p2Var.f17537b;
                            if ("break".equals(str2)) {
                                return x5.f17787p;
                            }
                            if ("return".equals(str2)) {
                            }
                        }
                        w7Var.a(x5Var11);
                    }
                    return x5.f17787p;
                }
                p2Var = (p2) x5VarC6;
                String str9 = p2Var.f17537b;
                if ("break".equals(str9)) {
                    return x5.f17787p;
                }
                if (!"return".equals(str9)) {
                    while (d6Var12.e(w7Var, x5Var10).zze().booleanValue()) {
                        x5VarC = w7Var.c((j1) x5VarE24);
                        if (x5VarC instanceof p2) {
                            p2Var = (p2) x5VarC;
                            str2 = p2Var.f17537b;
                            if ("break".equals(str2)) {
                                return x5.f17787p;
                            }
                            if ("return".equals(str2)) {
                            }
                        }
                        w7Var.a(x5Var11);
                    }
                    return x5.f17787p;
                }
                return p2Var;
            case 5:
                g6 g6Var5 = g6.ADD;
                int iOrdinal5 = qg.i(str).ordinal();
                if (iOrdinal5 == 0) {
                    qg.c("ADD", 2, arrayList);
                    x5 x5VarE25 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                    x5 x5VarE26 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                    a6Var = ((x5VarE25 instanceof t5) || (x5VarE25 instanceof a6) || (x5VarE26 instanceof t5) || (x5VarE26 instanceof a6)) ? new a6(String.valueOf(x5VarE25.zzc()).concat(String.valueOf(x5VarE26.zzc()))) : new k3(Double.valueOf(x5VarE26.zzd().doubleValue() + x5VarE25.zzd().doubleValue()));
                } else {
                    if (iOrdinal5 == 21) {
                        qg.c("DIVIDE", 2, arrayList);
                        return new k3(Double.valueOf(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue() / ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue()));
                    }
                    if (iOrdinal5 == 59) {
                        qg.c("SUBTRACT", 2, arrayList);
                        return new k3(Double.valueOf(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue() + (-((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue())));
                    }
                    if (iOrdinal5 == 52 || iOrdinal5 == 53) {
                        qg.c(str, 2, arrayList);
                        x5 x5VarE27 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                        w7Var.a((x5) arrayList.get(1));
                        return x5VarE27;
                    }
                    if (iOrdinal5 == 55 || iOrdinal5 == 56) {
                        qg.c(str, 1, arrayList);
                        return ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                    }
                    switch (iOrdinal5) {
                        case 44:
                            qg.c("MODULUS", 2, arrayList);
                            return new k3(Double.valueOf(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue() % ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue()));
                        case 45:
                            qg.c("MULTIPLY", 2, arrayList);
                            a6Var = new k3(Double.valueOf(((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1)).zzd().doubleValue() * ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                            qg.c("NEGATE", 1, arrayList);
                            return new k3(Double.valueOf(-((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzd().doubleValue()));
                        default:
                            b(str);
                            throw null;
                    }
                }
                return a6Var;
            case 6:
                if (str == null || str.isEmpty() || !w7Var.e(str)) {
                    throw new IllegalArgumentException(l.c.h("Command not found: ", str));
                }
                x5 x5VarH = w7Var.h(str);
                if (x5VarH instanceof l4) {
                    return ((l4) x5VarH).c(w7Var, arrayList);
                }
                throw new IllegalArgumentException(s.f0.o("Function ", str, " is not defined"));
            default:
                g6 g6Var6 = g6.ADD;
                int iOrdinal6 = qg.i(str).ordinal();
                if (iOrdinal6 != 3) {
                    if (iOrdinal6 == 14) {
                        qg.f("CONST", 2, arrayList);
                        if (arrayList.size() % 2 != 0) {
                            throw new IllegalArgumentException(l.c.e(arrayList.size(), "CONST requires an even number of arguments, found "));
                        }
                        while (i4 < arrayList.size() - 1) {
                            x5 x5VarE28 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i4));
                            if (!(x5VarE28 instanceof a6)) {
                                throw new IllegalArgumentException(l.c.h("Expected string for const name. got ", x5VarE28.getClass().getCanonicalName()));
                            }
                            String str10 = ((a6) x5VarE28).f17044a;
                            w7Var.g(str10, ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i4 + 1)));
                            ((HashMap) w7Var.f17754e).put(str10, Boolean.TRUE);
                            i4 += 2;
                        }
                        return x5.f17787p;
                    }
                    if (iOrdinal6 == 24) {
                        qg.f("EXPRESSION_LIST", 1, arrayList);
                        x5 x5VarE29 = x5.f17787p;
                        while (i4 < arrayList.size()) {
                            x5VarE29 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i4));
                            if (x5VarE29 instanceof p2) {
                                throw new IllegalStateException("ControlValue cannot be in an expression list");
                            }
                            i4++;
                        }
                        return x5VarE29;
                    }
                    if (iOrdinal6 == 33) {
                        qg.c("GET", 1, arrayList);
                        x5 x5VarE30 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                        if (x5VarE30 instanceof a6) {
                            return w7Var.h(((a6) x5VarE30).f17044a);
                        }
                        throw new IllegalArgumentException(l.c.h("Expected string for get var. got ", x5VarE30.getClass().getCanonicalName()));
                    }
                    if (iOrdinal6 == 49) {
                        qg.c("NULL", 0, arrayList);
                        return x5.f17788q;
                    }
                    if (iOrdinal6 == 58) {
                        qg.c("SET_PROPERTY", 3, arrayList);
                        x5 x5Var14 = (x5) arrayList.get(0);
                        d6 d6Var13 = (d6) w7Var.f17752c;
                        d6 d6Var14 = (d6) w7Var.f17752c;
                        x5 x5VarE31 = d6Var13.e(w7Var, x5Var14);
                        x5 x5VarE32 = d6Var14.e(w7Var, (x5) arrayList.get(1));
                        x5VarE2 = d6Var14.e(w7Var, (x5) arrayList.get(2));
                        if (x5VarE31 == x5.f17787p || x5VarE31 == x5.f17788q) {
                            throw new IllegalStateException(com.google.android.recaptcha.internal.a.l("Can't set property ", x5VarE32.zzc(), " of ", x5VarE31.zzc()));
                        }
                        if ((x5VarE31 instanceof j1) && (x5VarE32 instanceof k3)) {
                            ((j1) x5VarE31).k(((k3) x5VarE32).f17378a.intValue(), x5VarE2);
                        } else if (x5VarE31 instanceof t5) {
                            ((t5) x5VarE31).a(x5VarE32.zzc(), x5VarE2);
                        }
                    } else {
                        if (iOrdinal6 == 17) {
                            if (arrayList.isEmpty()) {
                                return new j1();
                            }
                            j1 j1Var4 = new j1();
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = arrayList.get(i13);
                                i13++;
                                x5 x5VarE33 = ((d6) w7Var.f17752c).e(w7Var, (x5) obj);
                                if (x5VarE33 instanceof p2) {
                                    throw new IllegalStateException("Failed to evaluate array element");
                                }
                                j1Var4.k(i4, x5VarE33);
                                i4++;
                            }
                            return j1Var4;
                        }
                        if (iOrdinal6 == 18) {
                            if (arrayList.isEmpty()) {
                                return new u5();
                            }
                            if (arrayList.size() % 2 != 0) {
                                throw new IllegalArgumentException(l.c.e(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                            }
                            u5 u5Var = new u5();
                            while (i4 < arrayList.size() - 1) {
                                x5 x5VarE34 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i4));
                                x5 x5VarE35 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(i4 + 1));
                                if ((x5VarE34 instanceof p2) || (x5VarE35 instanceof p2)) {
                                    throw new IllegalStateException("Failed to evaluate map entry");
                                }
                                u5Var.a(x5VarE34.zzc(), x5VarE35);
                                i4 += 2;
                            }
                            return u5Var;
                        }
                        if (iOrdinal6 == 35 || iOrdinal6 == 36) {
                            qg.c("GET_PROPERTY", 2, arrayList);
                            x5 x5VarE36 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                            x5 x5VarE37 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                            if ((x5VarE36 instanceof j1) && qg.h(x5VarE37)) {
                                return ((j1) x5VarE36).j(x5VarE37.zzd().intValue());
                            }
                            if (x5VarE36 instanceof t5) {
                                return ((t5) x5VarE36).m(x5VarE37.zzc());
                            }
                            if (x5VarE36 instanceof a6) {
                                if ("length".equals(x5VarE37.zzc())) {
                                    x5VarE2 = new k3(Double.valueOf(((a6) x5VarE36).f17044a.length()));
                                } else if (qg.h(x5VarE37)) {
                                    double dDoubleValue = x5VarE37.zzd().doubleValue();
                                    String str11 = ((a6) x5VarE36).f17044a;
                                    if (dDoubleValue < str11.length()) {
                                        x5VarE = new a6(String.valueOf(str11.charAt(x5VarE37.zzd().intValue())));
                                    }
                                }
                            }
                            return x5.f17787p;
                        }
                        switch (iOrdinal6) {
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                                qg.c("TYPEOF", 1, arrayList);
                                x5 x5VarE38 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                                if (x5VarE38 instanceof b6) {
                                    str3 = "undefined";
                                } else if (x5VarE38 instanceof z1) {
                                    str3 = "boolean";
                                } else if (x5VarE38 instanceof k3) {
                                    str3 = "number";
                                } else if (x5VarE38 instanceof a6) {
                                    str3 = "string";
                                } else if (x5VarE38 instanceof w5) {
                                    str3 = "function";
                                } else {
                                    if ((x5VarE38 instanceof y5) || (x5VarE38 instanceof p2)) {
                                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", x5VarE38));
                                    }
                                    str3 = "object";
                                }
                                x5VarE2 = new a6(str3);
                                break;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                                qg.c("UNDEFINED", 0, arrayList);
                                return x5.f17787p;
                            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                                qg.f("VAR", 1, arrayList);
                                int size2 = arrayList.size();
                                while (i4 < size2) {
                                    Object obj2 = arrayList.get(i4);
                                    i4++;
                                    x5 x5VarE39 = ((d6) w7Var.f17752c).e(w7Var, (x5) obj2);
                                    if (!(x5VarE39 instanceof a6)) {
                                        throw new IllegalArgumentException(l.c.h("Expected string for var name. got ", x5VarE39.getClass().getCanonicalName()));
                                    }
                                    w7Var.g(((a6) x5VarE39).f17044a, x5.f17787p);
                                }
                                return x5.f17787p;
                            default:
                                b(str);
                                throw null;
                        }
                    }
                    return x5VarE2;
                }
                qg.c("ASSIGN", 2, arrayList);
                x5 x5VarE40 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                if (!(x5VarE40 instanceof a6)) {
                    throw new IllegalArgumentException(l.c.h("Expected string for assign var. got ", x5VarE40.getClass().getCanonicalName()));
                }
                String str12 = ((a6) x5VarE40).f17044a;
                if (!w7Var.e(str12)) {
                    throw new IllegalArgumentException(l.c.h("Attempting to assign undefined value ", str12));
                }
                x5VarE = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                w7Var.f(str12, x5VarE);
                return x5VarE;
        }
    }

    public final void b(String str) {
        if (!this.f17093a.contains(qg.i(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
