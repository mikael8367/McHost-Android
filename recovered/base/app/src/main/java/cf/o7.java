package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4494a = {1, 2, 3, 4, 6, 8, 12, 16, 24, 32};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m7 f4495b = new m7(l7.f4215f, null, null, null, 14);

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    public static int a(long j) {
        Integer numValueOf;
        for (int i4 = 0; i4 < 10; i4++) {
            int i10 = f4494a[i4];
            if (j <= ((long) i10) * 1024) {
                numValueOf = Integer.valueOf(i10);
                return numValueOf != null ? numValueOf.intValue() : (int) ((j + ((long) 1023)) / ((long) 1024));
            }
        }
        numValueOf = null;
        if (numValueOf != null) {
        }
    }

    public static x7 b(int i4, q7 q7Var, String str, n7 phone, Integer num) {
        kotlin.jvm.internal.m.f(phone, "phone");
        return th.h(i4, q7Var, str, phone.f4410b, num);
    }

    public static m7 c(x8 x8Var, int i4, Long l10) {
        Long l11;
        int iIntValue;
        Integer numValueOf;
        if (x8Var != null) {
            y8 y8Var = x8Var.f5253a;
            int iOrdinal = y8Var.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                Integer num = x8Var.f5254b;
                if (num != null) {
                    if (i4 < num.intValue()) {
                        return new m7(l7.f4213d, num, x8Var.f5256d, null, 8);
                    }
                    if (l10 == null || (l11 = x8Var.f5257e) == null || l11.equals(l10)) {
                        return y8Var == y8.f5338a ? new m7(l7.f4210a, num, null, null, 12) : new m7(l7.f4211b, num, null, null, 12);
                    }
                    return new m7(l7.f4212c, num, null, null, 12);
                }
                Integer num2 = x8Var.f5255c;
                if (num2 != null && i4 <= (iIntValue = num2.intValue())) {
                    l7 l7Var = l7.f4213d;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 10) {
                            numValueOf = null;
                            break;
                        }
                        int i11 = f4494a[i10];
                        if (i11 > iIntValue) {
                            numValueOf = Integer.valueOf(i11);
                            break;
                        }
                        i10++;
                    }
                    return new m7(l7Var, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : iIntValue + 1), x8Var.f5256d, null, 8);
                }
            } else {
                if (iOrdinal == 2) {
                    return new m7(l7.f4214e, null, x8Var.f5256d, x8Var.j, 2);
                }
                if (iOrdinal != 3) {
                    throw new bb.m(false);
                }
            }
        }
        return f4495b;
    }

    public static x7 d(x8 x8Var, n7 phone, q7 q7Var, String str) {
        Integer num;
        kotlin.jvm.internal.m.f(phone, "phone");
        if (x8Var != null) {
            int i4 = phone.f4409a;
            Integer num2 = x8Var.f5254b;
            if ((num2 == null || i4 < num2.intValue()) && (num = x8Var.f5261i) != null) {
                x7 x7VarH = th.h((num.intValue() * 85) / 100, q7Var, str, phone.f4410b, null);
                if (x7VarH.f5250a == w7.f5166c) {
                    return x7VarH;
                }
            }
        }
        return null;
    }

    public static x7 e(x8 x8Var, n7 n7Var) {
        return d(x8Var, n7Var, x8Var != null ? x8Var.f5260h : null, x8Var != null ? x8Var.f5259g : null);
    }

    public static boolean f(x8 x8Var, int i4, Long l10) {
        Integer num;
        Long l11;
        if (x8Var == null || (num = x8Var.f5254b) == null || i4 < num.intValue() || (l11 = x8Var.f5257e) == null) {
            return false;
        }
        return l10 != null && l11.longValue() == l10.longValue();
    }
}
