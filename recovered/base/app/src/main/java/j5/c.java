package j5;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f24824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f24825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f24826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f24827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f24828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f24829f;

    static {
        c cVar = new c("END", 0);
        f24824a = cVar;
        c cVar2 = new c("ROLLBACK", 1);
        f24825b = cVar2;
        c cVar3 = new c("BEGIN_EXCLUSIVE", 2);
        f24826c = cVar3;
        c cVar4 = new c("BEGIN_IMMEDIATE", 3);
        f24827d = cVar4;
        c cVar5 = new c("BEGIN_DEFERRED", 4);
        f24828e = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f24829f = cVarArr;
        j3.h(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f24829f.clone();
    }
}
