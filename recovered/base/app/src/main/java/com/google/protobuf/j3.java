package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i3 f18505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i3 f18506b;

    static {
        i3 i3Var = null;
        try {
            i3Var = (i3) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f18505a = i3Var;
        f18506b = new i3();
    }
}
