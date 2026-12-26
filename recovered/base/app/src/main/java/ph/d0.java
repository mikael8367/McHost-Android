package ph;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f29983a = new c0(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f29984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f29985c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f29984b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i4 = 0; i4 < iHighestOneBit; i4++) {
            atomicReferenceArr[i4] = new AtomicReference();
        }
        f29985c = atomicReferenceArr;
    }

    public static final void a(c0 segment) {
        kotlin.jvm.internal.m.f(segment, "segment");
        if (segment.f29978f != null || segment.f29979g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f29976d) {
            return;
        }
        AtomicReference atomicReference = f29985c[(int) (Thread.currentThread().getId() & (((long) f29984b) - 1))];
        c0 c0Var = f29983a;
        c0 c0Var2 = (c0) atomicReference.getAndSet(c0Var);
        if (c0Var2 == c0Var) {
            return;
        }
        int i4 = c0Var2 != null ? c0Var2.f29975c : 0;
        if (i4 >= 65536) {
            atomicReference.set(c0Var2);
            return;
        }
        segment.f29978f = c0Var2;
        segment.f29974b = 0;
        segment.f29975c = i4 + 8192;
        atomicReference.set(segment);
    }

    public static final c0 b() {
        AtomicReference atomicReference = f29985c[(int) (Thread.currentThread().getId() & (((long) f29984b) - 1))];
        c0 c0Var = f29983a;
        c0 c0Var2 = (c0) atomicReference.getAndSet(c0Var);
        if (c0Var2 == c0Var) {
            return new c0();
        }
        if (c0Var2 == null) {
            atomicReference.set(null);
            return new c0();
        }
        atomicReference.set(c0Var2.f29978f);
        c0Var2.f29978f = null;
        c0Var2.f29975c = 0;
        return c0Var2;
    }
}
