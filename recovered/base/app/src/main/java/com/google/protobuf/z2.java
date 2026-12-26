package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y2 f18684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y2 f18685b;

    static {
        y2 y2Var = null;
        try {
            y2Var = (y2) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f18684a = y2Var;
        f18685b = new y2();
    }
}
