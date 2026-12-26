package kf;

import android.content.Context;
import cf.cc;
import cf.dc;
import cf.ge;
import cf.i4;
import cf.ke;
import cf.l6;
import cf.le;
import cf.n5;
import cf.u5;
import cf.u8;
import cf.xd;
import cf.xj;
import cf.yj;
import com.fatfrog.mchost.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25951a;

    public /* synthetic */ e0(int i4) {
        this.f25951a = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        Object objI;
        Object objI2;
        String strC;
        Object objI3;
        Object objI4;
        Object objI5;
        int i4;
        switch (this.f25951a) {
            case 0:
                ((r4.e0) obj).f31319b = true;
                return vf.r.f34459a;
            case 1:
                r4.e0 e0Var = (r4.e0) obj;
                r4.e0.a(e0Var, q0.f26040d.f26048a);
                e0Var.f31319b = true;
                return vf.r.f34459a;
            case 2:
                i4 entry = (i4) obj;
                kotlin.jvm.internal.m.f(entry, "entry");
                String absolutePath = entry.f3963a.getAbsolutePath();
                kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            case 3:
                dc it = (dc) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return it.f3521b;
            case 4:
                cc it2 = (cc) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return it2.f3397a;
            case 5:
                return l6.b((u8) obj);
            case 6:
                String str = (String) obj;
                if (str != null) {
                    return str;
                }
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.rz_all_versions);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str2 = (String) objI;
                    if (str2 != null) {
                        return str2;
                    }
                    break;
                }
                return "All versions";
            case 7:
                String str3 = (String) obj;
                if (str3 != null && (strC = l6.c(str3)) != null) {
                    return strC;
                }
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.rz_all_loaders);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    String str4 = (String) objI2;
                    if (str4 != null) {
                        return str4;
                    }
                    break;
                }
                return "All loaders";
            case 8:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                Object[] objArr = {num};
                try {
                    Context context3 = qf.c.f30553c;
                    kotlin.jvm.internal.m.c(context3);
                    objI3 = context3.getResources().getQuantityString(R.plurals.n_chunks, iIntValue, Arrays.copyOf(objArr, 1));
                    break;
                } catch (Throwable th4) {
                    objI3 = n5.i(th4);
                }
                if (vf.i.b(objI3) != null) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                    objI3 = String.format("%1$d chunks", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                }
                return (String) objI3;
            case 9:
                Integer num2 = (Integer) obj;
                int iIntValue2 = num2.intValue();
                Object[] objArr2 = {num2};
                try {
                    Context context4 = qf.c.f30553c;
                    kotlin.jvm.internal.m.c(context4);
                    objI4 = context4.getResources().getQuantityString(R.plurals.n_chunks, iIntValue2, Arrays.copyOf(objArr2, 1));
                    break;
                } catch (Throwable th5) {
                    objI4 = n5.i(th5);
                }
                if (vf.i.b(objI4) != null) {
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, 1);
                    objI4 = String.format("%1$d chunks", Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                }
                return (String) objI4;
            case 10:
                Integer num3 = (Integer) obj;
                int iIntValue3 = num3.intValue();
                Object[] objArr3 = {num3};
                try {
                    Context context5 = qf.c.f30553c;
                    kotlin.jvm.internal.m.c(context5);
                    objI5 = context5.getResources().getQuantityString(R.plurals.n_players, iIntValue3, Arrays.copyOf(objArr3, 1));
                    break;
                } catch (Throwable th6) {
                    objI5 = n5.i(th6);
                }
                if (vf.i.b(objI5) != null) {
                    Object[] objArrCopyOf3 = Arrays.copyOf(objArr3, 1);
                    objI5 = String.format("%1$d players", Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                }
                return (String) objI5;
            case 11:
                return String.valueOf(((Integer) obj).intValue());
            case 12:
                List it3 = (List) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                if (it3.isEmpty()) {
                    return null;
                }
                Object obj2 = it3.get(0);
                kotlin.jvm.internal.m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = it3.get(1);
                kotlin.jvm.internal.m.d(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = it3.get(2);
                kotlin.jvm.internal.m.d(obj4, "null cannot be cast to non-null type kotlin.String");
                Object obj5 = it3.get(3);
                kotlin.jvm.internal.m.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj5).longValue();
                Object obj6 = it3.get(4);
                kotlin.jvm.internal.m.d(obj6, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue2 = ((Long) obj6).longValue();
                Object obj7 = it3.get(5);
                kotlin.jvm.internal.m.d(obj7, "null cannot be cast to non-null type kotlin.String");
                xj xjVarValueOf = xj.valueOf((String) obj7);
                Object obj8 = it3.get(6);
                kotlin.jvm.internal.m.d(obj8, "null cannot be cast to non-null type kotlin.String");
                return new yj((String) obj2, (String) obj3, (String) obj4, jLongValue, jLongValue2, xjVarValueOf, (String) obj8);
            case 13:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                y1.s.e(semantics);
                return vf.r.f34459a;
            case 14:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return Boolean.valueOf(!it4.equals("pumpkin"));
            case 15:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                String lowerCase = it5.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                return lowerCase;
            case 16:
                String it6 = (String) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                boolean z2 = false;
                if (!sg.r.Y(it6, "SOURCE", false) && !sg.r.Y(it6, "NOTICE", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 17:
                String it7 = (String) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                String lowerCase2 = it7.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                return lowerCase2;
            case 18:
                sg.g match = (sg.g) obj;
                kotlin.jvm.internal.m.f(match, "match");
                String strC2 = match.c();
                while (true) {
                    if (strC2.length() > 0) {
                        char cT0 = sg.k.t0(strC2);
                        if (sg.k.f0(".,;:!?", cT0)) {
                            strC2 = sg.k.h0(1, strC2);
                        } else if (cT0 == ')') {
                            int i10 = 0;
                            for (int i11 = 0; i11 < strC2.length(); i11++) {
                                if (strC2.charAt(i11) == ')') {
                                    i10++;
                                }
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < strC2.length(); i13++) {
                                if (strC2.charAt(i13) == '(') {
                                    i12++;
                                }
                            }
                            if (i10 > i12) {
                                strC2 = sg.k.h0(1, strC2);
                            }
                        }
                    }
                }
                String strL0 = sg.k.L0(strC2, "://", strC2);
                for (i4 = 0; i4 < strL0.length(); i4++) {
                    if (Character.isLetterOrDigit(strL0.charAt(i4))) {
                        return new vf.g(new pg.g(match.b().f29947a, (strC2.length() + match.b().f29947a) - 1, 1), strC2);
                    }
                }
                return null;
            case 19:
                we.b it8 = (we.b) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                return "managed-" + it8.f34972b;
            case 20:
                cf.i0 it9 = (cf.i0) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return "cf-" + it9.f3946a;
            case 21:
                u5 it10 = (u5) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                return "manual-" + it10.f4980a;
            case 22:
                ge it11 = (ge) obj;
                kotlin.jvm.internal.m.f(it11, "it");
                return it11.f3799a;
            case 23:
                cf.k0 it12 = (cf.k0) obj;
                kotlin.jvm.internal.m.f(it12, "it");
                return "cfhit-" + it12.f4094a;
            case 24:
                ke it13 = (ke) obj;
                kotlin.jvm.internal.m.f(it13, "it");
                return v6.a.m(it13);
            case 25:
                le it14 = (le) obj;
                kotlin.jvm.internal.m.f(it14, "it");
                return v6.a.n(it14);
            case 26:
                xd it15 = (xd) obj;
                kotlin.jvm.internal.m.f(it15, "it");
                return v6.a.l(it15);
            case 27:
                cf.k0 it16 = (cf.k0) obj;
                kotlin.jvm.internal.m.f(it16, "it");
                return it16.f4096c;
            case 28:
                kotlin.jvm.internal.m.f((y1.j) obj, "$this$semantics");
                return vf.r.f34459a;
            default:
                xe.b it17 = (xe.b) obj;
                kotlin.jvm.internal.m.f(it17, "it");
                return Long.valueOf(it17.f35940d);
        }
    }
}
