package ff;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f21741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f21742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f21743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f21744d;

    static {
        c cVar = new c("UNKNOWN", 0);
        f21741a = cVar;
        c cVar2 = new c("REGULATED", 1);
        f21742b = cVar2;
        c cVar3 = new c("NOT_REGULATED", 2);
        f21743c = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f21744d = cVarArr;
        j3.h(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f21744d.clone();
    }
}
