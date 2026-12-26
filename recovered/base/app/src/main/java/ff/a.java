package ff;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final /* synthetic */ a[] H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f21732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f21734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f21735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f21736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f21737f;

    static {
        a aVar = new a("NONE", 0);
        f21732a = aVar;
        a aVar2 = new a("INTERNAL", 1);
        f21733b = aVar2;
        a aVar3 = new a("INVALID_REQUEST", 2);
        f21734c = aVar3;
        a aVar4 = new a("NETWORK", 3);
        f21735d = aVar4;
        a aVar5 = new a("NO_FILL", 4);
        f21736e = aVar5;
        a aVar6 = new a("OTHER_SDK", 5);
        f21737f = aVar6;
        a aVar7 = new a("EXCEPTION", 6);
        C = aVar7;
        a aVar8 = new a("AD_REUSED", 7);
        D = aVar8;
        a aVar9 = new a("NOT_READY", 8);
        E = aVar9;
        a aVar10 = new a("NOT_FOREGROUND", 9);
        F = aVar10;
        a aVar11 = new a("MEDIATION_SHOW", 10);
        G = aVar11;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11};
        H = aVarArr;
        j3.h(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) H.clone();
    }
}
