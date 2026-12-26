package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o2 extends q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f18546c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(Object obj, int i4, long j) {
        List listMutableCopyWithCapacity2;
        List list = (List) x4.f18650c.m(j, obj);
        if (list.isEmpty()) {
            if (list instanceof LazyStringList) {
                listMutableCopyWithCapacity2 = new LazyStringArrayList(i4);
            } else {
                listMutableCopyWithCapacity2 = ((list instanceof p3) && (list instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) list).mutableCopyWithCapacity2(i4) : new ArrayList(i4);
            }
            x4.s(obj, j, listMutableCopyWithCapacity2);
            return listMutableCopyWithCapacity2;
        }
        if (f18546c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i4);
            arrayList.addAll(list);
            x4.s(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof UnmodifiableLazyStringList) {
            LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(list.size() + i4);
            lazyStringArrayList.addAll((UnmodifiableLazyStringList) list);
            x4.s(obj, j, lazyStringArrayList);
            return lazyStringArrayList;
        }
        if ((list instanceof p3) && (list instanceof Internal.ProtobufList)) {
            Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
            if (!protobufList.isModifiable()) {
                Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(list.size() + i4);
                x4.s(obj, j, protobufListMutableCopyWithCapacity2);
                return protobufListMutableCopyWithCapacity2;
            }
        }
        return list;
    }

    @Override // com.google.protobuf.q2
    public final void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) x4.f18650c.m(j, obj);
        if (list instanceof LazyStringList) {
            objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
        } else {
            if (f18546c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof p3) && (list instanceof Internal.ProtobufList)) {
                Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                if (protobufList.isModifiable()) {
                    protobufList.makeImmutable();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        x4.s(obj, j, objUnmodifiableList);
    }

    @Override // com.google.protobuf.q2
    public final void b(Object obj, long j, Object obj2) {
        List list = (List) x4.f18650c.m(j, obj2);
        List listD = d(obj, list.size(), j);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        x4.s(obj, j, list);
    }

    @Override // com.google.protobuf.q2
    public final List c(long j, Object obj) {
        return d(obj, 10, j);
    }
}
