package com.google.protobuf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p2 extends q2 {
    @Override // com.google.protobuf.q2
    public final void a(long j, Object obj) {
        ((Internal.ProtobufList) x4.f18650c.m(j, obj)).makeImmutable();
    }

    @Override // com.google.protobuf.q2
    public final void b(Object obj, long j, Object obj2) {
        w4 w4Var = x4.f18650c;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) w4Var.m(j, obj);
        Internal.ProtobufList protobufList = (Internal.ProtobufList) w4Var.m(j, obj2);
        int size = protobufListMutableCopyWithCapacity2.size();
        int size2 = protobufList.size();
        if (size > 0 && size2 > 0) {
            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size2 + size);
            }
            protobufListMutableCopyWithCapacity2.addAll(protobufList);
        }
        if (size > 0) {
            protobufList = protobufListMutableCopyWithCapacity2;
        }
        x4.s(obj, j, protobufList);
    }

    @Override // com.google.protobuf.q2
    public final List c(long j, Object obj) {
        Internal.ProtobufList protobufList = (Internal.ProtobufList) x4.f18650c.m(j, obj);
        if (protobufList.isModifiable()) {
            return protobufList;
        }
        int size = protobufList.size();
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
        x4.s(obj, j, protobufListMutableCopyWithCapacity2);
        return protobufListMutableCopyWithCapacity2;
    }
}
