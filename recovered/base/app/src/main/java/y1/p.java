package y1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.n implements kg.e {
    public static final p C;
    public static final p D;
    public static final p E;
    public static final p F;
    public static final p G;
    public static final p H;
    public static final p I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f36434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f36435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f36436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f36437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f36438f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36439a;

    static {
        int i4 = 2;
        f36434b = new p(i4, 0);
        f36435c = new p(i4, 1);
        f36436d = new p(i4, 2);
        f36437e = new p(i4, 3);
        f36438f = new p(i4, 4);
        C = new p(i4, 5);
        D = new p(i4, 6);
        E = new p(i4, 7);
        F = new p(i4, 8);
        G = new p(i4, 9);
        H = new p(i4, 10);
        I = new p(i4, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i4, int i10) {
        super(i4);
        this.f36439a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        vf.a aVar;
        switch (this.f36439a) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListP0 = wf.m.P0(list);
                arrayListP0.addAll(list2);
                return arrayListP0;
            case 1:
                return (vf.r) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 5:
                g gVar = (g) obj;
                int i4 = ((g) obj2).f36394a;
                return gVar;
            case 6:
                return (String) obj;
            case 7:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListP1 = wf.m.P0(list3);
                arrayListP1.addAll(list4);
                return arrayListP1;
            case 8:
                Float f10 = (Float) obj;
                ((Number) obj2).floatValue();
                return f10;
            case 9:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 10:
                a aVar2 = (a) obj;
                a aVar3 = (a) obj2;
                if (aVar2 == null || (str = aVar2.f36387a) == null) {
                    str = aVar3.f36387a;
                }
                if (aVar2 == null || (aVar = aVar2.f36388b) == null) {
                    aVar = aVar3.f36388b;
                }
                return new a(str, aVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
