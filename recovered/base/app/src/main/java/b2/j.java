package b2;

import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.Comparator;
import kb.h0;
import kb.v1;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1877a;

    public /* synthetic */ j(int i4) {
        this.f1877a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1877a) {
            case 0:
                vf.g gVar = (vf.g) obj;
                vf.g gVar2 = (vf.g) obj2;
                return (((Number) gVar.f34446b).intValue() - ((Number) gVar.f34445a).intValue()) - (((Number) gVar2.f34446b).intValue() - ((Number) gVar2.f34445a).intValue());
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b10 = bArr[i4];
                    byte b11 = bArr2[i4];
                    if (b10 != b11) {
                        return b10 - b11;
                    }
                }
                return 0;
            case 2:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 3:
                return ((h0) ((v1) obj)).f25660a.compareTo(((h0) ((v1) obj2)).f25660a);
            case 4:
                return kotlin.jvm.internal.m.g(((i0) obj).f26291b, ((i0) obj2).f26291b);
            case 5:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 6:
                String name = ((File) obj).getName();
                int i10 = nb.a.f28435f;
                return name.substring(0, i10).compareTo(((File) obj2).getName().substring(0, i10));
            case 7:
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) obj;
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) obj2;
                float f10 = aVar.T.f31872o.U;
                float f11 = aVar2.T.f31872o.U;
                return f10 == f11 ? kotlin.jvm.internal.m.g(aVar.s(), aVar2.s()) : Float.compare(f10, f11);
            default:
                y1.n nVar = (y1.n) obj2;
                Object objValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                y1.j jVarH = ((y1.n) obj).h();
                y1.t tVar = y1.q.f36452n;
                Object obj3 = jVarH.f36422a.get(tVar);
                if (obj3 == null) {
                    obj3 = objValueOf;
                }
                float fFloatValue = ((Number) obj3).floatValue();
                Object obj4 = nVar.h().f36422a.get(tVar);
                if (obj4 != null) {
                    objValueOf = obj4;
                }
                return Float.compare(fFloatValue, ((Number) objValueOf).floatValue());
        }
    }
}
