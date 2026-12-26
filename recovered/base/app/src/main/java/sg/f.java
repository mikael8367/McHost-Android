package sg;

import cf.th;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import v0.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends wf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32191a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32192b;

    public f(List delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f32192b = delegate;
    }

    @Override // wf.a
    public final int a() {
        switch (this.f32191a) {
            case 0:
                return ((g) this.f32192b).f32193a.groupCount() + 1;
            default:
                return ((List) this.f32192b).size();
        }
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f32191a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i4) {
        switch (this.f32191a) {
            case 0:
                String strGroup = ((g) this.f32192b).f32193a.group(i4);
                return strGroup == null ? "" : strGroup;
            default:
                List list = (List) this.f32192b;
                if (i4 >= 0 && i4 <= th.B(this)) {
                    return list.get(th.B(this) - i4);
                }
                StringBuilder sbD = x8.b.d("Element index ", i4, " must be in range [");
                sbD.append(new pg.g(0, th.B(this), 1));
                sbD.append("].");
                throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // wf.e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f32191a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // wf.e, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f32191a) {
            case 1:
                return new c0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // wf.e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f32191a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // wf.e, java.util.List
    public ListIterator listIterator() {
        switch (this.f32191a) {
            case 1:
                return new c0(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // wf.e, java.util.List
    public ListIterator listIterator(int i4) {
        switch (this.f32191a) {
            case 1:
                return new c0(this, i4);
            default:
                return super.listIterator(i4);
        }
    }

    public f(g gVar) {
        this.f32192b = gVar;
    }
}
