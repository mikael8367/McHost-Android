package com.google.protobuf;

import com.unity3d.services.core.fid.Constants;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a2 f18596b = new a2(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18597a;

    public v2(int i4) {
        b3 b3Var;
        switch (i4) {
            case 1:
                this.f18597a = new ArrayDeque();
                break;
            default:
                try {
                    b3Var = (b3) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    b3Var = f18596b;
                }
                b3[] b3VarArr = {a2.f18396b, b3Var};
                u2 u2Var = new u2();
                u2Var.f18588a = b3VarArr;
                this.f18597a = (b3) Internal.checkNotNull(u2Var, "messageInfoFactory");
                break;
        }
    }

    public void a(ByteString byteString) {
        if (!byteString.isBalanced()) {
            if (!(byteString instanceof w3)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
            w3 w3Var = (w3) byteString;
            a(w3Var.f18619b);
            a(w3Var.f18620c);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(w3.f18617f, byteString.size());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iA = w3.a(iBinarySearch + 1);
        ArrayDeque arrayDeque = (ArrayDeque) this.f18597a;
        if (arrayDeque.isEmpty() || ((ByteString) arrayDeque.peek()).size() >= iA) {
            arrayDeque.push(byteString);
            return;
        }
        int iA2 = w3.a(iBinarySearch);
        ByteString w3Var2 = (ByteString) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((ByteString) arrayDeque.peek()).size() < iA2) {
            w3Var2 = new w3((ByteString) arrayDeque.pop(), w3Var2);
        }
        w3 w3Var3 = new w3(w3Var2, byteString);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(w3.f18617f, w3Var3.f18618a);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((ByteString) arrayDeque.peek()).size() >= w3.a(iBinarySearch2 + 1)) {
                break;
            } else {
                w3Var3 = new w3((ByteString) arrayDeque.pop(), w3Var3);
            }
        }
        arrayDeque.push(w3Var3);
    }
}
