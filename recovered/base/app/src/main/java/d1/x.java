package d1;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final ColorSpace a(e1.c cVar) {
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20443c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20454o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20455p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20452m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20448h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20447g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20457r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20456q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20449i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20445e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20446f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20444d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20450k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20453n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (kotlin.jvm.internal.m.a(cVar, e1.d.f20451l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cVar instanceof e1.p)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        e1.p pVar = (e1.p) cVar;
        float[] fArrA = pVar.f20489d.a();
        e1.q qVar = pVar.f20492g;
        ColorSpace.Rgb.TransferParameters transferParameters = qVar != null ? new ColorSpace.Rgb.TransferParameters(qVar.f20503b, qVar.f20504c, qVar.f20505d, qVar.f20506e, qVar.f20507f, qVar.f20508g, qVar.f20502a) : null;
        if (transferParameters != null) {
            return new ColorSpace.Rgb(cVar.f20438a, pVar.f20493h, fArrA, transferParameters);
        }
        String str = cVar.f20438a;
        float[] fArr = pVar.f20493h;
        final e1.o oVar = pVar.f20496l;
        final int i4 = 0;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: d1.v
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                switch (i4) {
                    case 0:
                        break;
                }
                return ((Number) oVar.invoke(Double.valueOf(d10))).doubleValue();
            }
        };
        final e1.o oVar2 = pVar.f20499o;
        final int i10 = 1;
        return new ColorSpace.Rgb(str, fArr, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: d1.v
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                switch (i10) {
                    case 0:
                        break;
                }
                return ((Number) oVar2.invoke(Double.valueOf(d10))).doubleValue();
            }
        }, pVar.f20490e, pVar.f20491f);
    }

    public static final e1.c b(final ColorSpace colorSpace) {
        e1.r rVar;
        int id2 = colorSpace.getId();
        if (id2 == ColorSpace.Named.SRGB.ordinal()) {
            return e1.d.f20443c;
        }
        if (id2 == ColorSpace.Named.ACES.ordinal()) {
            return e1.d.f20454o;
        }
        if (id2 == ColorSpace.Named.ACESCG.ordinal()) {
            return e1.d.f20455p;
        }
        if (id2 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return e1.d.f20452m;
        }
        if (id2 == ColorSpace.Named.BT2020.ordinal()) {
            return e1.d.f20448h;
        }
        if (id2 == ColorSpace.Named.BT709.ordinal()) {
            return e1.d.f20447g;
        }
        if (id2 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return e1.d.f20457r;
        }
        if (id2 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return e1.d.f20456q;
        }
        if (id2 == ColorSpace.Named.DCI_P3.ordinal()) {
            return e1.d.f20449i;
        }
        if (id2 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return e1.d.j;
        }
        if (id2 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return e1.d.f20445e;
        }
        if (id2 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return e1.d.f20446f;
        }
        if (id2 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return e1.d.f20444d;
        }
        if (id2 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return e1.d.f20450k;
        }
        if (id2 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return e1.d.f20453n;
        }
        if (id2 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return e1.d.f20451l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return e1.d.f20443c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f10 = rgb.getWhitePoint()[0];
            float f11 = rgb.getWhitePoint()[1];
            float f12 = f10 + f11 + rgb.getWhitePoint()[2];
            rVar = new e1.r(f10 / f12, f11 / f12);
        } else {
            rVar = new e1.r(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        e1.r rVar2 = rVar;
        e1.q qVar = transferParameters != null ? new e1.q(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i4 = 0;
        e1.h hVar = new e1.h() { // from class: d1.w
            @Override // e1.h
            public final double d(double d10) {
                switch (i4) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d10);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d10);
                }
            }
        };
        final int i10 = 1;
        return new e1.p(name, primaries, rVar2, transform, hVar, new e1.h() { // from class: d1.w
            @Override // e1.h
            public final double d(double d10) {
                switch (i10) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d10);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d10);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), qVar, rgb.getId());
    }
}
