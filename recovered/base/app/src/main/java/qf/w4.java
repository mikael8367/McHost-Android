package qf;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w4 f31098a = new w4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xg.h1 f31099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xg.s0 f31100c;

    static {
        xg.h1 h1VarC = xg.k.c(0);
        f31099b = h1VarC;
        f31100c = new xg.s0(h1VarC);
    }

    public static boolean a(w4 w4Var, Context context, ze.k0 k0Var) {
        hf.m mVar;
        Object value;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (w4Var) {
            try {
                kotlin.jvm.internal.m.f(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("retention_signals", 0);
                Long l10 = null;
                boolean zA = kotlin.jvm.internal.m.a(sharedPreferences.getString("run", null), k0Var.f37341b);
                boolean z2 = zA && sharedPreferences.getBoolean("friends_run", false);
                long j = sharedPreferences.getLong("friends_moment_at", 0L);
                long j10 = sharedPreferences.getLong("problem_at", 0L);
                hf.m mVar2 = new hf.m(j, j10, z2);
                ze.i0 end = k0Var.f37342c;
                long j11 = k0Var.f37343d;
                Long lValueOf = Long.valueOf(j11);
                if (1 <= j11 && j11 <= jCurrentTimeMillis) {
                    l10 = lValueOf;
                }
                if (l10 != null) {
                    jCurrentTimeMillis = l10.longValue();
                }
                kotlin.jvm.internal.m.f(end, "end");
                switch (end.ordinal()) {
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                        mVar = new hf.m(0L, Math.max(j10, jCurrentTimeMillis), false);
                        break;
                    case 9:
                    case 13:
                    case 14:
                    default:
                        mVar = (z2 && (end == ze.i0.f37326b || end == ze.i0.f37327c || end == ze.i0.f37328d) && (j10 <= 0 || jCurrentTimeMillis - j10 >= 86400000)) ? hf.m.a(mVar2, jCurrentTimeMillis, 4) : hf.m.a(mVar2, 0L, 6);
                        break;
                }
                if (mVar.equals(mVar2)) {
                    return false;
                }
                long j12 = mVar.f23426b;
                boolean z8 = j12 > 0 && j12 != j;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (zA) {
                    editorEdit.putBoolean("friends_run", mVar.f23425a);
                }
                long j13 = mVar.f23426b;
                if (j13 > 0) {
                    editorEdit.putLong("friends_moment_at", j13);
                } else {
                    editorEdit.remove("friends_moment_at");
                }
                editorEdit.putLong("problem_at", mVar.f23427c);
                if (z8) {
                    editorEdit.putBoolean("moment_uncounted", true);
                }
                editorEdit.apply();
                if (z8) {
                    a8.g gVar = ff.f.f21752a;
                    ff.f.h("rating_moment_set");
                    xg.h1 h1Var = f31099b;
                    do {
                        value = h1Var.getValue();
                    } while (!h1Var.i(value, Integer.valueOf(((Number) value).intValue() + 1)));
                }
                return z8;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b(Context context, String run) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(run, "run");
        ze.k0 k0Var = (ze.k0) ze.m0.f37388c.f36175a.getValue();
        if (k0Var == null) {
            return false;
        }
        if (!kotlin.jvm.internal.m.a(k0Var.f37341b, run)) {
            k0Var = null;
        }
        if (k0Var == null) {
            return false;
        }
        return a(this, context, k0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, xg.s0 s0Var, long j, cg.c cVar) {
        v4 v4Var;
        if (cVar instanceof v4) {
            v4Var = (v4) cVar;
            int i4 = v4Var.f31067d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v4Var.f31067d = i4 - Integer.MIN_VALUE;
            } else {
                v4Var = new v4(this, cVar);
            }
        } else {
            v4Var = new v4(this, cVar);
        }
        Object obj = v4Var.f31065b;
        bg.a aVar = bg.a.f2840a;
        int i10 = v4Var.f31067d;
        if (i10 == 0) {
            cf.n5.y(obj);
            bf.g0 g0Var = new bf.g0(new hf.n(j), new kotlin.jvm.internal.x(), context, null);
            v4Var.f31064a = context;
            v4Var.f31067d = 1;
            if (xg.k.p(s0Var, g0Var, v4Var) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = v4Var.f31064a;
            cf.n5.y(obj);
        }
        context.getSharedPreferences("retention_signals", 0).edit().putBoolean("friends_run", true).apply();
        return vf.r.f34459a;
    }
}
