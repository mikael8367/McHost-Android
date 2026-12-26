package xf;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends c4.c implements Iterator, lg.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36023e;

    public c(e map, int i4) {
        this.f36023e = i4;
        m.f(map, "map");
        this.f2966d = map;
        this.f2964b = -1;
        this.f2965c = map.D;
        d();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f36023e) {
            case 0:
                c();
                int i4 = this.f2963a;
                e eVar = (e) this.f2966d;
                if (i4 >= eVar.f36032f) {
                    throw new NoSuchElementException();
                }
                this.f2963a = i4 + 1;
                this.f2964b = i4;
                d dVar = new d(eVar, i4);
                d();
                return dVar;
            case 1:
                c();
                int i10 = this.f2963a;
                e eVar2 = (e) this.f2966d;
                if (i10 >= eVar2.f36032f) {
                    throw new NoSuchElementException();
                }
                this.f2963a = i10 + 1;
                this.f2964b = i10;
                Object obj = eVar2.f36027a[i10];
                d();
                return obj;
            default:
                c();
                int i11 = this.f2963a;
                e eVar3 = (e) this.f2966d;
                if (i11 >= eVar3.f36032f) {
                    throw new NoSuchElementException();
                }
                this.f2963a = i11 + 1;
                this.f2964b = i11;
                Object[] objArr = eVar3.f36028b;
                m.c(objArr);
                Object obj2 = objArr[this.f2964b];
                d();
                return obj2;
        }
    }
}
