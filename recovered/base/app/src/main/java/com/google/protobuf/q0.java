package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f18552a = new q0();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i4) {
        return DescriptorProtos.FieldDescriptorProto.Type.forNumber(i4) != null;
    }
}
