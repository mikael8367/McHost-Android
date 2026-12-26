package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class r51 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12321a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f12322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12324d;

    public r51(s51 s51Var) {
        Objects.requireNonNull(s51Var);
        this.f12324d = s51Var;
        this.f12322b = s51Var.f12664c.entrySet().iterator();
    }

    public void a() {
        a61 a61Var = (a61) this.f12324d;
        a61Var.a();
        if (a61Var.f6146b != ((Collection) this.f12323c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f12321a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.f12322b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f12321a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f12322b.next();
                this.f12323c = (Collection) entry.getValue();
                return ((s51) this.f12324d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f12322b.next();
                this.f12323c = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f12322b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f12321a) {
            case 0:
                iz.P("no calls to next() since the last call to remove()", ((Collection) this.f12323c) != null);
                this.f12322b.remove();
                ((s51) this.f12324d).f12665d.f10798e -= ((Collection) this.f12323c).size();
                ((Collection) this.f12323c).clear();
                this.f12323c = null;
                break;
            case 1:
                iz.P("no calls to next() since the last call to remove()", ((Map.Entry) this.f12323c) != null);
                Collection collection = (Collection) ((Map.Entry) this.f12323c).getValue();
                this.f12322b.remove();
                ((t51) this.f12324d).f13117b.f10798e -= collection.size();
                collection.clear();
                this.f12323c = null;
                break;
            default:
                this.f12322b.remove();
                a61 a61Var = (a61) this.f12324d;
                a61Var.f6149e.f10798e--;
                a61Var.zzb();
                break;
        }
    }

    public r51(t51 t51Var, Iterator it) {
        this.f12322b = it;
        this.f12324d = t51Var;
    }

    public r51(a61 a61Var) {
        Iterator it;
        this.f12324d = a61Var;
        Collection collection = a61Var.f6146b;
        this.f12323c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f12322b = it;
    }

    public r51(a61 a61Var, ListIterator listIterator) {
        this.f12324d = a61Var;
        this.f12323c = a61Var.f6146b;
        this.f12322b = listIterator;
    }
}
