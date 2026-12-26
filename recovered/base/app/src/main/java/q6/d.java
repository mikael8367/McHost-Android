package q6;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f30356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f30357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f30358d;

    static {
        d dVar = new d("EXACT", 0);
        f30355a = dVar;
        d dVar2 = new d("INEXACT", 1);
        f30356b = dVar2;
        d dVar3 = new d("AUTOMATIC", 2);
        f30357c = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f30358d = dVarArr;
        j3.h(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f30358d.clone();
    }
}
