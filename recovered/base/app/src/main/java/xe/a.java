package xe;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f35933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f35934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f35935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f35936e;

    static {
        a aVar = new a("INFO", 0);
        f35932a = aVar;
        a aVar2 = new a("WARN", 1);
        f35933b = aVar2;
        a aVar3 = new a("ERROR", 2);
        f35934c = aVar3;
        a aVar4 = new a("FATAL", 3);
        f35935d = aVar4;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
        f35936e = aVarArr;
        j3.h(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f35936e.clone();
    }
}
