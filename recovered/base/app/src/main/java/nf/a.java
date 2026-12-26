package nf;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f28463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f28465d;

    static {
        a aVar = new a("LOADING", 0);
        f28462a = aVar;
        a aVar2 = new a("KINDS", 1);
        f28463b = aVar2;
        a aVar3 = new a("SERVERS", 2);
        f28464c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f28465d = aVarArr;
        j3.h(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f28465d.clone();
    }
}
