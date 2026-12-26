package androidx.room;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f1732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f1733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f1734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s[] f1735d;

    static {
        s sVar = new s("NO_OP", 0);
        f1732a = sVar;
        s sVar2 = new s("ADD", 1);
        f1733b = sVar2;
        s sVar3 = new s("REMOVE", 2);
        f1734c = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        f1735d = sVarArr;
        j3.h(sVarArr);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f1735d.clone();
    }
}
