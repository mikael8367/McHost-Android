package ch;

import cf.j3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f5494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f5495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f5496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ h[] f5497e;

    static {
        h hVar = new h("SUCCESSFUL", 0);
        f5493a = hVar;
        h hVar2 = new h("REREGISTER", 1);
        f5494b = hVar2;
        h hVar3 = new h("CANCELLED", 2);
        f5495c = hVar3;
        h hVar4 = new h("ALREADY_SELECTED", 3);
        f5496d = hVar4;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4};
        f5497e = hVarArr;
        j3.h(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f5497e.clone();
    }
}
