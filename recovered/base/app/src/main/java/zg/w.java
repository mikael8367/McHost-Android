package zg;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ug.w0;
import ug.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f37558b = AtomicIntegerFieldUpdater.newUpdater(w.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w0[] f37559a;

    public final void a(w0 w0Var) {
        w0Var.d((x0) this);
        w0[] w0VarArr = this.f37559a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f37558b;
        if (w0VarArr == null) {
            w0VarArr = new w0[4];
            this.f37559a = w0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= w0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(w0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
            w0VarArr = (w0[]) objArrCopyOf;
            this.f37559a = w0VarArr;
        }
        int i4 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i4 + 1);
        w0VarArr[i4] = w0Var;
        w0Var.f33616b = i4;
        c(i4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final w0 b(int i4) {
        int i10;
        int i11;
        Object[] objArr;
        int i12;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f37559a;
        kotlin.jvm.internal.m.c(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f37558b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i4 < atomicIntegerFieldUpdater.get(this)) {
            d(i4, atomicIntegerFieldUpdater.get(this));
            int i13 = (i4 - 1) / 2;
            if (i4 > 0) {
                w0 w0Var = objArr2[i4];
                kotlin.jvm.internal.m.c(w0Var);
                Object obj2 = objArr2[i13];
                kotlin.jvm.internal.m.c(obj2);
                if (w0Var.compareTo(obj2) < 0) {
                    d(i4, i13);
                    c(i13);
                } else {
                    while (true) {
                        i10 = i4 * 2;
                        i11 = i10 + 1;
                        if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f37559a;
                        kotlin.jvm.internal.m.c(objArr);
                        i12 = i10 + 2;
                        if (i12 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i12];
                            kotlin.jvm.internal.m.c(comparable3);
                            obj = objArr[i11];
                            kotlin.jvm.internal.m.c(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i12 = i11;
                            }
                        } else {
                            i12 = i11;
                        }
                        comparable = objArr[i4];
                        kotlin.jvm.internal.m.c(comparable);
                        comparable2 = objArr[i12];
                        kotlin.jvm.internal.m.c(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i4, i12);
                        i4 = i12;
                    }
                }
            } else {
                while (true) {
                    i10 = i4 * 2;
                    i11 = i10 + 1;
                    if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f37559a;
                    kotlin.jvm.internal.m.c(objArr);
                    i12 = i10 + 2;
                    if (i12 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i12];
                        kotlin.jvm.internal.m.c(comparable3);
                        obj = objArr[i11];
                        kotlin.jvm.internal.m.c(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i12 = i11;
                        }
                    } else {
                        i12 = i11;
                    }
                    comparable = objArr[i4];
                    kotlin.jvm.internal.m.c(comparable);
                    comparable2 = objArr[i12];
                    kotlin.jvm.internal.m.c(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i4, i12);
                    i4 = i12;
                }
            }
        }
        w0 w0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.m.c(w0Var2);
        w0Var2.d(null);
        w0Var2.f33616b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return w0Var2;
    }

    public final void c(int i4) {
        while (i4 > 0) {
            w0[] w0VarArr = this.f37559a;
            kotlin.jvm.internal.m.c(w0VarArr);
            int i10 = (i4 - 1) / 2;
            w0 w0Var = w0VarArr[i10];
            kotlin.jvm.internal.m.c(w0Var);
            w0 w0Var2 = w0VarArr[i4];
            kotlin.jvm.internal.m.c(w0Var2);
            if (w0Var.compareTo(w0Var2) <= 0) {
                return;
            }
            d(i4, i10);
            i4 = i10;
        }
    }

    public final void d(int i4, int i10) {
        w0[] w0VarArr = this.f37559a;
        kotlin.jvm.internal.m.c(w0VarArr);
        w0 w0Var = w0VarArr[i10];
        kotlin.jvm.internal.m.c(w0Var);
        w0 w0Var2 = w0VarArr[i4];
        kotlin.jvm.internal.m.c(w0Var2);
        w0VarArr[i4] = w0Var;
        w0VarArr[i10] = w0Var2;
        w0Var.f33616b = i4;
        w0Var2.f33616b = i10;
    }
}
