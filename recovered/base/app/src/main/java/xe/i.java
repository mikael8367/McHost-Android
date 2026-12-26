package xe;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f35980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f35981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f35982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f35983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ i[] f35984e;

    static {
        i iVar = new i("STOPPED", 0);
        f35980a = iVar;
        i iVar2 = new i("STARTING", 1);
        f35981b = iVar2;
        i iVar3 = new i("RUNNING", 2);
        f35982c = iVar3;
        i iVar4 = new i("CRASHED", 3);
        f35983d = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f35984e = iVarArr;
        j3.h(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f35984e.clone();
    }
}
