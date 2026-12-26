package wg;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f35066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f35067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f35068d;

    static {
        a aVar = new a("SUSPEND", 0);
        f35065a = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f35066b = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f35067c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f35068d = aVarArr;
        j3.h(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f35068d.clone();
    }
}
