package qf;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f31155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xg.h1 f31156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xg.h1 f31157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xg.s0 f31158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final xg.s0 f31159e;

    static {
        xg.h1 h1VarC = xg.k.c(null);
        f31156b = h1VarC;
        xg.h1 h1VarC2 = xg.k.c(null);
        f31157c = h1VarC2;
        f31158d = new xg.s0(h1VarC);
        f31159e = new xg.s0(h1VarC2);
    }

    public static long a(Context context, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        if (str == null || sg.k.s0(str)) {
            return 0L;
        }
        SharedPreferences sharedPreferencesD = d(context);
        sg.i iVar = q2.f30958a;
        return sharedPreferencesD.getLong("paid_pass_end_".concat(sg.k.T0(16, q2.h("mchost-pass:".concat(str)))), 0L);
    }

    public static void b(Context context, String str, long j) {
        kotlin.jvm.internal.m.f(context, "context");
        if (j <= 0 || str == null || sg.k.s0(str)) {
            return;
        }
        sg.i iVar = q2.f30958a;
        String strConcat = "paid_pass_end_".concat(sg.k.T0(16, q2.h("mchost-pass:".concat(str))));
        SharedPreferences sharedPreferencesD = d(context);
        if (j > sharedPreferencesD.getLong(strConcat, 0L)) {
            sharedPreferencesD.edit().putLong(strConcat, j).apply();
        }
        xg.h1 h1Var = f31156b;
        Long l10 = (Long) h1Var.getValue();
        if (l10 != null) {
            Long lValueOf = Long.valueOf(Math.max(l10.longValue(), j));
            h1Var.getClass();
            h1Var.k(null, lValueOf);
        }
        xg.h1 h1Var2 = f31157c;
        Long l11 = (Long) h1Var2.getValue();
        if (l11 != null) {
            Long lValueOf2 = Long.valueOf(Math.max(l11.longValue(), j));
            h1Var2.getClass();
            h1Var2.k(null, lValueOf2);
        }
    }

    public static void c(Long l10, Long l11) {
        Long lValueOf;
        Long lValueOf2 = null;
        if (l10 != null) {
            long jLongValue = l10.longValue();
            if (jLongValue < 0) {
                jLongValue = 0;
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            lValueOf = null;
        }
        f31156b.j(lValueOf);
        if (l11 != null) {
            long jLongValue2 = l11.longValue();
            lValueOf2 = Long.valueOf(jLongValue2 >= 0 ? jLongValue2 : 0L);
        }
        f31157c.j(lValueOf2);
    }

    public static SharedPreferences d(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("free_premium_end", 0);
        if (!f31155a) {
            f31155a = true;
            kotlin.jvm.internal.m.c(sharedPreferences);
            if (sharedPreferences.contains("paid_pass_end")) {
                sharedPreferences.edit().remove("paid_pass_end").apply();
            }
        }
        kotlin.jvm.internal.m.e(sharedPreferences, "also(...)");
        return sharedPreferences;
    }
}
