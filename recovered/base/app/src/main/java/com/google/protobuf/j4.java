package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j4 implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtoSyntax f18507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f18509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1[] f18510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MessageLite f18511e;

    public j4(ProtoSyntax protoSyntax, boolean z2, int[] iArr, s1[] s1VarArr, Object obj) {
        this.f18507a = protoSyntax;
        this.f18508b = z2;
        this.f18509c = iArr;
        this.f18510d = s1VarArr;
        this.f18511e = (MessageLite) Internal.checkNotNull(obj, "defaultInstance");
    }

    @Override // com.google.protobuf.a3
    public final boolean a() {
        return this.f18508b;
    }

    @Override // com.google.protobuf.a3
    public final MessageLite b() {
        return this.f18511e;
    }

    @Override // com.google.protobuf.a3
    public final ProtoSyntax getSyntax() {
        return this.f18507a;
    }
}
