package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k1 f18530a = new k1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f18531b;

    static {
        i1 i1Var = null;
        try {
            i1Var = (i1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f18531b = i1Var;
    }
}
