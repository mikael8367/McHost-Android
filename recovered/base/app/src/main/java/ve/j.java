package ve;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f34370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f34371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f34372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f34373d;

    static {
        j jVar = new j("ONLINE", 0);
        f34370a = jVar;
        j jVar2 = new j("HOME", 1);
        f34371b = jVar2;
        j jVar3 = new j("PORT_FORWARDING", 2);
        f34372c = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f34373d = jVarArr;
        j3.h(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f34373d.clone();
    }
}
