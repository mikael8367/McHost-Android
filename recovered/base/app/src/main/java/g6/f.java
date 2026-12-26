package g6;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f22070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f22071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f22072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f22073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f22074e;

    static {
        f fVar = new f("MEMORY_CACHE", 0);
        f22070a = fVar;
        f fVar2 = new f("MEMORY", 1);
        f22071b = fVar2;
        f fVar3 = new f("DISK", 2);
        f22072c = fVar3;
        f fVar4 = new f("NETWORK", 3);
        f22073d = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f22074e = fVarArr;
        j3.h(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f22074e.clone();
    }
}
