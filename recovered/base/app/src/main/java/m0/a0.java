package m0;

import java.util.Arrays;
import l0.w1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28033b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28035d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28039h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z[] f28032a = new z[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f28034c = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f28036e = new Object[16];

    public static final int a(a0 a0Var, int i4) {
        a0Var.getClass();
        if (i4 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i4);
    }

    public final void b() {
        this.f28033b = 0;
        this.f28035d = 0;
        wf.l.E(0, this.f28037f, null, this.f28036e);
        this.f28037f = 0;
    }

    public final void c(k9.e eVar, w1 w1Var, we.d dVar) {
        int i4;
        if (e()) {
            androidx.datastore.preferences.protobuf.k kVar = new androidx.datastore.preferences.protobuf.k(this);
            a0 a0Var = (a0) kVar.f1326e;
            do {
                z zVar = a0Var.f28032a[kVar.f1323b];
                kotlin.jvm.internal.m.c(zVar);
                zVar.a(kVar, eVar, w1Var, dVar);
                int i10 = kVar.f1323b;
                if (i10 >= a0Var.f28033b) {
                    break;
                }
                z zVar2 = a0Var.f28032a[i10];
                kotlin.jvm.internal.m.c(zVar2);
                kVar.f1324c += zVar2.f28068a;
                kVar.f1325d += zVar2.f28069b;
                i4 = kVar.f1323b + 1;
                kVar.f1323b = i4;
            } while (i4 < a0Var.f28033b);
        }
        b();
    }

    public final boolean d() {
        return this.f28033b == 0;
    }

    public final boolean e() {
        return this.f28033b != 0;
    }

    public final z f() {
        z zVar = this.f28032a[this.f28033b - 1];
        kotlin.jvm.internal.m.c(zVar);
        return zVar;
    }

    public final void g(z zVar) {
        int i4 = zVar.f28068a;
        int i10 = zVar.f28069b;
        if (i4 == 0 && i10 == 0) {
            h(zVar);
            return;
        }
        throw new IllegalArgumentException(("Cannot push " + zVar + " without arguments because it expects " + i4 + " ints and " + i10 + " objects.").toString());
    }

    public final void h(z zVar) {
        this.f28038g = 0;
        this.f28039h = 0;
        int i4 = this.f28033b;
        z[] zVarArr = this.f28032a;
        if (i4 == zVarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(zVarArr, i4 + (i4 > 1024 ? 1024 : i4));
            kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f28032a = (z[]) objArrCopyOf;
        }
        int i10 = this.f28035d;
        int i11 = zVar.f28068a;
        int i12 = zVar.f28069b;
        int i13 = i10 + i11;
        int[] iArr = this.f28034c;
        int length = iArr.length;
        if (i13 > length) {
            int i14 = length + (length > 1024 ? 1024 : length);
            if (i14 >= i13) {
                i13 = i14;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f28034c = iArrCopyOf;
        }
        int i15 = this.f28037f + i12;
        Object[] objArr = this.f28036e;
        int length2 = objArr.length;
        if (i15 > length2) {
            int i16 = length2 + (length2 <= 1024 ? length2 : 1024);
            if (i16 >= i15) {
                i15 = i16;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i15);
            kotlin.jvm.internal.m.e(objArrCopyOf2, "copyOf(this, newSize)");
            this.f28036e = objArrCopyOf2;
        }
        z[] zVarArr2 = this.f28032a;
        int i17 = this.f28033b;
        this.f28033b = i17 + 1;
        zVarArr2[i17] = zVar;
        this.f28035d += zVar.f28068a;
        this.f28037f += i12;
    }
}
