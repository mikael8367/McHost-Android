package kf;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f26004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k0 f26005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k0[] f26006c;

    static {
        k0 k0Var = new k0("PrivacyPolicy", 0);
        f26004a = k0Var;
        k0 k0Var2 = new k0("TermsAndRules", 1);
        f26005b = k0Var2;
        k0[] k0VarArr = {k0Var, k0Var2};
        f26006c = k0VarArr;
        j3.h(k0VarArr);
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) f26006c.clone();
    }
}
