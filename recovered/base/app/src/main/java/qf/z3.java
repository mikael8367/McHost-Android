package qf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w3 f31167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31173h;

    public z3(String str, w3 w3Var, int i4, boolean z2, long j, boolean z8, boolean z10, boolean z11) {
        this.f31166a = str;
        this.f31167b = w3Var;
        this.f31168c = i4;
        this.f31169d = z2;
        this.f31170e = j;
        this.f31171f = z8;
        this.f31172g = z10;
        this.f31173h = z11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(e5.a aVar, cg.c cVar) {
        y3 y3Var;
        Object obj;
        if (cVar instanceof y3) {
            y3Var = (y3) cVar;
            int i4 = y3Var.f31147c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                y3Var.f31147c = i4 - Integer.MIN_VALUE;
            } else {
                y3Var = new y3(this, cVar);
            }
        } else {
            y3Var = new y3(this, cVar);
        }
        Object obj2 = y3Var.f31145a;
        Object obj3 = bg.a.f2840a;
        int i10 = y3Var.f31147c;
        if (i10 == 0) {
            cf.n5.y(obj2);
            String str = this.f31166a;
            if ((str.equals("SUCCESS") || str.equals("USED")) && (obj = this.f31167b) != null) {
                y3Var.f31147c = 1;
                if (aVar.invoke(obj, y3Var) == obj3) {
                    return obj3;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(obj2);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String b() {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        Object objI9;
        Object objI10;
        Object objI11;
        Object objI12;
        String str = this.f31166a;
        switch (str.hashCode()) {
            case -1825613018:
                if (str.equals("OWN_CODE")) {
                    Context context = c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.t_1b3d7f2ac8);
                        } catch (Throwable th2) {
                            objI2 = cf.n5.i(th2);
                        }
                        String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 != null) {
                            return str2;
                        }
                        break;
                    }
                    return "You cannot use your own invite code.";
                }
                break;
            case -1617199657:
                if (str.equals("INVALID")) {
                    Context context2 = c.f30553c;
                    if (context2 != null) {
                        try {
                            objI3 = context2.getString(R.string.t_28eb73c5c8);
                        } catch (Throwable th3) {
                            objI3 = cf.n5.i(th3);
                        }
                        String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 != null) {
                            return str3;
                        }
                        break;
                    }
                    return "This promo code is invalid.";
                }
                break;
            case -1395063325:
                if (str.equals("NOT_ELIGIBLE")) {
                    if (this.f31171f) {
                        Context context3 = c.f30553c;
                        if (context3 != null) {
                            try {
                                objI5 = context3.getString(R.string.invite_not_eligible);
                            } catch (Throwable th4) {
                                objI5 = cf.n5.i(th4);
                            }
                            String str4 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str4 != null) {
                                return str4;
                            }
                            break;
                        }
                        return "Friend codes work only within 48 hours of creating your account, in the latest McHost version.";
                    }
                    Context context4 = c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.t_b57559749e);
                        } catch (Throwable th5) {
                            objI4 = cf.n5.i(th5);
                        }
                        String str5 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str5 != null) {
                            return str5;
                        }
                        break;
                    }
                    return "This promo code is available only to eligible new users.";
                }
                break;
            case -1149187101:
                if (str.equals("SUCCESS")) {
                    if (this.f31169d) {
                        long j = this.f31170e;
                        Long lValueOf = j > 0 ? Long.valueOf(j) : null;
                        long jLongValue = lValueOf != null ? lValueOf.longValue() : 7200L;
                        if (jLongValue < 0) {
                            jLongValue = 0;
                        }
                        long j10 = jLongValue / ((long) 360);
                        long j11 = 10;
                        return c.b(new Object[]{j10 % j11 == 0 ? String.valueOf(j10 / j11) : String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j10 / 10.0d)}, 1))}, R.string.invite_redeemed, "You got %1$s hours of server time! Your friend gets the same after you play 30 minutes.");
                    }
                    int i4 = this.f31168c;
                    if (1 > i4 || i4 >= 3651) {
                        Context context5 = c.f30553c;
                        if (context5 != null) {
                            try {
                                objI6 = context5.getString(R.string.t_faf5b35c5e);
                            } catch (Throwable th6) {
                                objI6 = cf.n5.i(th6);
                            }
                            String str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                            if (str6 != null) {
                                return str6;
                            }
                            break;
                        }
                        return "Premium activated successfully.";
                    }
                    Object[] objArr = {Integer.valueOf(i4)};
                    try {
                        Context context6 = c.f30553c;
                        kotlin.jvm.internal.m.c(context6);
                        objI7 = context6.getResources().getQuantityString(R.plurals.n_premium_days, i4, Arrays.copyOf(objArr, 1));
                        break;
                    } catch (Throwable th7) {
                        objI7 = cf.n5.i(th7);
                    }
                    Throwable thB = vf.i.b(objI7);
                    Object obj = objI7;
                    if (thB != null) {
                        Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                        obj = String.format("Premium activated for %1$d days.", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                    }
                    return (String) obj;
                }
                break;
            case -591252731:
                if (str.equals("EXPIRED")) {
                    Context context7 = c.f30553c;
                    if (context7 != null) {
                        try {
                            objI8 = context7.getString(R.string.t_c2dd1ccf6a);
                        } catch (Throwable th8) {
                            objI8 = cf.n5.i(th8);
                        }
                        String str7 = (String) (objI8 instanceof vf.h ? null : objI8);
                        if (str7 != null) {
                            return str7;
                        }
                        break;
                    }
                    return "This promo code has expired.";
                }
                break;
            case 2614205:
                if (str.equals("USED")) {
                    Context context8 = c.f30553c;
                    if (context8 != null) {
                        try {
                            objI9 = context8.getString(R.string.t_2eea82b57a);
                        } catch (Throwable th9) {
                            objI9 = cf.n5.i(th9);
                        }
                        String str8 = (String) (objI9 instanceof vf.h ? null : objI9);
                        if (str8 != null) {
                            return str8;
                        }
                        break;
                    }
                    return "You have already redeemed this code.";
                }
                break;
            case 276697230:
                if (str.equals("LIMIT_REACHED")) {
                    Context context9 = c.f30553c;
                    if (context9 != null) {
                        try {
                            objI10 = context9.getString(R.string.t_03a0c6c144);
                        } catch (Throwable th10) {
                            objI10 = cf.n5.i(th10);
                        }
                        String str9 = (String) (objI10 instanceof vf.h ? null : objI10);
                        if (str9 != null) {
                            return str9;
                        }
                        break;
                    }
                    return "This promo code has reached its maximum number of redemptions.";
                }
                break;
            case 639668230:
                if (str.equals("DEVICE_USED")) {
                    Context context10 = c.f30553c;
                    if (context10 != null) {
                        try {
                            objI11 = context10.getString(R.string.invite_device_used);
                        } catch (Throwable th11) {
                            objI11 = cf.n5.i(th11);
                        }
                        String str10 = (String) (objI11 instanceof vf.h ? null : objI11);
                        if (str10 != null) {
                            return str10;
                        }
                        break;
                    }
                    return "An invite code was already used on this phone.";
                }
                break;
            case 958760240:
                if (str.equals("ALREADY_PREMIUM")) {
                    Context context11 = c.f30553c;
                    if (context11 != null) {
                        try {
                            objI12 = context11.getString(R.string.t_2db682e419);
                        } catch (Throwable th12) {
                            objI12 = cf.n5.i(th12);
                        }
                        String str11 = (String) (objI12 instanceof vf.h ? null : objI12);
                        if (str11 != null) {
                            return str11;
                        }
                        break;
                    }
                    return "You already have an active Premium subscription.";
                }
                break;
        }
        Context context12 = c.f30553c;
        if (context12 != null) {
            try {
                objI = context12.getString(R.string.t_b2b01c273a);
            } catch (Throwable th13) {
                objI = cf.n5.i(th13);
            }
            String str12 = (String) (objI instanceof vf.h ? null : objI);
            if (str12 != null) {
                return str12;
            }
        }
        return "Unable to redeem the code. Please try again.";
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005d, code lost:
    
        if (r2 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0085, code lost:
    
        if (r2 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e1, code lost:
    
        if (r2 == null) goto L82;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c() {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.z3.c():java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return kotlin.jvm.internal.m.a(this.f31166a, z3Var.f31166a) && kotlin.jvm.internal.m.a(this.f31167b, z3Var.f31167b) && this.f31168c == z3Var.f31168c && this.f31169d == z3Var.f31169d && this.f31170e == z3Var.f31170e && this.f31171f == z3Var.f31171f && this.f31172g == z3Var.f31172g && this.f31173h == z3Var.f31173h;
    }

    public final int hashCode() {
        int iHashCode = this.f31166a.hashCode() * 31;
        w3 w3Var = this.f31167b;
        return Boolean.hashCode(this.f31173h) + s.f0.f(s.f0.f(s.f0.g(s.f0.f(com.google.android.recaptcha.internal.a.u(this.f31168c, (iHashCode + (w3Var == null ? 0 : w3Var.hashCode())) * 31, 31), 31, this.f31169d), this.f31170e, 31), 31, this.f31171f), 31, this.f31172g);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PromoRedemptionResult(status=");
        sb2.append(this.f31166a);
        sb2.append(", entitlement=");
        sb2.append(this.f31167b);
        sb2.append(", premiumDays=");
        sb2.append(this.f31168c);
        sb2.append(", referral=");
        sb2.append(this.f31169d);
        sb2.append(", bonusSeconds=");
        sb2.append(this.f31170e);
        sb2.append(", inviteCode=");
        sb2.append(this.f31171f);
        sb2.append(", gift=");
        sb2.append(this.f31172g);
        sb2.append(", giftExtended=");
        return l.c.o(sb2, this.f31173h, ')');
    }
}
