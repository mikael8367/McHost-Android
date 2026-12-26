package b1;

import cf.l3;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f1849a = new q();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o oVar = (o) obj;
        o oVar2 = (o) obj2;
        if (oVar == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        if (oVar2 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        int i4 = 0;
        if (l3.E(oVar) && l3.E(oVar2)) {
            androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
            androidx.compose.ui.node.a aVarA2 = s1.f.A(oVar2);
            if (!kotlin.jvm.internal.m.a(aVarA, aVarA2)) {
                Object[] objArrCopyOf = new androidx.compose.ui.node.a[16];
                int i10 = 0;
                while (aVarA != null) {
                    int i11 = i10 + 1;
                    if (objArrCopyOf.length < i11) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(this, newSize)");
                    }
                    if (i10 != 0) {
                        wf.l.y(0 + 1, 0, i10, objArrCopyOf, objArrCopyOf);
                    }
                    objArrCopyOf[0] = aVarA;
                    i10++;
                    aVarA = aVarA.r();
                }
                Object[] objArrCopyOf2 = new androidx.compose.ui.node.a[16];
                int i12 = 0;
                while (aVarA2 != null) {
                    int i13 = i12 + 1;
                    if (objArrCopyOf2.length < i13) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i13, objArrCopyOf2.length * 2));
                        kotlin.jvm.internal.m.e(objArrCopyOf2, "copyOf(this, newSize)");
                    }
                    if (i12 != 0) {
                        wf.l.y(0 + 1, 0, i12, objArrCopyOf2, objArrCopyOf2);
                    }
                    objArrCopyOf2[0] = aVarA2;
                    i12++;
                    aVarA2 = aVarA2.r();
                }
                int iMin = Math.min(i10 - 1, i12 - 1);
                if (iMin >= 0) {
                    while (kotlin.jvm.internal.m.a(objArrCopyOf[i4], objArrCopyOf2[i4])) {
                        if (i4 != iMin) {
                            i4++;
                        }
                    }
                    return kotlin.jvm.internal.m.g(((androidx.compose.ui.node.a) objArrCopyOf[i4]).s(), ((androidx.compose.ui.node.a) objArrCopyOf2[i4]).s());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (l3.E(oVar)) {
                return -1;
            }
            if (l3.E(oVar2)) {
                return 1;
            }
        }
        return 0;
    }
}
