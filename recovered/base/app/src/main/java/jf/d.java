package jf;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f25018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f25019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f25020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f25021d;

    static {
        d dVar = new d("FULL", 0);
        f25018a = dVar;
        d dVar2 = new d("BALANCED", 1);
        f25019b = dVar2;
        d dVar3 = new d("LOW_IMPACT", 2);
        f25020c = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f25021d = dVarArr;
        j3.h(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f25021d.clone();
    }
}
