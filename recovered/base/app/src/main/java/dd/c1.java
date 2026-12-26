package dd;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f19542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f19543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c1[] f19544c;

    static {
        c1 c1Var = new c1("GENERAL", 0);
        f19542a = c1Var;
        c1 c1Var2 = new c1("FALLBACK", 1);
        f19543b = c1Var2;
        c1[] c1VarArr = {c1Var, c1Var2};
        f19544c = c1VarArr;
        j3.h(c1VarArr);
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f19544c.clone();
    }
}
