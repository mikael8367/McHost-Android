package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h5 f18523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i5 f18524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k5[] f18525c;

    static {
        h5 h5Var = new h5();
        f18523a = h5Var;
        i5 i5Var = new i5();
        f18524b = i5Var;
        f18525c = new k5[]{h5Var, i5Var, new k5() { // from class: com.google.protobuf.j5
            @Override // com.google.protobuf.k5
            public final Object a(CodedInputStream codedInputStream) {
                return codedInputStream.readBytes();
            }
        }};
    }

    public static k5 valueOf(String str) {
        return (k5) java.lang.Enum.valueOf(k5.class, str);
    }

    public static k5[] values() {
        return (k5[]) f18525c.clone();
    }

    public abstract Object a(CodedInputStream codedInputStream);
}
