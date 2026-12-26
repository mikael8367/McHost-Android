package androidx.compose.ui.graphics;

import com.google.protobuf.CodedOutputStream;
import d1.h0;
import d1.m0;
import d1.p0;
import d1.z;
import kg.c;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final o a(o oVar, c cVar) {
        return oVar.j(new BlockGraphicsLayerElement(cVar));
    }

    public static o b(o oVar, float f10, float f11, float f12, float f13, m0 m0Var, boolean z2, int i4) {
        float f14 = (i4 & 1) != 0 ? 1.0f : f10;
        float f15 = (i4 & 2) != 0 ? 1.0f : f11;
        float f16 = (i4 & 4) != 0 ? 1.0f : f12;
        float f17 = (i4 & 32) != 0 ? 0.0f : f13;
        long j = p0.f19338b;
        m0 m0Var2 = (i4 & 2048) != 0 ? h0.f19312a : m0Var;
        boolean z8 = (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? false : z2;
        long j10 = z.f19358a;
        return oVar.j(new GraphicsLayerElement(f14, f15, f16, f17, j, m0Var2, z8, j10, j10));
    }
}
