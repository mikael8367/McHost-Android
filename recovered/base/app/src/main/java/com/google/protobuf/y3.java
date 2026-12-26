package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f18668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q4 f18669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r4 f18670c;

    static {
        Class<?> cls;
        Class<?> cls2;
        q4 q4Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f18668a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                q4Var = (q4) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f18669b = q4Var;
        f18670c = new r4();
    }

    public static void A(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeSFixed64(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(((Long) list.get(i11)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeSFixed64NoTag(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void B(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeSInt32(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeSInt32NoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void C(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeSInt64(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i11)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeSInt64NoTag(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void D(int i4, List list, l5 l5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i10 < list.size()) {
                codedOutputStream.writeString(i4, (String) list.get(i10));
                i10++;
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        while (i10 < list.size()) {
            Object raw = lazyStringList.getRaw(i10);
            if (raw instanceof String) {
                codedOutputStream.writeString(i4, (String) raw);
            } else {
                codedOutputStream.writeBytes(i4, (ByteString) raw);
            }
            i10++;
        }
    }

    public static void E(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeUInt32(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeUInt32NoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void F(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeUInt64(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i11)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeUInt64NoTag(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iComputeEnumSizeNoTag = 0;
            while (i4 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iComputeEnumSizeNoTag;
        }
        f2 f2Var = (f2) list;
        int iComputeEnumSizeNoTag2 = 0;
        while (i4 < size) {
            iComputeEnumSizeNoTag2 += CodedOutputStream.computeEnumSizeNoTag(f2Var.getInt(i4));
            i4++;
        }
        return iComputeEnumSizeNoTag2;
    }

    public static int b(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.computeFixed32Size(i4, 0) * size;
    }

    public static int c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.computeFixed64Size(i4, 0L) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iComputeInt32SizeNoTag = 0;
            while (i4 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iComputeInt32SizeNoTag;
        }
        f2 f2Var = (f2) list;
        int iComputeInt32SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeInt32SizeNoTag2 += CodedOutputStream.computeInt32SizeNoTag(f2Var.getInt(i4));
            i4++;
        }
        return iComputeInt32SizeNoTag2;
    }

    public static int e(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s2)) {
            int iComputeInt64SizeNoTag = 0;
            while (i4 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i4)).longValue());
                i4++;
            }
            return iComputeInt64SizeNoTag;
        }
        s2 s2Var = (s2) list;
        int iComputeInt64SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeInt64SizeNoTag2 += CodedOutputStream.computeInt64SizeNoTag(s2Var.getLong(i4));
            i4++;
        }
        return iComputeInt64SizeNoTag2;
    }

    public static int f(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iComputeSInt32SizeNoTag = 0;
            while (i4 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iComputeSInt32SizeNoTag;
        }
        f2 f2Var = (f2) list;
        int iComputeSInt32SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeSInt32SizeNoTag2 += CodedOutputStream.computeSInt32SizeNoTag(f2Var.getInt(i4));
            i4++;
        }
        return iComputeSInt32SizeNoTag2;
    }

    public static int g(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s2)) {
            int iComputeSInt64SizeNoTag = 0;
            while (i4 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i4)).longValue());
                i4++;
            }
            return iComputeSInt64SizeNoTag;
        }
        s2 s2Var = (s2) list;
        int iComputeSInt64SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeSInt64SizeNoTag2 += CodedOutputStream.computeSInt64SizeNoTag(s2Var.getLong(i4));
            i4++;
        }
        return iComputeSInt64SizeNoTag2;
    }

    public static int h(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f2)) {
            int iComputeUInt32SizeNoTag = 0;
            while (i4 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return iComputeUInt32SizeNoTag;
        }
        f2 f2Var = (f2) list;
        int iComputeUInt32SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeUInt32SizeNoTag2 += CodedOutputStream.computeUInt32SizeNoTag(f2Var.getInt(i4));
            i4++;
        }
        return iComputeUInt32SizeNoTag2;
    }

    public static int i(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof s2)) {
            int iComputeUInt64SizeNoTag = 0;
            while (i4 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i4)).longValue());
                i4++;
            }
            return iComputeUInt64SizeNoTag;
        }
        s2 s2Var = (s2) list;
        int iComputeUInt64SizeNoTag2 = 0;
        while (i4 < size) {
            iComputeUInt64SizeNoTag2 += CodedOutputStream.computeUInt64SizeNoTag(s2Var.getLong(i4));
            i4++;
        }
        return iComputeUInt64SizeNoTag2;
    }

    public static Object j(Object obj, int i4, AbstractList abstractList, Internal.EnumLiteMap enumLiteMap, Object obj2, q4 q4Var) {
        if (enumLiteMap == null) {
            return obj2;
        }
        int size = abstractList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = (Integer) abstractList.get(i11);
            int iIntValue = num.intValue();
            if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                if (i11 != i10) {
                    abstractList.set(i10, num);
                }
                i10++;
            } else {
                obj2 = n(obj, i4, iIntValue, obj2, q4Var);
            }
        }
        if (i10 != size) {
            abstractList.subList(i10, size).clear();
        }
        return obj2;
    }

    public static Object k(Object obj, int i4, List list, Internal.EnumVerifier enumVerifier, Object obj2, q4 q4Var) {
        if (enumVerifier == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!enumVerifier.isInRange(iIntValue)) {
                    obj2 = n(obj, i4, iIntValue, obj2, q4Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = (Integer) list.get(i11);
            int iIntValue2 = num.intValue();
            if (enumVerifier.isInRange(iIntValue2)) {
                if (i11 != i10) {
                    list.set(i10, num);
                }
                i10++;
            } else {
                obj2 = n(obj, i4, iIntValue2, obj2, q4Var);
            }
        }
        if (i10 != size) {
            list.subList(i10, size).clear();
        }
        return obj2;
    }

    public static void l(q4 q4Var, Object obj, Object obj2) {
        ((r4) q4Var).getClass();
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteMutableCopyOf = generatedMessageLite.unknownFields;
        UnknownFieldSetLite unknownFieldSetLite = ((GeneratedMessageLite) obj2).unknownFields;
        if (!UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLite)) {
            unknownFieldSetLiteMutableCopyOf = UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLiteMutableCopyOf) ? UnknownFieldSetLite.mutableCopyOf(unknownFieldSetLiteMutableCopyOf, unknownFieldSetLite) : unknownFieldSetLiteMutableCopyOf.mergeFrom(unknownFieldSetLite);
        }
        generatedMessageLite.unknownFields = unknownFieldSetLiteMutableCopyOf;
    }

    public static boolean m(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object n(Object obj, int i4, int i10, Object obj2, q4 q4Var) {
        if (obj2 == null) {
            obj2 = q4Var.a(obj);
        }
        ((r4) q4Var).getClass();
        ((UnknownFieldSetLite) obj2).storeField(WireFormat.makeTag(i4, 0), Long.valueOf(i10));
        return obj2;
    }

    public static void o(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeBool(i4, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(((Boolean) list.get(i11)).booleanValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeBoolNoTag(((Boolean) list.get(i10)).booleanValue());
            i10++;
        }
    }

    public static void p(int i4, List list, l5 l5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) l5Var;
        l0Var.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            l0Var.f18529a.writeBytes(i4, (ByteString) list.get(i10));
        }
    }

    public static void q(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeDouble(i4, ((Double) list.get(i10)).doubleValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(((Double) list.get(i11)).doubleValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeDoubleNoTag(((Double) list.get(i10)).doubleValue());
            i10++;
        }
    }

    public static void r(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeEnum(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeEnumNoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void s(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeFixed32(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeFixed32NoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void t(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeFixed64(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(((Long) list.get(i11)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeFixed64NoTag(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void u(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeFloat(i4, ((Float) list.get(i10)).floatValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(((Float) list.get(i11)).floatValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeFloatNoTag(((Float) list.get(i10)).floatValue());
            i10++;
        }
    }

    public static void v(int i4, List list, l5 l5Var, x3 x3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) l5Var;
        l0Var.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            l0Var.d(i4, list.get(i10), x3Var);
        }
    }

    public static void w(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeInt32(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeInt32NoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void x(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeInt64(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i11)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeInt64NoTag(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void y(int i4, List list, l5 l5Var, x3 x3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l0 l0Var = (l0) l5Var;
        l0Var.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            l0Var.g(i4, list.get(i10), x3Var);
        }
    }

    public static void z(int i4, List list, l5 l5Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((l0) l5Var).f18529a;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                codedOutputStream.writeSFixed32(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        codedOutputStream.writeTag(i4, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(((Integer) list.get(i11)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i10 < list.size()) {
            codedOutputStream.writeSFixed32NoTag(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }
}
