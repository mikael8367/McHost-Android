package s1;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f31930b = new z0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31931a;

    public /* synthetic */ z0(int i4) {
        this.f31931a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f31931a) {
            case 0:
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) obj;
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) obj2;
                int iG = kotlin.jvm.internal.m.g(aVar2.G, aVar.G);
                return iG != 0 ? iG : kotlin.jvm.internal.m.g(aVar.hashCode(), aVar2.hashCode());
            default:
                androidx.compose.ui.node.a aVar3 = (androidx.compose.ui.node.a) obj;
                androidx.compose.ui.node.a aVar4 = (androidx.compose.ui.node.a) obj2;
                int iG2 = kotlin.jvm.internal.m.g(aVar3.G, aVar4.G);
                return iG2 != 0 ? iG2 : kotlin.jvm.internal.m.g(aVar3.hashCode(), aVar4.hashCode());
        }
    }
}
