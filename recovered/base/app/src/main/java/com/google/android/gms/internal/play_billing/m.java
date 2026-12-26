package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum m {
    RESPONSE_CODE_UNSPECIFIED(-999),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_TIMEOUT(-3),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURE_NOT_SUPPORTED(-2),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_DISCONNECTED(-1),
    /* JADX INFO: Fake field, exist only in values array */
    OK(0),
    /* JADX INFO: Fake field, exist only in values array */
    USER_CANCELED(1),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_UNAVAILABLE(2),
    /* JADX INFO: Fake field, exist only in values array */
    BILLING_UNAVAILABLE(3),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_UNAVAILABLE(4),
    /* JADX INFO: Fake field, exist only in values array */
    DEVELOPER_ERROR(5),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_ALREADY_OWNED(7),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_NOT_OWNED(8),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED_OFFER_TOKEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f18032c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18034a;

    static {
        com.google.android.gms.common.api.internal.j0 j0Var = new com.google.android.gms.common.api.internal.j0((char) 0, 3);
        j0Var.f6014c = new Object[8];
        j0Var.f6013b = 0;
        for (m mVar : values()) {
            Integer numValueOf = Integer.valueOf(mVar.f18034a);
            int i4 = j0Var.f6013b + 1;
            Object[] objArr = (Object[]) j0Var.f6014c;
            int length = objArr.length;
            int i10 = i4 + i4;
            if (i10 > length) {
                if (i10 > length) {
                    length = length + (length >> 1) + 1;
                    if (length < i10) {
                        int iHighestOneBit = Integer.highestOneBit(i10 - 1);
                        length = iHighestOneBit + iHighestOneBit;
                    }
                    if (length < 0) {
                        length = Integer.MAX_VALUE;
                    }
                }
                j0Var.f6014c = Arrays.copyOf(objArr, length);
            }
            Object[] objArr2 = (Object[]) j0Var.f6014c;
            int i11 = j0Var.f6013b;
            int i12 = i11 + i11;
            objArr2[i12] = numValueOf;
            objArr2[i12 + 1] = mVar;
            j0Var.f6013b = i11 + 1;
        }
        w wVar = (w) j0Var.f6015d;
        if (wVar != null) {
            throw wVar.a();
        }
        e0 e0VarA = e0.a(j0Var.f6013b, (Object[]) j0Var.f6014c, j0Var);
        w wVar2 = (w) j0Var.f6015d;
        if (wVar2 != null) {
            throw wVar2.a();
        }
        f18032c = e0VarA;
    }

    m(int i4) {
        this.f18034a = i4;
    }
}
