package bg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f2843d;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f2840a = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f2841b = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f2842c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f2843d = aVarArr;
        j3.h(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2843d.clone();
    }
}
