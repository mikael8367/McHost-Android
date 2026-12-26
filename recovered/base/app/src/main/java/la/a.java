package la;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f26553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26555c;

    public a(int i4) {
        ea.z.d(i4, "initialCapacity");
        this.f26553a = new Object[i4];
        this.f26554b = 0;
    }

    public static int b(int i4, int i10) {
        if (i10 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int iHighestOneBit = i4 + (i4 >> 1) + 1;
        if (iHighestOneBit < i10) {
            iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        int i4 = this.f26554b + 1;
        Object[] objArr = this.f26553a;
        if (objArr.length < i4) {
            this.f26553a = Arrays.copyOf(objArr, b(objArr.length, i4));
            this.f26555c = false;
        } else if (this.f26555c) {
            this.f26553a = (Object[]) objArr.clone();
            this.f26555c = false;
        }
        Object[] objArr2 = this.f26553a;
        int i10 = this.f26554b;
        this.f26554b = i10 + 1;
        objArr2[i10] = obj;
    }
}
