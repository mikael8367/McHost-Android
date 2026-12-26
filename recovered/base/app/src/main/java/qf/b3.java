package qf;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xg.h1 f30540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final xg.s0 f30541b;

    static {
        xg.h1 h1VarC = xg.k.c(null);
        f30540a = h1VarC;
        f30541b = new xg.s0(h1VarC);
    }

    public static void a(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        xg.h1 h1Var = f30540a;
        a3 a3Var = (a3) h1Var.getValue();
        if (a3Var == null) {
            return;
        }
        SharedPreferences.Editor editorPutLong = context.getSharedPreferences("premium_nudge", 0).edit().putLong("shown_day", System.currentTimeMillis() / 86400000);
        if (a3Var == a3.f30506b) {
            editorPutLong.putBoolean("first_game_done", true);
        }
        if (a3Var == a3.f30507c) {
            editorPutLong.putLong("week_pass_week", d());
        }
        editorPutLong.apply();
        h1Var.j(null);
    }

    public static xg.s0 b() {
        return f30541b;
    }

    public static void c(Context context, a3 a3Var) {
        kotlin.jvm.internal.m.f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("premium_nudge", 0);
        xg.h1 h1Var = f30540a;
        if (h1Var.getValue() != null || sharedPreferences.getLong("shown_day", -1L) == System.currentTimeMillis() / 86400000) {
            return;
        }
        if (a3Var == a3.f30506b && sharedPreferences.getBoolean("first_game_done", false)) {
            return;
        }
        h1Var.getClass();
        h1Var.k(null, a3Var);
    }

    public static long d() {
        return (Math.floorDiv(System.currentTimeMillis(), 86400000L) + ((long) 3)) / ((long) 7);
    }
}
