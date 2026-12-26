package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e71 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f7579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7580f;

    public e71() {
        super(0);
        this.f7577c = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        b51 b51Var;
        Object next;
        Set set;
        iz.N(this.f7577c != 4);
        int i4 = this.f7577c;
        int i10 = i4 - 1;
        if (i4 == 0) {
            throw null;
        }
        if (i10 == 0) {
            return true;
        }
        if (i10 != 2) {
            this.f7577c = 4;
            switch (this.f7578d) {
                case 0:
                    do {
                        Iterator it = this.f7579e;
                        if (!it.hasNext()) {
                            this.f7577c = 3;
                            next = null;
                        } else {
                            b51Var = (b51) this.f7580f;
                            next = it.next();
                        }
                        break;
                    } while (!b51Var.zza(next));
                    break;
                default:
                    do {
                        Iterator it2 = this.f7579e;
                        if (!it2.hasNext()) {
                            this.f7577c = 3;
                            next = null;
                        } else {
                            set = (Set) this.f7580f;
                            next = it2.next();
                        }
                        break;
                    } while (!set.contains(next));
                    break;
            }
            this.f7576b = next;
            if (this.f7577c != 3) {
                this.f7577c = 1;
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.e81, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7577c = 2;
        Object obj = this.f7576b;
        this.f7576b = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e71(z71 z71Var, Set set, Set set2) {
        this();
        this.f7578d = 1;
        this.f7580f = set2;
        this.f7579e = set.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e71(Iterator it, b51 b51Var) {
        this();
        this.f7578d = 0;
        this.f7579e = it;
        this.f7580f = b51Var;
    }
}
